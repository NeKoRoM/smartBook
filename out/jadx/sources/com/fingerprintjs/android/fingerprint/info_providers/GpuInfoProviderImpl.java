package com.fingerprintjs.android.fingerprint.info_providers;

import android.app.ActivityManager;
import com.fingerprintjs.android.fingerprint.tools.ExceptionSafeExecutorKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t¨\u0006\n"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/info_providers/GpuInfoProviderImpl;", "Lcom/fingerprintjs/android/fingerprint/info_providers/GpuInfoProvider;", "Landroid/app/ActivityManager;", "activityManager", "<init>", "(Landroid/app/ActivityManager;)V", "", "a", "()Ljava/lang/String;", "Landroid/app/ActivityManager;", "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class GpuInfoProviderImpl implements GpuInfoProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ActivityManager activityManager;

    public GpuInfoProviderImpl(ActivityManager activityManager) {
        Intrinsics.m151744j(activityManager, "activityManager");
        this.activityManager = activityManager;
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.GpuInfoProvider
    /* JADX INFO: renamed from: a */
    public String mo66259a() {
        return (String) ExceptionSafeExecutorKt.m66378a(new Function0<String>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.GpuInfoProviderImpl$glesVersion$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                String glEsVersion = this.f72189g.activityManager.getDeviceConfigurationInfo().getGlEsVersion();
                Intrinsics.m151743i(glEsVersion, "activityManager.deviceCo…igurationInfo.glEsVersion");
                return glEsVersion;
            }
        }, "");
    }
}
