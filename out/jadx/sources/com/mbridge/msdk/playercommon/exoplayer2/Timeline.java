package com.mbridge.msdk.playercommon.exoplayer2;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.source.ads.AdPlaybackState;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;

/* JADX INFO: loaded from: classes12.dex */
public abstract class Timeline {
    public static final Timeline EMPTY = new Timeline() { // from class: com.mbridge.msdk.playercommon.exoplayer2.Timeline.1
        @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
        public final int getIndexOfPeriod(Object obj) {
            return -1;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
        public final Period getPeriod(int i3, Period period, boolean z2) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
        public final int getPeriodCount() {
            return 0;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
        public final Window getWindow(int i3, Window window, boolean z2, long j3) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
        public final int getWindowCount() {
            return 0;
        }
    };

    /* JADX INFO: loaded from: classes2.dex */
    public static final class Period {
        private AdPlaybackState adPlaybackState;
        public long durationUs;

        /* JADX INFO: renamed from: id */
        public Object f124972id;
        private long positionInWindowUs;
        public Object uid;
        public int windowIndex;

        public final int getAdCountInAdGroup(int i3) {
            return this.adPlaybackState.adGroups[i3].count;
        }

        public final long getAdDurationUs(int i3, int i4) {
            AdPlaybackState.AdGroup adGroup = this.adPlaybackState.adGroups[i3];
            return adGroup.count != -1 ? adGroup.durationsUs[i4] : C16907C.TIME_UNSET;
        }

        public final int getAdGroupCount() {
            return this.adPlaybackState.adGroupCount;
        }

        public final int getAdGroupIndexAfterPositionUs(long j3) {
            return this.adPlaybackState.getAdGroupIndexAfterPositionUs(j3);
        }

        public final int getAdGroupIndexForPositionUs(long j3) {
            return this.adPlaybackState.getAdGroupIndexForPositionUs(j3);
        }

        public final long getAdGroupTimeUs(int i3) {
            return this.adPlaybackState.adGroupTimesUs[i3];
        }

        public final long getAdResumePositionUs() {
            return this.adPlaybackState.adResumePositionUs;
        }

        public final long getDurationMs() {
            return C16907C.usToMs(this.durationUs);
        }

        public final long getDurationUs() {
            return this.durationUs;
        }

        public final int getFirstAdIndexToPlay(int i3) {
            return this.adPlaybackState.adGroups[i3].getFirstAdIndexToPlay();
        }

        public final int getNextAdIndexToPlay(int i3, int i4) {
            return this.adPlaybackState.adGroups[i3].getNextAdIndexToPlay(i4);
        }

        public final long getPositionInWindowMs() {
            return C16907C.usToMs(this.positionInWindowUs);
        }

        public final long getPositionInWindowUs() {
            return this.positionInWindowUs;
        }

        public final boolean hasPlayedAdGroup(int i3) {
            return !this.adPlaybackState.adGroups[i3].hasUnplayedAds();
        }

        public final boolean isAdAvailable(int i3, int i4) {
            AdPlaybackState.AdGroup adGroup = this.adPlaybackState.adGroups[i3];
            return (adGroup.count == -1 || adGroup.states[i4] == 0) ? false : true;
        }

        public final Period set(Object obj, Object obj2, int i3, long j3, long j4) {
            return set(obj, obj2, i3, j3, j4, AdPlaybackState.NONE);
        }

        public final Period set(Object obj, Object obj2, int i3, long j3, long j4, AdPlaybackState adPlaybackState) {
            this.f124972id = obj;
            this.uid = obj2;
            this.windowIndex = i3;
            this.durationUs = j3;
            this.positionInWindowUs = j4;
            this.adPlaybackState = adPlaybackState;
            return this;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static final class Window {
        public long defaultPositionUs;
        public long durationUs;
        public int firstPeriodIndex;
        public boolean isDynamic;
        public boolean isSeekable;
        public int lastPeriodIndex;
        public long positionInFirstPeriodUs;
        public long presentationStartTimeMs;

        @Nullable
        public Object tag;
        public long windowStartTimeMs;

        public final long getDefaultPositionMs() {
            return C16907C.usToMs(this.defaultPositionUs);
        }

        public final long getDefaultPositionUs() {
            return this.defaultPositionUs;
        }

        public final long getDurationMs() {
            return C16907C.usToMs(this.durationUs);
        }

        public final long getDurationUs() {
            return this.durationUs;
        }

        public final long getPositionInFirstPeriodMs() {
            return C16907C.usToMs(this.positionInFirstPeriodUs);
        }

        public final long getPositionInFirstPeriodUs() {
            return this.positionInFirstPeriodUs;
        }

        public final Window set(@Nullable Object obj, long j3, long j4, boolean z2, boolean z3, long j5, long j6, int i3, int i4, long j7) {
            this.tag = obj;
            this.presentationStartTimeMs = j3;
            this.windowStartTimeMs = j4;
            this.isSeekable = z2;
            this.isDynamic = z3;
            this.defaultPositionUs = j5;
            this.durationUs = j6;
            this.firstPeriodIndex = i3;
            this.lastPeriodIndex = i4;
            this.positionInFirstPeriodUs = j7;
            return this;
        }
    }

    public int getFirstWindowIndex(boolean z2) {
        return isEmpty() ? -1 : 0;
    }

    public abstract int getIndexOfPeriod(Object obj);

    public int getLastWindowIndex(boolean z2) {
        if (isEmpty()) {
            return -1;
        }
        return getWindowCount() - 1;
    }

    public final int getNextPeriodIndex(int i3, Period period, Window window, int i4, boolean z2) {
        int i5 = getPeriod(i3, period).windowIndex;
        if (getWindow(i5, window).lastPeriodIndex != i3) {
            return i3 + 1;
        }
        int nextWindowIndex = getNextWindowIndex(i5, i4, z2);
        if (nextWindowIndex == -1) {
            return -1;
        }
        return getWindow(nextWindowIndex, window).firstPeriodIndex;
    }

    public int getNextWindowIndex(int i3, int i4, boolean z2) {
        if (i4 == 0) {
            if (i3 == getLastWindowIndex(z2)) {
                return -1;
            }
            return i3 + 1;
        }
        if (i4 == 1) {
            return i3;
        }
        if (i4 == 2) {
            return i3 == getLastWindowIndex(z2) ? getFirstWindowIndex(z2) : i3 + 1;
        }
        throw new IllegalStateException();
    }

    public final Period getPeriod(int i3, Period period) {
        return getPeriod(i3, period, false);
    }

    public abstract Period getPeriod(int i3, Period period, boolean z2);

    public abstract int getPeriodCount();

    public final Pair<Integer, Long> getPeriodPosition(Window window, Period period, int i3, long j3) {
        return getPeriodPosition(window, period, i3, j3, 0L);
    }

    public final Pair<Integer, Long> getPeriodPosition(Window window, Period period, int i3, long j3, long j4) {
        Assertions.checkIndex(i3, 0, getWindowCount());
        getWindow(i3, window, false, j4);
        if (j3 == C16907C.TIME_UNSET) {
            j3 = window.getDefaultPositionUs();
            if (j3 == C16907C.TIME_UNSET) {
                return null;
            }
        }
        int i4 = window.firstPeriodIndex;
        long positionInFirstPeriodUs = window.getPositionInFirstPeriodUs() + j3;
        long durationUs = getPeriod(i4, period).getDurationUs();
        while (durationUs != C16907C.TIME_UNSET && positionInFirstPeriodUs >= durationUs && i4 < window.lastPeriodIndex) {
            positionInFirstPeriodUs -= durationUs;
            i4++;
            durationUs = getPeriod(i4, period).getDurationUs();
        }
        return Pair.create(Integer.valueOf(i4), Long.valueOf(positionInFirstPeriodUs));
    }

    public int getPreviousWindowIndex(int i3, int i4, boolean z2) {
        if (i4 == 0) {
            if (i3 == getFirstWindowIndex(z2)) {
                return -1;
            }
            return i3 - 1;
        }
        if (i4 == 1) {
            return i3;
        }
        if (i4 == 2) {
            return i3 == getFirstWindowIndex(z2) ? getLastWindowIndex(z2) : i3 - 1;
        }
        throw new IllegalStateException();
    }

    public final Window getWindow(int i3, Window window) {
        return getWindow(i3, window, false);
    }

    public final Window getWindow(int i3, Window window, boolean z2) {
        return getWindow(i3, window, z2, 0L);
    }

    public abstract Window getWindow(int i3, Window window, boolean z2, long j3);

    public abstract int getWindowCount();

    public final boolean isEmpty() {
        return getWindowCount() == 0;
    }

    public final boolean isLastPeriod(int i3, Period period, Window window, int i4, boolean z2) {
        return getNextPeriodIndex(i3, period, window, i4, z2) == -1;
    }
}
