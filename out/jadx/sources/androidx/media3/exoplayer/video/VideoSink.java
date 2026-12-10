package androidx.media3.exoplayer.video;

import android.view.Surface;
import androidx.media3.common.Format;
import androidx.media3.common.VideoSize;
import androidx.media3.common.util.UnstableApi;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
@UnstableApi
interface VideoSink {

    /* JADX INFO: loaded from: classes13.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface InputType {
    }

    /* JADX INFO: loaded from: classes12.dex */
    public interface Listener {
        /* JADX INFO: renamed from: a */
        void mo37015a(VideoSink videoSink);

        /* JADX INFO: renamed from: b */
        void mo37016b(VideoSink videoSink, VideoSize videoSize);
    }

    /* JADX INFO: loaded from: classes11.dex */
    public interface RenderControl {
        /* JADX INFO: renamed from: h */
        long mo37004h(long j3, long j4, long j5, float f3);

        /* JADX INFO: renamed from: m */
        void mo37008m();

        /* JADX INFO: renamed from: n */
        void mo37010n();

        /* JADX INFO: renamed from: o */
        void mo37012o(long j3);
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static final class VideoSinkException extends Exception {

        /* JADX INFO: renamed from: b */
        public final Format f43793b;

        public VideoSinkException(Throwable th, Format format) {
            super(th);
            this.f43793b = format;
        }
    }

    /* JADX INFO: renamed from: a */
    Surface mo36896a();

    /* JADX INFO: renamed from: b */
    long mo36897b(long j3, boolean z2);

    /* JADX INFO: renamed from: c */
    void mo36898c(Listener listener, Executor executor);

    /* JADX INFO: renamed from: d */
    void mo36899d(int i3, Format format);

    /* JADX INFO: renamed from: e */
    boolean mo36900e();

    void flush();

    boolean isEnded();

    boolean isReady();

    void render(long j3, long j4);

    void setPlaybackSpeed(float f3);
}
