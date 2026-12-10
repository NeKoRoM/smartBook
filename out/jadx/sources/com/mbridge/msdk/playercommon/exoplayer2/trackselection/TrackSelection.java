package com.mbridge.msdk.playercommon.exoplayer2.trackselection;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroup;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.MediaChunk;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public interface TrackSelection {

    public interface Factory {
        TrackSelection createTrackSelection(TrackGroup trackGroup, int... iArr);
    }

    boolean blacklist(int i3, long j3);

    void disable();

    void enable();

    int evaluateQueueSize(long j3, List<? extends MediaChunk> list);

    Format getFormat(int i3);

    int getIndexInTrackGroup(int i3);

    Format getSelectedFormat();

    int getSelectedIndex();

    int getSelectedIndexInTrackGroup();

    @Nullable
    Object getSelectionData();

    int getSelectionReason();

    TrackGroup getTrackGroup();

    int indexOf(int i3);

    int indexOf(Format format);

    int length();

    void onPlaybackSpeed(float f3);

    void updateSelectedTrack(long j3, long j4, long j5);
}
