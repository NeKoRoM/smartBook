package androidx.media3.extractor.flv;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.TrackOutput;

/* JADX INFO: loaded from: classes2.dex */
abstract class TagPayloadReader {

    /* JADX INFO: renamed from: a */
    protected final TrackOutput f44243a;

    /* JADX INFO: loaded from: classes.dex */
    public static final class UnsupportedFormatException extends ParserException {
        public UnsupportedFormatException(String str) {
            super(str, null, false, 1);
        }
    }

    protected TagPayloadReader(TrackOutput trackOutput) {
        this.f44243a = trackOutput;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m37444a(ParsableByteArray parsableByteArray, long j3) {
        return mo37421b(parsableByteArray) && mo37422c(parsableByteArray, j3);
    }

    /* JADX INFO: renamed from: b */
    protected abstract boolean mo37421b(ParsableByteArray parsableByteArray);

    /* JADX INFO: renamed from: c */
    protected abstract boolean mo37422c(ParsableByteArray parsableByteArray, long j3);
}
