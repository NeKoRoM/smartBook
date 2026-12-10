package androidx.media3.extractor;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.UnstableApi;
import java.io.EOFException;

/* JADX INFO: loaded from: classes6.dex */
@UnstableApi
public final class ExtractorUtil {
    /* JADX INFO: renamed from: a */
    public static void m37255a(boolean z2, String str) throws ParserException {
        if (!z2) {
            throw ParserException.m32133a(str, null);
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m37256b(ExtractorInput extractorInput, byte[] bArr, int i3, int i4, boolean z2) throws EOFException {
        try {
            return extractorInput.peekFully(bArr, i3, i4, z2);
        } catch (EOFException e3) {
            if (z2) {
                return false;
            }
            throw e3;
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m37257c(ExtractorInput extractorInput, byte[] bArr, int i3, int i4) {
        int i5 = 0;
        while (i5 < i4) {
            int iMo37236a = extractorInput.mo37236a(bArr, i3 + i5, i4 - i5);
            if (iMo37236a == -1) {
                break;
            }
            i5 += iMo37236a;
        }
        return i5;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m37258d(ExtractorInput extractorInput, byte[] bArr, int i3, int i4) {
        try {
            extractorInput.readFully(bArr, i3, i4);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m37259e(ExtractorInput extractorInput, int i3) {
        try {
            extractorInput.skipFully(i3);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
