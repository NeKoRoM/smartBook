package com.google.android.exoplayer2.source.dash;

import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.source.dash.manifest.RangedUri;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public final class DashWrappingSegmentIndex implements DashSegmentIndex {

    /* JADX INFO: renamed from: a */
    private final ChunkIndex f77606a;

    /* JADX INFO: renamed from: b */
    private final long f77607b;

    public DashWrappingSegmentIndex(ChunkIndex chunkIndex, long j3) {
        this.f77606a = chunkIndex;
        this.f77607b = j3;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* JADX INFO: renamed from: a */
    public long mo71323a(long j3, long j4) {
        return this.f77606a.f75249d[(int) j3];
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* JADX INFO: renamed from: b */
    public long mo71324b(long j3, long j4) {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* JADX INFO: renamed from: c */
    public long mo71325c(long j3, long j4) {
        return C16907C.TIME_UNSET;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* JADX INFO: renamed from: d */
    public long mo71326d(long j3, long j4) {
        return this.f77606a.m69307b(j3 + this.f77607b);
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* JADX INFO: renamed from: e */
    public long mo71327e(long j3) {
        return this.f77606a.f75246a;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* JADX INFO: renamed from: f */
    public long mo71328f() {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* JADX INFO: renamed from: g */
    public RangedUri mo71329g(long j3) {
        ChunkIndex chunkIndex = this.f77606a;
        int i3 = (int) j3;
        return new RangedUri(null, chunkIndex.f75248c[i3], chunkIndex.f75247b[i3]);
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    public long getTimeUs(long j3) {
        return this.f77606a.f75250e[(int) j3] - this.f77607b;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* JADX INFO: renamed from: h */
    public boolean mo71330h() {
        return true;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* JADX INFO: renamed from: i */
    public long mo71331i(long j3, long j4) {
        return this.f77606a.f75246a;
    }
}
