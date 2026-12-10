package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.decoder.CryptoConfig;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public interface DrmSession {

    /* JADX INFO: loaded from: classes8.dex */
    public static class DrmSessionException extends IOException {

        /* JADX INFO: renamed from: b */
        public final int f75159b;

        public DrmSessionException(Throwable th, int i3) {
            super(th);
            this.f75159b = i3;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface State {
    }

    /* JADX INFO: renamed from: a */
    void mo69113a(DrmSessionEventListener.EventDispatcher eventDispatcher);

    /* JADX INFO: renamed from: b */
    void mo69114b(DrmSessionEventListener.EventDispatcher eventDispatcher);

    CryptoConfig getCryptoConfig();

    DrmSessionException getError();

    UUID getSchemeUuid();

    int getState();

    boolean playClearSamplesWithoutKeys();

    Map queryKeyStatus();

    boolean requiresSecureDecoder(String str);
}
