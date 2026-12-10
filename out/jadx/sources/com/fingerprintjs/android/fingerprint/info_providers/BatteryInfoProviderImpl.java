package com.fingerprintjs.android.fingerprint.info_providers;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.fingerprintjs.android.fingerprint.tools.ExceptionSafeExecutorKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0017¢\u0006\u0004\b\r\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/info_providers/BatteryInfoProviderImpl;", "Lcom/fingerprintjs/android/fingerprint/info_providers/BatteryInfoProvider;", "Landroid/content/Context;", "applicationContext", "<init>", "(Landroid/content/Context;)V", "", "batteryHealth", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "a", "Landroid/content/Context;", "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class BatteryInfoProviderImpl implements BatteryInfoProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context applicationContext;

    public BatteryInfoProviderImpl(Context applicationContext) {
        Intrinsics.m151744j(applicationContext, "applicationContext");
        this.applicationContext = applicationContext;
    }

    /* JADX INFO: renamed from: d */
    private final String m66206d(int batteryHealth) {
        switch (batteryHealth) {
            case 2:
                return "good";
            case 3:
                return "overheat";
            case 4:
                return "dead";
            case 5:
                return "over voltage";
            case 6:
                return "unspecified failure";
            case 7:
                return "cold";
            default:
                return "unknown";
        }
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.BatteryInfoProvider
    /* JADX INFO: renamed from: a */
    public String mo66203a() {
        return (String) ExceptionSafeExecutorKt.m66378a(new Function0<String>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.BatteryInfoProviderImpl$batteryTotalCapacity$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke() throws IllegalAccessException, InvocationTargetException {
                Object objInvoke = Class.forName("com.android.internal.os.PowerProfile").getMethod("getBatteryCapacity", null).invoke(Class.forName("com.android.internal.os.PowerProfile").getConstructor(Context.class).newInstance(this.f72152g.applicationContext), null);
                Intrinsics.m151742h(objInvoke, "null cannot be cast to non-null type kotlin.Double");
                return String.valueOf(((Double) objInvoke).doubleValue());
            }
        }, "");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.BatteryInfoProvider
    /* JADX INFO: renamed from: b */
    public String mo66204b() {
        int intExtra;
        Intent intentRegisterReceiver = this.applicationContext.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        return (intentRegisterReceiver == null || (intExtra = intentRegisterReceiver.getIntExtra("health", -1)) == -1) ? "" : m66206d(intExtra);
    }
}
