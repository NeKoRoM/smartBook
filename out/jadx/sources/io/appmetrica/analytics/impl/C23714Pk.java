package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.json.mediationsdk.utils.IronSourceConstants;
import io.appmetrica.analytics.AdvIdentifiersResult;
import io.appmetrica.analytics.StartupParamsCallback;
import io.appmetrica.analytics.coreapi.internal.identifiers.SdkIdentifiers;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.internal.IdentifiersResult;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Pk */
/* JADX INFO: loaded from: classes10.dex */
public final class C23714Pk implements InterfaceC23738Qk {

    /* JADX INFO: renamed from: k */
    public static final Map f163723k = Collections.unmodifiableMap(new C23642Mk());

    /* JADX INFO: renamed from: a */
    public final List f163724a;

    /* JADX INFO: renamed from: b */
    public final C23663Nh f163725b;

    /* JADX INFO: renamed from: c */
    public final C23905Xk f163726c;

    /* JADX INFO: renamed from: d */
    public final Handler f163727d;

    /* JADX INFO: renamed from: e */
    public PublicLogger f163728e;

    /* JADX INFO: renamed from: f */
    public final C23666Nk f163729f;

    /* JADX INFO: renamed from: g */
    public final Object f163730g;

    /* JADX INFO: renamed from: h */
    public final WeakHashMap f163731h;

    /* JADX INFO: renamed from: i */
    public HashMap f163732i;

    /* JADX INFO: renamed from: j */
    public boolean f163733j;

    public C23714Pk(@NonNull Context context, C23663Nh c23663Nh, C24291me c24291me, @NonNull Handler handler) {
        this(c23663Nh, new C23905Xk(context, c24291me), handler);
    }

    public C23714Pk(C23663Nh c23663Nh, C23905Xk c23905Xk, Handler handler) {
        this.f163724a = Arrays.asList(StartupParamsCallback.APPMETRICA_UUID, StartupParamsCallback.APPMETRICA_DEVICE_ID, "appmetrica_device_id_hash", "appmetrica_get_ad_url", "appmetrica_report_ad_url", "appmetrica_clids");
        this.f163730g = new Object();
        this.f163731h = new WeakHashMap();
        this.f163733j = false;
        this.f163725b = c23663Nh;
        this.f163726c = c23905Xk;
        this.f163727d = handler;
        this.f163729f = new C23666Nk(this);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final AdvIdentifiersResult m144460a() {
        C23905Xk c23905Xk = this.f163726c;
        C23525I c23525i = c23905Xk.f164169j;
        IdentifiersResult identifiersResult = (IdentifiersResult) c23905Xk.f164161b.get("appmetrica_google_adv_id");
        IdentifiersResult identifiersResult2 = (IdentifiersResult) c23905Xk.f164161b.get("appmetrica_huawei_oaid");
        IdentifiersResult identifiersResult3 = (IdentifiersResult) c23905Xk.f164161b.get("appmetrica_yandex_adv_id");
        c23525i.getClass();
        return new AdvIdentifiersResult(C23525I.m144230a(identifiersResult), C23525I.m144230a(identifiersResult2), C23525I.m144230a(identifiersResult3));
    }

    /* JADX INFO: renamed from: a */
    public final StartupParamsCallback.Result m144461a(List list) {
        HashMap map = new HashMap();
        C23905Xk c23905Xk = this.f163726c;
        synchronized (c23905Xk) {
            try {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    IdentifiersResult identifiersResult = (IdentifiersResult) c23905Xk.f164161b.get(str);
                    if (identifiersResult != null) {
                        map.put(str, c23905Xk.f164162c.m144645a(identifiersResult));
                    }
                }
                c23905Xk.f164171l.m145954a(list, map);
                c23905Xk.f164172m.m144493a(list, map);
            } catch (Throwable th) {
                throw th;
            }
        }
        return new StartupParamsCallback.Result(map);
    }

