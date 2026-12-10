package androidx.media3.extractor.ogg;

import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.SeekMap;

/* JADX INFO: loaded from: classes.dex */
interface OggSeeker {
    /* JADX INFO: renamed from: a */
    long mo37847a(ExtractorInput extractorInput);

    SeekMap createSeekMap();

    void startSeek(long j3);
}
