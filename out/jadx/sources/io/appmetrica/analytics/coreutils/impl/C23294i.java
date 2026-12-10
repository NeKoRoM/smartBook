package io.appmetrica.analytics.coreutils.impl;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.appmetrica.analytics.coreutils.impl.i */
/* JADX INFO: loaded from: classes10.dex */
public final class C23294i extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f162789a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Intent f162790b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f162791c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23294i(Context context, Intent intent, int i3) {
        super(0);
        this.f162789a = context;
        this.f162790b = intent;
        this.f162791c = i3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.f162789a.getPackageManager().resolveService(this.f162790b, this.f162791c);
    }
}
