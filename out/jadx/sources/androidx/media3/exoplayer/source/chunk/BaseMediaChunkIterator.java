package androidx.media3.exoplayer.source.chunk;

import androidx.media3.common.util.UnstableApi;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
@UnstableApi
public abstract class BaseMediaChunkIterator implements MediaChunkIterator {

    /* JADX INFO: renamed from: b */
    private final long f42979b;

    /* JADX INFO: renamed from: c */
    private final long f42980c;

    /* JADX INFO: renamed from: d */
    private long f42981d;

    public BaseMediaChunkIterator(long j3, long j4) {
        this.f42979b = j3;
        this.f42980c = j4;
        m36319f();
    }

    /* JADX INFO: renamed from: c */
    protected final void m36316c() {
        long j3 = this.f42981d;
        if (j3 < this.f42979b || j3 > this.f42980c) {
            throw new NoSuchElementException();
        }
    }

    /* JADX INFO: renamed from: d */
    protected final long m36317d() {
        return this.f42981d;
    }

    /* JADX INFO: renamed from: e */
    public boolean m36318e() {
        return this.f42981d > this.f42980c;
    }

    /* JADX INFO: renamed from: f */
    public void m36319f() {
        this.f42981d = this.f42979b - 1;
    }

    @Override // androidx.media3.exoplayer.source.chunk.MediaChunkIterator
    public boolean next() {
        this.f42981d++;
        return !m36318e();
    }
}
