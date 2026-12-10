package com.google.mlkit.common.internal.model;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.GmsLogger;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes.dex */
@KeepForSdk
@WorkerThread
public class ModelUtils {

    /* JADX INFO: renamed from: a */
    private static final GmsLogger f93275a = new GmsLogger("ModelUtils", "");

    /* JADX INFO: loaded from: classes6.dex */
    @KeepForSdk
    public static abstract class AutoMLManifest {
        /* JADX INFO: renamed from: a */
        public abstract String mo87704a();

        /* JADX INFO: renamed from: b */
        public abstract String mo87705b();

        /* JADX INFO: renamed from: c */
        public abstract String mo87706c();
    }

    /* JADX INFO: loaded from: classes12.dex */
    @KeepForSdk
    public static abstract class ModelLoggingInfo {
        /* JADX INFO: renamed from: a */
        public abstract String mo87707a();

        /* JADX INFO: renamed from: b */
        public abstract long mo87708b();

        /* JADX INFO: renamed from: c */
        public abstract boolean mo87709c();
    }

    /* JADX INFO: renamed from: a */
    public static String m87710a(File file) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                String strM87712c = m87712c(fileInputStream);
                fileInputStream.close();
                return strM87712c;
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e3) {
            f93275a.m74618e("ModelUtils", "Failed to create FileInputStream for model: ".concat(e3.toString()));
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m87711b(File file, String str) {
        String strM87710a = m87710a(file);
        f93275a.m74616d("ModelUtils", "Calculated hash value is: ".concat(String.valueOf(strM87710a)));
        return str.equals(strM87710a);
    }

    /* JADX INFO: renamed from: c */
    private static String m87712c(InputStream inputStream) {
        int i3;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bArr = new byte[ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES];
            while (true) {
                int i4 = inputStream.read(bArr);
                if (i4 == -1) {
                    break;
                }
                messageDigest.update(bArr, 0, i4);
            }
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b3 : bArrDigest) {
                String hexString = Integer.toHexString(b3 & 255);
                if (hexString.length() == 1) {
                    sb.append('0');
                }
                sb.append(hexString);
            }
            return sb.toString();
        } catch (IOException unused) {
            f93275a.m74618e("ModelUtils", "Failed to read model file");
            return null;
        } catch (NoSuchAlgorithmException unused2) {
            f93275a.m74618e("ModelUtils", "Do not have SHA-256 algorithm");
            return null;
        }
    }
}
