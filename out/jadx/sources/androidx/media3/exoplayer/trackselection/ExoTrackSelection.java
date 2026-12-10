package androidx.media3.exoplayer.trackselection;

import androidx.media3.common.Format;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.chunk.Chunk;
import androidx.media3.exoplayer.source.chunk.MediaChunkIterator;
import androidx.media3.exoplayer.upstream.BandwidthMeter;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@UnstableApi
public interface ExoTrackSelection extends TrackSelection {

    /* JADX INFO: loaded from: classes14.dex */
    public static final class Definition {

        /* JADX INFO: renamed from: a */
        public final TrackGroup f43324a;

        /* JADX INFO: renamed from: b */
        public final int[] f43325b;

        /* JADX INFO: renamed from: c */
        public final int f43326c;

        public Definition(TrackGroup trackGroup, int... iArr) {
            this(trackGroup, iArr, 0);
        }

        public Definition(TrackGroup trackGroup, int[] iArr, int i3) {
            if (iArr.length == 0) {
                Log.m32762d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
            }
            this.f43324a = trackGroup;
            this.f43325b = iArr;
            this.f43326c = i3;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface Factory {
        /* JADX INFO: renamed from: a */
        ExoTrackSelection[] mo35670a(Definition[] definitionArr, BandwidthMeter bandwidthMeter, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline);
    }

    /* JADX INFO: renamed from: a */
    long mo36044a();

    /* JADX INFO: renamed from: b */
    boolean mo36045b(int i3, long j3);

    /* JADX INFO: renamed from: c */
    boolean mo36046c(int i3, long j3);

    /* JADX INFO: renamed from: d */
    void mo36047d();

    void disable();

    /* JADX INFO: renamed from: e */
    void mo36048e();

    void enable();

    int evaluateQueueSize(long j3, List list);

    /* JADX INFO: renamed from: f */
    void mo36049f(boolean z2);

    /* JADX INFO: renamed from: g */
    boolean mo36050g(long j3, Chunk chunk, List list);

    Format getSelectedFormat();

    int getSelectedIndex();

    int getSelectedIndexInTrackGroup();

    Object getSelectionData();

    int getSelectionReason();

    /* JADX INFO: renamed from: h */
    void mo35099h(long j3, long j4, long j5, List list, MediaChunkIterator[] mediaChunkIteratorArr);

    void onPlaybackSpeed(float f3);
}
