package io.appmetrica.analytics.coreutils.impl;

import android.content.ComponentName;
import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.appmetrica.analytics.coreutils.impl.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C23290e extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f162779a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ComponentName f162780b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f162781c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23290e(Context context, ComponentName componentName, int i3) {
        super(0);
        this.f162779a = context;
        this.f162780b = componentName;
        this.f162781c = i3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.f162779a.getPackageManager().getServiceInfo(this.f162780b, this.f162781c);
    }
}
