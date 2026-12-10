package androidx.media3.extractor.mp3;

import androidx.media3.extractor.SeekMap;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes7.dex */
interface Seeker extends SeekMap {

    /* JADX INFO: loaded from: classes8.dex */
    public static class UnseekableSeeker extends SeekMap.Unseekable implements Seeker {
        public UnseekableSeeker() {
            super(C16907C.TIME_UNSET);
        }

        @Override // androidx.media3.extractor.mp3.Seeker
        /* JADX INFO: renamed from: a */
        public long mo37645a() {
            return -1L;
        }

        @Override // androidx.media3.extractor.mp3.Seeker
        public long getTimeUs(long j3) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: a */
    long mo37645a();

    long getTimeUs(long j3);
}
