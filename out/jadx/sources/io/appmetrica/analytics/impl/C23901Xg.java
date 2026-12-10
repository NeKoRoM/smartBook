package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreutils.internal.services.PackageManagerUtils;
import io.appmetrica.analytics.coreutils.internal.time.TimePassedChecker;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Xg */
/* JADX INFO: loaded from: classes13.dex */
public final class C23901Xg extends C24123g5 {

    /* JADX INFO: renamed from: x */
    public final String f164145x;

    /* JADX INFO: renamed from: y */
    public final C23436E6 f164146y;

    public C23901Xg(@NonNull Context context, @NonNull C23937Z4 c23937z4, @NonNull C23384C4 c23384c4, @NonNull C23436E6 c23436e6, @NonNull C24139gl c24139gl, @NonNull AbstractC24069e5 abstractC24069e5) {
        this(context, c23937z4, new C24011c0(), new TimePassedChecker(), new C24256l5(context, c23937z4, c23384c4, abstractC24069e5, c24139gl, new C23781Sg(c23436e6), C24235ka.m145367h().m145389u().m145896d(), PackageManagerUtils.getAppVersionCodeInt(context), C24235ka.m145367h().m145377i()), c23436e6);
    }

    public C23901Xg(Context context, C23937Z4 c23937z4, C24011c0 c24011c0, TimePassedChecker timePassedChecker, C24256l5 c24256l5, C23436E6 c23436e6) {
        super(context, c23937z4, c24011c0, timePassedChecker, c24256l5);
        this.f164145x = c23937z4.m144806b();
        this.f164146y = c23436e6;
    }

    @Override // io.appmetrica.analytics.impl.C24123g5, io.appmetrica.analytics.impl.InterfaceC23632Ma, io.appmetrica.analytics.impl.InterfaceC23365Ba
    /* JADX INFO: renamed from: a */
    public final synchronized void mo143978a(@NonNull C23384C4 c23384c4) {
        super.mo143978a(c23384c4);
        this.f164146y.m144089a(this.f164145x, c23384c4.f163043i);
    }
}
