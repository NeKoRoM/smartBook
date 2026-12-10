package com.google.android.exoplayer2.source.chunk;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.DefaultExtractorInput;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSourceUtil;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.StatsDataSource;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public class ContainerMediaChunk extends BaseMediaChunk {

    /* JADX INFO: renamed from: o */
    private final int f77478o;

    /* JADX INFO: renamed from: p */
    private final long f77479p;

    /* JADX INFO: renamed from: q */
    private final ChunkExtractor f77480q;

    /* JADX INFO: renamed from: r */
    private long f77481r;

    /* JADX INFO: renamed from: s */
    private volatile boolean f77482s;

    /* JADX INFO: renamed from: t */
    private boolean f77483t;

    public ContainerMediaChunk(DataSource dataSource, DataSpec dataSpec, Format format, int i3, Object obj, long j3, long j4, long j5, long j6, long j7, int i4, long j8, ChunkExtractor chunkExtractor) {
        super(dataSource, dataSpec, format, i3, obj, j3, j4, j5, j6, j7);
        this.f77478o = i4;
        this.f77479p = j8;
        this.f77480q = chunkExtractor;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    public final void cancelLoad() {
        this.f77482s = true;
    }

    @Override // com.google.android.exoplayer2.source.chunk.MediaChunk
    /* JADX INFO: renamed from: e */
    public long mo71218e() {
        return this.f77490j + ((long) this.f77478o);
    }

    @Override // com.google.android.exoplayer2.source.chunk.MediaChunk
    /* JADX INFO: renamed from: f */
    public boolean mo71219f() {
        return this.f77483t;
    }

    /* JADX INFO: renamed from: j */
    protected ChunkExtractor.TrackOutputProvider m71220j(BaseMediaChunkOutput baseMediaChunkOutput) {
        return baseMediaChunkOutput;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    public final void load() {
        if (this.f77481r == 0) {
            BaseMediaChunkOutput baseMediaChunkOutputM71163h = m71163h();
            baseMediaChunkOutputM71163h.m71170b(this.f77479p);
            ChunkExtractor chunkExtractor = this.f77480q;
            ChunkExtractor.TrackOutputProvider trackOutputProviderM71220j = m71220j(baseMediaChunkOutputM71163h);
            long j3 = this.f77412k;
            long j4 = j3 == C16907C.TIME_UNSET ? -9223372036854775807L : j3 - this.f77479p;
            long j5 = this.f77413l;
            chunkExtractor.mo71174b(trackOutputProviderM71220j, j4, j5 == C16907C.TIME_UNSET ? -9223372036854775807L : j5 - this.f77479p);
        }
        try {
            DataSpec dataSpecM73292e = this.f77440b.m73292e(this.f77481r);
            StatsDataSource statsDataSource = this.f77447i;
            DefaultExtractorInput defaultExtractorInput = new DefaultExtractorInput(statsDataSource, dataSpecM73292e.f80041g, statsDataSource.mo70779b(dataSpecM73292e));
            do {
                try {
                    if (this.f77482s) {
                        break;
                    }
                } catch (Throwable th) {
                    this.f77481r = defaultExtractorInput.getPosition() - this.f77440b.f80041g;
                    throw th;
                }
            } while (this.f77480q.mo71173a(defaultExtractorInput));
            this.f77481r = defaultExtractorInput.getPosition() - this.f77440b.f80041g;
            DataSourceUtil.m73287a(this.f77447i);
            this.f77483t = !this.f77482s;
        } catch (Throwable th2) {
            DataSourceUtil.m73287a(this.f77447i);
            throw th2;
        }
    }
}
