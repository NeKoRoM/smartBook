package io.appmetrica.analytics.impl;

import android.content.Context;
import android.text.TextUtils;
import com.json.mediationsdk.metadata.C13781a;
import io.appmetrica.analytics.StartupParamsCallback;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import io.appmetrica.analytics.internal.IdentifiersResult;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Xk */
/* JADX INFO: loaded from: classes11.dex */
public final class C23905Xk {

    /* JADX INFO: renamed from: a */
    public final HashSet f164160a;

    /* JADX INFO: renamed from: b */
    public final HashMap f164161b;

    /* JADX INFO: renamed from: c */
    public final C23833Uk f164162c;

    /* JADX INFO: renamed from: d */
    public List f164163d;

    /* JADX INFO: renamed from: e */
    public HashMap f164164e;

    /* JADX INFO: renamed from: f */
    public long f164165f;

    /* JADX INFO: renamed from: g */
    public boolean f164166g;

    /* JADX INFO: renamed from: h */
    public long f164167h;

    /* JADX INFO: renamed from: i */
    public final C24291me f164168i;

    /* JADX INFO: renamed from: j */
    public final C23525I f164169j;

    /* JADX INFO: renamed from: k */
    public final C23792T3 f164170k;

    /* JADX INFO: renamed from: l */
    public final C24569x6 f164171l;

    /* JADX INFO: renamed from: m */
    public final C23727Q9 f164172m;

    /* JADX INFO: renamed from: n */
    public final C23703P9 f164173n;

    /* JADX INFO: renamed from: o */
    public final C24274ln f164174o;

    public C23905Xk(Context context, C24291me c24291me) {
        this(c24291me, new C23525I(), new C23792T3(), C24385q4.m145682i().m145683a(context), new C24569x6(), new C23727Q9(), new C23703P9(), new C24274ln());
    }

