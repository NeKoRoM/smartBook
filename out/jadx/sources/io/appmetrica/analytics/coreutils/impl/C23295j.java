package io.appmetrica.analytics.coreutils.impl;

import android.content.ComponentName;
import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.appmetrica.analytics.coreutils.impl.j */
/* JADX INFO: loaded from: classes11.dex */
public final class C23295j extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f162792a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ComponentName f162793b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f162794c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f162795d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23295j(Context context, ComponentName componentName, int i3, int i4) {
        super(0);
        this.f162792a = context;
        this.f162793b = componentName;
        this.f162794c = i3;
        this.f162795d = i4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f162792a.getPackageManager().setComponentEnabledSetting(this.f162793b, this.f162794c, this.f162795d);
        return Unit.f175455a;
    }
}
