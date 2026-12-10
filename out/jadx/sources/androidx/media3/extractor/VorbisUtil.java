package androidx.media3.extractor;

import android.util.Base64;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.metadata.flac.PictureFrame;
import androidx.media3.extractor.metadata.vorbis.VorbisComment;
import com.google.common.collect.ImmutableList;
import com.json.C14170v8;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
@UnstableApi
public final class VorbisUtil {

    /* JADX INFO: loaded from: classes.dex */
    public static final class CommentHeader {

        /* JADX INFO: renamed from: a */
        public final String f44116a;

        /* JADX INFO: renamed from: b */
        public final String[] f44117b;

        /* JADX INFO: renamed from: c */
        public final int f44118c;

        public CommentHeader(String str, String[] strArr, int i3) {
            this.f44116a = str;
            this.f44117b = strArr;
            this.f44118c = i3;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static final class Mode {

        /* JADX INFO: renamed from: a */
        public final boolean f44119a;

        /* JADX INFO: renamed from: b */
        public final int f44120b;

        /* JADX INFO: renamed from: c */
        public final int f44121c;

        /* JADX INFO: renamed from: d */
        public final int f44122d;

        public Mode(boolean z2, int i3, int i4, int i5) {
            this.f44119a = z2;
            this.f44120b = i3;
            this.f44121c = i4;
            this.f44122d = i5;
        }
    }

    public static final class VorbisIdHeader {

        /* JADX INFO: renamed from: a */
        public final int f44123a;

        /* JADX INFO: renamed from: b */
        public final int f44124b;

        /* JADX INFO: renamed from: c */
        public final int f44125c;

        /* JADX INFO: renamed from: d */
        public final int f44126d;

        /* JADX INFO: renamed from: e */
        public final int f44127e;

        /* JADX INFO: renamed from: f */
        public final int f44128f;

        /* JADX INFO: renamed from: g */
        public final int f44129g;

        /* JADX INFO: renamed from: h */
        public final int f44130h;

        /* JADX INFO: renamed from: i */
        public final boolean f44131i;

        /* JADX INFO: renamed from: j */
        public final byte[] f44132j;

        public VorbisIdHeader(int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, boolean z2, byte[] bArr) {
            this.f44123a = i3;
            this.f44124b = i4;
            this.f44125c = i5;
            this.f44126d = i6;
            this.f44127e = i7;
            this.f44128f = i8;
            this.f44129g = i9;
            this.f44130h = i10;
            this.f44131i = z2;
            this.f44132j = bArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int[] m37333a(int i3) {
        if (i3 == 3) {
            return new int[]{0, 2, 1};
        }
        if (i3 == 5) {
            return new int[]{0, 2, 1, 3, 4};
        }
        if (i3 == 6) {
            return new int[]{0, 2, 1, 5, 3, 4};
        }
        if (i3 == 7) {
            return new int[]{0, 2, 1, 6, 5, 3, 4};
        }
        if (i3 != 8) {
            return null;
        }
        return new int[]{0, 2, 1, 7, 5, 6, 3, 4};
    }

    /* JADX INFO: renamed from: b */
    public static int m37334b(int i3) {
        int i4 = 0;
        while (i3 > 0) {
            i4++;
            i3 >>>= 1;
        }
        return i4;
    }

    /* JADX INFO: renamed from: c */
    private static long m37335c(long j3, long j4) {
        return (long) Math.floor(Math.pow(j3, 1.0d / j4));
    }

    /* JADX INFO: renamed from: d */
    public static Metadata m37336d(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            String str = (String) list.get(i3);
            String[] strArrM32980b1 = Util.m32980b1(str, C14170v8.i.f104242b);
            if (strArrM32980b1.length != 2) {
                Log.m32767i("VorbisUtil", "Failed to parse Vorbis comment: " + str);
            } else if (strArrM32980b1[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(PictureFrame.m37476a(new ParsableByteArray(Base64.decode(strArrM32980b1[1], 0))));
                } catch (RuntimeException e3) {
                    Log.m32768j("VorbisUtil", "Failed to parse vorbis picture", e3);
                }
            } else {
                arrayList.add(new VorbisComment(strArrM32980b1[0], strArrM32980b1[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    /* JADX INFO: renamed from: e */
    public static ImmutableList m37337e(byte[] bArr) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(bArr);
        parsableByteArray.m32853V(1);
        int i3 = 0;
        while (parsableByteArray.m32854a() > 0 && parsableByteArray.m32861j() == 255) {
            i3 += 255;
            parsableByteArray.m32853V(1);
        }
        int iM32839H = i3 + parsableByteArray.m32839H();
        int i4 = 0;
        while (parsableByteArray.m32854a() > 0 && parsableByteArray.m32861j() == 255) {
            i4 += 255;
            parsableByteArray.m32853V(1);
        }
        int iM32839H2 = i4 + parsableByteArray.m32839H();
        byte[] bArr2 = new byte[iM32839H];
        int iM32858f = parsableByteArray.m32858f();
        System.arraycopy(bArr, iM32858f, bArr2, 0, iM32839H);
        int i5 = iM32858f + iM32839H + iM32839H2;
        int length = bArr.length - i5;
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArr, i5, bArr3, 0, length);
        return ImmutableList.m80195B(bArr2, bArr3);
    }

    /* JADX INFO: renamed from: f */
    private static void m37338f(VorbisBitArray vorbisBitArray) throws ParserException {
        int iM37331d = vorbisBitArray.m37331d(6) + 1;
        for (int i3 = 0; i3 < iM37331d; i3++) {
            int iM37331d2 = vorbisBitArray.m37331d(16);
            if (iM37331d2 == 0) {
                vorbisBitArray.m37332e(8);
                vorbisBitArray.m37332e(16);
                vorbisBitArray.m37332e(16);
                vorbisBitArray.m37332e(6);
                vorbisBitArray.m37332e(8);
                int iM37331d3 = vorbisBitArray.m37331d(4) + 1;
                for (int i4 = 0; i4 < iM37331d3; i4++) {
                    vorbisBitArray.m37332e(8);
                }
            } else {
                if (iM37331d2 != 1) {
                    throw ParserException.m32133a("floor type greater than 1 not decodable: " + iM37331d2, null);
                }
                int iM37331d4 = vorbisBitArray.m37331d(5);
                int[] iArr = new int[iM37331d4];
                int i5 = -1;
                for (int i6 = 0; i6 < iM37331d4; i6++) {
                    int iM37331d5 = vorbisBitArray.m37331d(4);
                    iArr[i6] = iM37331d5;
                    if (iM37331d5 > i5) {
                        i5 = iM37331d5;
                    }
                }
                int i7 = i5 + 1;
                int[] iArr2 = new int[i7];
                for (int i8 = 0; i8 < i7; i8++) {
                    iArr2[i8] = vorbisBitArray.m37331d(3) + 1;
                    int iM37331d6 = vorbisBitArray.m37331d(2);
                    if (iM37331d6 > 0) {
                        vorbisBitArray.m37332e(8);
                    }
                    for (int i9 = 0; i9 < (1 << iM37331d6); i9++) {
                        vorbisBitArray.m37332e(8);
                    }
                }
                vorbisBitArray.m37332e(2);
                int iM37331d7 = vorbisBitArray.m37331d(4);
                int i10 = 0;
                int i11 = 0;
                for (int i12 = 0; i12 < iM37331d4; i12++) {
                    i10 += iArr2[iArr[i12]];
                    while (i11 < i10) {
                        vorbisBitArray.m37332e(iM37331d7);
                        i11++;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private static void m37339g(int i3, VorbisBitArray vorbisBitArray) throws ParserException {
        int iM37331d = vorbisBitArray.m37331d(6) + 1;
        for (int i4 = 0; i4 < iM37331d; i4++) {
            int iM37331d2 = vorbisBitArray.m37331d(16);
            if (iM37331d2 != 0) {
                Log.m32761c("VorbisUtil", "mapping type other than 0 not supported: " + iM37331d2);
            } else {
                int iM37331d3 = vorbisBitArray.m37330c() ? vorbisBitArray.m37331d(4) + 1 : 1;
                if (vorbisBitArray.m37330c()) {
                    int iM37331d4 = vorbisBitArray.m37331d(8) + 1;
                    for (int i5 = 0; i5 < iM37331d4; i5++) {
                        int i6 = i3 - 1;
                        vorbisBitArray.m37332e(m37334b(i6));
                        vorbisBitArray.m37332e(m37334b(i6));
                    }
                }
                if (vorbisBitArray.m37331d(2) != 0) {
                    throw ParserException.m32133a("to reserved bits must be zero after mapping coupling steps", null);
                }
                if (iM37331d3 > 1) {
                    for (int i7 = 0; i7 < i3; i7++) {
                        vorbisBitArray.m37332e(4);
                    }
                }
                for (int i8 = 0; i8 < iM37331d3; i8++) {
                    vorbisBitArray.m37332e(8);
                    vorbisBitArray.m37332e(8);
                    vorbisBitArray.m37332e(8);
                }
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private static Mode[] m37340h(VorbisBitArray vorbisBitArray) {
        int iM37331d = vorbisBitArray.m37331d(6) + 1;
        Mode[] modeArr = new Mode[iM37331d];
        for (int i3 = 0; i3 < iM37331d; i3++) {
            modeArr[i3] = new Mode(vorbisBitArray.m37330c(), vorbisBitArray.m37331d(16), vorbisBitArray.m37331d(16), vorbisBitArray.m37331d(8));
        }
        return modeArr;
    }

    /* JADX INFO: renamed from: i */
    private static void m37341i(VorbisBitArray vorbisBitArray) throws ParserException {
        int iM37331d = vorbisBitArray.m37331d(6) + 1;
        for (int i3 = 0; i3 < iM37331d; i3++) {
            if (vorbisBitArray.m37331d(16) > 2) {
                throw ParserException.m32133a("residueType greater than 2 is not decodable", null);
            }
            vorbisBitArray.m37332e(24);
            vorbisBitArray.m37332e(24);
            vorbisBitArray.m37332e(24);
            int iM37331d2 = vorbisBitArray.m37331d(6) + 1;
            vorbisBitArray.m37332e(8);
            int[] iArr = new int[iM37331d2];
            for (int i4 = 0; i4 < iM37331d2; i4++) {
                iArr[i4] = ((vorbisBitArray.m37330c() ? vorbisBitArray.m37331d(5) : 0) * 8) + vorbisBitArray.m37331d(3);
            }
            for (int i5 = 0; i5 < iM37331d2; i5++) {
                for (int i6 = 0; i6 < 8; i6++) {
                    if ((iArr[i5] & (1 << i6)) != 0) {
                        vorbisBitArray.m37332e(8);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static CommentHeader m37342j(ParsableByteArray parsableByteArray) {
        return m37343k(parsableByteArray, true, true);
    }

    /* JADX INFO: renamed from: k */
    public static CommentHeader m37343k(ParsableByteArray parsableByteArray, boolean z2, boolean z3) throws ParserException {
        if (z2) {
            m37347o(3, parsableByteArray, false);
        }
        String strM32836E = parsableByteArray.m32836E((int) parsableByteArray.m32874x());
        int length = strM32836E.length();
        long jM32874x = parsableByteArray.m32874x();
        String[] strArr = new String[(int) jM32874x];
        int length2 = length + 15;
        for (int i3 = 0; i3 < jM32874x; i3++) {
            String strM32836E2 = parsableByteArray.m32836E((int) parsableByteArray.m32874x());
            strArr[i3] = strM32836E2;
            length2 = length2 + 4 + strM32836E2.length();
        }
        if (z3 && (parsableByteArray.m32839H() & 1) == 0) {
            throw ParserException.m32133a("framing bit expected to be set", null);
        }
        return new CommentHeader(strM32836E, strArr, length2 + 1);
    }

    /* JADX INFO: renamed from: l */
    public static VorbisIdHeader m37344l(ParsableByteArray parsableByteArray) throws ParserException {
        m37347o(1, parsableByteArray, false);
        int iM32875y = parsableByteArray.m32875y();
        int iM32839H = parsableByteArray.m32839H();
        int iM32875y2 = parsableByteArray.m32875y();
        int iM32871u = parsableByteArray.m32871u();
        if (iM32871u <= 0) {
            iM32871u = -1;
        }
        int iM32871u2 = parsableByteArray.m32871u();
        if (iM32871u2 <= 0) {
            iM32871u2 = -1;
        }
        int iM32871u3 = parsableByteArray.m32871u();
        if (iM32871u3 <= 0) {
            iM32871u3 = -1;
        }
        int iM32839H2 = parsableByteArray.m32839H();
        return new VorbisIdHeader(iM32875y, iM32839H, iM32875y2, iM32871u, iM32871u2, iM32871u3, (int) Math.pow(2.0d, iM32839H2 & 15), (int) Math.pow(2.0d, (iM32839H2 & PsExtractor.VIDEO_STREAM_MASK) >> 4), (parsableByteArray.m32839H() & 1) > 0, Arrays.copyOf(parsableByteArray.m32857e(), parsableByteArray.m32859g()));
    }

    /* JADX INFO: renamed from: m */
    public static Mode[] m37345m(ParsableByteArray parsableByteArray, int i3) throws ParserException {
        m37347o(5, parsableByteArray, false);
        int iM32839H = parsableByteArray.m32839H() + 1;
        VorbisBitArray vorbisBitArray = new VorbisBitArray(parsableByteArray.m32857e());
        vorbisBitArray.m37332e(parsableByteArray.m32858f() * 8);
        for (int i4 = 0; i4 < iM32839H; i4++) {
            m37346n(vorbisBitArray);
        }
        int iM37331d = vorbisBitArray.m37331d(6) + 1;
        for (int i5 = 0; i5 < iM37331d; i5++) {
            if (vorbisBitArray.m37331d(16) != 0) {
                throw ParserException.m32133a("placeholder of time domain transforms not zeroed out", null);
            }
        }
        m37338f(vorbisBitArray);
        m37341i(vorbisBitArray);
        m37339g(i3, vorbisBitArray);
        Mode[] modeArrM37340h = m37340h(vorbisBitArray);
        if (vorbisBitArray.m37330c()) {
            return modeArrM37340h;
        }
        throw ParserException.m32133a("framing bit after modes not set as expected", null);
    }

    /* JADX INFO: renamed from: n */
    private static void m37346n(VorbisBitArray vorbisBitArray) throws ParserException {
        long jM37335c;
        if (vorbisBitArray.m37331d(24) != 5653314) {
            throw ParserException.m32133a("expected code book to start with [0x56, 0x43, 0x42] at " + vorbisBitArray.m37329b(), null);
        }
        int iM37331d = vorbisBitArray.m37331d(16);
        int iM37331d2 = vorbisBitArray.m37331d(24);
        int iM37331d3 = 0;
        if (vorbisBitArray.m37330c()) {
            vorbisBitArray.m37332e(5);
            while (iM37331d3 < iM37331d2) {
                iM37331d3 += vorbisBitArray.m37331d(m37334b(iM37331d2 - iM37331d3));
            }
        } else {
            boolean zM37330c = vorbisBitArray.m37330c();
            while (iM37331d3 < iM37331d2) {
                if (!zM37330c) {
                    vorbisBitArray.m37332e(5);
                } else if (vorbisBitArray.m37330c()) {
                    vorbisBitArray.m37332e(5);
                }
                iM37331d3++;
            }
        }
        int iM37331d4 = vorbisBitArray.m37331d(4);
        if (iM37331d4 > 2) {
            throw ParserException.m32133a("lookup type greater than 2 not decodable: " + iM37331d4, null);
        }
        if (iM37331d4 == 1 || iM37331d4 == 2) {
            vorbisBitArray.m37332e(32);
            vorbisBitArray.m37332e(32);
            int iM37331d5 = vorbisBitArray.m37331d(4) + 1;
            vorbisBitArray.m37332e(1);
            if (iM37331d4 == 1) {
                jM37335c = iM37331d != 0 ? m37335c(iM37331d2, iM37331d) : 0L;
            } else {
                jM37335c = ((long) iM37331d) * ((long) iM37331d2);
            }
            vorbisBitArray.m37332e((int) (jM37335c * ((long) iM37331d5)));
        }
    }

    /* JADX INFO: renamed from: o */
    public static boolean m37347o(int i3, ParsableByteArray parsableByteArray, boolean z2) throws ParserException {
        if (parsableByteArray.m32854a() < 7) {
            if (z2) {
                return false;
            }
            throw ParserException.m32133a("too short header: " + parsableByteArray.m32854a(), null);
        }
        if (parsableByteArray.m32839H() != i3) {
            if (z2) {
                return false;
            }
            throw ParserException.m32133a("expected header type " + Integer.toHexString(i3), null);
        }
        if (parsableByteArray.m32839H() == 118 && parsableByteArray.m32839H() == 111 && parsableByteArray.m32839H() == 114 && parsableByteArray.m32839H() == 98 && parsableByteArray.m32839H() == 105 && parsableByteArray.m32839H() == 115) {
            return true;
        }
        if (z2) {
            return false;
        }
        throw ParserException.m32133a("expected characters 'vorbis'", null);
    }
}
