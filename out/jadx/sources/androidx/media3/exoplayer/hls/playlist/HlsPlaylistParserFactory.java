package androidx.media3.exoplayer.hls.playlist;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.upstream.ParsingLoadable;

/* JADX INFO: loaded from: classes12.dex */
@UnstableApi
public interface HlsPlaylistParserFactory {
    /* JADX INFO: renamed from: a */
    ParsingLoadable.Parser mo35257a();

    /* JADX INFO: renamed from: b */
    ParsingLoadable.Parser mo35258b(HlsMultivariantPlaylist hlsMultivariantPlaylist, HlsMediaPlaylist hlsMediaPlaylist);
}
