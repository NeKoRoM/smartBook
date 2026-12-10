package com.google.android.exoplayer2.source.hls;

import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.util.Assertions;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
final class HlsSampleStream implements SampleStream {

    /* JADX INFO: renamed from: b */
    private final int f77919b;

    /* JADX INFO: renamed from: c */
    private final HlsSampleStreamWrapper f77920c;

    /* JADX INFO: renamed from: d */
    private int f77921d = -1;

    public HlsSampleStream(HlsSampleStreamWrapper hlsSampleStreamWrapper, int i3) {
        this.f77920c = hlsSampleStreamWrapper;
        this.f77919b = i3;
    }

    /* JADX INFO: renamed from: c */
    private boolean m71589c() {
        int i3 = this.f77921d;
        return (i3 == -1 || i3 == -3 || i3 == -2) ? false : true;
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* JADX INFO: renamed from: a */
    public int mo70681a(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i3) {
        if (this.f77921d == -3) {
            decoderInputBuffer.m69042a(4);
            return -4;
        }
        if (m71589c()) {
            return this.f77920c.m71629R(this.f77921d, formatHolder, decoderInputBuffer, i3);
        }
        return -3;
    }

    /* JADX INFO: renamed from: b */
    public void m71590b() {
        Assertions.m73582a(this.f77921d == -1);
        this.f77921d = this.f77920c.m71639i(this.f77919b);
    }

    /* JADX INFO: renamed from: d */
    public void m71591d() {
        if (this.f77921d != -1) {
            this.f77920c.m71638c0(this.f77919b);
            this.f77921d = -1;
        }
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    public boolean isReady() {
        return this.f77921d == -3 || (m71589c() && this.f77920c.m71618A(this.f77921d));
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    public void maybeThrowError() throws SampleQueueMappingException {
        int i3 = this.f77921d;
        if (i3 == -2) {
            throw new SampleQueueMappingException(this.f77920c.getTrackGroups().m71037b(this.f77919b).m71032c(0).f73597n);
        }
        if (i3 == -1) {
            this.f77920c.m71620E();
        } else if (i3 != -3) {
            this.f77920c.m71621G(i3);
        }
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    public int skipData(long j3) {
        if (m71589c()) {
            return this.f77920c.m71637b0(this.f77921d, j3);
        }
        return 0;
    }
}
