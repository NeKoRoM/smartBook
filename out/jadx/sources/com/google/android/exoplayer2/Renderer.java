package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.util.MediaClock;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public interface Renderer extends PlayerMessage.Target {

    /* JADX INFO: loaded from: classes12.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface MessageType {
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface State {
    }

    /* JADX INFO: loaded from: classes6.dex */
    public interface WakeupListener {
        /* JADX INFO: renamed from: a */
        void mo67549a();

        /* JADX INFO: renamed from: b */
        void mo67550b();
    }

    /* JADX INFO: renamed from: c */
    long mo67206c();

    void disable();

    /* JADX INFO: renamed from: e */
    void mo67208e(float f3, float f4);

    /* JADX INFO: renamed from: f */
    void mo67209f(Format[] formatArr, SampleStream sampleStream, long j3, long j4);

    /* JADX INFO: renamed from: g */
    void mo67210g(RendererConfiguration rendererConfiguration, Format[] formatArr, SampleStream sampleStream, long j3, boolean z2, boolean z3, long j4, long j5);

    MediaClock getMediaClock();

    String getName();

    int getState();

    SampleStream getStream();

    int getTrackType();

    boolean hasReadStreamToEnd();

    boolean isCurrentStreamFinal();

    boolean isEnded();

    boolean isReady();

    void maybeThrowStreamError();

    void release();

    void render(long j3, long j4);

    void reset();

    void resetPosition(long j3);

    void setCurrentStreamFinal();

    void start();

    void stop();
}
