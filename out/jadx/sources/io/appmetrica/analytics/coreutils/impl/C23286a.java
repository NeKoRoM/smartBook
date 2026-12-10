package io.appmetrica.analytics.coreutils.impl;

import android.content.ComponentName;
import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.appmetrica.analytics.coreutils.impl.a */
/* JADX INFO: loaded from: classes10.dex */
public final class C23286a extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f162768a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ComponentName f162769b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f162770c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23286a(Context context, ComponentName componentName, int i3) {
        super(0);
        this.f162768a = context;
        this.f162769b = componentName;
        this.f162770c = i3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.f162768a.getPackageManager().getActivityInfo(this.f162769b, this.f162770c);
    }
}