    public C23905Xk(C24291me c24291me, C23525I c23525i, C23792T3 c23792t3, C23921Yc c23921Yc, C24569x6 c24569x6, C23727Q9 c23727q9, C23703P9 c23703p9, C24274ln c24274ln) {
        HashSet hashSet = new HashSet();
        this.f164160a = hashSet;
        this.f164161b = new HashMap();
        this.f164162c = new C23833Uk();
        hashSet.add("appmetrica_google_adv_id");
        hashSet.add("appmetrica_huawei_oaid");
        hashSet.add("appmetrica_yandex_adv_id");
        this.f164168i = c24291me;
        this.f164169j = c23525i;
        this.f164170k = c23792t3;
        this.f164171l = c24569x6;
        this.f164172m = c23727q9;
        this.f164173n = c23703p9;
        this.f164174o = c24274ln;
        m144758c(c23921Yc.m144785a());
        m144751a(StartupParamsCallback.APPMETRICA_DEVICE_ID, c24291me.m145496j());
        m144751a("appmetrica_device_id_hash", c24291me.m145492i());
        m144751a("appmetrica_get_ad_url", c24291me.m145480d());
        m144751a("appmetrica_report_ad_url", c24291me.m145483e());
        m144755b(c24291me.m145502o());
        m144751a("appmetrica_google_adv_id", c24291me.m145499l());
        m144751a("appmetrica_huawei_oaid", c24291me.m145500m());
        m144751a("appmetrica_yandex_adv_id", c24291me.m145505r());
        c24569x6.m145953a(c24291me.m145489h());
        c23727q9.m144492a(c24291me.m145497k());
        this.f164163d = c24291me.m145487g();
        String strM145493i = c24291me.m145493i((String) null);
        this.f164164e = strM145493i != null ? AbstractC23523Hl.m144226a(strM145493i) : null;
        this.f164166g = c24291me.m145472a(true);
        this.f164165f = c24291me.m145473b(0L);
        this.f164167h = c24291me.m145501n();
        m144757c();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m144750a(IdentifiersResult identifiersResult) {
        return identifiersResult == null || identifiersResult.f166092id == null;
    }

    /* JADX INFO: renamed from: a */
    public final void m144751a(String str, IdentifiersResult identifiersResult) {
        if (identifiersResult == null || TextUtils.isEmpty(identifiersResult.f166092id)) {
            return;
        }
        this.f164161b.put(str, identifiersResult);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m144752a() {
        IdentifiersResult identifiersResult = (IdentifiersResult) this.f164161b.get("appmetrica_clids");
        if (!m144750a(identifiersResult) && identifiersResult.f166092id.isEmpty()) {
            return AbstractC24168hn.m145267a((Map) this.f164164e);
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized boolean m144753a(Collection collection) {
        Boolean bool;
        String str;
        try {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                IdentifiersResult identifiersResult = (IdentifiersResult) this.f164161b.get(str2);
                if (identifiersResult == null) {
                    identifiersResult = (IdentifiersResult) this.f164171l.f165944c.get(str2);
                }
                if (identifiersResult == null) {
                    C23774S9 c23774s9 = this.f164172m.f163756b;
                    if (!Intrinsics.m151739e(str2, "appmetrica_lib_ssl_enabled") || (bool = c23774s9.f163828a) == null) {
                        identifiersResult = null;
                    } else {
                        boolean zBooleanValue = bool.booleanValue();
                        IdentifierStatus identifierStatus = c23774s9.f163829b;
                        String str3 = c23774s9.f163830c;
                        if (zBooleanValue) {
                            str = C13781a.f101796g;
                        } else {
                            if (zBooleanValue) {
                                throw new NoWhenBranchMatchedException();
                            }
                            str = "false";
                        }
                        identifiersResult = new IdentifiersResult(str, identifierStatus, str3);
                    }
                }
                if ("appmetrica_clids".equals(str2)) {
                    if (this.f164166g || m144750a(identifiersResult) || (identifiersResult.f166092id.isEmpty() && !AbstractC24168hn.m145267a((Map) this.f164164e))) {
                        return false;
                    }
                } else if ("appmetrica_lib_ssl_enabled".equals(str2)) {
                    if (identifiersResult == null) {
                        return false;
                    }
                } else if (identifiersResult == null || TextUtils.isEmpty(identifiersResult.f166092id)) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized boolean m144754a(List list) {
        boolean zM144753a;
        boolean z2;
        try {
            zM144753a = m144753a(CollectionsKt.m151087A0(list, AbstractC24059dl.f164606a));
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z2 = false;
                    break;
                }
                if (this.f164160a.contains((String) it.next())) {
                    z2 = true;
                    break;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return !zM144753a || z2 || ((AbstractC24059dl.f164607b.currentTimeSeconds() > this.f164167h ? 1 : (AbstractC24059dl.f164607b.currentTimeSeconds() == this.f164167h ? 0 : -1)) > 0) || this.f164166g;
    }

    /* JADX INFO: renamed from: b */
    public final void m144755b(IdentifiersResult identifiersResult) {
        if (m144750a(identifiersResult)) {
            return;
        }
        this.f164161b.put("appmetrica_clids", identifiersResult);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized boolean m144756b() {
        return m144754a(Arrays.asList("appmetrica_clids", "appmetrica_device_id_hash", StartupParamsCallback.APPMETRICA_DEVICE_ID, "appmetrica_get_ad_url", "appmetrica_report_ad_url", StartupParamsCallback.APPMETRICA_UUID));
    }

    /* JADX INFO: renamed from: c */
    public final void m144757c() {
        C23774S9 c23774s9;
        C24291me c24291meM145478d = this.f164168i.m145491i((IdentifiersResult) this.f164161b.get(StartupParamsCallback.APPMETRICA_UUID)).m145482e((IdentifiersResult) this.f164161b.get(StartupParamsCallback.APPMETRICA_DEVICE_ID)).m145479d((IdentifiersResult) this.f164161b.get("appmetrica_device_id_hash")).m145467a((IdentifiersResult) this.f164161b.get("appmetrica_get_ad_url")).m145474b((IdentifiersResult) this.f164161b.get("appmetrica_report_ad_url")).m145481e(this.f164165f).m145488h((IdentifiersResult) this.f164161b.get("appmetrica_clids")).m145495j(AbstractC23523Hl.m144225a((Map) this.f164164e)).m145485f((IdentifiersResult) this.f164161b.get("appmetrica_google_adv_id")).m145486g((IdentifiersResult) this.f164161b.get("appmetrica_huawei_oaid")).m145494j((IdentifiersResult) this.f164161b.get("appmetrica_yandex_adv_id")).m145475b(this.f164166g).m145477c(this.f164171l.f165945d).m145478d(this.f164167h);
        C23727Q9 c23727q9 = this.f164172m;
        synchronized (c23727q9) {
            c23774s9 = c23727q9.f163756b;
        }
        c24291meM145478d.m145466a(c23774s9).m145629b();
    }

    /* JADX INFO: renamed from: c */
    public final void m144758c(IdentifiersResult identifiersResult) {
        if (identifiersResult != null) {
            C24274ln c24274ln = this.f164174o;
            String str = identifiersResult.f166092id;
            c24274ln.getClass();
            if (C24274ln.m145448a(str)) {
                this.f164161b.put(StartupParamsCallback.APPMETRICA_UUID, identifiersResult);
            }
        }
    }
}
