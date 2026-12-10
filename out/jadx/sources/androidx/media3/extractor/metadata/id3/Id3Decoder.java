package androidx.media3.extractor.metadata.id3;

import androidx.media3.common.Metadata;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.metadata.MetadataInputBuffer;
import androidx.media3.extractor.metadata.SimpleMetadataDecoder;
import com.google.common.base.Ascii;
import com.google.common.base.Charsets;
import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes10.dex */
@UnstableApi
public final class Id3Decoder extends SimpleMetadataDecoder {

    /* JADX INFO: renamed from: b */
    public static final FramePredicate f44335b = new FramePredicate() { // from class: androidx.media3.extractor.metadata.id3.a
        @Override // androidx.media3.extractor.metadata.id3.Id3Decoder.FramePredicate
        public final boolean evaluate(int i3, int i4, int i5, int i6, int i7) {
            return Id3Decoder.m37499A(i3, i4, i5, i6, i7);
        }
    };

    /* JADX INFO: renamed from: a */
    private final FramePredicate f44336a;

    public interface FramePredicate {
        boolean evaluate(int i3, int i4, int i5, int i6, int i7);
    }

    private static final class Id3Header {

        /* JADX INFO: renamed from: a */
        private final int f44337a;

        /* JADX INFO: renamed from: b */
        private final boolean f44338b;

        /* JADX INFO: renamed from: c */
        private final int f44339c;

        public Id3Header(int i3, boolean z2, int i4) {
            this.f44337a = i3;
            this.f44338b = z2;
            this.f44339c = i4;
        }
    }

    public Id3Decoder() {
        this(null);
    }

