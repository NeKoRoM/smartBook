package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.coreutils.internal.time.TimeProvider;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Gg */
/* JADX INFO: loaded from: classes6.dex */
public final class C23494Gg extends AbstractC24188ig {

    /* JADX INFO: renamed from: b */
    public final C23588Ke f163277b;

    /* JADX INFO: renamed from: c */
    public final C24482tn f163278c;

    /* JADX INFO: renamed from: d */
    public final SafePackageManager f163279d;

    /* JADX INFO: renamed from: e */
    public final TimeProvider f163280e;

    public C23494Gg(@NonNull C24123g5 c24123g5) {
        this(c24123g5, c24123g5.m145183u(), C24235ka.m145367h().m145385q(), new SafePackageManager(), new SystemTimeProvider());
    }

    public C23494Gg(C24123g5 c24123g5, C24482tn c24482tn, C23588Ke c23588Ke, SafePackageManager safePackageManager, SystemTimeProvider systemTimeProvider) {
        super(c24123g5);
        this.f163278c = c24482tn;
        this.f163277b = c23588Ke;
        this.f163279d = safePackageManager;
        this.f163280e = systemTimeProvider;
    }

    @Override // io.appmetrica.analytics.impl.AbstractC24188ig
    /* JADX INFO: renamed from: a */
    public final boolean mo144091a(@NonNull C23794T5 c23794t5) {
        C24123g5 c24123g5 = this.f165063a;
        if (this.f163278c.m145860d()) {
            return false;
        }
        C23794T5 c23794t5M144587a = ((C23446Eg) c24123g5.f164848l.m145868a()).f163179f ? C23794T5.m144587a(c23794t5, EnumC23871Wa.EVENT_TYPE_APP_UPDATE) : C23794T5.m144587a(c23794t5, EnumC23871Wa.EVENT_TYPE_INIT);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appInstaller", (String) WrapUtils.getOrDefault(this.f163279d.getInstallerPackageName(c24123g5.f164837a, c24123g5.f164838b.f164241a), ""));
            C23588Ke c23588Ke = this.f163277b;
            c23588Ke.f163571h.mo144148a(c23588Ke.f163564a);
            jSONObject.put("preloadInfo", ((C23516He) c23588Ke.m144382c()).m144222b());
        } catch (Throwable unused) {
        }
        c23794t5M144587a.setValue(jSONObject.toString());
        C24181i9 c24181i9 = c24123g5.f164851o;
        c24181i9.m145325a(c23794t5M144587a, C23832Uj.m144639a(c24181i9.f165040c.m144643b(c23794t5M144587a), c23794t5M144587a.f163866i));
        C24482tn c24482tn = this.f163278c;
        synchronized (c24482tn) {
            C24508un c24508un = c24482tn.f165794a;
            c24508un.m145907a(c24508un.m145906a().put("init_event_done", true));
        }
        this.f163278c.m145852a(this.f163280e.currentTimeMillis());
        return false;
    }
}
