package io.appmetrica.analytics.coreutils.impl;

import android.content.Context;
import android.content.pm.PackageManager;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.services.PackageManagerUtilsTiramisu;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.appmetrica.analytics.coreutils.impl.h */
/* JADX INFO: loaded from: classes8.dex */
public final class C23293h extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f162787a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f162788b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23293h(Context context, String str) {
        super(0);
        this.f162787a = context;
        this.f162788b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        PackageManager packageManager = this.f162787a.getPackageManager();
        return AndroidUtils.isApiAchieved(33) ? PackageManagerUtilsTiramisu.INSTANCE.resolveContentProvider(packageManager, this.f162788b) : packageManager.resolveContentProvider(this.f162788b, 128);
    }
}
