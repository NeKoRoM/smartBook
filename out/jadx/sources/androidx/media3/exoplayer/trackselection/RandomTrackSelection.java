package androidx.media3.exoplayer.trackselection;

import android.os.SystemClock;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.chunk.MediaChunkIterator;
import androidx.media3.exoplayer.upstream.BandwidthMeter;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class RandomTrackSelection extends BaseTrackSelection {

    /* JADX INFO: renamed from: h */
    private final Random f43337h;

    /* JADX INFO: renamed from: i */
    private int f43338i;

    /* JADX INFO: loaded from: classes12.dex */
    public static final class Factory implements ExoTrackSelection.Factory {

        /* JADX INFO: renamed from: a */
        private final Random f43339a;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public /* synthetic */ ExoTrackSelection m36637c(ExoTrackSelection.Definition definition) {
            return new RandomTrackSelection(definition.f43324a, definition.f43325b, definition.f43326c, this.f43339a);
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection.Factory
        /* JADX INFO: renamed from: a */
        public ExoTrackSelection[] mo35670a(ExoTrackSelection.Definition[] definitionArr, BandwidthMeter bandwidthMeter, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline) {
            return TrackSelectionUtil.m36641d(definitionArr, new TrackSelectionUtil.AdaptiveTrackSelectionFactory() { // from class: androidx.media3.exoplayer.trackselection.w
                @Override // androidx.media3.exoplayer.trackselection.TrackSelectionUtil.AdaptiveTrackSelectionFactory
                /* JADX INFO: renamed from: a */
                public final ExoTrackSelection mo36642a(ExoTrackSelection.Definition definition) {
                    return this.f43358a.m36637c(definition);
                }
            });
        }
    }

    public RandomTrackSelection(TrackGroup trackGroup, int[] iArr, int i3, Random random) {
        super(trackGroup, iArr, i3);
        this.f43337h = random;
        this.f43338i = random.nextInt(this.f43190b);
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public int getSelectedIndex() {
        return this.f43338i;
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public Object getSelectionData() {
        return null;
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public int getSelectionReason() {
        return 3;
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    /* JADX INFO: renamed from: h */
    public void mo35099h(long j3, long j4, long j5, List list, MediaChunkIterator[] mediaChunkIteratorArr) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i3 = 0;
        for (int i4 = 0; i4 < this.f43190b; i4++) {
            if (!mo36045b(i4, jElapsedRealtime)) {
                i3++;
            }
        }
        this.f43338i = this.f43337h.nextInt(i3);
        if (i3 != this.f43190b) {
            int i5 = 0;
            for (int i6 = 0; i6 < this.f43190b; i6++) {
                if (!mo36045b(i6, jElapsedRealtime)) {
                    int i7 = i5 + 1;
                    if (this.f43338i == i5) {
                        this.f43338i = i6;
                        return;
                    }
                    i5 = i7;
                }
            }
        }
    }
}
