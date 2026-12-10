package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreutils.internal.services.PackageManagerUtils;
import io.appmetrica.analytics.coreutils.internal.time.TimePassedChecker;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.hj */
/* JADX INFO: loaded from: classes13.dex */
public final class C24164hj extends C24123g5 {
    public C24164hj(Context context, C23937Z4 c23937z4, C24011c0 c24011c0, TimePassedChecker timePassedChecker, C24256l5 c24256l5) {
        super(context, c23937z4, c24011c0, timePassedChecker, c24256l5);
    }

    public C24164hj(@NonNull Context context, @NonNull C24139gl c24139gl, @NonNull C23937Z4 c23937z4, @NonNull C23384C4 c23384c4, @NonNull InterfaceC23371Bg interfaceC23371Bg, @NonNull AbstractC24069e5 abstractC24069e5) {
        this(context, c23937z4, new C24011c0(), new TimePassedChecker(), new C24256l5(context, c23937z4, c23384c4, abstractC24069e5, c24139gl, interfaceC23371Bg, C24235ka.m145367h().m145389u().m145896d(), PackageManagerUtils.getAppVersionCodeInt(context), C24235ka.m145367h().m145377i()));
    }

    @Override // io.appmetrica.analytics.impl.C24123g5, io.appmetrica.analytics.impl.InterfaceC23365Ba
    @NonNull
    /* JADX INFO: renamed from: c */
    public final CounterConfigurationReporterType mo143980c() {
        return CounterConfigurationReporterType.SELF_SDK;
    }
}
