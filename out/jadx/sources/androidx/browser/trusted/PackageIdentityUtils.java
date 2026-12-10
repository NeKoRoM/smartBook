package androidx.browser.trusted;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.util.Log;
import androidx.annotation.RequiresApi;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
class PackageIdentityUtils {

    /* JADX INFO: loaded from: classes8.dex */
    @RequiresApi
    static class Api28Implementation implements SignaturesCompat {
        Api28Implementation() {
        }

        @Override // androidx.browser.trusted.PackageIdentityUtils.SignaturesCompat
        /* JADX INFO: renamed from: a */
        public boolean mo2081a(String str, PackageManager packageManager, TokenContents tokenContents) {
            List listM2082b;
            if (tokenContents.m2091f().equals(str) && (listM2082b = m2082b(str, packageManager)) != null) {
                return listM2082b.size() == 1 ? packageManager.hasSigningCertificate(str, tokenContents.m2090e(0), 1) : tokenContents.equals(TokenContents.m2087c(str, listM2082b));
            }
            return false;
        }

        /* JADX INFO: renamed from: b */
        public List m2082b(String str, PackageManager packageManager) throws PackageManager.NameNotFoundException {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 134217728);
            ArrayList arrayList = new ArrayList();
            SigningInfo signingInfo = packageInfo.signingInfo;
            if (signingInfo.hasMultipleSigners()) {
                for (Signature signature : signingInfo.getApkContentsSigners()) {
                    arrayList.add(PackageIdentityUtils.m2078a(signature));
                }
            } else {
                arrayList.add(PackageIdentityUtils.m2078a(signingInfo.getSigningCertificateHistory()[0]));
            }
            return arrayList;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static class Pre28Implementation implements SignaturesCompat {
        Pre28Implementation() {
        }

        @Override // androidx.browser.trusted.PackageIdentityUtils.SignaturesCompat
        /* JADX INFO: renamed from: a */
        public boolean mo2081a(String str, PackageManager packageManager, TokenContents tokenContents) {
            List listM2083b;
            if (str.equals(tokenContents.m2091f()) && (listM2083b = m2083b(str, packageManager)) != null) {
                return tokenContents.equals(TokenContents.m2087c(str, listM2083b));
            }
            return false;
        }

        /* JADX INFO: renamed from: b */
        public List m2083b(String str, PackageManager packageManager) throws PackageManager.NameNotFoundException {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 64);
            ArrayList arrayList = new ArrayList(packageInfo.signatures.length);
            for (Signature signature : packageInfo.signatures) {
                byte[] bArrM2078a = PackageIdentityUtils.m2078a(signature);
                if (bArrM2078a == null) {
                    return null;
                }
                arrayList.add(bArrM2078a);
            }
            return arrayList;
        }
    }

    interface SignaturesCompat {
        /* JADX INFO: renamed from: a */
        boolean mo2081a(String str, PackageManager packageManager, TokenContents tokenContents);
    }

    /* JADX INFO: renamed from: a */
    static byte[] m2078a(Signature signature) {
        try {
            return MessageDigest.getInstance("SHA256").digest(signature.toByteArray());
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private static SignaturesCompat m2079b() {
        return Build.VERSION.SDK_INT >= 28 ? new Api28Implementation() : new Pre28Implementation();
    }

    /* JADX INFO: renamed from: c */
    static boolean m2080c(String str, PackageManager packageManager, TokenContents tokenContents) {
        try {
            return m2079b().mo2081a(str, packageManager, tokenContents);
        } catch (PackageManager.NameNotFoundException | IOException e3) {
            Log.e("PackageIdentity", "Could not check if package matches token.", e3);
            return false;
        }
    }
}
