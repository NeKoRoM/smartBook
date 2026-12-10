package com.google.android.exoplayer2.source.smoothstreaming;

import com.google.android.exoplayer2.source.chunk.ChunkSource;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifest;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.CmcdConfiguration;
import com.google.android.exoplayer2.upstream.LoaderErrorThrower;
import com.google.android.exoplayer2.upstream.TransferListener;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public interface SsChunkSource extends ChunkSource {

    /* JADX INFO: loaded from: classes13.dex */
    public interface Factory {
        /* JADX INFO: renamed from: a */
        SsChunkSource mo72155a(LoaderErrorThrower loaderErrorThrower, SsManifest ssManifest, int i3, ExoTrackSelection exoTrackSelection, TransferListener transferListener, CmcdConfiguration cmcdConfiguration);
    }

    /* JADX INFO: renamed from: a */
    void mo72153a(ExoTrackSelection exoTrackSelection);

    /* JADX INFO: renamed from: e */
    void mo72154e(SsManifest ssManifest);
}
