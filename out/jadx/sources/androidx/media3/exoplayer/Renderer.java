package androidx.media3.exoplayer;

import androidx.media3.common.Format;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.SampleStream;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@UnstableApi
public interface Renderer extends PlayerMessage.Target {

    /* JADX INFO: loaded from: classes5.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface MessageType {
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface State {
    }

    /* JADX INFO: loaded from: classes6.dex */
    public interface WakeupListener {
        /* JADX INFO: renamed from: a */
        void mo33816a();

        /* JADX INFO: renamed from: b */
        void mo33817b();
    }

    /* JADX INFO: renamed from: c */
    long mo33443c();

    void disable();

    /* JADX INFO: renamed from: e */
    void mo33445e(float f3, float f4);

    /* JADX INFO: renamed from: f */
    void mo33446f(RendererConfiguration rendererConfiguration, Format[] formatArr, SampleStream sampleStream, long j3, boolean z2, boolean z3, long j4, long j5, MediaSource.MediaPeriodId mediaPeriodId);

    /* JADX INFO: renamed from: g */
    void mo33447g(Format[] formatArr, SampleStream sampleStream, long j3, long j4, MediaSource.MediaPeriodId mediaPeriodId);

    RendererCapabilities getCapabilities();

    MediaClock getMediaClock();

    String getName();

    int getState();

    SampleStream getStream();

    int getTrackType();

    boolean hasReadStreamToEnd();

    /* JADX INFO: renamed from: i */
    void mo33448i(int i3, PlayerId playerId, Clock clock);

    boolean isCurrentStreamFinal();

    boolean isEnded();

    boolean isReady();

    /* JADX INFO: renamed from: j */
    void mo33449j();

    /* JADX INFO: renamed from: k */
    void mo33450k(Timeline timeline);

    void maybeThrowStreamError();

    void release();

    void render(long j3, long j4);

    void reset();

    void resetPosition(long j3);

    void setCurrentStreamFinal();

    void start();

    void stop();
}
