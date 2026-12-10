package androidx.media3.exoplayer.drm;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.decoder.CryptoConfig;
import androidx.media3.exoplayer.analytics.PlayerId;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes11.dex */
@UnstableApi
public interface ExoMediaDrm {

    /* JADX INFO: loaded from: classes5.dex */
    public static final class AppManagedProvider implements Provider {

        /* JADX INFO: renamed from: a */
        private final ExoMediaDrm f41617a;

        @Override // androidx.media3.exoplayer.drm.ExoMediaDrm.Provider
        /* JADX INFO: renamed from: a */
        public ExoMediaDrm mo35002a(UUID uuid) {
            this.f41617a.mo34995a();
            return this.f41617a;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static final class KeyRequest {

        /* JADX INFO: renamed from: a */
        private final byte[] f41618a;

        /* JADX INFO: renamed from: b */
        private final String f41619b;

        /* JADX INFO: renamed from: c */
        private final int f41620c;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface RequestType {
        }

        public KeyRequest(byte[] bArr, String str, int i3) {
            this.f41618a = bArr;
            this.f41619b = str;
            this.f41620c = i3;
        }

        /* JADX INFO: renamed from: a */
        public byte[] m35003a() {
            return this.f41618a;
        }

        /* JADX INFO: renamed from: b */
        public String m35004b() {
            return this.f41619b;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static final class KeyStatus {
    }

    public interface OnEventListener {
        /* JADX INFO: renamed from: a */
        void mo34956a(ExoMediaDrm exoMediaDrm, byte[] bArr, int i3, int i4, byte[] bArr2);
    }

    /* JADX INFO: loaded from: classes5.dex */
    public interface OnExpirationUpdateListener {
    }

    /* JADX INFO: loaded from: classes5.dex */
    public interface OnKeyStatusChangeListener {
    }

    /* JADX INFO: loaded from: classes5.dex */
    public interface Provider {
        /* JADX INFO: renamed from: a */
        ExoMediaDrm mo35002a(UUID uuid);
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static final class ProvisionRequest {

        /* JADX INFO: renamed from: a */
        private final byte[] f41621a;

        /* JADX INFO: renamed from: b */
        private final String f41622b;

        public ProvisionRequest(byte[] bArr, String str) {
            this.f41621a = bArr;
            this.f41622b = str;
        }

        /* JADX INFO: renamed from: a */
        public byte[] m35005a() {
            return this.f41621a;
        }

        /* JADX INFO: renamed from: b */
        public String m35006b() {
            return this.f41622b;
        }
    }

    /* JADX INFO: renamed from: a */
    void mo34995a();

    /* JADX INFO: renamed from: b */
    int mo34996b();

    /* JADX INFO: renamed from: c */
    CryptoConfig mo34997c(byte[] bArr);

    void closeSession(byte[] bArr);

    /* JADX INFO: renamed from: d */
    boolean mo34998d(byte[] bArr, String str);

    /* JADX INFO: renamed from: e */
    KeyRequest mo34999e(byte[] bArr, List list, int i3, HashMap map);

    /* JADX INFO: renamed from: f */
    void mo35000f(byte[] bArr, PlayerId playerId);

    /* JADX INFO: renamed from: g */
    void mo35001g(OnEventListener onEventListener);

    ProvisionRequest getProvisionRequest();

    byte[] openSession();

    byte[] provideKeyResponse(byte[] bArr, byte[] bArr2);

    void provideProvisionResponse(byte[] bArr);

    Map queryKeyStatus(byte[] bArr);

    void release();

    void restoreKeys(byte[] bArr, byte[] bArr2);
}
