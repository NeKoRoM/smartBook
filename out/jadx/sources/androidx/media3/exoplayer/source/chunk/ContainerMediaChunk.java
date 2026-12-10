package androidx.media3.exoplayer.source.chunk;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.DataSourceUtil;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.StatsDataSource;
import androidx.media3.extractor.DefaultExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes11.dex */
@UnstableApi
public class ContainerMediaChunk extends BaseMediaChunk {

    /* JADX INFO: renamed from: o */
    private final long f43039o;

    /* JADX INFO: renamed from: p */
    private final ChunkExtractor f43040p;

    /* JADX INFO: renamed from: q */
    private long f43041q;

    /* JADX INFO: renamed from: r */
    private volatile boolean f43042r;

    /* JADX INFO: renamed from: s */
    private boolean f43043s;

    @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
    public final void cancelLoad() {
        this.f43042r = true;
    }

    @Override // androidx.media3.exoplayer.source.chunk.MediaChunk
    /* JADX INFO: renamed from: f */
    public boolean mo35110f() {
        return this.f43043s;
    }

    /* JADX INFO: renamed from: j */
    protected ChunkExtractor.TrackOutputProvider m36354j(BaseMediaChunkOutput baseMediaChunkOutput) {
        return baseMediaChunkOutput;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
    public final void load() {
        if (this.f43041q == 0) {
            BaseMediaChunkOutput baseMediaChunkOutputM36314h = m36314h();
            baseMediaChunkOutputM36314h.m36321b(this.f43039o);
            ChunkExtractor chunkExtractor = this.f43040p;
            ChunkExtractor.TrackOutputProvider trackOutputProviderM36354j = m36354j(baseMediaChunkOutputM36314h);
            long j3 = this.f42975k;
            long j4 = j3 == C16907C.TIME_UNSET ? -9223372036854775807L : j3 - this.f43039o;
            long j5 = this.f42976l;
            chunkExtractor.mo36323b(trackOutputProviderM36354j, j4, j5 == C16907C.TIME_UNSET ? -9223372036854775807L : j5 - this.f43039o);
        }
        try {
            DataSpec dataSpecM33127e = this.f43003b.m33127e(this.f43041q);
            StatsDataSource statsDataSource = this.f43010i;
            DefaultExtractorInput defaultExtractorInput = new DefaultExtractorInput(statsDataSource, dataSpecM33127e.f40080g, statsDataSource.mo33106b(dataSpecM33127e));
            do {
                try {
                    if (this.f43042r) {
                        break;
                    }
                } catch (Throwable th) {
                    this.f43041q = defaultExtractorInput.getPosition() - this.f43003b.f40080g;
                    throw th;
                }
            } while (this.f43040p.mo36322a(defaultExtractorInput));
            this.f43041q = defaultExtractorInput.getPosition() - this.f43003b.f40080g;
            DataSourceUtil.m33122a(this.f43010i);
            this.f43043s = !this.f43042r;
        } catch (Throwable th2) {
            DataSourceUtil.m33122a(this.f43010i);
            throw th2;
        }
    }
}
