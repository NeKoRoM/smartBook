package com.google.android.exoplayer2.source.smoothstreaming.offline;

import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.offline.SegmentDownloader;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifest;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.upstream.cache.CacheDataSource;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public final class SsDownloader extends SegmentDownloader<SsManifest> {
    public SsDownloader(MediaItem mediaItem, ParsingLoadable.Parser parser, CacheDataSource.Factory factory, Executor executor, long j3) {
        super(mediaItem, parser, factory, executor, j3);
    }

    public SsDownloader(MediaItem mediaItem, CacheDataSource.Factory factory, Executor executor) {
        this(mediaItem.m67649b().m67664j(Util.m73961C(((MediaItem.LocalConfiguration) Assertions.m73586e(mediaItem.f73661c)).f73758b)).m67655a(), new SsManifestParser(), factory, executor, 20000L);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.offline.SegmentDownloader
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public List mo70587h(DataSource dataSource, SsManifest ssManifest, boolean z2) {
        ArrayList arrayList = new ArrayList();
        for (SsManifest.StreamElement streamElement : ssManifest.f78683f) {
            for (int i3 = 0; i3 < streamElement.f78698j.length; i3++) {
                for (int i4 = 0; i4 < streamElement.f78699k; i4++) {
                    arrayList.add(new SegmentDownloader.Segment(streamElement.m72178e(i4), new DataSpec(streamElement.m72174a(i3, i4))));
                }
            }
        }
        return arrayList;
    }
}
