package androidx.media3.exoplayer.drm;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.decoder.CryptoConfig;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public interface DrmSession {

    /* JADX INFO: loaded from: classes13.dex */
    public static class DrmSessionException extends IOException {

        /* JADX INFO: renamed from: b */
        public final int f41607b;

        public DrmSessionException(Throwable th, int i3) {
            super(th);
            this.f41607b = i3;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface State {
    }

    /* JADX INFO: renamed from: a */
    void mo34905a(DrmSessionEventListener.EventDispatcher eventDispatcher);

    /* JADX INFO: renamed from: b */
    void mo34906b(DrmSessionEventListener.EventDispatcher eventDispatcher);

    CryptoConfig getCryptoConfig();

    DrmSessionException getError();

    UUID getSchemeUuid();

    int getState();

    boolean playClearSamplesWithoutKeys();

    Map queryKeyStatus();

    boolean requiresSecureDecoder(String str);
}
