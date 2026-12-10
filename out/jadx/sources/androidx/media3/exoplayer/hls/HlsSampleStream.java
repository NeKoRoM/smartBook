package androidx.media3.exoplayer.hls;

import androidx.media3.common.util.Assertions;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.source.SampleStream;

/* JADX INFO: loaded from: classes11.dex */
final class HlsSampleStream implements SampleStream {

    /* JADX INFO: renamed from: b */
    private final int f41821b;

    /* JADX INFO: renamed from: c */
    private final HlsSampleStreamWrapper f41822c;

    /* JADX INFO: renamed from: d */
    private int f41823d = -1;

    public HlsSampleStream(HlsSampleStreamWrapper hlsSampleStreamWrapper, int i3) {
        this.f41822c = hlsSampleStreamWrapper;
        this.f41821b = i3;
    }

    /* JADX INFO: renamed from: c */
    private boolean m35159c() {
        int i3 = this.f41823d;
        return (i3 == -1 || i3 == -3 || i3 == -2) ? false : true;
    }

    @Override // androidx.media3.exoplayer.source.SampleStream
    /* JADX INFO: renamed from: a */
    public int mo35160a(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i3) {
        if (this.f41823d == -3) {
            decoderInputBuffer.m33349a(4);
            return -4;
        }
        if (m35159c()) {
            return this.f41822c.m35200S(this.f41823d, formatHolder, decoderInputBuffer, i3);
        }
        return -3;
    }

    /* JADX INFO: renamed from: b */
    public void m35161b() {
        Assertions.m32640a(this.f41823d == -1);
        this.f41823d = this.f41822c.m35213k(this.f41821b);
    }

    /* JADX INFO: renamed from: d */
    public void m35162d() {
        if (this.f41823d != -1) {
            this.f41822c.m35211d0(this.f41821b);
            this.f41823d = -1;
        }
    }

    @Override // androidx.media3.exoplayer.source.SampleStream
    public boolean isReady() {
        return this.f41823d == -3 || (m35159c() && this.f41822c.m35189E(this.f41823d));
    }

    @Override // androidx.media3.exoplayer.source.SampleStream
    public void maybeThrowError() throws SampleQueueMappingException {
        int i3 = this.f41823d;
        if (i3 == -2) {
            throw new SampleQueueMappingException(this.f41822c.getTrackGroups().m36219b(this.f41821b).m32404c(0).f38947n);
        }
        if (i3 == -1) {
            this.f41822c.m35191I();
        } else if (i3 != -3) {
            this.f41822c.m35192J(i3);
        }
    }

    @Override // androidx.media3.exoplayer.source.SampleStream
    public int skipData(long j3) {
        if (m35159c()) {
            return this.f41822c.m35209c0(this.f41823d, j3);
        }
        return 0;
    }
}
