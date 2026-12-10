package com.google.android.exoplayer2.source.hls.offline;

import android.net.Uri;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.offline.SegmentDownloader;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsMultivariantPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.upstream.cache.CacheDataSource;
import com.google.android.exoplayer2.util.UriUtil;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public final class HlsDownloader extends SegmentDownloader<HlsPlaylist> {
    public HlsDownloader(MediaItem mediaItem, ParsingLoadable.Parser parser, CacheDataSource.Factory factory, Executor executor, long j3) {
        super(mediaItem, parser, factory, executor, j3);
    }

    public HlsDownloader(MediaItem mediaItem, CacheDataSource.Factory factory, Executor executor) {
        this(mediaItem, new HlsPlaylistParser(), factory, executor, 20000L);
    }

    /* JADX INFO: renamed from: l */
    private void m71659l(List list, List list2) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            list2.add(SegmentDownloader.m70581f((Uri) list.get(i3)));
        }
    }

    /* JADX INFO: renamed from: m */
    private void m71660m(HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist.Segment segment, HashSet hashSet, ArrayList arrayList) {
        String str = hlsMediaPlaylist.f78114a;
        long j3 = hlsMediaPlaylist.f78055h + segment.f78081g;
        String str2 = segment.f78083i;
        if (str2 != null) {
            Uri uriM73956e = UriUtil.m73956e(str, str2);
            if (hashSet.add(uriM73956e)) {
                arrayList.add(new SegmentDownloader.Segment(j3, SegmentDownloader.m70581f(uriM73956e)));
            }
        }
        arrayList.add(new SegmentDownloader.Segment(j3, new DataSpec(UriUtil.m73956e(str, segment.f78077b), segment.f78085k, segment.f78086l)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.offline.SegmentDownloader
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public List mo70587h(DataSource dataSource, HlsPlaylist hlsPlaylist, boolean z2) throws IOException {
        ArrayList<DataSpec> arrayList = new ArrayList();
        if (hlsPlaylist instanceof HlsMultivariantPlaylist) {
            m71659l(((HlsMultivariantPlaylist) hlsPlaylist).f78094d, arrayList);
        } else {
            arrayList.add(SegmentDownloader.m70581f(Uri.parse(hlsPlaylist.f78114a)));
        }
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = new HashSet();
        for (DataSpec dataSpec : arrayList) {
            arrayList2.add(new SegmentDownloader.Segment(0L, dataSpec));
            try {
                HlsMediaPlaylist hlsMediaPlaylist = (HlsMediaPlaylist) m70586g(dataSource, dataSpec, z2);
                List list = hlsMediaPlaylist.f78065r;
                HlsMediaPlaylist.Segment segment = null;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    HlsMediaPlaylist.Segment segment2 = (HlsMediaPlaylist.Segment) list.get(i3);
                    HlsMediaPlaylist.Segment segment3 = segment2.f78078c;
                    if (segment3 != null && segment3 != segment) {
                        m71660m(hlsMediaPlaylist, segment3, hashSet, arrayList2);
                        segment = segment3;
                    }
                    m71660m(hlsMediaPlaylist, segment2, hashSet, arrayList2);
                }
            } catch (IOException e3) {
                if (!z2) {
                    throw e3;
                }
            }
        }
        return arrayList2;
    }
}
