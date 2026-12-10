package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.IParamsCallback;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ni */
/* JADX INFO: loaded from: classes5.dex */
public class C20187Ni {

    /* JADX INFO: renamed from: a */
    private final Set<String> f145771a;

    /* JADX INFO: renamed from: b */
    private final Map<String, C20659g1> f145772b;

    /* JADX INFO: renamed from: c */
    private List<String> f145773c;

    /* JADX INFO: renamed from: d */
    private Map<String, String> f145774d;

    /* JADX INFO: renamed from: e */
    private long f145775e;

    /* JADX INFO: renamed from: f */
    private boolean f145776f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private C20065Il f145777g;

    /* JADX INFO: renamed from: h */
    @NonNull
    private C20428Xa f145778h;

    /* JADX INFO: renamed from: i */
    private long f145779i;

    /* JADX INFO: renamed from: j */
    @NonNull
    private final List<InterfaceC20090Jl> f145780j;

    /* JADX INFO: renamed from: k */
    private final C19978F9 f145781k;

    /* JADX INFO: renamed from: l */
    @NonNull
    private final C20973ri f145782l;

    /* JADX INFO: renamed from: m */
    @NonNull
    private final C21027ti f145783m;

    /* JADX INFO: renamed from: n */
    @NonNull
    private final C21108wi f145784n;

    public C20187Ni(@NonNull Context context, @NonNull C19978F9 c19978f9) {
        this(c19978f9, new C20865ni(), new C20973ri(), C19988Fj.m130316a(context).m130317a(context, new C20063Ij(c19978f9)), new C21027ti(), new C21108wi(), new C21081vi());
    }

    @VisibleForTesting
    C20187Ni(@NonNull C19978F9 c19978f9, @NonNull C20865ni c20865ni, @NonNull C20973ri c20973ri, @NonNull C19963Ej c19963Ej, @NonNull C21027ti c21027ti, @NonNull C21108wi c21108wi, @NonNull C21081vi c21081vi) {
        HashSet hashSet = new HashSet();
        this.f145771a = hashSet;
        this.f145772b = new HashMap();
        this.f145780j = new ArrayList();
        hashSet.add("yandex_mobile_metrica_google_adv_id");
        hashSet.add("yandex_mobile_metrica_huawei_oaid");
        hashSet.add("yandex_mobile_metrica_yandex_adv_id");
        this.f145781k = c19978f9;
        this.f145782l = c20973ri;
        this.f145783m = c21027ti;
        this.f145784n = c21108wi;
        m130824a("yandex_mobile_metrica_uuid", c19963Ej.m130220a());
        m130824a("yandex_mobile_metrica_device_id", c19978f9.m130281k());
        m130824a("appmetrica_device_id_hash", c19978f9.m130279j());
        m130824a("yandex_mobile_metrica_get_ad_url", c19978f9.m130263e());
        m130824a("yandex_mobile_metrica_report_ad_url", c19978f9.m130266f());
        m130826b(IParamsCallback.YANDEX_MOBILE_METRICA_CLIDS, c19978f9.m130294q());
        m130824a("yandex_mobile_metrica_google_adv_id", c19978f9.m130288n());
        m130824a("yandex_mobile_metrica_huawei_oaid", c19978f9.m130290o());
        m130824a("yandex_mobile_metrica_yandex_adv_id", c19978f9.m130300u());
        c21027ti.m133062a(c19978f9.m130276i());
        c21108wi.m133343a(c19978f9.m130285m());
        this.f145773c = c19978f9.m130274h();
        String strM130280j = c19978f9.m130280j((String) null);
        this.f145774d = strM130280j != null ? C21166ym.m133473a(strM130280j) : null;
        this.f145776f = c19978f9.m130254b(true);
        this.f145775e = c19978f9.m130258d(0L);
        this.f145777g = c19978f9.m130298s();
        this.f145778h = c19978f9.m130283l();
        this.f145779i = c19978f9.m130291p();
        m130828h();
    }

