package com.google.android.exoplayer2.extractor;

import android.util.Base64;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import com.google.android.exoplayer2.metadata.vorbis.VorbisComment;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.json.C14170v8;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class VorbisUtil {

    /* JADX INFO: loaded from: classes6.dex */
    public static final class CommentHeader {

        /* JADX INFO: renamed from: a */
        public final String f75338a;

        /* JADX INFO: renamed from: b */
        public final String[] f75339b;

        /* JADX INFO: renamed from: c */
        public final int f75340c;

        public CommentHeader(String str, String[] strArr, int i3) {
            this.f75338a = str;
            this.f75339b = strArr;
            this.f75340c = i3;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Mode {

        /* JADX INFO: renamed from: a */
        public final boolean f75341a;

        /* JADX INFO: renamed from: b */
        public final int f75342b;

        /* JADX INFO: renamed from: c */
        public final int f75343c;

        /* JADX INFO: renamed from: d */
        public final int f75344d;

        public Mode(boolean z2, int i3, int i4, int i5) {
            this.f75341a = z2;
            this.f75342b = i3;
            this.f75343c = i4;
            this.f75344d = i5;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static final class VorbisIdHeader {

        /* JADX INFO: renamed from: a */
        public final int f75345a;

        /* JADX INFO: renamed from: b */
        public final int f75346b;

        /* JADX INFO: renamed from: c */
        public final int f75347c;

        /* JADX INFO: renamed from: d */
        public final int f75348d;

        /* JADX INFO: renamed from: e */
        public final int f75349e;

        /* JADX INFO: renamed from: f */
        public final int f75350f;

        /* JADX INFO: renamed from: g */
        public final int f75351g;

        /* JADX INFO: renamed from: h */
        public final int f75352h;

        /* JADX INFO: renamed from: i */
        public final boolean f75353i;

        /* JADX INFO: renamed from: j */
        public final byte[] f75354j;

        public VorbisIdHeader(int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, boolean z2, byte[] bArr) {
            this.f75345a = i3;
            this.f75346b = i4;
            this.f75347c = i5;
            this.f75348d = i6;
            this.f75349e = i7;
            this.f75350f = i8;
            this.f75351g = i9;
            this.f75352h = i10;
            this.f75353i = z2;
            this.f75354j = bArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m69388a(int i3) {
        int i4 = 0;
        while (i3 > 0) {
            i4++;
            i3 >>>= 1;
        }
        return i4;
    }

    /* JADX INFO: renamed from: b */
    private static long m69389b(long j3, long j4) {
        return (long) Math.floor(Math.pow(j3, 1.0d / j4));
    }

    /* JADX INFO: renamed from: c */
    public static Metadata m69390c(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            String str = (String) list.get(i3);
            String[] strArrM74000V0 = Util.m74000V0(str, C14170v8.i.f104242b);
            if (strArrM74000V0.length != 2) {
                Log.m73742i("VorbisUtil", "Failed to parse Vorbis comment: " + str);
            } else if (strArrM74000V0[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(PictureFrame.m70296a(new ParsableByteArray(Base64.decode(strArrM74000V0[1], 0))));
                } catch (RuntimeException e3) {
                    Log.m73743j("VorbisUtil", "Failed to parse vorbis picture", e3);
                }
            } else {
                arrayList.add(new VorbisComment(strArrM74000V0[0], strArrM74000V0[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    /* JADX INFO: renamed from: d */
    private static void m69391d(VorbisBitArray vorbisBitArray) throws ParserException {
        int iM69386d = vorbisBitArray.m69386d(6) + 1;
        for (int i3 = 0; i3 < iM69386d; i3++) {
            int iM69386d2 = vorbisBitArray.m69386d(16);
            if (iM69386d2 == 0) {
                vorbisBitArray.m69387e(8);
                vorbisBitArray.m69387e(16);
                vorbisBitArray.m69387e(16);
                vorbisBitArray.m69387e(6);
                vorbisBitArray.m69387e(8);
                int iM69386d3 = vorbisBitArray.m69386d(4) + 1;
                for (int i4 = 0; i4 < iM69386d3; i4++) {
                    vorbisBitArray.m69387e(8);
                }
            } else {
                if (iM69386d2 != 1) {
                    throw ParserException.m67974a("floor type greater than 1 not decodable: " + iM69386d2, null);
                }
                int iM69386d4 = vorbisBitArray.m69386d(5);
                int[] iArr = new int[iM69386d4];
                int i5 = -1;
                for (int i6 = 0; i6 < iM69386d4; i6++) {
                    int iM69386d5 = vorbisBitArray.m69386d(4);
                    iArr[i6] = iM69386d5;
                    if (iM69386d5 > i5) {
                        i5 = iM69386d5;
                    }
                }
                int i7 = i5 + 1;
                int[] iArr2 = new int[i7];
                for (int i8 = 0; i8 < i7; i8++) {
                    iArr2[i8] = vorbisBitArray.m69386d(3) + 1;
                    int iM69386d6 = vorbisBitArray.m69386d(2);
                    if (iM69386d6 > 0) {
                        vorbisBitArray.m69387e(8);
                    }
                    for (int i9 = 0; i9 < (1 << iM69386d6); i9++) {
                        vorbisBitArray.m69387e(8);
                    }
                }
                vorbisBitArray.m69387e(2);
                int iM69386d7 = vorbisBitArray.m69386d(4);
                int i10 = 0;
                int i11 = 0;
                for (int i12 = 0; i12 < iM69386d4; i12++) {
                    i10 += iArr2[iArr[i12]];
                    while (i11 < i10) {
                        vorbisBitArray.m69387e(iM69386d7);
                        i11++;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m69392e(int i3, VorbisBitArray vorbisBitArray) throws ParserException {
        int iM69386d = vorbisBitArray.m69386d(6) + 1;
        for (int i4 = 0; i4 < iM69386d; i4++) {
            int iM69386d2 = vorbisBitArray.m69386d(16);
            if (iM69386d2 != 0) {
                Log.m73736c("VorbisUtil", "mapping type other than 0 not supported: " + iM69386d2);
            } else {
                int iM69386d3 = vorbisBitArray.m69385c() ? vorbisBitArray.m69386d(4) + 1 : 1;
                if (vorbisBitArray.m69385c()) {
                    int iM69386d4 = vorbisBitArray.m69386d(8) + 1;
                    for (int i5 = 0; i5 < iM69386d4; i5++) {
                        int i6 = i3 - 1;
                        vorbisBitArray.m69387e(m69388a(i6));
                        vorbisBitArray.m69387e(m69388a(i6));
                    }
                }
                if (vorbisBitArray.m69386d(2) != 0) {
                    throw ParserException.m67974a("to reserved bits must be zero after mapping coupling steps", null);
                }
                if (iM69386d3 > 1) {
                    for (int i7 = 0; i7 < i3; i7++) {
                        vorbisBitArray.m69387e(4);
                    }
                }
                for (int i8 = 0; i8 < iM69386d3; i8++) {
                    vorbisBitArray.m69387e(8);
                    vorbisBitArray.m69387e(8);
                    vorbisBitArray.m69387e(8);
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private static Mode[] m69393f(VorbisBitArray vorbisBitArray) {
        int iM69386d = vorbisBitArray.m69386d(6) + 1;
        Mode[] modeArr = new Mode[iM69386d];
        for (int i3 = 0; i3 < iM69386d; i3++) {
            modeArr[i3] = new Mode(vorbisBitArray.m69385c(), vorbisBitArray.m69386d(16), vorbisBitArray.m69386d(16), vorbisBitArray.m69386d(8));
        }
        return modeArr;
    }

    /* JADX INFO: renamed from: g */
    private static void m69394g(VorbisBitArray vorbisBitArray) throws ParserException {
        int iM69386d = vorbisBitArray.m69386d(6) + 1;
        for (int i3 = 0; i3 < iM69386d; i3++) {
            if (vorbisBitArray.m69386d(16) > 2) {
                throw ParserException.m67974a("residueType greater than 2 is not decodable", null);
            }
            vorbisBitArray.m69387e(24);
            vorbisBitArray.m69387e(24);
            vorbisBitArray.m69387e(24);
            int iM69386d2 = vorbisBitArray.m69386d(6) + 1;
            vorbisBitArray.m69387e(8);
            int[] iArr = new int[iM69386d2];
            for (int i4 = 0; i4 < iM69386d2; i4++) {
                iArr[i4] = ((vorbisBitArray.m69385c() ? vorbisBitArray.m69386d(5) : 0) * 8) + vorbisBitArray.m69386d(3);
            }
            for (int i5 = 0; i5 < iM69386d2; i5++) {
                for (int i6 = 0; i6 < 8; i6++) {
                    if ((iArr[i5] & (1 << i6)) != 0) {
                        vorbisBitArray.m69387e(8);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static CommentHeader m69395h(ParsableByteArray parsableByteArray) {
        return m69396i(parsableByteArray, true, true);
    }

    /* JADX INFO: renamed from: i */
    public static CommentHeader m69396i(ParsableByteArray parsableByteArray, boolean z2, boolean z3) throws ParserException {
        if (z2) {
            m69400m(3, parsableByteArray, false);
        }
        String strM73837E = parsableByteArray.m73837E((int) parsableByteArray.m73875x());
        int length = strM73837E.length();
        long jM73875x = parsableByteArray.m73875x();
        String[] strArr = new String[(int) jM73875x];
        int length2 = length + 15;
        for (int i3 = 0; i3 < jM73875x; i3++) {
            String strM73837E2 = parsableByteArray.m73837E((int) parsableByteArray.m73875x());
            strArr[i3] = strM73837E2;
            length2 = length2 + 4 + strM73837E2.length();
        }
        if (z3 && (parsableByteArray.m73840H() & 1) == 0) {
            throw ParserException.m67974a("framing bit expected to be set", null);
        }
        return new CommentHeader(strM73837E, strArr, length2 + 1);
    }

    /* JADX INFO: renamed from: j */
    public static VorbisIdHeader m69397j(ParsableByteArray parsableByteArray) throws ParserException {
        m69400m(1, parsableByteArray, false);
        int iM73876y = parsableByteArray.m73876y();
        int iM73840H = parsableByteArray.m73840H();
        int iM73876y2 = parsableByteArray.m73876y();
        int iM73872u = parsableByteArray.m73872u();
        if (iM73872u <= 0) {
            iM73872u = -1;
        }
        int iM73872u2 = parsableByteArray.m73872u();
        if (iM73872u2 <= 0) {
            iM73872u2 = -1;
        }
        int iM73872u3 = parsableByteArray.m73872u();
        if (iM73872u3 <= 0) {
            iM73872u3 = -1;
        }
        int iM73840H2 = parsableByteArray.m73840H();
        return new VorbisIdHeader(iM73876y, iM73840H, iM73876y2, iM73872u, iM73872u2, iM73872u3, (int) Math.pow(2.0d, iM73840H2 & 15), (int) Math.pow(2.0d, (iM73840H2 & PsExtractor.VIDEO_STREAM_MASK) >> 4), (parsableByteArray.m73840H() & 1) > 0, Arrays.copyOf(parsableByteArray.m73858e(), parsableByteArray.m73860g()));
    }

    /* JADX INFO: renamed from: k */
    public static Mode[] m69398k(ParsableByteArray parsableByteArray, int i3) throws ParserException {
        m69400m(5, parsableByteArray, false);
        int iM73840H = parsableByteArray.m73840H() + 1;
        VorbisBitArray vorbisBitArray = new VorbisBitArray(parsableByteArray.m73858e());
        vorbisBitArray.m69387e(parsableByteArray.m73859f() * 8);
        for (int i4 = 0; i4 < iM73840H; i4++) {
            m69399l(vorbisBitArray);
        }
        int iM69386d = vorbisBitArray.m69386d(6) + 1;
        for (int i5 = 0; i5 < iM69386d; i5++) {
            if (vorbisBitArray.m69386d(16) != 0) {
                throw ParserException.m67974a("placeholder of time domain transforms not zeroed out", null);
            }
        }
        m69391d(vorbisBitArray);
        m69394g(vorbisBitArray);
        m69392e(i3, vorbisBitArray);
        Mode[] modeArrM69393f = m69393f(vorbisBitArray);
        if (vorbisBitArray.m69385c()) {
            return modeArrM69393f;
        }
        throw ParserException.m67974a("framing bit after modes not set as expected", null);
    }

    /* JADX INFO: renamed from: l */
    private static void m69399l(VorbisBitArray vorbisBitArray) throws ParserException {
        long jM69389b;
        if (vorbisBitArray.m69386d(24) != 5653314) {
            throw ParserException.m67974a("expected code book to start with [0x56, 0x43, 0x42] at " + vorbisBitArray.m69384b(), null);
        }
        int iM69386d = vorbisBitArray.m69386d(16);
        int iM69386d2 = vorbisBitArray.m69386d(24);
        int iM69386d3 = 0;
        if (vorbisBitArray.m69385c()) {
            vorbisBitArray.m69387e(5);
            while (iM69386d3 < iM69386d2) {
                iM69386d3 += vorbisBitArray.m69386d(m69388a(iM69386d2 - iM69386d3));
            }
        } else {
            boolean zM69385c = vorbisBitArray.m69385c();
            while (iM69386d3 < iM69386d2) {
                if (!zM69385c) {
                    vorbisBitArray.m69387e(5);
                } else if (vorbisBitArray.m69385c()) {
                    vorbisBitArray.m69387e(5);
                }
                iM69386d3++;
            }
        }
        int iM69386d4 = vorbisBitArray.m69386d(4);
        if (iM69386d4 > 2) {
            throw ParserException.m67974a("lookup type greater than 2 not decodable: " + iM69386d4, null);
        }
        if (iM69386d4 == 1 || iM69386d4 == 2) {
            vorbisBitArray.m69387e(32);
            vorbisBitArray.m69387e(32);
            int iM69386d5 = vorbisBitArray.m69386d(4) + 1;
            vorbisBitArray.m69387e(1);
            if (iM69386d4 == 1) {
                jM69389b = iM69386d != 0 ? m69389b(iM69386d2, iM69386d) : 0L;
            } else {
                jM69389b = ((long) iM69386d) * ((long) iM69386d2);
            }
            vorbisBitArray.m69387e((int) (jM69389b * ((long) iM69386d5)));
        }
    }

    /* JADX INFO: renamed from: m */
    public static boolean m69400m(int i3, ParsableByteArray parsableByteArray, boolean z2) throws ParserException {
        if (parsableByteArray.m73855a() < 7) {
            if (z2) {
                return false;
            }
            throw ParserException.m67974a("too short header: " + parsableByteArray.m73855a(), null);
        }
        if (parsableByteArray.m73840H() != i3) {
            if (z2) {
                return false;
            }
            throw ParserException.m67974a("expected header type " + Integer.toHexString(i3), null);
        }
        if (parsableByteArray.m73840H() == 118 && parsableByteArray.m73840H() == 111 && parsableByteArray.m73840H() == 114 && parsableByteArray.m73840H() == 98 && parsableByteArray.m73840H() == 105 && parsableByteArray.m73840H() == 115) {
            return true;
        }
        if (z2) {
            return false;
        }
        throw ParserException.m67974a("expected characters 'vorbis'", null);
    }
}
