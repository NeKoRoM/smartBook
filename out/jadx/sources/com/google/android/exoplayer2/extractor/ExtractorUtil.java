package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.ParserException;
import java.io.EOFException;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class ExtractorUtil {
    /* JADX INFO: renamed from: a */
    public static void m69338a(boolean z2, String str) throws ParserException {
        if (!z2) {
            throw ParserException.m67974a(str, null);
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m69339b(ExtractorInput extractorInput, byte[] bArr, int i3, int i4, boolean z2) throws EOFException {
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
    public static int m69340c(ExtractorInput extractorInput, byte[] bArr, int i3, int i4) {
        int i5 = 0;
        while (i5 < i4) {
            int iMo69317a = extractorInput.mo69317a(bArr, i3 + i5, i4 - i5);
            if (iMo69317a == -1) {
                break;
            }
            i5 += iMo69317a;
        }
        return i5;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m69341d(ExtractorInput extractorInput, byte[] bArr, int i3, int i4) {
        try {
            extractorInput.readFully(bArr, i3, i4);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m69342e(ExtractorInput extractorInput, int i3) {
        try {
            extractorInput.skipFully(i3);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