    /* JADX INFO: renamed from: a */
    private void m130824a(@NonNull String str, @Nullable C20659g1 c20659g1) {
        if (m130827b(c20659g1)) {
            return;
        }
        this.f145772b.put(str, c20659g1);
    }

    /* JADX INFO: renamed from: a */
    private boolean m130825a(@Nullable C20659g1 c20659g1) {
        return c20659g1 == null || c20659g1.f147420a == null;
    }

    /* JADX INFO: renamed from: b */
    private void m130826b(@NonNull String str, @Nullable C20659g1 c20659g1) {
        if (m130825a(c20659g1)) {
            return;
        }
        this.f145772b.put(str, c20659g1);
    }

    /* JADX INFO: renamed from: b */
    private boolean m130827b(@Nullable C20659g1 c20659g1) {
        return c20659g1 == null || TextUtils.isEmpty(c20659g1.f147420a);
    }

    /* JADX INFO: renamed from: h */
    private void m130828h() {
        this.f145781k.m130275i(this.f145772b.get("yandex_mobile_metrica_uuid")).m130262e(this.f145772b.get("yandex_mobile_metrica_device_id")).m130259d(this.f145772b.get("appmetrica_device_id_hash")).m130246a(this.f145772b.get("yandex_mobile_metrica_get_ad_url")).m130252b(this.f145772b.get("yandex_mobile_metrica_report_ad_url")).m130272h(this.f145775e).m130273h(this.f145772b.get(IParamsCallback.YANDEX_MOBILE_METRICA_CLIDS)).m130293q(C21166ym.m133494c(this.f145774d)).m130244a(this.f145777g).m130245a(this.f145778h).m130265f(this.f145772b.get("yandex_mobile_metrica_google_adv_id")).m130269g(this.f145772b.get("yandex_mobile_metrica_huawei_oaid")).m130278j(this.f145772b.get("yandex_mobile_metrica_yandex_adv_id")).m130260d(this.f145776f).m130256c(this.f145783m.m133061a()).m130268g(this.f145779i).m130247a(this.f145784n.m133342a()).m130433c();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x00b1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x0107 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00b0 A[Catch: all -> 0x00a0, TRY_LEAVE, TryCatch #0 {all -> 0x00a0, blocks: (B:30:0x008c, B:32:0x0096, B:34:0x009e, B:39:0x00a4, B:40:0x00a5, B:41:0x00a6, B:43:0x00b0, B:45:0x00b8, B:48:0x00bb, B:49:0x00bc, B:33:0x0097, B:44:0x00b1), top: B:95:0x008c, outer: #1, inners: #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00bd A[Catch: all -> 0x0032, DONT_GENERATE, TRY_ENTER, TryCatch #1 {, blocks: (B:3:0x0001, B:4:0x0006, B:27:0x0078, B:28:0x0079, B:29:0x008b, B:50:0x00bd, B:51:0x00be, B:52:0x00c2, B:54:0x00c5, B:55:0x00c6, B:62:0x00e4, B:64:0x00ed, B:67:0x00f8, B:68:0x0106, B:80:0x0135, B:81:0x0136, B:84:0x0141, B:85:0x0142, B:65:0x00f2, B:58:0x00d4, B:60:0x00da, B:61:0x00e0, B:87:0x0144, B:88:0x0145, B:89:0x0146, B:90:0x0147, B:91:0x0148, B:92:0x0149, B:30:0x008c, B:32:0x0096, B:34:0x009e, B:39:0x00a4, B:40:0x00a5, B:41:0x00a6, B:43:0x00b0, B:45:0x00b8, B:48:0x00bb, B:49:0x00bc, B:33:0x0097, B:44:0x00b1, B:53:0x00c3, B:69:0x0107, B:71:0x010d, B:73:0x0113, B:74:0x011b, B:76:0x0121, B:79:0x012f, B:5:0x0007, B:7:0x001b, B:10:0x0023, B:12:0x0029, B:19:0x0037, B:21:0x0041, B:23:0x0048, B:25:0x0052, B:26:0x0057), top: B:96:0x0001, inners: #0, #2, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d4 A[Catch: all -> 0x0032, TryCatch #1 {, blocks: (B:3:0x0001, B:4:0x0006, B:27:0x0078, B:28:0x0079, B:29:0x008b, B:50:0x00bd, B:51:0x00be, B:52:0x00c2, B:54:0x00c5, B:55:0x00c6, B:62:0x00e4, B:64:0x00ed, B:67:0x00f8, B:68:0x0106, B:80:0x0135, B:81:0x0136, B:84:0x0141, B:85:0x0142, B:65:0x00f2, B:58:0x00d4, B:60:0x00da, B:61:0x00e0, B:87:0x0144, B:88:0x0145, B:89:0x0146, B:90:0x0147, B:91:0x0148, B:92:0x0149, B:30:0x008c, B:32:0x0096, B:34:0x009e, B:39:0x00a4, B:40:0x00a5, B:41:0x00a6, B:43:0x00b0, B:45:0x00b8, B:48:0x00bb, B:49:0x00bc, B:33:0x0097, B:44:0x00b1, B:53:0x00c3, B:69:0x0107, B:71:0x010d, B:73:0x0113, B:74:0x011b, B:76:0x0121, B:79:0x012f, B:5:0x0007, B:7:0x001b, B:10:0x0023, B:12:0x0029, B:19:0x0037, B:21:0x0041, B:23:0x0048, B:25:0x0052, B:26:0x0057), top: B:96:0x0001, inners: #0, #2, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00da A[Catch: all -> 0x0032, TryCatch #1 {, blocks: (B:3:0x0001, B:4:0x0006, B:27:0x0078, B:28:0x0079, B:29:0x008b, B:50:0x00bd, B:51:0x00be, B:52:0x00c2, B:54:0x00c5, B:55:0x00c6, B:62:0x00e4, B:64:0x00ed, B:67:0x00f8, B:68:0x0106, B:80:0x0135, B:81:0x0136, B:84:0x0141, B:85:0x0142, B:65:0x00f2, B:58:0x00d4, B:60:0x00da, B:61:0x00e0, B:87:0x0144, B:88:0x0145, B:89:0x0146, B:90:0x0147, B:91:0x0148, B:92:0x0149, B:30:0x008c, B:32:0x0096, B:34:0x009e, B:39:0x00a4, B:40:0x00a5, B:41:0x00a6, B:43:0x00b0, B:45:0x00b8, B:48:0x00bb, B:49:0x00bc, B:33:0x0097, B:44:0x00b1, B:53:0x00c3, B:69:0x0107, B:71:0x010d, B:73:0x0113, B:74:0x011b, B:76:0x0121, B:79:0x012f, B:5:0x0007, B:7:0x001b, B:10:0x0023, B:12:0x0029, B:19:0x0037, B:21:0x0041, B:23:0x0048, B:25:0x0052, B:26:0x0057), top: B:96:0x0001, inners: #0, #2, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00e0 A[Catch: all -> 0x0032, TryCatch #1 {, blocks: (B:3:0x0001, B:4:0x0006, B:27:0x0078, B:28:0x0079, B:29:0x008b, B:50:0x00bd, B:51:0x00be, B:52:0x00c2, B:54:0x00c5, B:55:0x00c6, B:62:0x00e4, B:64:0x00ed, B:67:0x00f8, B:68:0x0106, B:80:0x0135, B:81:0x0136, B:84:0x0141, B:85:0x0142, B:65:0x00f2, B:58:0x00d4, B:60:0x00da, B:61:0x00e0, B:87:0x0144, B:88:0x0145, B:89:0x0146, B:90:0x0147, B:91:0x0148, B:92:0x0149, B:30:0x008c, B:32:0x0096, B:34:0x009e, B:39:0x00a4, B:40:0x00a5, B:41:0x00a6, B:43:0x00b0, B:45:0x00b8, B:48:0x00bb, B:49:0x00bc, B:33:0x0097, B:44:0x00b1, B:53:0x00c3, B:69:0x0107, B:71:0x010d, B:73:0x0113, B:74:0x011b, B:76:0x0121, B:79:0x012f, B:5:0x0007, B:7:0x001b, B:10:0x0023, B:12:0x0029, B:19:0x0037, B:21:0x0041, B:23:0x0048, B:25:0x0052, B:26:0x0057), top: B:96:0x0001, inners: #0, #2, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00ed A[Catch: all -> 0x0032, TryCatch #1 {, blocks: (B:3:0x0001, B:4:0x0006, B:27:0x0078, B:28:0x0079, B:29:0x008b, B:50:0x00bd, B:51:0x00be, B:52:0x00c2, B:54:0x00c5, B:55:0x00c6, B:62:0x00e4, B:64:0x00ed, B:67:0x00f8, B:68:0x0106, B:80:0x0135, B:81:0x0136, B:84:0x0141, B:85:0x0142, B:65:0x00f2, B:58:0x00d4, B:60:0x00da, B:61:0x00e0, B:87:0x0144, B:88:0x0145, B:89:0x0146, B:90:0x0147, B:91:0x0148, B:92:0x0149, B:30:0x008c, B:32:0x0096, B:34:0x009e, B:39:0x00a4, B:40:0x00a5, B:41:0x00a6, B:43:0x00b0, B:45:0x00b8, B:48:0x00bb, B:49:0x00bc, B:33:0x0097, B:44:0x00b1, B:53:0x00c3, B:69:0x0107, B:71:0x010d, B:73:0x0113, B:74:0x011b, B:76:0x0121, B:79:0x012f, B:5:0x0007, B:7:0x001b, B:10:0x0023, B:12:0x0029, B:19:0x0037, B:21:0x0041, B:23:0x0048, B:25:0x0052, B:26:0x0057), top: B:96:0x0001, inners: #0, #2, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x00f2 A[Catch: all -> 0x0032, TryCatch #1 {, blocks: (B:3:0x0001, B:4:0x0006, B:27:0x0078, B:28:0x0079, B:29:0x008b, B:50:0x00bd, B:51:0x00be, B:52:0x00c2, B:54:0x00c5, B:55:0x00c6, B:62:0x00e4, B:64:0x00ed, B:67:0x00f8, B:68:0x0106, B:80:0x0135, B:81:0x0136, B:84:0x0141, B:85:0x0142, B:65:0x00f2, B:58:0x00d4, B:60:0x00da, B:61:0x00e0, B:87:0x0144, B:88:0x0145, B:89:0x0146, B:90:0x0147, B:91:0x0148, B:92:0x0149, B:30:0x008c, B:32:0x0096, B:34:0x009e, B:39:0x00a4, B:40:0x00a5, B:41:0x00a6, B:43:0x00b0, B:45:0x00b8, B:48:0x00bb, B:49:0x00bc, B:33:0x0097, B:44:0x00b1, B:53:0x00c3, B:69:0x0107, B:71:0x010d, B:73:0x0113, B:74:0x011b, B:76:0x0121, B:79:0x012f, B:5:0x0007, B:7:0x001b, B:10:0x0023, B:12:0x0029, B:19:0x0037, B:21:0x0041, B:23:0x0048, B:25:0x0052, B:26:0x0057), top: B:96:0x0001, inners: #0, #2, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x00f8 A[Catch: all -> 0x0032, TryCatch #1 {, blocks: (B:3:0x0001, B:4:0x0006, B:27:0x0078, B:28:0x0079, B:29:0x008b, B:50:0x00bd, B:51:0x00be, B:52:0x00c2, B:54:0x00c5, B:55:0x00c6, B:62:0x00e4, B:64:0x00ed, B:67:0x00f8, B:68:0x0106, B:80:0x0135, B:81:0x0136, B:84:0x0141, B:85:0x0142, B:65:0x00f2, B:58:0x00d4, B:60:0x00da, B:61:0x00e0, B:87:0x0144, B:88:0x0145, B:89:0x0146, B:90:0x0147, B:91:0x0148, B:92:0x0149, B:30:0x008c, B:32:0x0096, B:34:0x009e, B:39:0x00a4, B:40:0x00a5, B:41:0x00a6, B:43:0x00b0, B:45:0x00b8, B:48:0x00bb, B:49:0x00bc, B:33:0x0097, B:44:0x00b1, B:53:0x00c3, B:69:0x0107, B:71:0x010d, B:73:0x0113, B:74:0x011b, B:76:0x0121, B:79:0x012f, B:5:0x0007, B:7:0x001b, B:10:0x0023, B:12:0x0029, B:19:0x0037, B:21:0x0041, B:23:0x0048, B:25:0x0052, B:26:0x0057), top: B:96:0x0001, inners: #0, #2, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x010d A[Catch: all -> 0x012d, TryCatch #5 {all -> 0x012d, blocks: (B:69:0x0107, B:71:0x010d, B:73:0x0113, B:74:0x011b, B:76:0x0121, B:79:0x012f), top: B:103:0x0107, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0121 A[Catch: all -> 0x012d, LOOP:0: B:74:0x011b->B:76:0x0121, LOOP_END, TryCatch #5 {all -> 0x012d, blocks: (B:69:0x0107, B:71:0x010d, B:73:0x0113, B:74:0x011b, B:76:0x0121, B:79:0x012f), top: B:103:0x0107, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x00c3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    synchronized void m130829a(@NonNull Bundle bundle) {
        C20342U c20342u;
        C20659g1 c20659g1M131394k;
        long jM131396m;
        Map<String, String> map;
        String str;
        HashMap<String, String> mapM133497d;
        boolean zEquals;
        C20065Il c20065IlM131397n;
        Iterator<InterfaceC20090Jl> it;
        c20342u = new C20342U(bundle);
        synchronized (this) {
            C20659g1 c20659g1M131398o = c20342u.m131398o();
            if (m130827b(this.f145772b.get("yandex_mobile_metrica_uuid")) && !m130827b(c20659g1M131398o) && !m130827b(c20659g1M131398o)) {
                this.f145772b.put("yandex_mobile_metrica_uuid", c20659g1M131398o);
            }
            C20659g1 c20659g1M131385c = c20342u.m131385c();
            if (!m130827b(c20659g1M131385c)) {
                this.f145772b.put("yandex_mobile_metrica_device_id", c20659g1M131385c);
            }
            C20659g1 c20659g1M131387d = c20342u.m131387d();
            if (!m130827b(c20659g1M131387d)) {
                this.f145772b.put("appmetrica_device_id_hash", c20659g1M131387d);
            }
            this.f145772b.put("yandex_mobile_metrica_google_adv_id", c20342u.m131390g());
            this.f145772b.put("yandex_mobile_metrica_huawei_oaid", c20342u.m131392i());
            this.f145772b.put("yandex_mobile_metrica_yandex_adv_id", c20342u.m131399p());
        }
        jM131396m = c20342u.m131396m();
        synchronized (this) {
            this.f145775e = jM131396m;
        }
        C20973ri c20973ri = this.f145782l;
        map = this.f145774d;
        str = c20342u.m131383a().f147420a;
        if (str == null) {
            mapM133497d = null;
        } else if (str.isEmpty()) {
            mapM133497d = new HashMap<>();
        } else {
            mapM133497d = C21166ym.m133497d(str);
        }
        c20973ri.getClass();
        if (C20345U2.m131424b(map)) {
            zEquals = C20345U2.m131424b(mapM133497d);
        } else {
            zEquals = map.equals(mapM133497d);
        }
        if (zEquals) {
            this.f145772b.put(IParamsCallback.YANDEX_MOBILE_METRICA_CLIDS, c20342u.m131395l());
            this.f145776f = false;
        }
        synchronized (this) {
            try {
                c20065IlM131397n = c20342u.m131397n();
                if (c20065IlM131397n != null && c20065IlM131397n.m130543a()) {
                    this.f145777g = c20065IlM131397n;
                    it = this.f145780j.iterator();
                    while (it.hasNext()) {
                        it.next().mo130621a(this.f145777g);
                    }
                }
                this.f145778h = c20342u.m131388e();
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f145779i = c20342u.m131393j();
        m130828h();
        this.f145783m.m133062a(c20342u.m131384b());
        this.f145784n.m133343a(c20342u.m131389f());
        synchronized (this) {
            try {
                C20659g1 c20659g1M131391h = c20342u.m131391h();
                if (m130825a(c20659g1M131391h)) {
                    c20659g1M131394k = c20342u.m131394k();
                    if (m130825a(c20659g1M131394k)) {
                        jM131396m = c20342u.m131396m();
                        synchronized (this) {
                            this.f145775e = jM131396m;
                            C20973ri c20973ri2 = this.f145782l;
                            map = this.f145774d;
                            str = c20342u.m131383a().f147420a;
                            if (str == null) {
                                mapM133497d = null;
                            } else if (str.isEmpty()) {
                                mapM133497d = new HashMap<>();
                            } else {
                                mapM133497d = C21166ym.m133497d(str);
                            }
                            c20973ri2.getClass();
                            if (C20345U2.m131424b(map)) {
                                zEquals = C20345U2.m131424b(mapM133497d);
                            } else {
                                zEquals = map.equals(mapM133497d);
                            }
                            if (zEquals) {
                                this.f145772b.put(IParamsCallback.YANDEX_MOBILE_METRICA_CLIDS, c20342u.m131395l());
                                this.f145776f = false;
                            }
                            synchronized (this) {
                                c20065IlM131397n = c20342u.m131397n();
                                if (c20065IlM131397n != null) {
                                    this.f145777g = c20065IlM131397n;
                                    it = this.f145780j.iterator();
                                    while (it.hasNext()) {
                                        it.next().mo130621a(this.f145777g);
                                    }
                                }
                                this.f145778h = c20342u.m131388e();
                                this.f145779i = c20342u.m131393j();
                                m130828h();
                            }
                        }
                    } else {
                        synchronized (this) {
                            this.f145772b.put("yandex_mobile_metrica_report_ad_url", c20659g1M131394k);
                            jM131396m = c20342u.m131396m();
                            synchronized (this) {
                                this.f145775e = jM131396m;
                                C20973ri c20973ri3 = this.f145782l;
                                map = this.f145774d;
                                str = c20342u.m131383a().f147420a;
                                if (str == null) {
                                    mapM133497d = null;
                                } else if (str.isEmpty()) {
                                    mapM133497d = new HashMap<>();
                                } else {
                                    mapM133497d = C21166ym.m133497d(str);
                                }
                                c20973ri3.getClass();
                                if (C20345U2.m131424b(map)) {
                                    zEquals = C20345U2.m131424b(mapM133497d);
                                } else {
                                    zEquals = map.equals(mapM133497d);
                                }
                                if (zEquals) {
                                    this.f145772b.put(IParamsCallback.YANDEX_MOBILE_METRICA_CLIDS, c20342u.m131395l());
                                    this.f145776f = false;
                                }
                                synchronized (this) {
                                    c20065IlM131397n = c20342u.m131397n();
                                    if (c20065IlM131397n != null) {
                                        this.f145777g = c20065IlM131397n;
                                        it = this.f145780j.iterator();
                                        while (it.hasNext()) {
                                            it.next().mo130621a(this.f145777g);
                                        }
                                    }
                                    this.f145778h = c20342u.m131388e();
                                    this.f145779i = c20342u.m131393j();
                                    m130828h();
                                }
                            }
                        }
                    }
                } else {
                    synchronized (this) {
                        this.f145772b.put("yandex_mobile_metrica_get_ad_url", c20659g1M131391h);
                        c20659g1M131394k = c20342u.m131394k();
                        if (m130825a(c20659g1M131394k)) {
                            synchronized (this) {
                                this.f145772b.put("yandex_mobile_metrica_report_ad_url", c20659g1M131394k);
                                jM131396m = c20342u.m131396m();
                                synchronized (this) {
                                    this.f145775e = jM131396m;
                                    C20973ri c20973ri4 = this.f145782l;
                                    map = this.f145774d;
                                    str = c20342u.m131383a().f147420a;
                                    if (str == null) {
                                        mapM133497d = null;
                                    } else if (str.isEmpty()) {
                                        mapM133497d = new HashMap<>();
                                    } else {
                                        mapM133497d = C21166ym.m133497d(str);
                                    }
                                    c20973ri4.getClass();
                                    if (C20345U2.m131424b(map)) {
                                        zEquals = C20345U2.m131424b(mapM133497d);
                                    } else {
                                        zEquals = map.equals(mapM133497d);
                                    }
                                    if (zEquals) {
                                        this.f145772b.put(IParamsCallback.YANDEX_MOBILE_METRICA_CLIDS, c20342u.m131395l());
                                        this.f145776f = false;
                                    }
                                    synchronized (this) {
                                        c20065IlM131397n = c20342u.m131397n();
                                        if (c20065IlM131397n != null) {
                                            this.f145777g = c20065IlM131397n;
                                            it = this.f145780j.iterator();
                                            while (it.hasNext()) {
                                                it.next().mo130621a(this.f145777g);
                                            }
                                        }
                                        this.f145778h = c20342u.m131388e();
                                        this.f145779i = c20342u.m131393j();
                                        m130828h();
                                    }
                                }
                            }
                        } else {
                            jM131396m = c20342u.m131396m();
                            synchronized (this) {
                                this.f145775e = jM131396m;
                                C20973ri c20973ri5 = this.f145782l;
                                map = this.f145774d;
                                str = c20342u.m131383a().f147420a;
                                if (str == null) {
                                    mapM133497d = null;
                                } else if (str.isEmpty()) {
                                    mapM133497d = new HashMap<>();
                                } else {
                                    mapM133497d = C21166ym.m133497d(str);
                                }
                                c20973ri5.getClass();
                                if (C20345U2.m131424b(map)) {
                                    zEquals = C20345U2.m131424b(mapM133497d);
                                } else {
                                    zEquals = map.equals(mapM133497d);
                                }
                                if (zEquals) {
                                    this.f145772b.put(IParamsCallback.YANDEX_MOBILE_METRICA_CLIDS, c20342u.m131395l());
                                    this.f145776f = false;
                                }
                                synchronized (this) {
                                    c20065IlM131397n = c20342u.m131397n();
                                    if (c20065IlM131397n != null) {
                                        this.f145777g = c20065IlM131397n;
                                        it = this.f145780j.iterator();
                                        while (it.hasNext()) {
                                            it.next().mo130621a(this.f145777g);
                                        }
                                    }
                                    this.f145778h = c20342u.m131388e();
                                    this.f145779i = c20342u.m131393j();
                                    m130828h();
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m130830a(@NonNull InterfaceC20090Jl interfaceC20090Jl) {
        this.f145780j.add(interfaceC20090Jl);
    }

    /* JADX INFO: renamed from: a */
    void m130831a(List<String> list) {
        this.f145773c = list;
        this.f145781k.m130253b(list);
    }

    /* JADX INFO: renamed from: a */
    synchronized void m130832a(@NonNull List<String> list, Map<String, C20659g1> map) {
        try {
            for (String str : list) {
                C20659g1 c20659g1 = this.f145772b.get(str);
                if (c20659g1 != null) {
                    map.put(str, c20659g1);
                }
            }
            this.f145783m.m133063a(list, map);
            this.f145784n.m133344a(list, map);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m130833a(@Nullable Map<String, String> map) {
        if (C20345U2.m131424b(map) || C20345U2.m131419a(map, this.f145774d)) {
            return;
        }
        this.f145774d = new HashMap(map);
        this.f145776f = true;
        m130828h();
    }

    /* JADX INFO: renamed from: a */
    public boolean m130834a() {
        C20659g1 c20659g1 = this.f145772b.get(IParamsCallback.YANDEX_MOBILE_METRICA_CLIDS);
        if (!m130825a(c20659g1) && c20659g1.f147420a.isEmpty()) {
            return C20345U2.m131424b(this.f145774d);
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    synchronized boolean m130835a(@NonNull Collection<String> collection) {
        try {
            for (String str : collection) {
                C20659g1 c20659g1M133341a = this.f145772b.get(str);
                if (c20659g1M133341a == null) {
                    c20659g1M133341a = this.f145783m.m133064b().get(str);
                }
                if (c20659g1M133341a == null) {
                    c20659g1M133341a = this.f145784n.m133341a(str);
                }
                if (IParamsCallback.YANDEX_MOBILE_METRICA_CLIDS.equals(str)) {
                    if (this.f145776f || m130825a(c20659g1M133341a) || (c20659g1M133341a.f147420a.isEmpty() && !C20345U2.m131424b(this.f145774d))) {
                        return false;
                    }
                } else if (IParamsCallback.YANDEX_MOBILE_METRICA_FEATURE_LIB_SSL_ENABLED.equals(str)) {
                    if (c20659g1M133341a == null) {
                        return false;
                    }
                } else if (m130827b(c20659g1M133341a)) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    List<String> m130836b() {
        return this.f145773c;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0050  */
    /* JADX INFO: renamed from: b */
    synchronized boolean m130837b(@NonNull List<String> list) {
        boolean z2;
        boolean z3;
        try {
            boolean zM130835a = m130835a(C20212Oi.m130887a(list));
            synchronized (this) {
                try {
                    Iterator<String> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z2 = false;
                            break;
                        }
                        if (this.f145771a.contains(it.next())) {
                            z2 = true;
                            break;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return zM130835a || z2 || zM130888a || this.f145776f || !z3;
        } catch (Throwable th2) {
            throw th2;
        }
        boolean zM130888a = C20212Oi.m130888a(this.f145779i);
        synchronized (this) {
            C20065Il c20065Il = this.f145777g;
            z3 = c20065Il != null && c20065Il.m130543a();
        }
        return zM130835a || z2 || zM130888a || this.f145776f || !z3;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    String m130838c() {
        C20659g1 c20659g1 = this.f145772b.get("yandex_mobile_metrica_device_id");
        if (c20659g1 == null) {
            return null;
        }
        return c20659g1.f147420a;
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public C20428Xa m130839d() {
        return this.f145778h;
    }

    /* JADX INFO: renamed from: e */
    long m130840e() {
        return this.f145775e;
    }

    /* JADX INFO: renamed from: f */
    public C20065Il m130841f() {
        return this.f145777g;
    }

    @Nullable
    /* JADX INFO: renamed from: g */
    String m130842g() {
        C20659g1 c20659g1 = this.f145772b.get("yandex_mobile_metrica_uuid");
        if (c20659g1 == null) {
            return null;
        }
        return c20659g1.f147420a;
    }
}
