package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.chunk.MediaChunkIterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class FixedTrackSelection extends BaseTrackSelection {

    /* JADX INFO: renamed from: h */
    private final int f79367h;

    /* JADX INFO: renamed from: i */
    private final Object f79368i;

    public FixedTrackSelection(TrackGroup trackGroup, int i3, int i4) {
        this(trackGroup, i3, i4, 0, null);
    }

    public FixedTrackSelection(TrackGroup trackGroup, int i3, int i4, int i5, Object obj) {
        super(trackGroup, new int[]{i3}, i4);
        this.f79367h = i5;
        this.f79368i = obj;
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    public int getSelectedIndex() {
        return 0;
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    public Object getSelectionData() {
        return this.f79368i;
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    public int getSelectionReason() {
        return this.f79367h;
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    /* JADX INFO: renamed from: h */
    public void mo70470h(long j3, long j4, long j5, List list, MediaChunkIterator[] mediaChunkIteratorArr) {
    }
}
