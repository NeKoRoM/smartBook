package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreutils.internal.services.PackageManagerUtils;
import io.appmetrica.analytics.coreutils.internal.time.TimePassedChecker;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ec */
/* JADX INFO: loaded from: classes5.dex */
public final class C24076ec extends C24123g5 implements InterfaceC23560Ja, InterfaceC23536Ia {

    /* JADX INFO: renamed from: A */
    public final C24175i3 f164699A;

    /* JADX INFO: renamed from: x */
    public final C23395Cf f164700x;

    /* JADX INFO: renamed from: y */
    public final C23493Gf f164701y;

    /* JADX INFO: renamed from: z */
    public final C23436E6 f164702z;

    public C24076ec(Context context, C23937Z4 c23937z4, C24139gl c24139gl, C23384C4 c23384c4, C24011c0 c24011c0, TimePassedChecker timePassedChecker, C24103fc c24103fc, C23395Cf c23395Cf, C23436E6 c23436e6) {
        super(context, c23937z4, c24011c0, timePassedChecker, c24103fc);
        this.f164700x = c23395Cf;
        C23845V8 c23845v8M145172j = m145172j();
        c23845v8M145172j.m144663a(EnumC23871Wa.EVENT_TYPE_REGULAR, new C23924Yf(c23845v8M145172j.m144664b()));
        this.f164701y = c24103fc.m145139b(this);
        this.f164702z = c23436e6;
        C24175i3 c24175i3M145138a = c24103fc.m145138a(this);
        this.f164699A = c24175i3M145138a;
        c24175i3M145138a.m145316a(c24139gl, c23384c4.f163047m);
    }

    public C24076ec(@NonNull Context context, @NonNull C24139gl c24139gl, @NonNull C23937Z4 c23937z4, @NonNull C23384C4 c23384c4, @NonNull C23395Cf c23395Cf, @NonNull C23436E6 c23436e6, @NonNull AbstractC24069e5 abstractC24069e5) {
        this(context, c23937z4, c24139gl, c23384c4, new C24011c0(), new TimePassedChecker(), new C24103fc(context, c23937z4, c23384c4, abstractC24069e5, c24139gl, new C23944Zb(c23436e6), C24235ka.m145367h().m145389u().m145896d(), PackageManagerUtils.getAppVersionCodeInt(context), C24235ka.m145367h().m145389u(), C24235ka.m145367h().m145377i()), c23395Cf, c23436e6);
    }

    @Override // io.appmetrica.analytics.impl.C24123g5
    /* JADX INFO: renamed from: C */
    public final void mo145098C() {
        this.f164700x.m144029a(this.f164701y);
    }

    /* JADX INFO: renamed from: D */
    public final boolean m145099D() {
        boolean zOptBoolean;
        C24482tn c24482tn = this.f164858v;
        synchronized (c24482tn) {
            zOptBoolean = c24482tn.f165794a.m145906a().optBoolean("referrer_handled", false);
        }
        return zOptBoolean;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23536Ia
    /* JADX INFO: renamed from: a */
    public final void mo144248a() {
        C24482tn c24482tn = this.f164858v;
        synchronized (c24482tn) {
            C24508un c24508un = c24482tn.f165794a;
            c24508un.m145907a(c24508un.m145906a().put("referrer_handled", true));
        }
    }

    @Override // io.appmetrica.analytics.impl.C24123g5, io.appmetrica.analytics.impl.InterfaceC23632Ma, io.appmetrica.analytics.impl.InterfaceC23365Ba
    /* JADX INFO: renamed from: a */
    public final synchronized void mo143978a(@NonNull C23384C4 c23384c4) {
        super.mo143978a(c23384c4);
        this.f164702z.m144088a(c23384c4.f163043i);
    }

    @Override // io.appmetrica.analytics.impl.C24123g5, io.appmetrica.analytics.impl.InterfaceC23632Ma, io.appmetrica.analytics.impl.InterfaceC23761Rk
    /* JADX INFO: renamed from: a */
    public final void mo144324a(@NonNull C24139gl c24139gl) {
        synchronized (this) {
            this.f164848l.m145870a(c24139gl);
            this.f164853q.m145614b();
        }
        this.f164699A.mo143955a(c24139gl);
    }

    @Override // io.appmetrica.analytics.impl.C24123g5, io.appmetrica.analytics.impl.InterfaceC23365Ba
    @NonNull
    /* JADX INFO: renamed from: c */
    public final CounterConfigurationReporterType mo143980c() {
        return CounterConfigurationReporterType.MAIN;
    }
}
