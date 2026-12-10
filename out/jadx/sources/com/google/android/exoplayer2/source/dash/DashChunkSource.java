package com.google.android.exoplayer2.source.dash;

import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.source.chunk.ChunkSource;
import com.google.android.exoplayer2.source.dash.manifest.DashManifest;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.CmcdConfiguration;
import com.google.android.exoplayer2.upstream.LoaderErrorThrower;
import com.google.android.exoplayer2.upstream.TransferListener;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public interface DashChunkSource extends ChunkSource {

    public interface Factory {
        /* JADX INFO: renamed from: a */
        DashChunkSource mo71247a(LoaderErrorThrower loaderErrorThrower, DashManifest dashManifest, BaseUrlExclusionList baseUrlExclusionList, int i3, int[] iArr, ExoTrackSelection exoTrackSelection, int i4, long j3, boolean z2, List list, PlayerEmsgHandler.PlayerTrackEmsgHandler playerTrackEmsgHandler, TransferListener transferListener, PlayerId playerId, CmcdConfiguration cmcdConfiguration);
    }

    /* JADX INFO: renamed from: a */
    void mo71245a(ExoTrackSelection exoTrackSelection);

    /* JADX INFO: renamed from: g */
    void mo71246g(DashManifest dashManifest, int i3);
}
