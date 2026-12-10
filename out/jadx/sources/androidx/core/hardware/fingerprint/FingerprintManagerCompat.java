package androidx.core.hardware.fingerprint;

import android.content.Context;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RequiresPermission;
import androidx.annotation.RestrictTo;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* JADX INFO: loaded from: classes11.dex */
@RestrictTo
@Deprecated
public class FingerprintManagerCompat {

    /* JADX INFO: renamed from: a */
    private final Context f35575a;

    /* JADX INFO: renamed from: androidx.core.hardware.fingerprint.FingerprintManagerCompat$1 */
    /* JADX INFO: loaded from: classes12.dex */
    class C19671 extends FingerprintManager.AuthenticationCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AuthenticationCallback f35576a;

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationError(int i3, CharSequence charSequence) {
            this.f35576a.m27278a(i3, charSequence);
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationFailed() {
            this.f35576a.m27279b();
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationHelp(int i3, CharSequence charSequence) {
            this.f35576a.m27280c(i3, charSequence);
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
            this.f35576a.m27281d(new AuthenticationResult(FingerprintManagerCompat.m27268e(Api23Impl.m27272b(authenticationResult))));
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @RequiresApi
    static class Api23Impl {
        @RequiresPermission
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m27271a(Object obj, Object obj2, CancellationSignal cancellationSignal, int i3, Object obj3, Handler handler) {
            ((FingerprintManager) obj).authenticate((FingerprintManager.CryptoObject) obj2, cancellationSignal, i3, (FingerprintManager.AuthenticationCallback) obj3, handler);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static FingerprintManager.CryptoObject m27272b(Object obj) {
            return ((FingerprintManager.AuthenticationResult) obj).getCryptoObject();
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        public static FingerprintManager m27273c(Context context) {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 == 23) {
                return (FingerprintManager) context.getSystemService(FingerprintManager.class);
            }
            if (i3 <= 23 || !context.getPackageManager().hasSystemFeature("android.hardware.fingerprint")) {
                return null;
            }
            return (FingerprintManager) context.getSystemService(FingerprintManager.class);
        }

        @RequiresPermission
        @DoNotInline
        /* JADX INFO: renamed from: d */
        static boolean m27274d(Object obj) {
            return ((FingerprintManager) obj).hasEnrolledFingerprints();
        }

        @RequiresPermission
        @DoNotInline
        /* JADX INFO: renamed from: e */
        static boolean m27275e(Object obj) {
            return ((FingerprintManager) obj).isHardwareDetected();
        }

        @DoNotInline
        /* JADX INFO: renamed from: f */
        public static CryptoObject m27276f(Object obj) {
            FingerprintManager.CryptoObject cryptoObject = (FingerprintManager.CryptoObject) obj;
            if (cryptoObject == null) {
                return null;
            }
            if (cryptoObject.getCipher() != null) {
                return new CryptoObject(cryptoObject.getCipher());
            }
            if (cryptoObject.getSignature() != null) {
                return new CryptoObject(cryptoObject.getSignature());
            }
            if (cryptoObject.getMac() != null) {
                return new CryptoObject(cryptoObject.getMac());
            }
            return null;
        }

        @DoNotInline
        /* JADX INFO: renamed from: g */
        public static FingerprintManager.CryptoObject m27277g(CryptoObject cryptoObject) {
            if (cryptoObject == null) {
                return null;
            }
            if (cryptoObject.m27282a() != null) {
                return new FingerprintManager.CryptoObject(cryptoObject.m27282a());
            }
            if (cryptoObject.m27284c() != null) {
                return new FingerprintManager.CryptoObject(cryptoObject.m27284c());
            }
            if (cryptoObject.m27283b() != null) {
                return new FingerprintManager.CryptoObject(cryptoObject.m27283b());
            }
            return null;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static abstract class AuthenticationCallback {
        /* JADX INFO: renamed from: a */
        public void m27278a(int i3, CharSequence charSequence) {
        }

        /* JADX INFO: renamed from: b */
        public void m27279b() {
        }

        /* JADX INFO: renamed from: c */
        public void m27280c(int i3, CharSequence charSequence) {
        }

        /* JADX INFO: renamed from: d */
        public void m27281d(AuthenticationResult authenticationResult) {
        }
    }

    public static final class AuthenticationResult {

        /* JADX INFO: renamed from: a */
        private final CryptoObject f35577a;

        public AuthenticationResult(CryptoObject cryptoObject) {
            this.f35577a = cryptoObject;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static class CryptoObject {

        /* JADX INFO: renamed from: a */
        private final Signature f35578a;

        /* JADX INFO: renamed from: b */
        private final Cipher f35579b;

        /* JADX INFO: renamed from: c */
        private final Mac f35580c;

        public CryptoObject(Signature signature) {
            this.f35578a = signature;
            this.f35579b = null;
            this.f35580c = null;
        }

        public CryptoObject(Cipher cipher) {
            this.f35579b = cipher;
            this.f35578a = null;
            this.f35580c = null;
        }

        public CryptoObject(Mac mac) {
            this.f35580c = mac;
            this.f35579b = null;
            this.f35578a = null;
        }

        /* JADX INFO: renamed from: a */
        public Cipher m27282a() {
            return this.f35579b;
        }

        /* JADX INFO: renamed from: b */
        public Mac m27283b() {
            return this.f35580c;
        }

        /* JADX INFO: renamed from: c */
        public Signature m27284c() {
            return this.f35578a;
        }
    }

    private FingerprintManagerCompat(Context context) {
        this.f35575a = context;
    }

    /* JADX INFO: renamed from: a */
    public static FingerprintManagerCompat m27266a(Context context) {
        return new FingerprintManagerCompat(context);
    }

    /* JADX INFO: renamed from: b */
    private static FingerprintManager m27267b(Context context) {
        return Api23Impl.m27273c(context);
    }

    /* JADX INFO: renamed from: e */
    static CryptoObject m27268e(FingerprintManager.CryptoObject cryptoObject) {
        return Api23Impl.m27276f(cryptoObject);
    }

    /* JADX INFO: renamed from: c */
    public boolean m27269c() {
        FingerprintManager fingerprintManagerM27267b;
        return Build.VERSION.SDK_INT >= 23 && (fingerprintManagerM27267b = m27267b(this.f35575a)) != null && Api23Impl.m27274d(fingerprintManagerM27267b);
    }

    /* JADX INFO: renamed from: d */
    public boolean m27270d() {
        FingerprintManager fingerprintManagerM27267b;
        return Build.VERSION.SDK_INT >= 23 && (fingerprintManagerM27267b = m27267b(this.f35575a)) != null && Api23Impl.m27275e(fingerprintManagerM27267b);
    }
}
