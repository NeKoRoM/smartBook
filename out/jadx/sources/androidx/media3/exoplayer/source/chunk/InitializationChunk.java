package androidx.media3.exoplayer.source.chunk;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.DataSourceUtil;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.StatsDataSource;
import androidx.media3.extractor.DefaultExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes6.dex */
@UnstableApi
public final class InitializationChunk extends Chunk {

    /* JADX INFO: renamed from: j */
    private final ChunkExtractor f43046j;

    /* JADX INFO: renamed from: k */
    private ChunkExtractor.TrackOutputProvider f43047k;

    /* JADX INFO: renamed from: l */
    private long f43048l;

    /* JADX INFO: renamed from: m */
    private volatile boolean f43049m;

    @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
    public void cancelLoad() {
        this.f43049m = true;
    }

    /* JADX INFO: renamed from: e */
    public void m36357e(ChunkExtractor.TrackOutputProvider trackOutputProvider) {
        this.f43047k = trackOutputProvider;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
    public void load() {
        if (this.f43048l == 0) {
            this.f43046j.mo36323b(this.f43047k, C16907C.TIME_UNSET, C16907C.TIME_UNSET);
        }
        try {
            DataSpec dataSpecM33127e = this.f43003b.m33127e(this.f43048l);
            StatsDataSource statsDataSource = this.f43010i;
            DefaultExtractorInput defaultExtractorInput = new DefaultExtractorInput(statsDataSource, dataSpecM33127e.f40080g, statsDataSource.mo33106b(dataSpecM33127e));
            while (!this.f43049m && this.f43046j.mo36322a(defaultExtractorInput)) {
                try {
                } catch (Throwable th) {
                    this.f43048l = defaultExtractorInput.getPosition() - this.f43003b.f40080g;
                    throw th;
                }
            }
            this.f43048l = defaultExtractorInput.getPosition() - this.f43003b.f40080g;
            DataSourceUtil.m33122a(this.f43010i);
        } catch (Throwable th2) {
            DataSourceUtil.m33122a(this.f43010i);
            throw th2;
        }
    }
}
