package androidx.media3.exoplayer.hls;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;
import androidx.media3.exoplayer.hls.playlist.HlsMultivariantPlaylist;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class HlsManifest {

    /* JADX INFO: renamed from: a */
    public final HlsMultivariantPlaylist f41733a;

    /* JADX INFO: renamed from: b */
    public final HlsMediaPlaylist f41734b;

    HlsManifest(HlsMultivariantPlaylist hlsMultivariantPlaylist, HlsMediaPlaylist hlsMediaPlaylist) {
        this.f41733a = hlsMultivariantPlaylist;
        this.f41734b = hlsMediaPlaylist;
    }
}
