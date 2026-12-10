package androidx.media3.exoplayer.hls.playlist;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.offline.FilteringManifestParser;
import androidx.media3.exoplayer.upstream.ParsingLoadable;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
@UnstableApi
public final class FilteringHlsPlaylistParserFactory implements HlsPlaylistParserFactory {

    /* JADX INFO: renamed from: a */
    private final HlsPlaylistParserFactory f41951a;

    /* JADX INFO: renamed from: b */
    private final List f41952b;

    public FilteringHlsPlaylistParserFactory(HlsPlaylistParserFactory hlsPlaylistParserFactory, List list) {
        this.f41951a = hlsPlaylistParserFactory;
        this.f41952b = list;
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistParserFactory
    /* JADX INFO: renamed from: a */
    public ParsingLoadable.Parser mo35257a() {
        return new FilteringManifestParser(this.f41951a.mo35257a(), this.f41952b);
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistParserFactory
    /* JADX INFO: renamed from: b */
    public ParsingLoadable.Parser mo35258b(HlsMultivariantPlaylist hlsMultivariantPlaylist, HlsMediaPlaylist hlsMediaPlaylist) {
        return new FilteringManifestParser(this.f41951a.mo35258b(hlsMultivariantPlaylist, hlsMediaPlaylist), this.f41952b);
    }
}
