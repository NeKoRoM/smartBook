package com.google.android.exoplayer2.source.chunk;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public interface MediaChunkIterator {

    /* JADX INFO: renamed from: a */
    public static final MediaChunkIterator f77491a = new MediaChunkIterator() { // from class: com.google.android.exoplayer2.source.chunk.MediaChunkIterator.1
        @Override // com.google.android.exoplayer2.source.chunk.MediaChunkIterator
        /* JADX INFO: renamed from: a */
        public long mo71225a() {
            throw new NoSuchElementException();
        }

        @Override // com.google.android.exoplayer2.source.chunk.MediaChunkIterator
        /* JADX INFO: renamed from: b */
        public long mo71226b() {
            throw new NoSuchElementException();
        }

        @Override // com.google.android.exoplayer2.source.chunk.MediaChunkIterator
        public boolean next() {
            return false;
        }
    };

    /* JADX INFO: renamed from: a */
    long mo71225a();

    /* JADX INFO: renamed from: b */
    long mo71226b();

    boolean next();
}
