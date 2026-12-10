package com.google.android.exoplayer2.source.dash.offline;

import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.offline.DownloadException;
import com.google.android.exoplayer2.offline.SegmentDownloader;
import com.google.android.exoplayer2.source.dash.BaseUrlExclusionList;
import com.google.android.exoplayer2.source.dash.DashSegmentIndex;
import com.google.android.exoplayer2.source.dash.DashUtil;
import com.google.android.exoplayer2.source.dash.DashWrappingSegmentIndex;
import com.google.android.exoplayer2.source.dash.manifest.AdaptationSet;
import com.google.android.exoplayer2.source.dash.manifest.BaseUrl;
import com.google.android.exoplayer2.source.dash.manifest.DashManifest;
import com.google.android.exoplayer2.source.dash.manifest.DashManifestParser;
import com.google.android.exoplayer2.source.dash.manifest.Period;
import com.google.android.exoplayer2.source.dash.manifest.RangedUri;
import com.google.android.exoplayer2.source.dash.manifest.Representation;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.upstream.cache.CacheDataSource;
import com.google.android.exoplayer2.util.RunnableFutureTask;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableMap;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class DashDownloader extends SegmentDownloader<DashManifest> {

    /* JADX INFO: renamed from: l */
    private final BaseUrlExclusionList f77769l;

    public DashDownloader(MediaItem mediaItem, ParsingLoadable.Parser parser, CacheDataSource.Factory factory, Executor executor, long j3) {
        super(mediaItem, parser, factory, executor, j3);
        this.f77769l = new BaseUrlExclusionList();
    }

    public DashDownloader(MediaItem mediaItem, CacheDataSource.Factory factory, Executor executor) {
        this(mediaItem, new DashManifestParser(), factory, executor, 20000L);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00b8 A[SYNTHETIC] */
    /* JADX INFO: renamed from: l */
    private void m71494l(DataSource dataSource, AdaptationSet adaptationSet, long j3, long j4, boolean z2, ArrayList arrayList) throws IOException {
        for (int i3 = 0; i3 < adaptationSet.f77669c.size(); i3++) {
            Representation representation = (Representation) adaptationSet.f77669c.get(i3);
            try {
                try {
                    DashSegmentIndex dashSegmentIndexM71496n = m71496n(dataSource, adaptationSet.f77668b, representation, z2);
                    if (dashSegmentIndexM71496n != null) {
                        long jMo71327e = dashSegmentIndexM71496n.mo71327e(j4);
                        if (jMo71327e == -1) {
                            throw new DownloadException("Unbounded segment index");
                        }
                        String str = ((BaseUrl) Util.m74036j(this.f77769l.m71244j(representation.f77728c))).f77673a;
                        RangedUri rangedUriM71477m = representation.m71477m();
                        if (rangedUriM71477m != null) {
                            arrayList.add(m71495m(representation, str, j3, rangedUriM71477m));
                        }
                        RangedUri rangedUriMo71476l = representation.mo71476l();
                        if (rangedUriMo71476l != null) {
                            arrayList.add(m71495m(representation, str, j3, rangedUriMo71476l));
                        }
                        long jMo71328f = dashSegmentIndexM71496n.mo71328f();
                        long j5 = (jMo71328f + jMo71327e) - 1;
                        for (long j6 = jMo71328f; j6 <= j5; j6++) {
                            arrayList.add(m71495m(representation, str, j3 + dashSegmentIndexM71496n.getTimeUs(j6), dashSegmentIndexM71496n.mo71329g(j6)));
                        }
                    } else {
                        try {
                            throw new DownloadException("Missing segment index");
                        } catch (IOException e3) {
                            e = e3;
                            if (z2) {
                                throw e;
                            }
                        }
                    }
                } catch (IOException e4) {
                    e = e4;
                    if (z2) {
                        throw e;
                    }
                }
            } catch (IOException e5) {
                e = e5;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    private SegmentDownloader.Segment m71495m(Representation representation, String str, long j3, RangedUri rangedUri) {
        return new SegmentDownloader.Segment(j3, DashUtil.m71332a(representation, str, rangedUri, 0, ImmutableMap.m80234p()));
    }

    /* JADX INFO: renamed from: n */
    private DashSegmentIndex m71496n(final DataSource dataSource, final int i3, final Representation representation, boolean z2) {
        DashSegmentIndex dashSegmentIndexMo71475k = representation.mo71475k();
        if (dashSegmentIndexMo71475k != null) {
            return dashSegmentIndexMo71475k;
        }
        ChunkIndex chunkIndex = (ChunkIndex) m70585e(new RunnableFutureTask<ChunkIndex, IOException>() { // from class: com.google.android.exoplayer2.source.dash.offline.DashDownloader.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.exoplayer2.util.RunnableFutureTask
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public ChunkIndex mo70576d() {
                return DashUtil.m71333b(dataSource, i3, representation);
            }
        }, z2);
        if (chunkIndex == null) {
            return null;
        }
        return new DashWrappingSegmentIndex(chunkIndex, representation.f77729d);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.offline.SegmentDownloader
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public List mo70587h(DataSource dataSource, DashManifest dashManifest, boolean z2) throws IOException {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < dashManifest.m71391d(); i3++) {
            Period periodM71390c = dashManifest.m71390c(i3);
            long jM73960B0 = Util.m73960B0(periodM71390c.f77713b);
            long jM71393f = dashManifest.m71393f(i3);
            int i4 = 0;
            for (List list = periodM71390c.f77714c; i4 < list.size(); list = list) {
                m71494l(dataSource, (AdaptationSet) list.get(i4), jM73960B0, jM71393f, z2, arrayList);
                i4++;
            }
        }
        return arrayList;
    }
}
