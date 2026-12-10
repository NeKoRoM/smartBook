package com.google.android.exoplayer2.source.hls;

import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsMultivariantPlaylist;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class HlsManifest {

    /* JADX INFO: renamed from: a */
    public final HlsMultivariantPlaylist f77830a;

    /* JADX INFO: renamed from: b */
    public final HlsMediaPlaylist f77831b;

    HlsManifest(HlsMultivariantPlaylist hlsMultivariantPlaylist, HlsMediaPlaylist hlsMediaPlaylist) {
        this.f77830a = hlsMultivariantPlaylist;
        this.f77831b = hlsMediaPlaylist;
    }
}
