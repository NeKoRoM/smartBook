package androidx.core.content.p006pm;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes12.dex */
public final class PackageInfoCompat {

    /* JADX INFO: loaded from: classes11.dex */
    @RequiresApi
    private static class Api28Impl {
        @Nullable
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Signature[] m26930a(@NonNull SigningInfo signingInfo) {
            return signingInfo.getApkContentsSigners();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static long m26931b(PackageInfo packageInfo) {
            return packageInfo.getLongVersionCode();
        }

        @Nullable
        @DoNotInline
        /* JADX INFO: renamed from: c */
        static Signature[] m26932c(@NonNull SigningInfo signingInfo) {
            return signingInfo.getSigningCertificateHistory();
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static boolean m26933d(@NonNull SigningInfo signingInfo) {
            return signingInfo.hasMultipleSigners();
        }

        @DoNotInline
        /* JADX INFO: renamed from: e */
        static boolean m26934e(@NonNull PackageManager packageManager, @NonNull String str, @NonNull byte[] bArr, int i3) {
            return packageManager.hasSigningCertificate(str, bArr, i3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static long m26929a(PackageInfo packageInfo) {
        return Build.VERSION.SDK_INT >= 28 ? Api28Impl.m26931b(packageInfo) : packageInfo.versionCode;
    }
}
