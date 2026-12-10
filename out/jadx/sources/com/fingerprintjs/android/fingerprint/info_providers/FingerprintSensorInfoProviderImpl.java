package com.fingerprintjs.android.fingerprint.info_providers;

import android.os.Build;
import androidx.core.hardware.fingerprint.FingerprintManagerCompat;
import com.fingerprintjs.android.fingerprint.tools.ExceptionSafeExecutorKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/info_providers/FingerprintSensorInfoProviderImpl;", "Lcom/fingerprintjs/android/fingerprint/info_providers/FingerprintSensorInfoProvider;", "Landroidx/core/hardware/fingerprint/FingerprintManagerCompat;", "fingerprintManager", "<init>", "(Landroidx/core/hardware/fingerprint/FingerprintManagerCompat;)V", "Lcom/fingerprintjs/android/fingerprint/info_providers/FingerprintSensorStatus;", "getStatus", "()Lcom/fingerprintjs/android/fingerprint/info_providers/FingerprintSensorStatus;", "a", "Landroidx/core/hardware/fingerprint/FingerprintManagerCompat;", "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class FingerprintSensorInfoProviderImpl implements FingerprintSensorInfoProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final FingerprintManagerCompat fingerprintManager;

    public FingerprintSensorInfoProviderImpl(FingerprintManagerCompat fingerprintManager) {
        Intrinsics.m151744j(fingerprintManager, "fingerprintManager");
        this.fingerprintManager = fingerprintManager;
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.FingerprintSensorInfoProvider
    public FingerprintSensorStatus getStatus() {
        return (FingerprintSensorStatus) ExceptionSafeExecutorKt.m66378a(new Function0<FingerprintSensorStatus>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.FingerprintSensorInfoProviderImpl.getStatus.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final FingerprintSensorStatus invoke() {
                if (Build.VERSION.SDK_INT >= 23 && FingerprintSensorInfoProviderImpl.this.fingerprintManager.m27270d()) {
                    return !FingerprintSensorInfoProviderImpl.this.fingerprintManager.m27269c() ? FingerprintSensorStatus.SUPPORTED : FingerprintSensorStatus.ENABLED;
                }
                return FingerprintSensorStatus.NOT_SUPPORTED;
            }
        }, FingerprintSensorStatus.UNKNOWN);
    }
}
