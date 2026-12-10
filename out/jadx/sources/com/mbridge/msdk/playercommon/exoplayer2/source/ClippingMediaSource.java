package com.mbridge.msdk.playercommon.exoplayer2.source;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.ExoPlayer;
import com.mbridge.msdk.playercommon.exoplayer2.Timeline;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public final class ClippingMediaSource extends CompositeMediaSource<Void> {
    private final boolean allowDynamicClippingUpdates;
    private IllegalClippingException clippingError;
    private ClippingTimeline clippingTimeline;
    private final boolean enableInitialDiscontinuity;
    private final long endUs;

    @Nullable
    private Object manifest;
    private final ArrayList<ClippingMediaPeriod> mediaPeriods;
    private final MediaSource mediaSource;
    private long periodEndUs;
    private long periodStartUs;
    private final boolean relativeToDefaultPosition;
    private final long startUs;
    private final Timeline.Window window;

    /* JADX INFO: loaded from: classes6.dex */
    private static final class ClippingTimeline extends ForwardingTimeline {
        private final long durationUs;
        private final long endUs;
        private final boolean isDynamic;
        private final long startUs;

        public ClippingTimeline(Timeline timeline, long j3, long j4) throws IllegalClippingException {
            super(timeline);
            boolean z2 = false;
            if (timeline.getPeriodCount() != 1) {
                throw new IllegalClippingException(0);
            }
            Timeline.Window window = timeline.getWindow(0, new Timeline.Window(), false);
            long jMax = Math.max(0L, j3);
            long jMax2 = j4 == Long.MIN_VALUE ? window.durationUs : Math.max(0L, j4);
            long j5 = window.durationUs;
            if (j5 != C16907C.TIME_UNSET) {
                jMax2 = jMax2 > j5 ? j5 : jMax2;
                if (jMax != 0 && !window.isSeekable) {
                    throw new IllegalClippingException(1);
                }
                if (jMax > jMax2) {
                    throw new IllegalClippingException(2);
                }
            }
            this.startUs = jMax;
            this.endUs = jMax2;
            this.durationUs = jMax2 == C16907C.TIME_UNSET ? -9223372036854775807L : jMax2 - jMax;
            if (window.isDynamic && (jMax2 == C16907C.TIME_UNSET || (j5 != C16907C.TIME_UNSET && jMax2 == j5))) {
                z2 = true;
            }
            this.isDynamic = z2;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ForwardingTimeline, com.mbridge.msdk.playercommon.exoplayer2.Timeline
        public final Timeline.Period getPeriod(int i3, Timeline.Period period, boolean z2) {
            this.timeline.getPeriod(0, period, z2);
            long positionInWindowUs = period.getPositionInWindowUs() - this.startUs;
            long j3 = this.durationUs;
            return period.set(period.f124972id, period.uid, 0, j3 == C16907C.TIME_UNSET ? -9223372036854775807L : j3 - positionInWindowUs, positionInWindowUs);
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ForwardingTimeline, com.mbridge.msdk.playercommon.exoplayer2.Timeline
        public final Timeline.Window getWindow(int i3, Timeline.Window window, boolean z2, long j3) {
            this.timeline.getWindow(0, window, z2, 0L);
            long j4 = window.positionInFirstPeriodUs;
            long j5 = this.startUs;
            window.positionInFirstPeriodUs = j4 + j5;
            window.durationUs = this.durationUs;
            window.isDynamic = this.isDynamic;
            long j6 = window.defaultPositionUs;
            if (j6 != C16907C.TIME_UNSET) {
                long jMax = Math.max(j6, j5);
                window.defaultPositionUs = jMax;
                long j7 = this.endUs;
                if (j7 != C16907C.TIME_UNSET) {
                    jMax = Math.min(jMax, j7);
                }
                window.defaultPositionUs = jMax - this.startUs;
            }
            long jUsToMs = C16907C.usToMs(this.startUs);
            long j8 = window.presentationStartTimeMs;
            if (j8 != C16907C.TIME_UNSET) {
                window.presentationStartTimeMs = j8 + jUsToMs;
            }
            long j9 = window.windowStartTimeMs;
            if (j9 != C16907C.TIME_UNSET) {
                window.windowStartTimeMs = j9 + jUsToMs;
            }
            return window;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public static final class IllegalClippingException extends IOException {
        public static final int REASON_INVALID_PERIOD_COUNT = 0;
        public static final int REASON_NOT_SEEKABLE_TO_START = 1;
        public static final int REASON_START_EXCEEDS_END = 2;
        public final int reason;

        @Retention(RetentionPolicy.SOURCE)
        public @interface Reason {
        }

        public IllegalClippingException(int i3) {
            super("Illegal clipping: " + getReasonDescription(i3));
            this.reason = i3;
        }

        private static String getReasonDescription(int i3) {
            if (i3 == 0) {
                return "invalid period count";
            }
            if (i3 != 1) {
                return i3 != 2 ? "unknown" : "start exceeds end";
            }
            return "not seekable to start";
        }
    }

    public ClippingMediaSource(MediaSource mediaSource, long j3) {
        this(mediaSource, 0L, j3, true, false, true);
    }

    public ClippingMediaSource(MediaSource mediaSource, long j3, long j4) {
        this(mediaSource, j3, j4, true, false, false);
    }

    @Deprecated
    public ClippingMediaSource(MediaSource mediaSource, long j3, long j4, boolean z2) {
        this(mediaSource, j3, j4, z2, false, false);
    }

    public ClippingMediaSource(MediaSource mediaSource, long j3, long j4, boolean z2, boolean z3, boolean z4) {
        Assertions.checkArgument(j3 >= 0);
        this.mediaSource = (MediaSource) Assertions.checkNotNull(mediaSource);
        this.startUs = j3;
        this.endUs = j4;
        this.enableInitialDiscontinuity = z2;
        this.allowDynamicClippingUpdates = z3;
        this.relativeToDefaultPosition = z4;
        this.mediaPeriods = new ArrayList<>();
        this.window = new Timeline.Window();
    }

    private void refreshClippedTimeline(Timeline timeline) {
        long j3;
        long j4;
        timeline.getWindow(0, this.window);
        long positionInFirstPeriodUs = this.window.getPositionInFirstPeriodUs();
        if (this.clippingTimeline == null || this.mediaPeriods.isEmpty() || this.allowDynamicClippingUpdates) {
            long j5 = this.startUs;
            long j6 = this.endUs;
            if (this.relativeToDefaultPosition) {
                long defaultPositionUs = this.window.getDefaultPositionUs();
                j5 += defaultPositionUs;
                j6 += defaultPositionUs;
            }
            this.periodStartUs = positionInFirstPeriodUs + j5;
            this.periodEndUs = this.endUs != Long.MIN_VALUE ? positionInFirstPeriodUs + j6 : Long.MIN_VALUE;
            int size = this.mediaPeriods.size();
            for (int i3 = 0; i3 < size; i3++) {
                this.mediaPeriods.get(i3).updateClipping(this.periodStartUs, this.periodEndUs);
            }
            j3 = j5;
            j4 = j6;
        } else {
            long j7 = this.periodStartUs - positionInFirstPeriodUs;
            j4 = this.endUs != Long.MIN_VALUE ? this.periodEndUs - positionInFirstPeriodUs : Long.MIN_VALUE;
            j3 = j7;
        }
        try {
            ClippingTimeline clippingTimeline = new ClippingTimeline(timeline, j3, j4);
            this.clippingTimeline = clippingTimeline;
            refreshSourceInfo(clippingTimeline, this.manifest);
        } catch (IllegalClippingException e3) {
            this.clippingError = e3;
        }
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource
    public final MediaPeriod createPeriod(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator) {
        ClippingMediaPeriod clippingMediaPeriod = new ClippingMediaPeriod(this.mediaSource.createPeriod(mediaPeriodId, allocator), this.enableInitialDiscontinuity, this.periodStartUs, this.periodEndUs);
        this.mediaPeriods.add(clippingMediaPeriod);
        return clippingMediaPeriod;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.CompositeMediaSource
    public final long getMediaTimeForChildMediaTime(Void r7, long j3) {
        if (j3 == C16907C.TIME_UNSET) {
            return C16907C.TIME_UNSET;
        }
        long jUsToMs = C16907C.usToMs(this.startUs);
        long jMax = Math.max(0L, j3 - jUsToMs);
        long j4 = this.endUs;
        return j4 != Long.MIN_VALUE ? Math.min(C16907C.usToMs(j4) - jUsToMs, jMax) : jMax;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.CompositeMediaSource, com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource
    public final void maybeThrowSourceInfoRefreshError() throws IOException {
        IllegalClippingException illegalClippingException = this.clippingError;
        if (illegalClippingException != null) {
            throw illegalClippingException;
        }
        super.maybeThrowSourceInfoRefreshError();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.CompositeMediaSource
    public final void onChildSourceInfoRefreshed(Void r2, MediaSource mediaSource, Timeline timeline, @Nullable Object obj) {
        if (this.clippingError != null) {
            return;
        }
        this.manifest = obj;
        refreshClippedTimeline(timeline);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.CompositeMediaSource, com.mbridge.msdk.playercommon.exoplayer2.source.BaseMediaSource
    public final void prepareSourceInternal(ExoPlayer exoPlayer, boolean z2) {
        super.prepareSourceInternal(exoPlayer, z2);
        prepareChildSource(null, this.mediaSource);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource
    public final void releasePeriod(MediaPeriod mediaPeriod) {
        Assertions.checkState(this.mediaPeriods.remove(mediaPeriod));
        this.mediaSource.releasePeriod(((ClippingMediaPeriod) mediaPeriod).mediaPeriod);
        if (!this.mediaPeriods.isEmpty() || this.allowDynamicClippingUpdates) {
            return;
        }
        refreshClippedTimeline(this.clippingTimeline.timeline);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.CompositeMediaSource, com.mbridge.msdk.playercommon.exoplayer2.source.BaseMediaSource
    public final void releaseSourceInternal() {
        super.releaseSourceInternal();
        this.clippingError = null;
        this.clippingTimeline = null;
    }
}
