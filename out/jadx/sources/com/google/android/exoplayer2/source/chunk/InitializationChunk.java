package com.google.android.exoplayer2.source.chunk;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.DefaultExtractorInput;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSourceUtil;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.StatsDataSource;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public final class InitializationChunk extends Chunk {

    /* JADX INFO: renamed from: j */
    private final ChunkExtractor f77486j;

    /* JADX INFO: renamed from: k */
    private ChunkExtractor.TrackOutputProvider f77487k;

    /* JADX INFO: renamed from: l */
    private long f77488l;

    /* JADX INFO: renamed from: m */
    private volatile boolean f77489m;

    public InitializationChunk(DataSource dataSource, DataSpec dataSpec, Format format, int i3, Object obj, ChunkExtractor chunkExtractor) {
        super(dataSource, dataSpec, 2, format, i3, obj, C16907C.TIME_UNSET, C16907C.TIME_UNSET);
        this.f77486j = chunkExtractor;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    public void cancelLoad() {
        this.f77489m = true;
    }

    /* JADX INFO: renamed from: e */
    public void m71224e(ChunkExtractor.TrackOutputProvider trackOutputProvider) {
        this.f77487k = trackOutputProvider;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    public void load() {
        if (this.f77488l == 0) {
            this.f77486j.mo71174b(this.f77487k, C16907C.TIME_UNSET, C16907C.TIME_UNSET);
        }
        try {
            DataSpec dataSpecM73292e = this.f77440b.m73292e(this.f77488l);
            StatsDataSource statsDataSource = this.f77447i;
            DefaultExtractorInput defaultExtractorInput = new DefaultExtractorInput(statsDataSource, dataSpecM73292e.f80041g, statsDataSource.mo70779b(dataSpecM73292e));
            while (!this.f77489m && this.f77486j.mo71173a(defaultExtractorInput)) {
                try {
                } catch (Throwable th) {
                    this.f77488l = defaultExtractorInput.getPosition() - this.f77440b.f80041g;
                    throw th;
                }
            }
            this.f77488l = defaultExtractorInput.getPosition() - this.f77440b.f80041g;
            DataSourceUtil.m73287a(this.f77447i);
        } catch (Throwable th2) {
            DataSourceUtil.m73287a(this.f77447i);
            throw th2;
        }
    }
}
