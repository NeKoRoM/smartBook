package io.appmetrica.analytics.coreutils.impl;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.appmetrica.analytics.coreutils.impl.g */
/* JADX INFO: loaded from: classes6.dex */
public final class C23292g extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f162784a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Intent f162785b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f162786c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23292g(Context context, Intent intent, int i3) {
        super(0);
        this.f162784a = context;
        this.f162785b = intent;
        this.f162786c = i3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.f162784a.getPackageManager().resolveActivity(this.f162785b, this.f162786c);
    }
}
