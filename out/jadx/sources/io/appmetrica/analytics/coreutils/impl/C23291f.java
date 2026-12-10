package io.appmetrica.analytics.coreutils.impl;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.appmetrica.analytics.coreutils.impl.f */
/* JADX INFO: loaded from: classes8.dex */
public final class C23291f extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f162782a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f162783b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23291f(Context context, String str) {
        super(0);
        this.f162782a = context;
        this.f162783b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Boolean.valueOf(this.f162782a.getPackageManager().hasSystemFeature(this.f162783b));
    }
}
