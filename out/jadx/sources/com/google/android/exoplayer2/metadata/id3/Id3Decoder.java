package com.google.android.exoplayer2.metadata.id3;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.MetadataInputBuffer;
import com.google.android.exoplayer2.metadata.SimpleMetadataDecoder;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Ascii;
import com.google.common.base.Charsets;
import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class Id3Decoder extends SimpleMetadataDecoder {

    /* JADX INFO: renamed from: b */
    public static final FramePredicate f76615b = new FramePredicate() { // from class: com.google.android.exoplayer2.metadata.id3.a
        @Override // com.google.android.exoplayer2.metadata.id3.Id3Decoder.FramePredicate
        public final boolean evaluate(int i3, int i4, int i5, int i6, int i7) {
            return Id3Decoder.m70319A(i3, i4, i5, i6, i7);
        }
    };

    /* JADX INFO: renamed from: a */
    private final FramePredicate f76616a;

    /* JADX INFO: loaded from: classes13.dex */
    public interface FramePredicate {
        boolean evaluate(int i3, int i4, int i5, int i6, int i7);
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static final class Id3Header {

        /* JADX INFO: renamed from: a */
        private final int f76617a;

        /* JADX INFO: renamed from: b */
        private final boolean f76618b;

        /* JADX INFO: renamed from: c */
        private final int f76619c;

        public Id3Header(int i3, boolean z2, int i4) {
            this.f76617a = i3;
            this.f76618b = z2;
            this.f76619c = i4;
        }
    }

    public Id3Decoder() {
        this(null);
    }

    public Id3Decoder(FramePredicate framePredicate) {
        this.f76616a = framePredicate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static /* synthetic */ boolean m70319A(int i3, int i4, int i5, int i6, int i7) {
        return false;
    }

    /* JADX INFO: renamed from: B */
    private static int m70320B(ParsableByteArray parsableByteArray, int i3) {
        byte[] bArrM73858e = parsableByteArray.m73858e();
        int iM73859f = parsableByteArray.m73859f();
        int i4 = iM73859f;
        while (true) {
            int i5 = i4 + 1;
            if (i5 >= iM73859f + i3) {
                return i3;
            }
            if ((bArrM73858e[i4] & 255) == 255 && bArrM73858e[i5] == 0) {
                System.arraycopy(bArrM73858e, i4 + 2, bArrM73858e, i5, (i3 - (i4 - iM73859f)) - 2);
                i3--;
            }
            i4 = i5;
        }
    }

    /* JADX INFO: renamed from: C */
    private static boolean m70321C(ParsableByteArray parsableByteArray, int i3, int i4, boolean z2) {
        int iM73843K;
        long jM73843K;
        int iM73846N;
        int i5;
        int iM73859f = parsableByteArray.m73859f();
        while (true) {
            try {
                boolean z3 = true;
                if (parsableByteArray.m73855a() < i4) {
                    parsableByteArray.m73853U(iM73859f);
                    return true;
                }
                if (i3 >= 3) {
                    iM73843K = parsableByteArray.m73868q();
                    jM73843K = parsableByteArray.m73842J();
                    iM73846N = parsableByteArray.m73846N();
                } else {
                    iM73843K = parsableByteArray.m73843K();
                    jM73843K = parsableByteArray.m73843K();
                    iM73846N = 0;
                }
                if (iM73843K == 0 && jM73843K == 0 && iM73846N == 0) {
                    parsableByteArray.m73853U(iM73859f);
                    return true;
                }
                if (i3 == 4 && !z2) {
                    if ((8421504 & jM73843K) != 0) {
                        parsableByteArray.m73853U(iM73859f);
                        return false;
                    }
                    jM73843K = (((jM73843K >> 24) & 255) << 21) | (jM73843K & 255) | (((jM73843K >> 8) & 255) << 7) | (((jM73843K >> 16) & 255) << 14);
                }
                if (i3 == 4) {
                    i5 = (iM73846N & 64) != 0 ? 1 : 0;
                    if ((iM73846N & 1) == 0) {
                        z3 = false;
                    }
                } else {
                    if (i3 == 3) {
                        i5 = (iM73846N & 32) != 0 ? 1 : 0;
                        if ((iM73846N & 128) == 0) {
                        }
                    } else {
                        i5 = 0;
                    }
                    z3 = false;
                }
                if (z3) {
                    i5 += 4;
                }
                if (jM73843K < i5) {
                    parsableByteArray.m73853U(iM73859f);
                    return false;
                }
                if (parsableByteArray.m73855a() < jM73843K) {
                    parsableByteArray.m73853U(iM73859f);
                    return false;
                }
                parsableByteArray.m73854V((int) jM73843K);
            } catch (Throwable th) {
                parsableByteArray.m73853U(iM73859f);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private static byte[] m70323d(byte[] bArr, int i3, int i4) {
        return i4 <= i3 ? Util.f80622f : Arrays.copyOfRange(bArr, i3, i4);
    }

    /* JADX INFO: renamed from: f */
    private static ApicFrame m70324f(ParsableByteArray parsableByteArray, int i3, int i4) {
        int iM70344z;
        String str;
        int iM73840H = parsableByteArray.m73840H();
        Charset charsetM70341w = m70341w(iM73840H);
        int i5 = i3 - 1;
        byte[] bArr = new byte[i5];
        parsableByteArray.m73864l(bArr, 0, i5);
        if (i4 == 2) {
            str = "image/" + Ascii.m79169e(new String(bArr, 0, 3, Charsets.f85967b));
            if ("image/jpg".equals(str)) {
                str = "image/jpeg";
            }
            iM70344z = 2;
        } else {
            iM70344z = m70344z(bArr, 0);
            String strM79169e = Ascii.m79169e(new String(bArr, 0, iM70344z, Charsets.f85967b));
            if (strM79169e.indexOf(47) == -1) {
                str = "image/" + strM79169e;
            } else {
                str = strM79169e;
            }
        }
        int i6 = bArr[iM70344z + 1] & 255;
        int i7 = iM70344z + 2;
        int iM70343y = m70343y(bArr, i7, iM73840H);
        return new ApicFrame(str, new String(bArr, i7, iM70343y - i7, charsetM70341w), i6, m70323d(bArr, iM70343y + m70340v(iM73840H), i5));
    }

    /* JADX INFO: renamed from: g */
    private static BinaryFrame m70325g(ParsableByteArray parsableByteArray, int i3, String str) {
        byte[] bArr = new byte[i3];
        parsableByteArray.m73864l(bArr, 0, i3);
        return new BinaryFrame(str, bArr);
    }

    /* JADX INFO: renamed from: h */
    private static ChapterFrame m70326h(ParsableByteArray parsableByteArray, int i3, int i4, boolean z2, int i5, FramePredicate framePredicate) {
        int iM73859f = parsableByteArray.m73859f();
        int iM70344z = m70344z(parsableByteArray.m73858e(), iM73859f);
        String str = new String(parsableByteArray.m73858e(), iM73859f, iM70344z - iM73859f, Charsets.f85967b);
        parsableByteArray.m73853U(iM70344z + 1);
        int iM73868q = parsableByteArray.m73868q();
        int iM73868q2 = parsableByteArray.m73868q();
        long jM73842J = parsableByteArray.m73842J();
        long j3 = jM73842J == 4294967295L ? -1L : jM73842J;
        long jM73842J2 = parsableByteArray.m73842J();
        long j4 = jM73842J2 == 4294967295L ? -1L : jM73842J2;
        ArrayList arrayList = new ArrayList();
        int i6 = iM73859f + i3;
        while (parsableByteArray.m73859f() < i6) {
            Id3Frame id3FrameM70329k = m70329k(i4, parsableByteArray, z2, i5, framePredicate);
            if (id3FrameM70329k != null) {
                arrayList.add(id3FrameM70329k);
            }
        }
        return new ChapterFrame(str, iM73868q, iM73868q2, j3, j4, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    /* JADX INFO: renamed from: i */
    private static ChapterTocFrame m70327i(ParsableByteArray parsableByteArray, int i3, int i4, boolean z2, int i5, FramePredicate framePredicate) {
        int iM73859f = parsableByteArray.m73859f();
        int iM70344z = m70344z(parsableByteArray.m73858e(), iM73859f);
        String str = new String(parsableByteArray.m73858e(), iM73859f, iM70344z - iM73859f, Charsets.f85967b);
        parsableByteArray.m73853U(iM70344z + 1);
        int iM73840H = parsableByteArray.m73840H();
        boolean z3 = (iM73840H & 2) != 0;
        boolean z4 = (iM73840H & 1) != 0;
        int iM73840H2 = parsableByteArray.m73840H();
        String[] strArr = new String[iM73840H2];
        for (int i6 = 0; i6 < iM73840H2; i6++) {
            int iM73859f2 = parsableByteArray.m73859f();
            int iM70344z2 = m70344z(parsableByteArray.m73858e(), iM73859f2);
            strArr[i6] = new String(parsableByteArray.m73858e(), iM73859f2, iM70344z2 - iM73859f2, Charsets.f85967b);
            parsableByteArray.m73853U(iM70344z2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i7 = iM73859f + i3;
        while (parsableByteArray.m73859f() < i7) {
            Id3Frame id3FrameM70329k = m70329k(i4, parsableByteArray, z2, i5, framePredicate);
            if (id3FrameM70329k != null) {
                arrayList.add(id3FrameM70329k);
            }
        }
        return new ChapterTocFrame(str, z3, z4, strArr, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    /* JADX INFO: renamed from: j */
    private static CommentFrame m70328j(ParsableByteArray parsableByteArray, int i3) {
        if (i3 < 4) {
            return null;
        }
        int iM73840H = parsableByteArray.m73840H();
        Charset charsetM70341w = m70341w(iM73840H);
        byte[] bArr = new byte[3];
        parsableByteArray.m73864l(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i4 = i3 - 4;
        byte[] bArr2 = new byte[i4];
        parsableByteArray.m73864l(bArr2, 0, i4);
        int iM70343y = m70343y(bArr2, 0, iM73840H);
        String str2 = new String(bArr2, 0, iM70343y, charsetM70341w);
        int iM70340v = iM70343y + m70340v(iM73840H);
        return new CommentFrame(str, str2, m70334p(bArr2, iM70340v, m70343y(bArr2, iM70340v, iM73840H), charsetM70341w));
    }

    /* JADX WARN: Code duplicated, block: B:133:0x0198  */
    /* JADX WARN: Code duplicated, block: B:140:0x01a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:141:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:146:0x01c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:147:0x01c5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:151:0x01db A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:152:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:157:0x01ea A[Catch: all -> 0x0122, TryCatch #0 {all -> 0x0122, blocks: (B:91:0x011c, B:159:0x01f4, B:95:0x0127, B:102:0x013d, B:104:0x0145, B:112:0x015f, B:121:0x0177, B:132:0x0192, B:139:0x01a4, B:145:0x01b3, B:150:0x01cb, B:156:0x01e5, B:157:0x01ea), top: B:166:0x0112 }] */
    /* JADX INFO: renamed from: k */
    private static Id3Frame m70329k(int i3, ParsableByteArray parsableByteArray, boolean z2, int i4, FramePredicate framePredicate) {
        int iM73844L;
        int i5;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        Id3Frame id3FrameM70325g;
        int iM73840H = parsableByteArray.m73840H();
        int iM73840H2 = parsableByteArray.m73840H();
        int iM73840H3 = parsableByteArray.m73840H();
        int iM73840H4 = i3 >= 3 ? parsableByteArray.m73840H() : 0;
        if (i3 == 4) {
            iM73844L = parsableByteArray.m73844L();
            if (!z2) {
                iM73844L = (((iM73844L >> 24) & 255) << 21) | (iM73844L & 255) | (((iM73844L >> 8) & 255) << 7) | (((iM73844L >> 16) & 255) << 14);
            }
        } else {
            iM73844L = i3 == 3 ? parsableByteArray.m73844L() : parsableByteArray.m73843K();
        }
        int iM70320B = iM73844L;
        int iM73846N = i3 >= 3 ? parsableByteArray.m73846N() : 0;
        if (iM73840H == 0 && iM73840H2 == 0 && iM73840H3 == 0 && iM73840H4 == 0 && iM70320B == 0 && iM73846N == 0) {
            parsableByteArray.m73853U(parsableByteArray.m73860g());
            return null;
        }
        int iM73859f = parsableByteArray.m73859f() + iM70320B;
        if (iM73859f > parsableByteArray.m73860g()) {
            Log.m73742i("Id3Decoder", "Frame size exceeds remaining tag data");
            parsableByteArray.m73853U(parsableByteArray.m73860g());
            return null;
        }
        if (framePredicate != null) {
            i5 = iM73859f;
            if (!framePredicate.evaluate(i3, iM73840H, iM73840H2, iM73840H3, iM73840H4)) {
                parsableByteArray.m73853U(i5);
                return null;
            }
        } else {
            i5 = iM73859f;
        }
        if (i3 == 3) {
            int i6 = iM73846N;
            z4 = (i6 & 128) != 0;
            z5 = (i6 & 64) != 0;
            z3 = (i6 & 32) != 0;
            z7 = z4;
            z6 = false;
        } else {
            int i7 = iM73846N;
            if (i3 == 4) {
                boolean z8 = (i7 & 64) != 0;
                boolean z9 = (i7 & 8) != 0;
                boolean z10 = (i7 & 4) != 0;
                z6 = (i7 & 2) != 0;
                boolean z11 = (i7 & 1) != 0;
                z3 = z8;
                z4 = z11;
                z7 = z9;
                z5 = z10;
            } else {
                z3 = false;
                z4 = false;
                z5 = false;
                z6 = false;
                z7 = false;
            }
        }
        if (z7 || z5) {
            Log.m73742i(r4, "Skipping unsupported compressed or encrypted frame");
            parsableByteArray.m73853U(i5);
            return null;
        }
        if (z3) {
            iM70320B--;
            parsableByteArray.m73854V(1);
        }
        if (z4) {
            iM70320B -= 4;
            parsableByteArray.m73854V(4);
        }
        if (z6) {
            iM70320B = m70320B(parsableByteArray, iM70320B);
        }
        try {
            if (iM73840H == 84 && iM73840H2 == 88 && iM73840H3 == 88 && (i3 == 2 || iM73840H4 == 88)) {
                id3FrameM70325g = m70337s(parsableByteArray, iM70320B);
            } else if (iM73840H == 84) {
                id3FrameM70325g = m70335q(parsableByteArray, iM70320B, m70342x(i3, iM73840H, iM73840H2, iM73840H3, iM73840H4));
            } else if (iM73840H == 87 && iM73840H2 == 88 && iM73840H3 == 88 && (i3 == 2 || iM73840H4 == 88)) {
                id3FrameM70325g = m70339u(parsableByteArray, iM70320B);
            } else if (iM73840H == 87) {
                id3FrameM70325g = m70338t(parsableByteArray, iM70320B, m70342x(i3, iM73840H, iM73840H2, iM73840H3, iM73840H4));
            } else if (iM73840H == 80 && iM73840H2 == 82 && iM73840H3 == 73 && iM73840H4 == 86) {
                id3FrameM70325g = m70333o(parsableByteArray, iM70320B);
            } else if (iM73840H == 71 && iM73840H2 == 69 && iM73840H3 == 79 && (iM73840H4 == 66 || i3 == 2)) {
                id3FrameM70325g = m70330l(parsableByteArray, iM70320B);
            } else if (i3 == 2) {
                if (iM73840H == 80 && iM73840H2 == 73 && iM73840H3 == 67) {
                    id3FrameM70325g = m70324f(parsableByteArray, iM70320B, i3);
                } else if (iM73840H != 67 && iM73840H2 == 79 && iM73840H3 == 77 && (iM73840H4 == 77 || i3 == 2)) {
                    id3FrameM70325g = m70328j(parsableByteArray, iM70320B);
                } else if (iM73840H != 67 && iM73840H2 == 72 && iM73840H3 == 65 && iM73840H4 == 80) {
                    id3FrameM70325g = m70326h(parsableByteArray, iM70320B, i3, z2, i4, framePredicate);
                } else if (iM73840H != 67 && iM73840H2 == 84 && iM73840H3 == 79 && iM73840H4 == 67) {
                    id3FrameM70325g = m70327i(parsableByteArray, iM70320B, i3, z2, i4, framePredicate);
                } else if (iM73840H != 77 && iM73840H2 == 76 && iM73840H3 == 76 && iM73840H4 == 84) {
                    id3FrameM70325g = m70332n(parsableByteArray, iM70320B);
                } else {
                    id3FrameM70325g = m70325g(parsableByteArray, iM70320B, m70342x(i3, iM73840H, iM73840H2, iM73840H3, iM73840H4));
                }
            } else if (iM73840H == 65 && iM73840H2 == 80 && iM73840H3 == 73 && iM73840H4 == 67) {
                id3FrameM70325g = m70324f(parsableByteArray, iM70320B, i3);
            } else if (iM73840H != 67) {
                if (iM73840H != 67) {
                    if (iM73840H != 67) {
                        if (iM73840H != 77) {
                            id3FrameM70325g = m70325g(parsableByteArray, iM70320B, m70342x(i3, iM73840H, iM73840H2, iM73840H3, iM73840H4));
                        } else {
                            id3FrameM70325g = m70325g(parsableByteArray, iM70320B, m70342x(i3, iM73840H, iM73840H2, iM73840H3, iM73840H4));
                        }
                    } else if (iM73840H != 77) {
                        id3FrameM70325g = m70325g(parsableByteArray, iM70320B, m70342x(i3, iM73840H, iM73840H2, iM73840H3, iM73840H4));
                    } else {
                        id3FrameM70325g = m70325g(parsableByteArray, iM70320B, m70342x(i3, iM73840H, iM73840H2, iM73840H3, iM73840H4));
                    }
                } else if (iM73840H != 67) {
                    if (iM73840H != 77) {
                        id3FrameM70325g = m70325g(parsableByteArray, iM70320B, m70342x(i3, iM73840H, iM73840H2, iM73840H3, iM73840H4));
                    } else {
                        id3FrameM70325g = m70325g(parsableByteArray, iM70320B, m70342x(i3, iM73840H, iM73840H2, iM73840H3, iM73840H4));
                    }
                } else if (iM73840H != 77) {
                    id3FrameM70325g = m70325g(parsableByteArray, iM70320B, m70342x(i3, iM73840H, iM73840H2, iM73840H3, iM73840H4));
                } else {
                    id3FrameM70325g = m70325g(parsableByteArray, iM70320B, m70342x(i3, iM73840H, iM73840H2, iM73840H3, iM73840H4));
                }
            } else if (iM73840H != 67) {
                if (iM73840H != 67) {
                    if (iM73840H != 77) {
                        id3FrameM70325g = m70325g(parsableByteArray, iM70320B, m70342x(i3, iM73840H, iM73840H2, iM73840H3, iM73840H4));
                    } else {
                        id3FrameM70325g = m70325g(parsableByteArray, iM70320B, m70342x(i3, iM73840H, iM73840H2, iM73840H3, iM73840H4));
                    }
                } else if (iM73840H != 77) {
                    id3FrameM70325g = m70325g(parsableByteArray, iM70320B, m70342x(i3, iM73840H, iM73840H2, iM73840H3, iM73840H4));
                } else {
                    id3FrameM70325g = m70325g(parsableByteArray, iM70320B, m70342x(i3, iM73840H, iM73840H2, iM73840H3, iM73840H4));
                }
            } else if (iM73840H != 67) {
                if (iM73840H != 77) {
                    id3FrameM70325g = m70325g(parsableByteArray, iM70320B, m70342x(i3, iM73840H, iM73840H2, iM73840H3, iM73840H4));
                } else {
                    id3FrameM70325g = m70325g(parsableByteArray, iM70320B, m70342x(i3, iM73840H, iM73840H2, iM73840H3, iM73840H4));
                }
            } else if (iM73840H != 77) {
                id3FrameM70325g = m70325g(parsableByteArray, iM70320B, m70342x(i3, iM73840H, iM73840H2, iM73840H3, iM73840H4));
            } else {
                id3FrameM70325g = m70325g(parsableByteArray, iM70320B, m70342x(i3, iM73840H, iM73840H2, iM73840H3, iM73840H4));
            }
            if (id3FrameM70325g == null) {
                Log.m73742i("Id3Decoder", "Failed to decode frame: id=" + m70342x(i3, iM73840H, iM73840H2, iM73840H3, iM73840H4) + ", frameSize=" + iM70320B);
            }
            parsableByteArray.m73853U(i5);
            return id3FrameM70325g;
        } catch (Throwable th) {
            parsableByteArray.m73853U(i5);
            throw th;
        }
    }

    /* JADX INFO: renamed from: l */
    private static GeobFrame m70330l(ParsableByteArray parsableByteArray, int i3) {
        int iM73840H = parsableByteArray.m73840H();
        Charset charsetM70341w = m70341w(iM73840H);
        int i4 = i3 - 1;
        byte[] bArr = new byte[i4];
        parsableByteArray.m73864l(bArr, 0, i4);
        int iM70344z = m70344z(bArr, 0);
        String str = new String(bArr, 0, iM70344z, Charsets.f85967b);
        int i5 = iM70344z + 1;
        int iM70343y = m70343y(bArr, i5, iM73840H);
        String strM70334p = m70334p(bArr, i5, iM70343y, charsetM70341w);
        int iM70340v = iM70343y + m70340v(iM73840H);
        int iM70343y2 = m70343y(bArr, iM70340v, iM73840H);
        return new GeobFrame(str, strM70334p, m70334p(bArr, iM70340v, iM70343y2, charsetM70341w), m70323d(bArr, iM70343y2 + m70340v(iM73840H), i4));
    }

    /* JADX INFO: renamed from: m */
    private static Id3Header m70331m(ParsableByteArray parsableByteArray) {
        boolean z2 = false;
        if (parsableByteArray.m73855a() < 10) {
            Log.m73742i("Id3Decoder", "Data too short to be an ID3 tag");
            return null;
        }
        int iM73843K = parsableByteArray.m73843K();
        if (iM73843K != 4801587) {
            Log.m73742i("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x" + String.format("%06X", Integer.valueOf(iM73843K)));
            return null;
        }
        int iM73840H = parsableByteArray.m73840H();
        parsableByteArray.m73854V(1);
        int iM73840H2 = parsableByteArray.m73840H();
        int iM73839G = parsableByteArray.m73839G();
        if (iM73840H == 2) {
            if ((iM73840H2 & 64) != 0) {
                Log.m73742i("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                return null;
            }
        } else if (iM73840H == 3) {
            if ((iM73840H2 & 64) != 0) {
                int iM73868q = parsableByteArray.m73868q();
                parsableByteArray.m73854V(iM73868q);
                iM73839G -= iM73868q + 4;
            }
        } else {
            if (iM73840H != 4) {
                Log.m73742i("Id3Decoder", "Skipped ID3 tag with unsupported majorVersion=" + iM73840H);
                return null;
            }
            if ((iM73840H2 & 64) != 0) {
                int iM73839G2 = parsableByteArray.m73839G();
                parsableByteArray.m73854V(iM73839G2 - 4);
                iM73839G -= iM73839G2;
            }
            if ((iM73840H2 & 16) != 0) {
                iM73839G -= 10;
            }
        }
        if (iM73840H < 4 && (iM73840H2 & 128) != 0) {
            z2 = true;
        }
        return new Id3Header(iM73840H, z2, iM73839G);
    }

    /* JADX INFO: renamed from: n */
    private static MlltFrame m70332n(ParsableByteArray parsableByteArray, int i3) {
        int iM73846N = parsableByteArray.m73846N();
        int iM73843K = parsableByteArray.m73843K();
        int iM73843K2 = parsableByteArray.m73843K();
        int iM73840H = parsableByteArray.m73840H();
        int iM73840H2 = parsableByteArray.m73840H();
        ParsableBitArray parsableBitArray = new ParsableBitArray();
        parsableBitArray.m73822m(parsableByteArray);
        int i4 = ((i3 - 10) * 8) / (iM73840H + iM73840H2);
        int[] iArr = new int[i4];
        int[] iArr2 = new int[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            int iM73817h = parsableBitArray.m73817h(iM73840H);
            int iM73817h2 = parsableBitArray.m73817h(iM73840H2);
            iArr[i5] = iM73817h;
            iArr2[i5] = iM73817h2;
        }
        return new MlltFrame(iM73846N, iM73843K, iM73843K2, iArr, iArr2);
    }

    /* JADX INFO: renamed from: o */
    private static PrivFrame m70333o(ParsableByteArray parsableByteArray, int i3) {
        byte[] bArr = new byte[i3];
        parsableByteArray.m73864l(bArr, 0, i3);
        int iM70344z = m70344z(bArr, 0);
        return new PrivFrame(new String(bArr, 0, iM70344z, Charsets.f85967b), m70323d(bArr, iM70344z + 1, i3));
    }

    /* JADX INFO: renamed from: p */
    private static String m70334p(byte[] bArr, int i3, int i4, Charset charset) {
        return (i4 <= i3 || i4 > bArr.length) ? "" : new String(bArr, i3, i4 - i3, charset);
    }

    /* JADX INFO: renamed from: q */
    private static TextInformationFrame m70335q(ParsableByteArray parsableByteArray, int i3, String str) {
        if (i3 < 1) {
            return null;
        }
        int iM73840H = parsableByteArray.m73840H();
        int i4 = i3 - 1;
        byte[] bArr = new byte[i4];
        parsableByteArray.m73864l(bArr, 0, i4);
        return new TextInformationFrame(str, null, m70336r(bArr, iM73840H, 0));
    }

    /* JADX INFO: renamed from: r */
    private static ImmutableList m70336r(byte[] bArr, int i3, int i4) {
        if (i4 >= bArr.length) {
            return ImmutableList.m80194A("");
        }
        ImmutableList.Builder builderM80202o = ImmutableList.m80202o();
        int iM70343y = m70343y(bArr, i4, i3);
        while (i4 < iM70343y) {
            builderM80202o.mo80186a(new String(bArr, i4, iM70343y - i4, m70341w(i3)));
            i4 = m70340v(i3) + iM70343y;
            iM70343y = m70343y(bArr, i4, i3);
        }
        ImmutableList immutableListM80218m = builderM80202o.m80218m();
        return immutableListM80218m.isEmpty() ? ImmutableList.m80194A("") : immutableListM80218m;
    }

    /* JADX INFO: renamed from: s */
    private static TextInformationFrame m70337s(ParsableByteArray parsableByteArray, int i3) {
        if (i3 < 1) {
            return null;
        }
        int iM73840H = parsableByteArray.m73840H();
        int i4 = i3 - 1;
        byte[] bArr = new byte[i4];
        parsableByteArray.m73864l(bArr, 0, i4);
        int iM70343y = m70343y(bArr, 0, iM73840H);
        return new TextInformationFrame("TXXX", new String(bArr, 0, iM70343y, m70341w(iM73840H)), m70336r(bArr, iM73840H, iM70343y + m70340v(iM73840H)));
    }

    /* JADX INFO: renamed from: t */
    private static UrlLinkFrame m70338t(ParsableByteArray parsableByteArray, int i3, String str) {
        byte[] bArr = new byte[i3];
        parsableByteArray.m73864l(bArr, 0, i3);
        return new UrlLinkFrame(str, null, new String(bArr, 0, m70344z(bArr, 0), Charsets.f85967b));
    }

    /* JADX INFO: renamed from: u */
    private static UrlLinkFrame m70339u(ParsableByteArray parsableByteArray, int i3) {
        if (i3 < 1) {
            return null;
        }
        int iM73840H = parsableByteArray.m73840H();
        int i4 = i3 - 1;
        byte[] bArr = new byte[i4];
        parsableByteArray.m73864l(bArr, 0, i4);
        int iM70343y = m70343y(bArr, 0, iM73840H);
        String str = new String(bArr, 0, iM70343y, m70341w(iM73840H));
        int iM70340v = iM70343y + m70340v(iM73840H);
        return new UrlLinkFrame("WXXX", str, m70334p(bArr, iM70340v, m70344z(bArr, iM70340v), Charsets.f85967b));
    }

    /* JADX INFO: renamed from: v */
    private static int m70340v(int i3) {
        return (i3 == 0 || i3 == 3) ? 1 : 2;
    }

    /* JADX INFO: renamed from: w */
    private static Charset m70341w(int i3) {
        if (i3 == 1) {
            return Charsets.f85971f;
        }
        if (i3 != 2) {
            return i3 != 3 ? Charsets.f85967b : Charsets.f85968c;
        }
        return Charsets.f85969d;
    }

    /* JADX INFO: renamed from: x */
    private static String m70342x(int i3, int i4, int i5, int i6, int i7) {
        return i3 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7));
    }

    /* JADX INFO: renamed from: y */
    private static int m70343y(byte[] bArr, int i3, int i4) {
        int iM70344z = m70344z(bArr, i3);
        if (i4 == 0 || i4 == 3) {
            return iM70344z;
        }
        while (iM70344z < bArr.length - 1) {
            if ((iM70344z - i3) % 2 == 0 && bArr[iM70344z + 1] == 0) {
                return iM70344z;
            }
            iM70344z = m70344z(bArr, iM70344z + 1);
        }
        return bArr.length;
    }

    /* JADX INFO: renamed from: z */
    private static int m70344z(byte[] bArr, int i3) {
        while (i3 < bArr.length) {
            if (bArr[i3] == 0) {
                return i3;
            }
            i3++;
        }
        return bArr.length;
    }

    @Override // com.google.android.exoplayer2.metadata.SimpleMetadataDecoder
    /* JADX INFO: renamed from: b */
    protected Metadata mo70284b(MetadataInputBuffer metadataInputBuffer, ByteBuffer byteBuffer) {
        return m70345e(byteBuffer.array(), byteBuffer.limit());
    }

    /* JADX INFO: renamed from: e */
    public Metadata m70345e(byte[] bArr, int i3) {
        ArrayList arrayList = new ArrayList();
        ParsableByteArray parsableByteArray = new ParsableByteArray(bArr, i3);
        Id3Header id3HeaderM70331m = m70331m(parsableByteArray);
        if (id3HeaderM70331m == null) {
            return null;
        }
        int iM73859f = parsableByteArray.m73859f();
        int i4 = id3HeaderM70331m.f76617a == 2 ? 6 : 10;
        int iM70320B = id3HeaderM70331m.f76619c;
        if (id3HeaderM70331m.f76618b) {
            iM70320B = m70320B(parsableByteArray, id3HeaderM70331m.f76619c);
        }
        parsableByteArray.m73852T(iM73859f + iM70320B);
        boolean z2 = false;
        if (!m70321C(parsableByteArray, id3HeaderM70331m.f76617a, i4, false)) {
            if (id3HeaderM70331m.f76617a != 4 || !m70321C(parsableByteArray, 4, i4, true)) {
                Log.m73742i("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + id3HeaderM70331m.f76617a);
                return null;
            }
            z2 = true;
        }
        while (parsableByteArray.m73855a() >= i4) {
            Id3Frame id3FrameM70329k = m70329k(id3HeaderM70331m.f76617a, parsableByteArray, z2, i4, this.f76616a);
            if (id3FrameM70329k != null) {
                arrayList.add(id3FrameM70329k);
            }
        }
        return new Metadata(arrayList);
    }
}
