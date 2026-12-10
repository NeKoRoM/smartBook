package androidx.media3.exoplayer;

import androidx.media3.common.Format;
import androidx.media3.common.util.UnstableApi;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes13.dex */
@UnstableApi
public interface RendererCapabilities {

    /* JADX INFO: loaded from: classes5.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface AdaptiveSupport {
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface AudioOffloadSupport {
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Capabilities {
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface DecoderSupport {
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Target({ElementType.TYPE_USE})
    @Deprecated
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface FormatSupport {
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface HardwareAccelerationSupport {
    }

    /* JADX INFO: loaded from: classes5.dex */
    public interface Listener {
        /* JADX INFO: renamed from: a */
        void mo34028a(Renderer renderer);
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface TunnelingSupport {
    }

    /* JADX INFO: renamed from: a */
    int mo33987a(Format format);

    /* JADX INFO: renamed from: d */
    void mo33444d();

    String getName();

    int getTrackType();

    /* JADX INFO: renamed from: l */
    void mo33451l(Listener listener);

    int supportsMixedMimeTypeAdaptation();
}
