package androidx.media3.exoplayer.hls.offline;

import android.net.Uri;
import androidx.media3.common.MediaItem;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.UriUtil;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.cache.CacheDataSource;
import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;
import androidx.media3.exoplayer.hls.playlist.HlsMultivariantPlaylist;
import androidx.media3.exoplayer.hls.playlist.HlsPlaylist;
import androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser;
import androidx.media3.exoplayer.offline.SegmentDownloader;
import androidx.media3.exoplayer.upstream.ParsingLoadable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes13.dex */
@UnstableApi
public final class HlsDownloader extends SegmentDownloader<HlsPlaylist> {
    public HlsDownloader(MediaItem mediaItem, CacheDataSource.Factory factory, Executor executor) {
        this(mediaItem, new HlsPlaylistParser(), factory, executor, 20000L);
    }

    public HlsDownloader(MediaItem mediaItem, ParsingLoadable.Parser parser, CacheDataSource.Factory factory, Executor executor, long j3) {
        super(mediaItem, parser, factory, executor, j3);
    }

    /* JADX INFO: renamed from: l */
    private void m35253l(List list, List list2) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            list2.add(SegmentDownloader.m35781f((Uri) list.get(i3)));
        }
    }

    /* JADX INFO: renamed from: m */
    private void m35254m(HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist.Segment segment, HashSet hashSet, ArrayList arrayList) {
        String str = hlsMediaPlaylist.f42016a;
        long j3 = hlsMediaPlaylist.f41957h + segment.f41983g;
        String str2 = segment.f41985i;
        if (str2 != null) {
            Uri uriM32922e = UriUtil.m32922e(str, str2);
            if (hashSet.add(uriM32922e)) {
                arrayList.add(new SegmentDownloader.Segment(j3, SegmentDownloader.m35781f(uriM32922e)));
            }
        }
        arrayList.add(new SegmentDownloader.Segment(j3, new DataSpec(UriUtil.m32922e(str, segment.f41979b), segment.f41987k, segment.f41988l)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.offline.SegmentDownloader
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public List mo35255h(DataSource dataSource, HlsPlaylist hlsPlaylist, boolean z2) throws IOException {
        ArrayList<DataSpec> arrayList = new ArrayList();
        if (hlsPlaylist instanceof HlsMultivariantPlaylist) {
            m35253l(((HlsMultivariantPlaylist) hlsPlaylist).f41996d, arrayList);
        } else {
            arrayList.add(SegmentDownloader.m35781f(Uri.parse(hlsPlaylist.f42016a)));
        }
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = new HashSet();
        for (DataSpec dataSpec : arrayList) {
            arrayList2.add(new SegmentDownloader.Segment(0L, dataSpec));
            try {
                HlsMediaPlaylist hlsMediaPlaylist = (HlsMediaPlaylist) m35786g(dataSource, dataSpec, z2);
                List list = hlsMediaPlaylist.f41967r;
                HlsMediaPlaylist.Segment segment = null;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    HlsMediaPlaylist.Segment segment2 = (HlsMediaPlaylist.Segment) list.get(i3);
                    HlsMediaPlaylist.Segment segment3 = segment2.f41980c;
                    if (segment3 != null && segment3 != segment) {
                        m35254m(hlsMediaPlaylist, segment3, hashSet, arrayList2);
                        segment = segment3;
                    }
                    m35254m(hlsMediaPlaylist, segment2, hashSet, arrayList2);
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
