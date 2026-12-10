package com.google.android.exoplayer2.source.rtsp.reader;

import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* JADX INFO: loaded from: classes10.dex */
public interface RtpPayloadReader {

    /* JADX INFO: loaded from: classes9.dex */
    public interface Factory {
    }

    /* JADX INFO: renamed from: a */
    void mo72122a(ExtractorOutput extractorOutput, int i3);

    /* JADX INFO: renamed from: b */
    void mo72123b(long j3, int i3);

    /* JADX INFO: renamed from: c */
    void mo72124c(ParsableByteArray parsableByteArray, long j3, int i3, boolean z2);

    void seek(long j3, long j4);
}