    /* JADX INFO: renamed from: a */
    public final void m144462a(@NonNull Bundle bundle) {
        m144472b(bundle, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m144463a(Bundle bundle, StartupParamsCallback startupParamsCallback) {
        EnumC23594Kk enumC23594Kk;
        if (this.f163731h.containsKey(startupParamsCallback)) {
            List list = (List) this.f163731h.get(startupParamsCallback);
            if (this.f163726c.m144753a((Collection) list)) {
                startupParamsCallback.onReceive(m144461a(list));
            } else {
                StartupParamsCallback.Reason reason = null;
                if (bundle.containsKey("startup_error_key_code")) {
                    int i3 = bundle.getInt("startup_error_key_code");
                    enumC23594Kk = EnumC23594Kk.UNKNOWN;
                    if (i3 == 1) {
                        enumC23594Kk = EnumC23594Kk.NETWORK;
                    } else if (i3 == 2) {
                        enumC23594Kk = EnumC23594Kk.PARSE;
                    }
                } else {
                    enumC23594Kk = null;
                }
                if (enumC23594Kk == null) {
                    if (this.f163726c.m144752a()) {
                        enumC23594Kk = EnumC23594Kk.UNKNOWN;
                    } else {
                        PublicLogger publicLogger = this.f163728e;
                        if (publicLogger != null) {
                            publicLogger.warning("Clids error. Passed clids: %s, and clids from server are empty.", this.f163732i);
                        }
                        reason = new StartupParamsCallback.Reason("INCONSISTENT_CLIDS");
                    }
                }
                if (reason == null) {
                    reason = (StartupParamsCallback.Reason) CollectionUtils.getOrDefault(f163723k, enumC23594Kk, StartupParamsCallback.Reason.UNKNOWN);
                }
                startupParamsCallback.onRequestError(reason, m144461a(list));
            }
            this.f163731h.remove(startupParamsCallback);
            if (this.f163731h.isEmpty()) {
                C24118g0 c24118g0 = this.f163725b.f163622d;
                synchronized (c24118g0.f164826f) {
                    c24118g0.f164823c = false;
                    c24118g0.m145157c();
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m144464a(StartupParamsCallback startupParamsCallback, List list) {
        if (this.f163731h.isEmpty()) {
            C24118g0 c24118g0 = this.f163725b.f163622d;
            synchronized (c24118g0.f164826f) {
                c24118g0.f164823c = true;
                c24118g0.m145156b();
            }
        }
        this.f163731h.put(startupParamsCallback, list);
    }

    /* JADX INFO: renamed from: a */
    public final void m144465a(@NonNull StartupParamsCallback startupParamsCallback, @NonNull List<String> list, @Nullable Map<String, String> map) {
        synchronized (this.f163730g) {
            try {
                C23905Xk c23905Xk = this.f163726c;
                c23905Xk.getClass();
                if (!AbstractC24168hn.m145267a((Map) map) && !AbstractC24168hn.m145265a(map, c23905Xk.f164164e)) {
                    c23905Xk.f164164e = new HashMap(map);
                    c23905Xk.f164166g = true;
                    c23905Xk.m144757c();
                }
                m144464a(startupParamsCallback, list);
                if (this.f163726c.m144754a((List) list)) {
                    m144468a(list, new C23690Ok(this, startupParamsCallback), map);
                } else {
                    m144463a(new Bundle(), startupParamsCallback);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m144466a(@NonNull PublicLogger publicLogger) {
        this.f163728e = publicLogger;
    }

    /* JADX INFO: renamed from: a */
    public final void m144467a(String str) {
        synchronized (this.f163730g) {
            this.f163725b.m144414a(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m144468a(List list, InterfaceC23336A6 interfaceC23336A6, Map map) {
        ResultReceiverC23361B6 resultReceiverC23361B6 = new ResultReceiverC23361B6(this.f163727d, interfaceC23336A6);
        C23663Nh c23663Nh = this.f163725b;
        c23663Nh.getClass();
        Bundle bundle = new Bundle();
        bundle.putParcelable("io.appmetrica.analytics.impl.IdentifiersData", new C23823Ua(resultReceiverC23361B6, list, map));
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        PublicLogger anonymousInstance = PublicLogger.getAnonymousInstance();
        Set set = AbstractC24442s9.f165690a;
        C23988b4 c23988b4 = new C23988b4("", "", 1536, 0, anonymousInstance);
        c23988b4.f163870m = bundle;
        C23793T4 c23793t4 = c23663Nh.f163619a;
        c23663Nh.m144413a(C23663Nh.m144410a(c23988b4, c23793t4), c23793t4, 1, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m144469a(Map<String, String> map) {
        if (AbstractC24168hn.m145267a((Map) map)) {
            return;
        }
        synchronized (this.f163730g) {
            try {
                HashMap mapM144228b = AbstractC23523Hl.m144228b(map);
                this.f163732i = mapM144228b;
                this.f163725b.m144415a(mapM144228b);
                C23905Xk c23905Xk = this.f163726c;
                c23905Xk.getClass();
                if (!AbstractC24168hn.m145267a((Map) mapM144228b) && !AbstractC24168hn.m145265a(mapM144228b, c23905Xk.f164164e)) {
                    c23905Xk.f164164e = new HashMap(mapM144228b);
                    c23905Xk.f164166g = true;
                    c23905Xk.m144757c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final Map<String, String> m144470b() {
        IdentifiersResult identifiersResult = (IdentifiersResult) this.f163726c.f164161b.get("appmetrica_clids");
        String str = identifiersResult == null ? null : identifiersResult.f166092id;
        return !TextUtils.isEmpty(str) ? AbstractC23995bb.m144925a(str) : this.f163732i;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0082 A[Catch: all -> 0x007f, TryCatch #0 {all -> 0x007f, blocks: (B:4:0x0063, B:6:0x0071, B:12:0x0085, B:14:0x00b4, B:15:0x00bb, B:17:0x00c1, B:18:0x00c8, B:20:0x00dd, B:23:0x00e8, B:24:0x00f4, B:21:0x00e2, B:11:0x0082), top: B:30:0x0063 }] */
    /* JADX INFO: renamed from: b */
    public final void m144471b(Bundle bundle) {
        IdentifiersResult identifiersResultM145236a = C24149h4.m145236a(bundle, "Uuid");
        IdentifiersResult identifiersResultM145236a2 = C24149h4.m145236a(bundle, "DeviceId");
        IdentifiersResult identifiersResultM145236a3 = C24149h4.m145236a(bundle, "DeviceIdHash");
        IdentifiersResult identifiersResultM145236a4 = C24149h4.m145236a(bundle, "AdUrlReport");
        IdentifiersResult identifiersResultM145236a5 = C24149h4.m145236a(bundle, "AdUrlGet");
        IdentifiersResult identifiersResultM145236a6 = C24149h4.m145236a(bundle, "Clids");
        IdentifiersResult identifiersResultM145236a7 = C24149h4.m145236a(bundle, "RequestClids");
        IdentifiersResult identifiersResultM145236a8 = C24149h4.m145236a(bundle, IronSourceConstants.TYPE_GAID);
        IdentifiersResult identifiersResultM145236a9 = C24149h4.m145236a(bundle, "HOAID");
        IdentifiersResult identifiersResultM145236a10 = C24149h4.m145236a(bundle, "YANDEX_ADV_ID");
        IdentifiersResult identifiersResultM145236a11 = C24149h4.m145236a(bundle, "CUSTOM_SDK_HOSTS");
        long j3 = bundle.getLong("ServerTimeOffset");
        long j4 = bundle.getLong("NextStartupTime");
        C23774S9 c23774s9M145234a = C24149h4.m145234a(bundle);
        Bundle bundle2 = bundle.getBundle("module_configs");
        C23905Xk c23905Xk = this.f163726c;
        synchronized (c23905Xk) {
            try {
                IdentifiersResult identifiersResult = (IdentifiersResult) c23905Xk.f164161b.get(StartupParamsCallback.APPMETRICA_UUID);
                if (identifiersResult != null) {
                    C24274ln c24274ln = c23905Xk.f164174o;
                    String str = identifiersResult.f166092id;
                    c24274ln.getClass();
                    if (!C24274ln.m145448a(str)) {
                        c23905Xk.m144758c(identifiersResultM145236a);
                    }
                } else {
                    c23905Xk.m144758c(identifiersResultM145236a);
                }
                c23905Xk.m144751a(StartupParamsCallback.APPMETRICA_DEVICE_ID, identifiersResultM145236a2);
                c23905Xk.m144751a("appmetrica_device_id_hash", identifiersResultM145236a3);
                c23905Xk.f164161b.put("appmetrica_google_adv_id", identifiersResultM145236a8);
                c23905Xk.f164161b.put("appmetrica_huawei_oaid", identifiersResultM145236a9);
                c23905Xk.f164161b.put("appmetrica_yandex_adv_id", identifiersResultM145236a10);
                c23905Xk.f164171l.m145953a(identifiersResultM145236a11);
                c23905Xk.f164172m.m144492a(c23774s9M145234a);
                if (!C23905Xk.m144750a(identifiersResultM145236a5)) {
                    c23905Xk.f164161b.put("appmetrica_get_ad_url", identifiersResultM145236a5);
                }
                if (!C23905Xk.m144750a(identifiersResultM145236a4)) {
                    c23905Xk.f164161b.put("appmetrica_report_ad_url", identifiersResultM145236a4);
                }
                c23905Xk.f164165f = j3;
                C23792T3 c23792t3 = c23905Xk.f164170k;
                HashMap map = c23905Xk.f164164e;
                HashMap mapM144925a = AbstractC23995bb.m144925a(identifiersResultM145236a7.f166092id);
                c23792t3.getClass();
                if (AbstractC24168hn.m145267a((Map) map) ? AbstractC24168hn.m145267a((Map) mapM144925a) : map.equals(mapM144925a)) {
                    c23905Xk.f164161b.put("appmetrica_clids", identifiersResultM145236a6);
                    c23905Xk.f164166g = false;
                }
                c23905Xk.f164167h = j4;
                c23905Xk.m144757c();
            } catch (Throwable th) {
                throw th;
            }
        }
        C24385q4.m145682i().m145694k().m145551a(bundle2, new SdkIdentifiers(identifiersResultM145236a.f166092id, identifiersResultM145236a2.f166092id, identifiersResultM145236a3.f166092id));
        m144480h();
    }

    /* JADX INFO: renamed from: b */
    public final void m144472b(@NonNull Bundle bundle, @Nullable StartupParamsCallback startupParamsCallback) {
        synchronized (this.f163730g) {
            try {
                m144471b(bundle);
                m144480h();
                if (startupParamsCallback != null) {
                    m144463a(bundle, startupParamsCallback);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m144473b(@Nullable String str) {
        synchronized (this.f163730g) {
            this.f163725b.m144417b(str);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m144474b(List<String> list) {
        synchronized (this.f163730g) {
            try {
                List list2 = this.f163726c.f164163d;
                if (AbstractC24168hn.m145266a((Collection) list)) {
                    if (!AbstractC24168hn.m145266a((Collection) list2)) {
                        C23905Xk c23905Xk = this.f163726c;
                        c23905Xk.f164163d = null;
                        c23905Xk.f164168i.m145469a((List<String>) null);
                        this.f163725b.m144416a((List) null);
                    }
                } else if (AbstractC24168hn.m145265a(list, list2)) {
                    this.f163725b.m144416a(list2);
                } else {
                    C23905Xk c23905Xk2 = this.f163726c;
                    c23905Xk2.f164163d = list;
                    c23905Xk2.f164168i.m145469a(list);
                    this.f163725b.m144416a(list);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NonNull
    @VisibleForTesting
    /* JADX INFO: renamed from: c */
    public final InterfaceC23336A6 m144475c() {
        return this.f163729f;
    }

    /* JADX INFO: renamed from: d */
    public final String m144476d() {
        IdentifiersResult identifiersResult = (IdentifiersResult) this.f163726c.f164161b.get(StartupParamsCallback.APPMETRICA_DEVICE_ID);
        if (identifiersResult == null) {
            return null;
        }
        return identifiersResult.f166092id;
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public final C23822U9 m144477e() {
        C23774S9 c23774s9;
        C23905Xk c23905Xk = this.f163726c;
        C23703P9 c23703p9 = c23905Xk.f164173n;
        C23727Q9 c23727q9 = c23905Xk.f164172m;
        synchronized (c23727q9) {
            c23774s9 = c23727q9.f163756b;
        }
        c23703p9.getClass();
        Boolean bool = c23774s9.f163828a;
        return new C23822U9();
    }

    /* JADX INFO: renamed from: f */
    public final long m144478f() {
        return this.f163726c.f164165f;
    }

    /* JADX INFO: renamed from: g */
    public final String m144479g() {
        IdentifiersResult identifiersResult = (IdentifiersResult) this.f163726c.f164161b.get(StartupParamsCallback.APPMETRICA_UUID);
        if (identifiersResult == null) {
            return null;
        }
        return identifiersResult.f166092id;
    }

    /* JADX INFO: renamed from: h */
    public final void m144480h() {
        WeakHashMap weakHashMap = new WeakHashMap();
        for (Map.Entry entry : this.f163731h.entrySet()) {
            List list = (List) entry.getValue();
            if (this.f163726c.m144753a((Collection) list)) {
                weakHashMap.put((StartupParamsCallback) entry.getKey(), list);
            }
        }
        Iterator it = weakHashMap.entrySet().iterator();
        while (it.hasNext()) {
            StartupParamsCallback startupParamsCallback = (StartupParamsCallback) ((Map.Entry) it.next()).getKey();
            if (startupParamsCallback != null) {
                m144463a(new Bundle(), startupParamsCallback);
            }
        }
        weakHashMap.clear();
    }

    /* JADX INFO: renamed from: i */
    public final void m144481i() {
        synchronized (this.f163730g) {
            try {
                if (!this.f163733j || this.f163726c.m144756b()) {
                    this.f163733j = true;
                    m144468a(this.f163724a, this.f163729f, this.f163732i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
