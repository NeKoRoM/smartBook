package com.google.android.exoplayer2.source.hls.playlist;

import com.google.android.exoplayer2.offline.FilteringManifestParser;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public final class FilteringHlsPlaylistParserFactory implements HlsPlaylistParserFactory {

    /* JADX INFO: renamed from: a */
    private final HlsPlaylistParserFactory f78049a;

    /* JADX INFO: renamed from: b */
    private final List f78050b;

    public FilteringHlsPlaylistParserFactory(HlsPlaylistParserFactory hlsPlaylistParserFactory, List list) {
        this.f78049a = hlsPlaylistParserFactory;
        this.f78050b = list;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParserFactory
    /* JADX INFO: renamed from: a */
    public ParsingLoadable.Parser mo71662a() {
        return new FilteringManifestParser(this.f78049a.mo71662a(), this.f78050b);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParserFactory
    /* JADX INFO: renamed from: b */
    public ParsingLoadable.Parser mo71663b(HlsMultivariantPlaylist hlsMultivariantPlaylist, HlsMediaPlaylist hlsMediaPlaylist) {
        return new FilteringManifestParser(this.f78049a.mo71663b(hlsMultivariantPlaylist, hlsMediaPlaylist), this.f78050b);
    }
}
