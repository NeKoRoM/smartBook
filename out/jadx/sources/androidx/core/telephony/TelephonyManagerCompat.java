package androidx.core.telephony;

import android.annotation.SuppressLint;
import android.telephony.TelephonyManager;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RequiresPermission;

/* JADX INFO: loaded from: classes5.dex */
public class TelephonyManagerCompat {

    /* JADX INFO: loaded from: classes8.dex */
    @RequiresApi
    private static class Api23Impl {
        @SuppressLint({"MissingPermission"})
        @Nullable
        @RequiresPermission
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static String m27550a(TelephonyManager telephonyManager, int i3) {
            return telephonyManager.getDeviceId(i3);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @RequiresApi
    private static class Api26Impl {
        @SuppressLint({"MissingPermission"})
        @Nullable
        @RequiresPermission
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static String m27551a(TelephonyManager telephonyManager) {
            return telephonyManager.getImei();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @RequiresApi
    private static class Api30Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static int m27552a(TelephonyManager telephonyManager) {
            return telephonyManager.getSubscriptionId();
        }
    }
}
