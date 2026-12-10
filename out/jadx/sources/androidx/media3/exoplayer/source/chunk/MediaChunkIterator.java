package androidx.media3.exoplayer.source.chunk;

import androidx.media3.common.util.UnstableApi;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes11.dex */
@UnstableApi
public interface MediaChunkIterator {

    /* JADX INFO: renamed from: a */
    public static final MediaChunkIterator f43051a = new MediaChunkIterator() { // from class: androidx.media3.exoplayer.source.chunk.MediaChunkIterator.1
        @Override // androidx.media3.exoplayer.source.chunk.MediaChunkIterator
        /* JADX INFO: renamed from: a */
        public long mo35097a() {
            throw new NoSuchElementException();
        }

        @Override // androidx.media3.exoplayer.source.chunk.MediaChunkIterator
        /* JADX INFO: renamed from: b */
        public long mo35098b() {
            throw new NoSuchElementException();
        }

        @Override // androidx.media3.exoplayer.source.chunk.MediaChunkIterator
        public boolean next() {
            return false;
        }
    };

    /* JADX INFO: renamed from: a */
    long mo35097a();

    /* JADX INFO: renamed from: b */
    long mo35098b();

    boolean next();
}
