package io.appmetrica.analytics.coreutils.impl;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.appmetrica.analytics.coreutils.impl.b */
/* JADX INFO: loaded from: classes11.dex */
public final class C23287b extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f162771a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f162772b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f162773c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23287b(Context context, String str, int i3) {
        super(0);
        this.f162771a = context;
        this.f162772b = str;
        this.f162773c = i3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.f162771a.getPackageManager().getApplicationInfo(this.f162772b, this.f162773c);
    }
}
