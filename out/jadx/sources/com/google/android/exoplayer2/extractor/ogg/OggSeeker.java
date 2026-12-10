package com.google.android.exoplayer2.extractor.ogg;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.SeekMap;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
interface OggSeeker {
    /* JADX INFO: renamed from: a */
    long mo69782a(ExtractorInput extractorInput);

    SeekMap createSeekMap();

    void startSeek(long j3);
}
