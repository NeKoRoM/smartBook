package com.google.android.exoplayer2.source.chunk;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public abstract class BaseMediaChunkIterator implements MediaChunkIterator {

    /* JADX INFO: renamed from: b */
    private final long f77416b;

    /* JADX INFO: renamed from: c */
    private final long f77417c;

    /* JADX INFO: renamed from: d */
    private long f77418d;

    public BaseMediaChunkIterator(long j3, long j4) {
        this.f77416b = j3;
        this.f77417c = j4;
        m71168f();
    }

    /* JADX INFO: renamed from: c */
    protected final void m71165c() {
        long j3 = this.f77418d;
        if (j3 < this.f77416b || j3 > this.f77417c) {
            throw new NoSuchElementException();
        }
    }

    /* JADX INFO: renamed from: d */
    protected final long m71166d() {
        return this.f77418d;
    }

    /* JADX INFO: renamed from: e */
    public boolean m71167e() {
        return this.f77418d > this.f77417c;
    }

    /* JADX INFO: renamed from: f */
    public void m71168f() {
        this.f77418d = this.f77416b - 1;
    }

    @Override // com.google.android.exoplayer2.source.chunk.MediaChunkIterator
    public boolean next() {
        this.f77418d++;
        return !m71167e();
    }
}