    public Id3Decoder(FramePredicate framePredicate) {
        this.f44336a = framePredicate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static /* synthetic */ boolean m37499A(int i3, int i4, int i5, int i6, int i7) {
        return false;
    }

    /* JADX INFO: renamed from: B */
    private static int m37500B(ParsableByteArray parsableByteArray, int i3) {
        byte[] bArrM32857e = parsableByteArray.m32857e();
        int iM32858f = parsableByteArray.m32858f();
        int i4 = iM32858f;
        while (true) {
            int i5 = i4 + 1;
            if (i5 >= iM32858f + i3) {
                return i3;
            }
            if ((bArrM32857e[i4] & 255) == 255 && bArrM32857e[i5] == 0) {
                System.arraycopy(bArrM32857e, i4 + 2, bArrM32857e, i5, (i3 - (i4 - iM32858f)) - 2);
                i3--;
            }
            i4 = i5;
        }
    }

    /* JADX INFO: renamed from: C */
    private static boolean m37501C(ParsableByteArray parsableByteArray, int i3, int i4, boolean z2) {
        int iM32842K;
        long jM32842K;
        int iM32845N;
        int i5;
        int iM32858f = parsableByteArray.m32858f();
        while (true) {
            try {
                boolean z3 = true;
                if (parsableByteArray.m32854a() < i4) {
                    parsableByteArray.m32852U(iM32858f);
                    return true;
                }
                if (i3 >= 3) {
                    iM32842K = parsableByteArray.m32867q();
                    jM32842K = parsableByteArray.m32841J();
                    iM32845N = parsableByteArray.m32845N();
                } else {
                    iM32842K = parsableByteArray.m32842K();
                    jM32842K = parsableByteArray.m32842K();
                    iM32845N = 0;
                }
                if (iM32842K == 0 && jM32842K == 0 && iM32845N == 0) {
                    parsableByteArray.m32852U(iM32858f);
                    return true;
                }
                if (i3 == 4 && !z2) {
                    if ((8421504 & jM32842K) != 0) {
                        parsableByteArray.m32852U(iM32858f);
                        return false;
                    }
                    jM32842K = (((jM32842K >> 24) & 255) << 21) | (jM32842K & 255) | (((jM32842K >> 8) & 255) << 7) | (((jM32842K >> 16) & 255) << 14);
                }
                if (i3 == 4) {
                    i5 = (iM32845N & 64) != 0 ? 1 : 0;
                    if ((iM32845N & 1) == 0) {
                        z3 = false;
                    }
                } else {
                    if (i3 == 3) {
                        i5 = (iM32845N & 32) != 0 ? 1 : 0;
                        if ((iM32845N & 128) == 0) {
                        }
                    } else {
                        i5 = 0;
                    }
                    z3 = false;
                }
                if (z3) {
                    i5 += 4;
                }
                if (jM32842K < i5) {
                    parsableByteArray.m32852U(iM32858f);
                    return false;
                }
                if (parsableByteArray.m32854a() < jM32842K) {
                    parsableByteArray.m32852U(iM32858f);
                    return false;
                }
                parsableByteArray.m32853V((int) jM32842K);
            } catch (Throwable th) {
                parsableByteArray.m32852U(iM32858f);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private static byte[] m37503d(byte[] bArr, int i3, int i4) {
        return i4 <= i3 ? Util.f39948f : Arrays.copyOfRange(bArr, i3, i4);
    }

    /* JADX INFO: renamed from: f */
    private static ApicFrame m37504f(ParsableByteArray parsableByteArray, int i3, int i4) {
        int iM37524z;
        String str;
        int iM32839H = parsableByteArray.m32839H();
        Charset charsetM37521w = m37521w(iM32839H);
        int i5 = i3 - 1;
        byte[] bArr = new byte[i5];
        parsableByteArray.m32863l(bArr, 0, i5);
        if (i4 == 2) {
            str = "image/" + Ascii.m79169e(new String(bArr, 0, 3, Charsets.f85967b));
            if ("image/jpg".equals(str)) {
                str = "image/jpeg";
            }
            iM37524z = 2;
        } else {
            iM37524z = m37524z(bArr, 0);
            String strM79169e = Ascii.m79169e(new String(bArr, 0, iM37524z, Charsets.f85967b));
            if (strM79169e.indexOf(47) == -1) {
                str = "image/" + strM79169e;
            } else {
                str = strM79169e;
            }
        }
        int i6 = bArr[iM37524z + 1] & 255;
        int i7 = iM37524z + 2;
        int iM37523y = m37523y(bArr, i7, iM32839H);
        return new ApicFrame(str, new String(bArr, i7, iM37523y - i7, charsetM37521w), i6, m37503d(bArr, iM37523y + m37520v(iM32839H), i5));
    }

    /* JADX INFO: renamed from: g */
    private static BinaryFrame m37505g(ParsableByteArray parsableByteArray, int i3, String str) {
        byte[] bArr = new byte[i3];
        parsableByteArray.m32863l(bArr, 0, i3);
        return new BinaryFrame(str, bArr);
    }

    /* JADX INFO: renamed from: h */
    private static ChapterFrame m37506h(ParsableByteArray parsableByteArray, int i3, int i4, boolean z2, int i5, FramePredicate framePredicate) {
        int iM32858f = parsableByteArray.m32858f();
        int iM37524z = m37524z(parsableByteArray.m32857e(), iM32858f);
        String str = new String(parsableByteArray.m32857e(), iM32858f, iM37524z - iM32858f, Charsets.f85967b);
        parsableByteArray.m32852U(iM37524z + 1);
        int iM32867q = parsableByteArray.m32867q();
        int iM32867q2 = parsableByteArray.m32867q();
        long jM32841J = parsableByteArray.m32841J();
        long j3 = jM32841J == 4294967295L ? -1L : jM32841J;
        long jM32841J2 = parsableByteArray.m32841J();
        long j4 = jM32841J2 == 4294967295L ? -1L : jM32841J2;
        ArrayList arrayList = new ArrayList();
        int i6 = iM32858f + i3;
        while (parsableByteArray.m32858f() < i6) {
            Id3Frame id3FrameM37509k = m37509k(i4, parsableByteArray, z2, i5, framePredicate);
            if (id3FrameM37509k != null) {
                arrayList.add(id3FrameM37509k);
            }
        }
        return new ChapterFrame(str, iM32867q, iM32867q2, j3, j4, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    /* JADX INFO: renamed from: i */
    private static ChapterTocFrame m37507i(ParsableByteArray parsableByteArray, int i3, int i4, boolean z2, int i5, FramePredicate framePredicate) {
        int iM32858f = parsableByteArray.m32858f();
        int iM37524z = m37524z(parsableByteArray.m32857e(), iM32858f);
        String str = new String(parsableByteArray.m32857e(), iM32858f, iM37524z - iM32858f, Charsets.f85967b);
        parsableByteArray.m32852U(iM37524z + 1);
        int iM32839H = parsableByteArray.m32839H();
        boolean z3 = (iM32839H & 2) != 0;
        boolean z4 = (iM32839H & 1) != 0;
        int iM32839H2 = parsableByteArray.m32839H();
        String[] strArr = new String[iM32839H2];
        for (int i6 = 0; i6 < iM32839H2; i6++) {
            int iM32858f2 = parsableByteArray.m32858f();
            int iM37524z2 = m37524z(parsableByteArray.m32857e(), iM32858f2);
            strArr[i6] = new String(parsableByteArray.m32857e(), iM32858f2, iM37524z2 - iM32858f2, Charsets.f85967b);
            parsableByteArray.m32852U(iM37524z2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i7 = iM32858f + i3;
        while (parsableByteArray.m32858f() < i7) {
            Id3Frame id3FrameM37509k = m37509k(i4, parsableByteArray, z2, i5, framePredicate);
            if (id3FrameM37509k != null) {
                arrayList.add(id3FrameM37509k);
            }
        }
        return new ChapterTocFrame(str, z3, z4, strArr, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    /* JADX INFO: renamed from: j */
    private static CommentFrame m37508j(ParsableByteArray parsableByteArray, int i3) {
        if (i3 < 4) {
            return null;
        }
        int iM32839H = parsableByteArray.m32839H();
        Charset charsetM37521w = m37521w(iM32839H);
        byte[] bArr = new byte[3];
        parsableByteArray.m32863l(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i4 = i3 - 4;
        byte[] bArr2 = new byte[i4];
        parsableByteArray.m32863l(bArr2, 0, i4);
        int iM37523y = m37523y(bArr2, 0, iM32839H);
        String str2 = new String(bArr2, 0, iM37523y, charsetM37521w);
        int iM37520v = iM37523y + m37520v(iM32839H);
        return new CommentFrame(str, str2, m37514p(bArr2, iM37520v, m37523y(bArr2, iM37520v, iM32839H), charsetM37521w));
    }

    /* JADX WARN: Code duplicated, block: B:137:0x019b  */
    /* JADX WARN: Code duplicated, block: B:144:0x01ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:145:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:150:0x01c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:151:0x01c8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:155:0x01de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:156:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:161:0x01ed A[Catch: all -> 0x011f, Exception -> 0x0122, OutOfMemoryError -> 0x0125, TRY_LEAVE, TryCatch #2 {Exception -> 0x0122, OutOfMemoryError -> 0x0125, all -> 0x011f, blocks: (B:91:0x0119, B:99:0x012a, B:106:0x0140, B:108:0x0148, B:116:0x0162, B:125:0x017a, B:136:0x0195, B:143:0x01a7, B:149:0x01b6, B:154:0x01ce, B:160:0x01e8, B:161:0x01ed), top: B:171:0x010f }] */
    /* JADX INFO: renamed from: k */
    private static Id3Frame m37509k(int i3, ParsableByteArray parsableByteArray, boolean z2, int i4, FramePredicate framePredicate) {
        int iM32843L;
        int i5;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        Id3Frame id3FrameM37505g;
        int iM32839H = parsableByteArray.m32839H();
        int iM32839H2 = parsableByteArray.m32839H();
        int iM32839H3 = parsableByteArray.m32839H();
        int iM32839H4 = i3 >= 3 ? parsableByteArray.m32839H() : 0;
        if (i3 == 4) {
            iM32843L = parsableByteArray.m32843L();
            if (!z2) {
                iM32843L = (((iM32843L >> 24) & 255) << 21) | (iM32843L & 255) | (((iM32843L >> 8) & 255) << 7) | (((iM32843L >> 16) & 255) << 14);
            }
        } else {
            iM32843L = i3 == 3 ? parsableByteArray.m32843L() : parsableByteArray.m32842K();
        }
        int iM37500B = iM32843L;
        int iM32845N = i3 >= 3 ? parsableByteArray.m32845N() : 0;
        Id3Frame id3Frame = null;
        if (iM32839H == 0 && iM32839H2 == 0 && iM32839H3 == 0 && iM32839H4 == 0 && iM37500B == 0 && iM32845N == 0) {
            parsableByteArray.m32852U(parsableByteArray.m32859g());
            return null;
        }
        int iM32858f = parsableByteArray.m32858f() + iM37500B;
        if (iM32858f > parsableByteArray.m32859g()) {
            Log.m32767i("Id3Decoder", "Frame size exceeds remaining tag data");
            parsableByteArray.m32852U(parsableByteArray.m32859g());
            return null;
        }
        if (framePredicate != null) {
            i5 = iM32858f;
            if (!framePredicate.evaluate(i3, iM32839H, iM32839H2, iM32839H3, iM32839H4)) {
                parsableByteArray.m32852U(i5);
                return null;
            }
        } else {
            i5 = iM32858f;
        }
        if (i3 == 3) {
            boolean z8 = (iM32845N & 128) != 0;
            z5 = (iM32845N & 64) != 0;
            z7 = z8;
            z6 = false;
            z4 = (iM32845N & 32) != 0;
            z3 = z7;
        } else if (i3 == 4) {
            z4 = (iM32845N & 64) != 0;
            boolean z9 = (iM32845N & 8) != 0;
            boolean z10 = (iM32845N & 4) != 0;
            z6 = (iM32845N & 2) != 0;
            z7 = (iM32845N & 1) != 0;
            z3 = z9;
            z5 = z10;
        } else {
            z3 = false;
            z4 = false;
            z5 = false;
            z6 = false;
            z7 = false;
        }
        if (z3 || z5) {
            Log.m32767i("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            parsableByteArray.m32852U(i5);
            return null;
        }
        if (z4) {
            iM37500B--;
            parsableByteArray.m32853V(1);
        }
        if (z7) {
            iM37500B -= 4;
            parsableByteArray.m32853V(4);
        }
        if (z6) {
            iM37500B = m37500B(parsableByteArray, iM37500B);
        }
        try {
            if (iM32839H == 84 && iM32839H2 == 88 && iM32839H3 == 88 && (i3 == 2 || iM32839H4 == 88)) {
                id3FrameM37505g = m37517s(parsableByteArray, iM37500B);
            } else if (iM32839H == 84) {
                id3FrameM37505g = m37515q(parsableByteArray, iM37500B, m37522x(i3, iM32839H, iM32839H2, iM32839H3, iM32839H4));
            } else if (iM32839H == 87 && iM32839H2 == 88 && iM32839H3 == 88 && (i3 == 2 || iM32839H4 == 88)) {
                id3FrameM37505g = m37519u(parsableByteArray, iM37500B);
            } else if (iM32839H == 87) {
                id3FrameM37505g = m37518t(parsableByteArray, iM37500B, m37522x(i3, iM32839H, iM32839H2, iM32839H3, iM32839H4));
            } else if (iM32839H == 80 && iM32839H2 == 82 && iM32839H3 == 73 && iM32839H4 == 86) {
                id3FrameM37505g = m37513o(parsableByteArray, iM37500B);
            } else if (iM32839H == 71 && iM32839H2 == 69 && iM32839H3 == 79 && (iM32839H4 == 66 || i3 == 2)) {
                id3FrameM37505g = m37510l(parsableByteArray, iM37500B);
            } else if (i3 == 2) {
                if (iM32839H == 80 && iM32839H2 == 73 && iM32839H3 == 67) {
                    id3FrameM37505g = m37504f(parsableByteArray, iM37500B, i3);
                } else if (iM32839H != 67 && iM32839H2 == 79 && iM32839H3 == 77 && (iM32839H4 == 77 || i3 == 2)) {
                    id3FrameM37505g = m37508j(parsableByteArray, iM37500B);
                } else if (iM32839H != 67 && iM32839H2 == 72 && iM32839H3 == 65 && iM32839H4 == 80) {
                    id3FrameM37505g = m37506h(parsableByteArray, iM37500B, i3, z2, i4, framePredicate);
                } else if (iM32839H != 67 && iM32839H2 == 84 && iM32839H3 == 79 && iM32839H4 == 67) {
                    id3FrameM37505g = m37507i(parsableByteArray, iM37500B, i3, z2, i4, framePredicate);
                } else if (iM32839H != 77 && iM32839H2 == 76 && iM32839H3 == 76 && iM32839H4 == 84) {
                    id3FrameM37505g = m37512n(parsableByteArray, iM37500B);
                } else {
                    id3FrameM37505g = m37505g(parsableByteArray, iM37500B, m37522x(i3, iM32839H, iM32839H2, iM32839H3, iM32839H4));
                }
            } else if (iM32839H == 65 && iM32839H2 == 80 && iM32839H3 == 73 && iM32839H4 == 67) {
                id3FrameM37505g = m37504f(parsableByteArray, iM37500B, i3);
            } else if (iM32839H != 67) {
                if (iM32839H != 67) {
                    if (iM32839H != 67) {
                        if (iM32839H != 77) {
                            id3FrameM37505g = m37505g(parsableByteArray, iM37500B, m37522x(i3, iM32839H, iM32839H2, iM32839H3, iM32839H4));
                        } else {
                            id3FrameM37505g = m37505g(parsableByteArray, iM37500B, m37522x(i3, iM32839H, iM32839H2, iM32839H3, iM32839H4));
                        }
                    } else if (iM32839H != 77) {
                        id3FrameM37505g = m37505g(parsableByteArray, iM37500B, m37522x(i3, iM32839H, iM32839H2, iM32839H3, iM32839H4));
                    } else {
                        id3FrameM37505g = m37505g(parsableByteArray, iM37500B, m37522x(i3, iM32839H, iM32839H2, iM32839H3, iM32839H4));
                    }
                } else if (iM32839H != 67) {
                    if (iM32839H != 77) {
                        id3FrameM37505g = m37505g(parsableByteArray, iM37500B, m37522x(i3, iM32839H, iM32839H2, iM32839H3, iM32839H4));
                    } else {
                        id3FrameM37505g = m37505g(parsableByteArray, iM37500B, m37522x(i3, iM32839H, iM32839H2, iM32839H3, iM32839H4));
                    }
                } else if (iM32839H != 77) {
                    id3FrameM37505g = m37505g(parsableByteArray, iM37500B, m37522x(i3, iM32839H, iM32839H2, iM32839H3, iM32839H4));
                } else {
                    id3FrameM37505g = m37505g(parsableByteArray, iM37500B, m37522x(i3, iM32839H, iM32839H2, iM32839H3, iM32839H4));
                }
            } else if (iM32839H != 67) {
                if (iM32839H != 67) {
                    if (iM32839H != 77) {
                        id3FrameM37505g = m37505g(parsableByteArray, iM37500B, m37522x(i3, iM32839H, iM32839H2, iM32839H3, iM32839H4));
                    } else {
                        id3FrameM37505g = m37505g(parsableByteArray, iM37500B, m37522x(i3, iM32839H, iM32839H2, iM32839H3, iM32839H4));
                    }
                } else if (iM32839H != 77) {
                    id3FrameM37505g = m37505g(parsableByteArray, iM37500B, m37522x(i3, iM32839H, iM32839H2, iM32839H3, iM32839H4));
                } else {
                    id3FrameM37505g = m37505g(parsableByteArray, iM37500B, m37522x(i3, iM32839H, iM32839H2, iM32839H3, iM32839H4));
                }
            } else if (iM32839H != 67) {
                if (iM32839H != 77) {
                    id3FrameM37505g = m37505g(parsableByteArray, iM37500B, m37522x(i3, iM32839H, iM32839H2, iM32839H3, iM32839H4));
                } else {
                    id3FrameM37505g = m37505g(parsableByteArray, iM37500B, m37522x(i3, iM32839H, iM32839H2, iM32839H3, iM32839H4));
                }
            } else if (iM32839H != 77) {
                id3FrameM37505g = m37505g(parsableByteArray, iM37500B, m37522x(i3, iM32839H, iM32839H2, iM32839H3, iM32839H4));
            } else {
                id3FrameM37505g = m37505g(parsableByteArray, iM37500B, m37522x(i3, iM32839H, iM32839H2, iM32839H3, iM32839H4));
            }
            parsableByteArray.m32852U(i5);
            id3Frame = id3FrameM37505g;
            e = null;
        } catch (Exception e3) {
            e = e3;
        } catch (OutOfMemoryError e4) {
            e = e4;
        } finally {
            parsableByteArray.m32852U(i5);
        }
        if (id3Frame == null) {
            Log.m32768j("Id3Decoder", "Failed to decode frame: id=" + m37522x(i3, iM32839H, iM32839H2, iM32839H3, iM32839H4) + ", frameSize=" + iM37500B, e);
        }
        return id3Frame;
    }

    /* JADX INFO: renamed from: l */
    private static GeobFrame m37510l(ParsableByteArray parsableByteArray, int i3) {
        int iM32839H = parsableByteArray.m32839H();
        Charset charsetM37521w = m37521w(iM32839H);
        int i4 = i3 - 1;
        byte[] bArr = new byte[i4];
        parsableByteArray.m32863l(bArr, 0, i4);
        int iM37524z = m37524z(bArr, 0);
        String str = new String(bArr, 0, iM37524z, Charsets.f85967b);
        int i5 = iM37524z + 1;
        int iM37523y = m37523y(bArr, i5, iM32839H);
        String strM37514p = m37514p(bArr, i5, iM37523y, charsetM37521w);
        int iM37520v = iM37523y + m37520v(iM32839H);
        int iM37523y2 = m37523y(bArr, iM37520v, iM32839H);
        return new GeobFrame(str, strM37514p, m37514p(bArr, iM37520v, iM37523y2, charsetM37521w), m37503d(bArr, iM37523y2 + m37520v(iM32839H), i4));
    }

    /* JADX INFO: renamed from: m */
    private static Id3Header m37511m(ParsableByteArray parsableByteArray) {
        boolean z2 = false;
        if (parsableByteArray.m32854a() < 10) {
            Log.m32767i("Id3Decoder", "Data too short to be an ID3 tag");
            return null;
        }
        int iM32842K = parsableByteArray.m32842K();
        if (iM32842K != 4801587) {
            Log.m32767i("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x" + String.format("%06X", Integer.valueOf(iM32842K)));
            return null;
        }
        int iM32839H = parsableByteArray.m32839H();
        parsableByteArray.m32853V(1);
        int iM32839H2 = parsableByteArray.m32839H();
        int iM32838G = parsableByteArray.m32838G();
        if (iM32839H == 2) {
            if ((iM32839H2 & 64) != 0) {
                Log.m32767i("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                return null;
            }
        } else if (iM32839H == 3) {
            if ((iM32839H2 & 64) != 0) {
                int iM32867q = parsableByteArray.m32867q();
                parsableByteArray.m32853V(iM32867q);
                iM32838G -= iM32867q + 4;
            }
        } else {
            if (iM32839H != 4) {
                Log.m32767i("Id3Decoder", "Skipped ID3 tag with unsupported majorVersion=" + iM32839H);
                return null;
            }
            if ((iM32839H2 & 64) != 0) {
                int iM32838G2 = parsableByteArray.m32838G();
                parsableByteArray.m32853V(iM32838G2 - 4);
                iM32838G -= iM32838G2;
            }
            if ((iM32839H2 & 16) != 0) {
                iM32838G -= 10;
            }
        }
        if (iM32839H < 4 && (iM32839H2 & 128) != 0) {
            z2 = true;
        }
        return new Id3Header(iM32839H, z2, iM32838G);
    }

    /* JADX INFO: renamed from: n */
    private static MlltFrame m37512n(ParsableByteArray parsableByteArray, int i3) {
        int iM32845N = parsableByteArray.m32845N();
        int iM32842K = parsableByteArray.m32842K();
        int iM32842K2 = parsableByteArray.m32842K();
        int iM32839H = parsableByteArray.m32839H();
        int iM32839H2 = parsableByteArray.m32839H();
        ParsableBitArray parsableBitArray = new ParsableBitArray();
        parsableBitArray.m32821m(parsableByteArray);
        int i4 = ((i3 - 10) * 8) / (iM32839H + iM32839H2);
        int[] iArr = new int[i4];
        int[] iArr2 = new int[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            int iM32816h = parsableBitArray.m32816h(iM32839H);
            int iM32816h2 = parsableBitArray.m32816h(iM32839H2);
            iArr[i5] = iM32816h;
            iArr2[i5] = iM32816h2;
        }
        return new MlltFrame(iM32845N, iM32842K, iM32842K2, iArr, iArr2);
    }

    /* JADX INFO: renamed from: o */
    private static PrivFrame m37513o(ParsableByteArray parsableByteArray, int i3) {
        byte[] bArr = new byte[i3];
        parsableByteArray.m32863l(bArr, 0, i3);
        int iM37524z = m37524z(bArr, 0);
        return new PrivFrame(new String(bArr, 0, iM37524z, Charsets.f85967b), m37503d(bArr, iM37524z + 1, i3));
    }

    /* JADX INFO: renamed from: p */
    private static String m37514p(byte[] bArr, int i3, int i4, Charset charset) {
        return (i4 <= i3 || i4 > bArr.length) ? "" : new String(bArr, i3, i4 - i3, charset);
    }

    /* JADX INFO: renamed from: q */
    private static TextInformationFrame m37515q(ParsableByteArray parsableByteArray, int i3, String str) {
        if (i3 < 1) {
            return null;
        }
        int iM32839H = parsableByteArray.m32839H();
        int i4 = i3 - 1;
        byte[] bArr = new byte[i4];
        parsableByteArray.m32863l(bArr, 0, i4);
        return new TextInformationFrame(str, null, m37516r(bArr, iM32839H, 0));
    }

    /* JADX INFO: renamed from: r */
    private static ImmutableList m37516r(byte[] bArr, int i3, int i4) {
        if (i4 >= bArr.length) {
            return ImmutableList.m80194A("");
        }
        ImmutableList.Builder builderM80202o = ImmutableList.m80202o();
        int iM37523y = m37523y(bArr, i4, i3);
        while (i4 < iM37523y) {
            builderM80202o.mo80186a(new String(bArr, i4, iM37523y - i4, m37521w(i3)));
            i4 = m37520v(i3) + iM37523y;
            iM37523y = m37523y(bArr, i4, i3);
        }
        ImmutableList immutableListM80218m = builderM80202o.m80218m();
        return immutableListM80218m.isEmpty() ? ImmutableList.m80194A("") : immutableListM80218m;
    }

    /* JADX INFO: renamed from: s */
    private static TextInformationFrame m37517s(ParsableByteArray parsableByteArray, int i3) {
        if (i3 < 1) {
            return null;
        }
        int iM32839H = parsableByteArray.m32839H();
        int i4 = i3 - 1;
        byte[] bArr = new byte[i4];
        parsableByteArray.m32863l(bArr, 0, i4);
        int iM37523y = m37523y(bArr, 0, iM32839H);
        return new TextInformationFrame("TXXX", new String(bArr, 0, iM37523y, m37521w(iM32839H)), m37516r(bArr, iM32839H, iM37523y + m37520v(iM32839H)));
    }

    /* JADX INFO: renamed from: t */
    private static UrlLinkFrame m37518t(ParsableByteArray parsableByteArray, int i3, String str) {
        byte[] bArr = new byte[i3];
        parsableByteArray.m32863l(bArr, 0, i3);
        return new UrlLinkFrame(str, null, new String(bArr, 0, m37524z(bArr, 0), Charsets.f85967b));
    }

    /* JADX INFO: renamed from: u */
    private static UrlLinkFrame m37519u(ParsableByteArray parsableByteArray, int i3) {
        if (i3 < 1) {
            return null;
        }
        int iM32839H = parsableByteArray.m32839H();
        int i4 = i3 - 1;
        byte[] bArr = new byte[i4];
        parsableByteArray.m32863l(bArr, 0, i4);
        int iM37523y = m37523y(bArr, 0, iM32839H);
        String str = new String(bArr, 0, iM37523y, m37521w(iM32839H));
        int iM37520v = iM37523y + m37520v(iM32839H);
        return new UrlLinkFrame("WXXX", str, m37514p(bArr, iM37520v, m37524z(bArr, iM37520v), Charsets.f85967b));
    }

    /* JADX INFO: renamed from: v */
    private static int m37520v(int i3) {
        return (i3 == 0 || i3 == 3) ? 1 : 2;
    }

    /* JADX INFO: renamed from: w */
    private static Charset m37521w(int i3) {
        if (i3 == 1) {
            return Charsets.f85971f;
        }
        if (i3 != 2) {
            return i3 != 3 ? Charsets.f85967b : Charsets.f85968c;
        }
        return Charsets.f85969d;
    }

    /* JADX INFO: renamed from: x */
    private static String m37522x(int i3, int i4, int i5, int i6, int i7) {
        return i3 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7));
    }

    /* JADX INFO: renamed from: y */
    private static int m37523y(byte[] bArr, int i3, int i4) {
        int iM37524z = m37524z(bArr, i3);
        if (i4 == 0 || i4 == 3) {
            return iM37524z;
        }
        while (iM37524z < bArr.length - 1) {
            if ((iM37524z - i3) % 2 == 0 && bArr[iM37524z + 1] == 0) {
                return iM37524z;
            }
            iM37524z = m37524z(bArr, iM37524z + 1);
        }
        return bArr.length;
    }

    /* JADX INFO: renamed from: z */
    private static int m37524z(byte[] bArr, int i3) {
        while (i3 < bArr.length) {
            if (bArr[i3] == 0) {
                return i3;
            }
            i3++;
        }
        return bArr.length;
    }

    @Override // androidx.media3.extractor.metadata.SimpleMetadataDecoder
    /* JADX INFO: renamed from: b */
    protected Metadata mo37467b(MetadataInputBuffer metadataInputBuffer, ByteBuffer byteBuffer) {
        return m37525e(byteBuffer.array(), byteBuffer.limit());
    }

    /* JADX INFO: renamed from: e */
    public Metadata m37525e(byte[] bArr, int i3) {
        ArrayList arrayList = new ArrayList();
        ParsableByteArray parsableByteArray = new ParsableByteArray(bArr, i3);
        Id3Header id3HeaderM37511m = m37511m(parsableByteArray);
        if (id3HeaderM37511m == null) {
            return null;
        }
        int iM32858f = parsableByteArray.m32858f();
        int i4 = id3HeaderM37511m.f44337a == 2 ? 6 : 10;
        int iM37500B = id3HeaderM37511m.f44339c;
        if (id3HeaderM37511m.f44338b) {
            iM37500B = m37500B(parsableByteArray, id3HeaderM37511m.f44339c);
        }
        parsableByteArray.m32851T(iM32858f + iM37500B);
        boolean z2 = false;
        if (!m37501C(parsableByteArray, id3HeaderM37511m.f44337a, i4, false)) {
            if (id3HeaderM37511m.f44337a != 4 || !m37501C(parsableByteArray, 4, i4, true)) {
                Log.m32767i("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + id3HeaderM37511m.f44337a);
                return null;
            }
            z2 = true;
        }
        while (parsableByteArray.m32854a() >= i4) {
            Id3Frame id3FrameM37509k = m37509k(id3HeaderM37511m.f44337a, parsableByteArray, z2, i4, this.f44336a);
            if (id3FrameM37509k != null) {
                arrayList.add(id3FrameM37509k);
            }
        }
        return new Metadata(arrayList);
    }
}
