package com.google.android.exoplayer2.extractor.mp3;

import com.google.android.exoplayer2.extractor.SeekMap;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
interface Seeker extends SeekMap {

    /* JADX INFO: loaded from: classes9.dex */
    public static class UnseekableSeeker extends SeekMap.Unseekable implements Seeker {
        public UnseekableSeeker() {
            super(C16907C.TIME_UNSET);
        }

        @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
        /* JADX INFO: renamed from: a */
        public long mo69580a() {
            return -1L;
        }

        @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
        public long getTimeUs(long j3) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: a */
    long mo69580a();

    long getTimeUs(long j3);
}
