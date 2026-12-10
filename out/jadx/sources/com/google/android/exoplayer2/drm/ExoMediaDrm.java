package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.decoder.CryptoConfig;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public interface ExoMediaDrm {

    /* JADX INFO: loaded from: classes9.dex */
    public static final class AppManagedProvider implements Provider {

        /* JADX INFO: renamed from: a */
        private final ExoMediaDrm f75169a;

        @Override // com.google.android.exoplayer2.drm.ExoMediaDrm.Provider
        /* JADX INFO: renamed from: a */
        public ExoMediaDrm mo69223a(UUID uuid) {
            this.f75169a.mo69216a();
            return this.f75169a;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static final class KeyRequest {

        /* JADX INFO: renamed from: a */
        private final byte[] f75170a;

        /* JADX INFO: renamed from: b */
        private final String f75171b;

        /* JADX INFO: renamed from: c */
        private final int f75172c;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface RequestType {
        }

        public KeyRequest(byte[] bArr, String str, int i3) {
            this.f75170a = bArr;
            this.f75171b = str;
            this.f75172c = i3;
        }

        /* JADX INFO: renamed from: a */
        public byte[] m69224a() {
            return this.f75170a;
        }

        /* JADX INFO: renamed from: b */
        public String m69225b() {
            return this.f75171b;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static final class KeyStatus {
    }

    /* JADX INFO: loaded from: classes8.dex */
    public interface OnEventListener {
        /* JADX INFO: renamed from: a */
        void mo69164a(ExoMediaDrm exoMediaDrm, byte[] bArr, int i3, int i4, byte[] bArr2);
    }

    /* JADX INFO: loaded from: classes9.dex */
    public interface OnExpirationUpdateListener {
    }

    /* JADX INFO: loaded from: classes9.dex */
    public interface OnKeyStatusChangeListener {
    }

    /* JADX INFO: loaded from: classes8.dex */
    public interface Provider {
        /* JADX INFO: renamed from: a */
        ExoMediaDrm mo69223a(UUID uuid);
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static final class ProvisionRequest {

        /* JADX INFO: renamed from: a */
        private final byte[] f75173a;

        /* JADX INFO: renamed from: b */
        private final String f75174b;

        public ProvisionRequest(byte[] bArr, String str) {
            this.f75173a = bArr;
            this.f75174b = str;
        }

        /* JADX INFO: renamed from: a */
        public byte[] m69226a() {
            return this.f75173a;
        }

        /* JADX INFO: renamed from: b */
        public String m69227b() {
            return this.f75174b;
        }
    }

    /* JADX INFO: renamed from: a */
    void mo69216a();

    /* JADX INFO: renamed from: b */
    int mo69217b();

    /* JADX INFO: renamed from: c */
    CryptoConfig mo69218c(byte[] bArr);

    void closeSession(byte[] bArr);

    /* JADX INFO: renamed from: d */
    boolean mo69219d(byte[] bArr, String str);

    /* JADX INFO: renamed from: e */
    KeyRequest mo69220e(byte[] bArr, List list, int i3, HashMap map);

    /* JADX INFO: renamed from: f */
    void mo69221f(OnEventListener onEventListener);

    /* JADX INFO: renamed from: g */
    void mo69222g(byte[] bArr, PlayerId playerId);

    ProvisionRequest getProvisionRequest();

    byte[] openSession();

    byte[] provideKeyResponse(byte[] bArr, byte[] bArr2);

    void provideProvisionResponse(byte[] bArr);

    Map queryKeyStatus(byte[] bArr);

    void release();

    void restoreKeys(byte[] bArr, byte[] bArr2);
}
