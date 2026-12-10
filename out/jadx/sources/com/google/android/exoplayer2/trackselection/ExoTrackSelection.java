package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.chunk.Chunk;
import com.google.android.exoplayer2.source.chunk.MediaChunkIterator;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.util.Log;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public interface ExoTrackSelection extends TrackSelection {

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Definition {

        /* JADX INFO: renamed from: a */
        public final TrackGroup f79364a;

        /* JADX INFO: renamed from: b */
        public final int[] f79365b;

        /* JADX INFO: renamed from: c */
        public final int f79366c;

        public Definition(TrackGroup trackGroup, int... iArr) {
            this(trackGroup, iArr, 0);
        }

        public Definition(TrackGroup trackGroup, int[] iArr, int i3) {
            if (iArr.length == 0) {
                Log.m73737d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
            }
            this.f79364a = trackGroup;
            this.f79365b = iArr;
            this.f79366c = i3;
        }
    }

    public interface Factory {
        /* JADX INFO: renamed from: a */
        ExoTrackSelection[] mo70471a(Definition[] definitionArr, BandwidthMeter bandwidthMeter, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline);
    }

    /* JADX INFO: renamed from: a */
    long mo70845a();

    /* JADX INFO: renamed from: b */
    boolean mo70846b(int i3, long j3);

    /* JADX INFO: renamed from: c */
    boolean mo70847c(int i3, long j3);

    /* JADX INFO: renamed from: d */
    void mo70848d();

    void disable();

    /* JADX INFO: renamed from: e */
    void mo70849e();

    void enable();

    int evaluateQueueSize(long j3, List list);

    /* JADX INFO: renamed from: f */
    void mo70850f(boolean z2);

    /* JADX INFO: renamed from: g */
    boolean mo70851g(long j3, Chunk chunk, List list);

    Format getSelectedFormat();

    int getSelectedIndex();

    int getSelectedIndexInTrackGroup();

    Object getSelectionData();

    int getSelectionReason();

    /* JADX INFO: renamed from: h */
    void mo70470h(long j3, long j4, long j5, List list, MediaChunkIterator[] mediaChunkIteratorArr);

    void onPlaybackSpeed(float f3);
}
