package com.google.android.exoplayer2.source.chunk;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.DefaultExtractorInput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSourceUtil;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public final class SingleSampleMediaChunk extends BaseMediaChunk {

    /* JADX INFO: renamed from: o */
    private final int f77502o;

    /* JADX INFO: renamed from: p */
    private final Format f77503p;

    /* JADX INFO: renamed from: q */
    private long f77504q;

    /* JADX INFO: renamed from: r */
    private boolean f77505r;

    public SingleSampleMediaChunk(DataSource dataSource, DataSpec dataSpec, Format format, int i3, Object obj, long j3, long j4, long j5, int i4, Format format2) {
        super(dataSource, dataSpec, format, i3, obj, j3, j4, C16907C.TIME_UNSET, C16907C.TIME_UNSET, j5);
        this.f77502o = i4;
        this.f77503p = format2;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    public void cancelLoad() {
    }

    @Override // com.google.android.exoplayer2.source.chunk.MediaChunk
    /* JADX INFO: renamed from: f */
    public boolean mo71219f() {
        return this.f77505r;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    public void load() {
        BaseMediaChunkOutput baseMediaChunkOutputM71163h = m71163h();
        baseMediaChunkOutputM71163h.m71170b(0L);
        TrackOutput trackOutputTrack = baseMediaChunkOutputM71163h.track(0, this.f77502o);
        trackOutputTrack.mo69332d(this.f77503p);
        try {
            long jMo70779b = this.f77447i.mo70779b(this.f77440b.m73292e(this.f77504q));
            if (jMo70779b != -1) {
                jMo70779b += this.f77504q;
            }
            DefaultExtractorInput defaultExtractorInput = new DefaultExtractorInput(this.f77447i, this.f77504q, jMo70779b);
            for (int iMo69330b = 0; iMo69330b != -1; iMo69330b = trackOutputTrack.mo69330b(defaultExtractorInput, Integer.MAX_VALUE, true)) {
                this.f77504q += (long) iMo69330b;
            }
            trackOutputTrack.mo69333e(this.f77445g, 1, (int) this.f77504q, 0, null);
            DataSourceUtil.m73287a(this.f77447i);
            this.f77505r = true;
        } catch (Throwable th) {
            DataSourceUtil.m73287a(this.f77447i);
            throw th;
        }
    }
}
