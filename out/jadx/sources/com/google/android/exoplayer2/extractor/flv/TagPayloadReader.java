package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
abstract class TagPayloadReader {

    /* JADX INFO: renamed from: a */
    protected final TrackOutput f75464a;

    /* JADX INFO: loaded from: classes11.dex */
    public static final class UnsupportedFormatException extends ParserException {
        public UnsupportedFormatException(String str) {
            super(str, null, false, 1);
        }
    }

    protected TagPayloadReader(TrackOutput trackOutput) {
        this.f75464a = trackOutput;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m69496a(ParsableByteArray parsableByteArray, long j3) {
        return mo69473b(parsableByteArray) && mo69474c(parsableByteArray, j3);
    }

    /* JADX INFO: renamed from: b */
    protected abstract boolean mo69473b(ParsableByteArray parsableByteArray);

    /* JADX INFO: renamed from: c */
    protected abstract boolean mo69474c(ParsableByteArray parsableByteArray, long j3);
}
