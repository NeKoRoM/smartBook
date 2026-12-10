package com.google.android.exoplayer2.source.dash.manifest;

import com.google.android.exoplayer2.source.dash.DashSegmentIndex;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
final class SingleSegmentIndex implements DashSegmentIndex {

    /* JADX INFO: renamed from: a */
    private final RangedUri f77762a;

    public SingleSegmentIndex(RangedUri rangedUri) {
        this.f77762a = rangedUri;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* JADX INFO: renamed from: a */
    public long mo71323a(long j3, long j4) {
        return j4;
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
        return 0L;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* JADX INFO: renamed from: e */
    public long mo71327e(long j3) {
        return 1L;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* JADX INFO: renamed from: f */
    public long mo71328f() {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* JADX INFO: renamed from: g */
    public RangedUri mo71329g(long j3) {
        return this.f77762a;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    public long getTimeUs(long j3) {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* JADX INFO: renamed from: h */
    public boolean mo71330h() {
        return true;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
    /* JADX INFO: renamed from: i */
    public long mo71331i(long j3, long j4) {
        return 1L;
    }
}
