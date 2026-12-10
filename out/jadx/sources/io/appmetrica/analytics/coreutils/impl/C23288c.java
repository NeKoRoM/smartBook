package io.appmetrica.analytics.coreutils.impl;

import android.content.Context;
import android.content.pm.PackageManager;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManagerHelperForR;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.appmetrica.analytics.coreutils.impl.c */
/* JADX INFO: loaded from: classes4.dex */
public final class C23288c extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f162774a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f162775b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23288c(Context context, String str) {
        super(0);
        this.f162774a = context;
        this.f162775b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        PackageManager packageManager = this.f162774a.getPackageManager();
        return AndroidUtils.isApiAchieved(30) ? SafePackageManagerHelperForR.extractPackageInstaller(packageManager, this.f162775b) : packageManager.getInstallerPackageName(this.f162775b);
    }
}
