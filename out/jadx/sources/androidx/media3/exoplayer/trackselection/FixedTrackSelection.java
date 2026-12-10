package androidx.media3.exoplayer.trackselection;

import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.source.chunk.MediaChunkIterator;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
@UnstableApi
public final class FixedTrackSelection extends BaseTrackSelection {

    /* JADX INFO: renamed from: h */
    private final int f43327h;

    /* JADX INFO: renamed from: i */
    private final Object f43328i;

    public FixedTrackSelection(TrackGroup trackGroup, int i3, int i4) {
        this(trackGroup, i3, i4, 0, null);
    }

    public FixedTrackSelection(TrackGroup trackGroup, int i3, int i4, int i5, Object obj) {
        super(trackGroup, new int[]{i3}, i4);
        this.f43327h = i5;
        this.f43328i = obj;
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public int getSelectedIndex() {
        return 0;
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public Object getSelectionData() {
        return this.f43328i;
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public int getSelectionReason() {
        return this.f43327h;
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    /* JADX INFO: renamed from: h */
    public void mo35099h(long j3, long j4, long j5, List list, MediaChunkIterator[] mediaChunkIteratorArr) {
    }
}
