package androidx.media3.exoplayer.source.chunk;

import androidx.media3.common.Format;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.DataSourceUtil;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.extractor.TrackOutput;

/* JADX INFO: loaded from: classes12.dex */
@UnstableApi
public final class SingleSampleMediaChunk extends BaseMediaChunk {

    /* JADX INFO: renamed from: o */
    private final int f43062o;

    /* JADX INFO: renamed from: p */
    private final Format f43063p;

    /* JADX INFO: renamed from: q */
    private long f43064q;

    /* JADX INFO: renamed from: r */
    private boolean f43065r;

    @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
    public void cancelLoad() {
    }

    @Override // androidx.media3.exoplayer.source.chunk.MediaChunk
    /* JADX INFO: renamed from: f */
    public boolean mo35110f() {
        return this.f43065r;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
    public void load() {
        BaseMediaChunkOutput baseMediaChunkOutputM36314h = m36314h();
        baseMediaChunkOutputM36314h.m36321b(0L);
        TrackOutput trackOutputTrack = baseMediaChunkOutputM36314h.track(0, this.f43062o);
        trackOutputTrack.mo35223d(this.f43063p);
        try {
            long jMo33106b = this.f43010i.mo33106b(this.f43003b.m33127e(this.f43064q));
            if (jMo33106b != -1) {
                jMo33106b += this.f43064q;
            }
            DefaultExtractorInput defaultExtractorInput = new DefaultExtractorInput(this.f43010i, this.f43064q, jMo33106b);
            for (int iMo35224e = 0; iMo35224e != -1; iMo35224e = trackOutputTrack.mo35224e(defaultExtractorInput, Integer.MAX_VALUE, true)) {
                this.f43064q += (long) iMo35224e;
            }
            trackOutputTrack.mo35225f(this.f43008g, 1, (int) this.f43064q, 0, null);
            DataSourceUtil.m33122a(this.f43010i);
            this.f43065r = true;
        } catch (Throwable th) {
            DataSourceUtil.m33122a(this.f43010i);
            throw th;
        }
    }
}
