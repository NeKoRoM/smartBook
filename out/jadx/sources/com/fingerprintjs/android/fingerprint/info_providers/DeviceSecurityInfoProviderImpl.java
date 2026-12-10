package com.fingerprintjs.android.fingerprint.info_providers;

import android.app.KeyguardManager;
import android.app.admin.DevicePolicyManager;
import com.fingerprintjs.android.fingerprint.tools.ExceptionSafeExecutorKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\f0\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0013¨\u0006\u0014"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/info_providers/DeviceSecurityInfoProviderImpl;", "Lcom/fingerprintjs/android/fingerprint/info_providers/DeviceSecurityInfoProvider;", "Landroid/app/admin/DevicePolicyManager;", "devicePolicyManager", "Landroid/app/KeyguardManager;", "keyguardManager", "<init>", "(Landroid/app/admin/DevicePolicyManager;Landroid/app/KeyguardManager;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "", "Lkotlin/Pair;", "c", "()Ljava/util/List;", "", "a", "()Z", "Landroid/app/admin/DevicePolicyManager;", "Landroid/app/KeyguardManager;", "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class DeviceSecurityInfoProviderImpl implements DeviceSecurityInfoProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DevicePolicyManager devicePolicyManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final KeyguardManager keyguardManager;

    public DeviceSecurityInfoProviderImpl(DevicePolicyManager devicePolicyManager, KeyguardManager keyguardManager) {
        this.devicePolicyManager = devicePolicyManager;
        this.keyguardManager = keyguardManager;
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.DeviceSecurityInfoProvider
    /* JADX INFO: renamed from: a */
    public boolean mo66247a() {
        return ((Boolean) ExceptionSafeExecutorKt.m66378a(new Function0<Boolean>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.DeviceSecurityInfoProviderImpl$isPinSecurityEnabled$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                KeyguardManager keyguardManager = this.f72178g.keyguardManager;
                return Boolean.valueOf(keyguardManager != null ? keyguardManager.isKeyguardSecure() : false);
            }
        }, Boolean.FALSE)).booleanValue();
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.DeviceSecurityInfoProvider
    /* JADX INFO: renamed from: b */
    public String mo66248b() {
        return (String) ExceptionSafeExecutorKt.m66378a(new Function0<String>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.DeviceSecurityInfoProviderImpl$encryptionStatus$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                DevicePolicyManager devicePolicyManager = this.f72177g.devicePolicyManager;
                return DeviceSecurityInfoProviderKt.m66254b(devicePolicyManager != null ? Integer.valueOf(devicePolicyManager.getStorageEncryptionStatus()) : null);
            }
        }, "");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.DeviceSecurityInfoProvider
    /* JADX INFO: renamed from: c */
    public List mo66249c() {
        return (List) ExceptionSafeExecutorKt.m66378a(new Function0<List<? extends Pair<? extends String, ? extends String>>>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.DeviceSecurityInfoProviderImpl$securityProvidersData$1
            @Override // kotlin.jvm.functions.Function0
            public final List invoke() {
                Provider[] providers = Security.getProviders();
                Intrinsics.m151743i(providers, "getProviders()");
                ArrayList arrayList = new ArrayList(providers.length);
                for (Provider provider : providers) {
                    String name = provider.getName();
                    String info = provider.getInfo();
                    if (info == null) {
                        info = "";
                    } else {
                        Intrinsics.m151743i(info, "it.info ?: \"\"");
                    }
                    arrayList.add(new Pair(name, info));
                }
                return arrayList;
            }
        }, CollectionsKt.m151042n());
    }
}
