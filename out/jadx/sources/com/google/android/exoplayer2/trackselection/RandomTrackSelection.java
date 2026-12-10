package com.google.android.exoplayer2.trackselection;

import android.os.SystemClock;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.chunk.MediaChunkIterator;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public final class RandomTrackSelection extends BaseTrackSelection {

    /* JADX INFO: renamed from: h */
    private final Random f79377h;

    /* JADX INFO: renamed from: i */
    private int f79378i;

    /* JADX INFO: loaded from: classes10.dex */
    public static final class Factory implements ExoTrackSelection.Factory {

        /* JADX INFO: renamed from: a */
        private final Random f79379a;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public /* synthetic */ ExoTrackSelection m72781c(ExoTrackSelection.Definition definition) {
            return new RandomTrackSelection(definition.f79364a, definition.f79365b, definition.f79366c, this.f79379a);
        }

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection.Factory
        /* JADX INFO: renamed from: a */
        public ExoTrackSelection[] mo70471a(ExoTrackSelection.Definition[] definitionArr, BandwidthMeter bandwidthMeter, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline) {
            return TrackSelectionUtil.m72845d(definitionArr, new TrackSelectionUtil.AdaptiveTrackSelectionFactory() { // from class: com.google.android.exoplayer2.trackselection.p
                @Override // com.google.android.exoplayer2.trackselection.TrackSelectionUtil.AdaptiveTrackSelectionFactory
                /* JADX INFO: renamed from: a */
                public final ExoTrackSelection mo72846a(ExoTrackSelection.Definition definition) {
                    return this.f79483a.m72781c(definition);
                }
            });
        }
    }

    public RandomTrackSelection(TrackGroup trackGroup, int[] iArr, int i3, Random random) {
        super(trackGroup, iArr, i3);
        this.f79377h = random;
        this.f79378i = random.nextInt(this.f79234b);
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    public int getSelectedIndex() {
        return this.f79378i;
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    public Object getSelectionData() {
        return null;
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    public int getSelectionReason() {
        return 3;
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    /* JADX INFO: renamed from: h */
    public void mo70470h(long j3, long j4, long j5, List list, MediaChunkIterator[] mediaChunkIteratorArr) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i3 = 0;
        for (int i4 = 0; i4 < this.f79234b; i4++) {
            if (!mo70846b(i4, jElapsedRealtime)) {
                i3++;
            }
        }
        this.f79378i = this.f79377h.nextInt(i3);
        if (i3 != this.f79234b) {
            int i5 = 0;
            for (int i6 = 0; i6 < this.f79234b; i6++) {
                if (!mo70846b(i6, jElapsedRealtime)) {
                    int i7 = i5 + 1;
                    if (this.f79378i == i5) {
                        this.f79378i = i6;
                        return;
                    }
                    i5 = i7;
                }
            }
        }
    }
}
