package io.appmetrica.analytics.coreutils.impl;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.appmetrica.analytics.coreutils.impl.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C23289d extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f162776a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f162777b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f162778c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23289d(Context context, String str, int i3) {
        super(0);
        this.f162776a = context;
        this.f162777b = str;
        this.f162778c = i3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.f162776a.getPackageManager().getPackageInfo(this.f162777b, this.f162778c);
    }
}
