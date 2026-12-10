package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.monetization.ads.exo.metadata.Metadata;
import com.monetization.ads.exo.metadata.id3.ApicFrame;
import com.monetization.ads.exo.metadata.id3.BinaryFrame;
import com.monetization.ads.exo.metadata.id3.ChapterFrame;
import com.monetization.ads.exo.metadata.id3.ChapterTocFrame;
import com.monetization.ads.exo.metadata.id3.CommentFrame;
import com.monetization.ads.exo.metadata.id3.GeobFrame;
import com.monetization.ads.exo.metadata.id3.Id3Frame;
import com.monetization.ads.exo.metadata.id3.MlltFrame;
import com.monetization.ads.exo.metadata.id3.PrivFrame;
import com.monetization.ads.exo.metadata.id3.TextInformationFrame;
import com.monetization.ads.exo.metadata.id3.UrlLinkFrame;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes11.dex */
public final class le0 extends yr1 {

    /* JADX INFO: renamed from: b */
    public static final InterfaceC21989a f155057b = new InterfaceC21989a() { // from class: com.yandex.mobile.ads.impl.cn2
        @Override // com.yandex.mobile.ads.impl.le0.InterfaceC21989a
        /* JADX INFO: renamed from: a */
        public final boolean mo134979a(int i3, int i4, int i5, int i6, int i7) {
            return le0.m138548b(i3, i4, i5, i6, i7);
        }
    };

    /* JADX INFO: renamed from: a */
    @Nullable
    private final InterfaceC21989a f155058a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.le0$a */
    /* JADX INFO: loaded from: classes3.dex */
    public interface InterfaceC21989a {
        /* JADX INFO: renamed from: a */
        boolean mo134979a(int i3, int i4, int i5, int i6, int i7);
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.le0$b */
    /* JADX INFO: loaded from: classes.dex */
    private static final class C21990b {

        /* JADX INFO: renamed from: a */
        private final int f155059a;

        /* JADX INFO: renamed from: b */
        private final boolean f155060b;

        /* JADX INFO: renamed from: c */
        private final int f155061c;

        public C21990b(int i3, int i4, boolean z2) {
            this.f155059a = i3;
            this.f155060b = z2;
            this.f155061c = i4;
        }
    }

    public le0(@Nullable InterfaceC21989a interfaceC21989a) {
        this.f155058a = interfaceC21989a;
    }

    /* JADX INFO: renamed from: a */
    private static int m138533a(int i3) {
        return (i3 == 0 || i3 == 3) ? 1 : 2;
    }

    /* JADX INFO: renamed from: a */
    private static int m138534a(byte[] bArr, int i3, int i4) {
        int iM138543b = m138543b(i3, bArr);
        if (i4 == 0 || i4 == 3) {
            return iM138543b;
        }
        while (iM138543b < bArr.length - 1) {
            if ((iM138543b - i3) % 2 == 0 && bArr[iM138543b + 1] == 0) {
                return iM138543b;
            }
            iM138543b = m138543b(iM138543b + 1, bArr);
        }
        return bArr.length;
    }

    /* JADX INFO: renamed from: a */
    private static ApicFrame m138535a(int i3, int i4, ca1 ca1Var) throws UnsupportedEncodingException {
        int iM138543b;
        String strM137755b;
        int iM134782t = ca1Var.m134782t();
        String strM138547b = m138547b(iM134782t);
        int i5 = i3 - 1;
        byte[] bArr = new byte[i5];
        ca1Var.m134758a(bArr, 0, i5);
        if (i4 == 2) {
            String str = "image/" + C21863je.m137755b(new String(bArr, 0, 3, "ISO-8859-1"));
            if ("image/jpg".equals(str)) {
                str = "image/jpeg";
            }
            strM137755b = str;
            iM138543b = 2;
        } else {
            iM138543b = m138543b(0, bArr);
            strM137755b = C21863je.m137755b(new String(bArr, 0, iM138543b, "ISO-8859-1"));
            if (strM137755b.indexOf(47) == -1) {
                strM137755b = "image/".concat(strM137755b);
            }
        }
        int i6 = bArr[iM138543b + 1] & 255;
        int i7 = iM138543b + 2;
        int iM138534a = m138534a(bArr, i7, iM134782t);
        String str2 = new String(bArr, i7, iM138534a - i7, strM138547b);
        int iM138533a = iM138534a + m138533a(iM134782t);
        return new ApicFrame(strM137755b, str2, i6, i5 <= iM138533a ? u12.f159074f : Arrays.copyOfRange(bArr, iM138533a, i5));
    }

    /* JADX INFO: renamed from: a */
    private static ChapterFrame m138536a(ca1 ca1Var, int i3, int i4, boolean z2, int i5, @Nullable InterfaceC21989a interfaceC21989a) throws UnsupportedEncodingException {
        int iM134763d = ca1Var.m134763d();
        int iM138543b = m138543b(iM134763d, ca1Var.m134762c());
        String str = new String(ca1Var.m134762c(), iM134763d, iM138543b - iM134763d, "ISO-8859-1");
        ca1Var.m134766e(iM138543b + 1);
        int iM134770h = ca1Var.m134770h();
        int iM134770h2 = ca1Var.m134770h();
        long jM134784v = ca1Var.m134784v();
        long j3 = jM134784v == 4294967295L ? -1L : jM134784v;
        long jM134784v2 = ca1Var.m134784v();
        long j4 = jM134784v2 == 4294967295L ? -1L : jM134784v2;
        ArrayList arrayList = new ArrayList();
        int i6 = iM134763d + i3;
        while (ca1Var.m134763d() < i6) {
            Id3Frame id3FrameM138538a = m138538a(i4, ca1Var, z2, i5, interfaceC21989a);
            if (id3FrameM138538a != null) {
                arrayList.add(id3FrameM138538a);
            }
        }
        return new ChapterFrame(str, iM134770h, iM134770h2, j3, j4, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private static CommentFrame m138537a(int i3, ca1 ca1Var) throws UnsupportedEncodingException {
        if (i3 < 4) {
            return null;
        }
        int iM134782t = ca1Var.m134782t();
        String strM138547b = m138547b(iM134782t);
        byte[] bArr = new byte[3];
        ca1Var.m134758a(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i4 = i3 - 4;
        byte[] bArr2 = new byte[i4];
        ca1Var.m134758a(bArr2, 0, i4);
        int iM138534a = m138534a(bArr2, 0, iM134782t);
        String str2 = new String(bArr2, 0, iM138534a, strM138547b);
        int iM138533a = iM138534a + m138533a(iM134782t);
        return new CommentFrame(str, str2, m138541a(iM138533a, m138534a(bArr2, iM138533a, iM134782t), strM138547b, bArr2));
    }

    /* JADX WARN: Code duplicated, block: B:134:0x019f  */
    /* JADX WARN: Code duplicated, block: B:141:0x01b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:142:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:147:0x01ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:148:0x01cc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:152:0x01e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:153:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:158:0x01f1 A[Catch: all -> 0x0125, UnsupportedEncodingException -> 0x0128, TryCatch #1 {UnsupportedEncodingException -> 0x0128, blocks: (B:91:0x011f, B:160:0x0203, B:96:0x012e, B:103:0x0144, B:105:0x014c, B:113:0x0166, B:122:0x017e, B:133:0x0199, B:140:0x01ab, B:146:0x01ba, B:151:0x01d2, B:157:0x01ec, B:158:0x01f1), top: B:175:0x0115 }] */
    @Nullable
    /* JADX INFO: renamed from: a */
    private static Id3Frame m138538a(int i3, ca1 ca1Var, boolean z2, int i4, @Nullable InterfaceC21989a interfaceC21989a) {
        int iM134786x;
        int i5;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        String str;
        Id3Frame binaryFrame;
        int iM134782t = ca1Var.m134782t();
        int iM134782t2 = ca1Var.m134782t();
        int iM134782t3 = ca1Var.m134782t();
        int iM134782t4 = i3 >= 3 ? ca1Var.m134782t() : 0;
        if (i3 == 4) {
            iM134786x = ca1Var.m134786x();
            if (!z2) {
                iM134786x = (((iM134786x >> 24) & 255) << 21) | (iM134786x & 255) | (((iM134786x >> 8) & 255) << 7) | (((iM134786x >> 16) & 255) << 14);
            }
        } else {
            iM134786x = i3 == 3 ? ca1Var.m134786x() : ca1Var.m134785w();
        }
        int i6 = iM134786x;
        int iM134788z = i3 >= 3 ? ca1Var.m134788z() : 0;
        if (iM134782t == 0 && iM134782t2 == 0 && iM134782t3 == 0 && iM134782t4 == 0 && i6 == 0 && iM134788z == 0) {
            ca1Var.m134766e(ca1Var.m134765e());
            return null;
        }
        int iM134763d = ca1Var.m134763d() + i6;
        if (iM134763d > ca1Var.m134765e()) {
            oo0.m139506d("Id3Decoder", "Frame size exceeds remaining tag data");
            ca1Var.m134766e(ca1Var.m134765e());
            return null;
        }
        if (interfaceC21989a != null) {
            i5 = iM134763d;
            if (!interfaceC21989a.mo134979a(i3, iM134782t, iM134782t2, iM134782t3, iM134782t4)) {
                ca1Var.m134766e(i5);
                return null;
            }
        } else {
            i5 = iM134763d;
        }
        if (i3 == 3) {
            z3 = (iM134788z & 128) != 0;
            boolean z8 = (iM134788z & 64) != 0;
            z6 = (iM134788z & 32) != 0;
            z7 = false;
            z5 = z8;
            z4 = z3;
        } else if (i3 == 4) {
            boolean z9 = (iM134788z & 64) != 0;
            z3 = (iM134788z & 8) != 0;
            boolean z10 = (iM134788z & 4) != 0;
            boolean z11 = (iM134788z & 2) != 0;
            if ((iM134788z & 1) != 0) {
                z7 = z11;
                z6 = z9;
                z5 = z10;
                z4 = true;
            } else {
                z7 = z11;
                z6 = z9;
                z5 = z10;
                z4 = false;
            }
        } else {
            z3 = false;
            z4 = false;
            z5 = false;
            z6 = false;
            z7 = false;
        }
        if (z3 || z5) {
            oo0.m139506d("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            ca1Var.m134766e(i5);
            return null;
        }
        if (z6) {
            i6--;
            ca1Var.m134768f(1);
        }
        if (z4) {
            i6 -= 4;
            ca1Var.m134768f(4);
        }
        int iM138554g = i6;
        if (z7) {
            iM138554g = m138554g(iM138554g, ca1Var);
        }
        int i7 = iM138554g;
        try {
            try {
                if (iM134782t == 84 && iM134782t2 == 88 && iM134782t3 == 88 && (i3 == 2 || iM134782t4 == 88)) {
                    binaryFrame = m138552e(i7, ca1Var);
                } else if (iM134782t == 84) {
                    binaryFrame = m138539a(i7, ca1Var, m138540a(i3, iM134782t, iM134782t2, iM134782t3, iM134782t4));
                } else if (iM134782t == 87 && iM134782t2 == 88 && iM134782t3 == 88 && (i3 == 2 || iM134782t4 == 88)) {
                    binaryFrame = m138553f(i7, ca1Var);
                } else if (iM134782t == 87) {
                    binaryFrame = m138546b(i7, ca1Var, m138540a(i3, iM134782t, iM134782t2, iM134782t3, iM134782t4));
                } else if (iM134782t == 80 && iM134782t2 == 82 && iM134782t3 == 73 && iM134782t4 == 86) {
                    binaryFrame = m138551d(i7, ca1Var);
                } else if (iM134782t == 71 && iM134782t2 == 69 && iM134782t3 == 79 && (iM134782t4 == 66 || i3 == 2)) {
                    binaryFrame = m138545b(i7, ca1Var);
                } else if (i3 == 2) {
                    if (iM134782t == 80 && iM134782t2 == 73 && iM134782t3 == 67) {
                        binaryFrame = m138535a(i7, i3, ca1Var);
                    } else if (iM134782t != 67 && iM134782t2 == 79 && iM134782t3 == 77 && (iM134782t4 == 77 || i3 == 2)) {
                        binaryFrame = m138537a(i7, ca1Var);
                    } else if (iM134782t != 67 && iM134782t2 == 72 && iM134782t3 == 65 && iM134782t4 == 80) {
                        binaryFrame = m138536a(ca1Var, i7, i3, z2, i4, interfaceC21989a);
                    } else if (iM134782t != 67 && iM134782t2 == 84 && iM134782t3 == 79 && iM134782t4 == 67) {
                        binaryFrame = m138544b(ca1Var, i7, i3, z2, i4, interfaceC21989a);
                    } else if (iM134782t != 77 && iM134782t2 == 76 && iM134782t3 == 76 && iM134782t4 == 84) {
                        binaryFrame = m138549c(i7, ca1Var);
                    } else {
                        String strM138540a = m138540a(i3, iM134782t, iM134782t2, iM134782t3, iM134782t4);
                        byte[] bArr = new byte[i7];
                        ca1Var.m134758a(bArr, 0, i7);
                        binaryFrame = new BinaryFrame(strM138540a, bArr);
                    }
                } else if (iM134782t == 65 && iM134782t2 == 80 && iM134782t3 == 73 && iM134782t4 == 67) {
                    binaryFrame = m138535a(i7, i3, ca1Var);
                } else if (iM134782t != 67) {
                    if (iM134782t != 67) {
                        if (iM134782t != 67) {
                            if (iM134782t != 77) {
                                String strM138540a2 = m138540a(i3, iM134782t, iM134782t2, iM134782t3, iM134782t4);
                                byte[] bArr2 = new byte[i7];
                                ca1Var.m134758a(bArr2, 0, i7);
                                binaryFrame = new BinaryFrame(strM138540a2, bArr2);
                            } else {
                                String strM138540a3 = m138540a(i3, iM134782t, iM134782t2, iM134782t3, iM134782t4);
                                byte[] bArr3 = new byte[i7];
                                ca1Var.m134758a(bArr3, 0, i7);
                                binaryFrame = new BinaryFrame(strM138540a3, bArr3);
                            }
                        } else if (iM134782t != 77) {
                            String strM138540a4 = m138540a(i3, iM134782t, iM134782t2, iM134782t3, iM134782t4);
                            byte[] bArr4 = new byte[i7];
                            ca1Var.m134758a(bArr4, 0, i7);
                            binaryFrame = new BinaryFrame(strM138540a4, bArr4);
                        } else {
                            String strM138540a5 = m138540a(i3, iM134782t, iM134782t2, iM134782t3, iM134782t4);
                            byte[] bArr5 = new byte[i7];
                            ca1Var.m134758a(bArr5, 0, i7);
                            binaryFrame = new BinaryFrame(strM138540a5, bArr5);
                        }
                    } else if (iM134782t != 67) {
                        if (iM134782t != 77) {
                            String strM138540a6 = m138540a(i3, iM134782t, iM134782t2, iM134782t3, iM134782t4);
                            byte[] bArr6 = new byte[i7];
                            ca1Var.m134758a(bArr6, 0, i7);
                            binaryFrame = new BinaryFrame(strM138540a6, bArr6);
                        } else {
                            String strM138540a7 = m138540a(i3, iM134782t, iM134782t2, iM134782t3, iM134782t4);
                            byte[] bArr7 = new byte[i7];
                            ca1Var.m134758a(bArr7, 0, i7);
                            binaryFrame = new BinaryFrame(strM138540a7, bArr7);
                        }
                    } else if (iM134782t != 77) {
                        String strM138540a8 = m138540a(i3, iM134782t, iM134782t2, iM134782t3, iM134782t4);
                        byte[] bArr8 = new byte[i7];
                        ca1Var.m134758a(bArr8, 0, i7);
                        binaryFrame = new BinaryFrame(strM138540a8, bArr8);
                    } else {
                        String strM138540a9 = m138540a(i3, iM134782t, iM134782t2, iM134782t3, iM134782t4);
                        byte[] bArr9 = new byte[i7];
                        ca1Var.m134758a(bArr9, 0, i7);
                        binaryFrame = new BinaryFrame(strM138540a9, bArr9);
                    }
                } else if (iM134782t != 67) {
                    if (iM134782t != 67) {
                        if (iM134782t != 77) {
                            String strM138540a10 = m138540a(i3, iM134782t, iM134782t2, iM134782t3, iM134782t4);
                            byte[] bArr10 = new byte[i7];
                            ca1Var.m134758a(bArr10, 0, i7);
                            binaryFrame = new BinaryFrame(strM138540a10, bArr10);
                        } else {
                            String strM138540a11 = m138540a(i3, iM134782t, iM134782t2, iM134782t3, iM134782t4);
                            byte[] bArr11 = new byte[i7];
                            ca1Var.m134758a(bArr11, 0, i7);
                            binaryFrame = new BinaryFrame(strM138540a11, bArr11);
                        }
                    } else if (iM134782t != 77) {
                        String strM138540a12 = m138540a(i3, iM134782t, iM134782t2, iM134782t3, iM134782t4);
                        byte[] bArr12 = new byte[i7];
                        ca1Var.m134758a(bArr12, 0, i7);
                        binaryFrame = new BinaryFrame(strM138540a12, bArr12);
                    } else {
                        String strM138540a13 = m138540a(i3, iM134782t, iM134782t2, iM134782t3, iM134782t4);
                        byte[] bArr13 = new byte[i7];
                        ca1Var.m134758a(bArr13, 0, i7);
                        binaryFrame = new BinaryFrame(strM138540a13, bArr13);
                    }
                } else if (iM134782t != 67) {
                    if (iM134782t != 77) {
                        String strM138540a14 = m138540a(i3, iM134782t, iM134782t2, iM134782t3, iM134782t4);
                        byte[] bArr14 = new byte[i7];
                        ca1Var.m134758a(bArr14, 0, i7);
                        binaryFrame = new BinaryFrame(strM138540a14, bArr14);
                    } else {
                        String strM138540a15 = m138540a(i3, iM134782t, iM134782t2, iM134782t3, iM134782t4);
                        byte[] bArr15 = new byte[i7];
                        ca1Var.m134758a(bArr15, 0, i7);
                        binaryFrame = new BinaryFrame(strM138540a15, bArr15);
                    }
                } else if (iM134782t != 77) {
                    String strM138540a16 = m138540a(i3, iM134782t, iM134782t2, iM134782t3, iM134782t4);
                    byte[] bArr16 = new byte[i7];
                    ca1Var.m134758a(bArr16, 0, i7);
                    binaryFrame = new BinaryFrame(strM138540a16, bArr16);
                } else {
                    String strM138540a17 = m138540a(i3, iM134782t, iM134782t2, iM134782t3, iM134782t4);
                    byte[] bArr17 = new byte[i7];
                    ca1Var.m134758a(bArr17, 0, i7);
                    binaryFrame = new BinaryFrame(strM138540a17, bArr17);
                }
                if (binaryFrame == null) {
                    str = r4;
                    try {
                        oo0.m139506d(str, "Failed to decode frame: id=" + m138540a(i3, iM134782t, iM134782t2, iM134782t3, iM134782t4) + ", frameSize=" + i7);
                    } catch (UnsupportedEncodingException unused) {
                        oo0.m139506d(str, "Unsupported character encoding");
                        ca1Var.m134766e(i5);
                        return null;
                    }
                }
                ca1Var.m134766e(i5);
                return binaryFrame;
            } catch (UnsupportedEncodingException unused2) {
                str = r4;
            }
        } catch (Throwable th) {
            ca1Var.m134766e(i5);
            throw th;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private static TextInformationFrame m138539a(int i3, ca1 ca1Var, String str) throws UnsupportedEncodingException {
        if (i3 < 1) {
            return null;
        }
        int iM134782t = ca1Var.m134782t();
        String strM138547b = m138547b(iM134782t);
        int i4 = i3 - 1;
        byte[] bArr = new byte[i4];
        ca1Var.m134758a(bArr, 0, i4);
        return new TextInformationFrame(str, null, new String(bArr, 0, m138534a(bArr, 0, iM134782t), strM138547b));
    }

    /* JADX INFO: renamed from: a */
    private static String m138540a(int i3, int i4, int i5, int i6, int i7) {
        return i3 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7));
    }

    /* JADX INFO: renamed from: a */
    private static String m138541a(int i3, int i4, String str, byte[] bArr) throws UnsupportedEncodingException {
        return (i4 <= i3 || i4 > bArr.length) ? "" : new String(bArr, i3, i4 - i3, str);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m138542a(ca1 ca1Var, int i3, int i4, boolean z2) {
        int iM134785w;
        long jM134785w;
        int iM134788z;
        int i5;
        int iM134763d = ca1Var.m134763d();
        while (true) {
            try {
                boolean z3 = true;
                if (ca1Var.m134753a() < i4) {
                    ca1Var.m134766e(iM134763d);
                    return true;
                }
                if (i3 >= 3) {
                    iM134785w = ca1Var.m134770h();
                    jM134785w = ca1Var.m134784v();
                    iM134788z = ca1Var.m134788z();
                } else {
                    iM134785w = ca1Var.m134785w();
                    jM134785w = ca1Var.m134785w();
                    iM134788z = 0;
                }
                if (iM134785w == 0 && jM134785w == 0 && iM134788z == 0) {
                    ca1Var.m134766e(iM134763d);
                    return true;
                }
                if (i3 == 4 && !z2) {
                    if ((8421504 & jM134785w) != 0) {
                        ca1Var.m134766e(iM134763d);
                        return false;
                    }
                    jM134785w = (((jM134785w >> 24) & 255) << 21) | (jM134785w & 255) | (((jM134785w >> 8) & 255) << 7) | (((jM134785w >> 16) & 255) << 14);
                }
                if (i3 == 4) {
                    i5 = (iM134788z & 64) != 0 ? 1 : 0;
                    if ((iM134788z & 1) == 0) {
                        z3 = false;
                    }
                } else {
                    if (i3 == 3) {
                        i5 = (iM134788z & 32) != 0 ? 1 : 0;
                        if ((iM134788z & 128) == 0) {
                        }
                    } else {
                        i5 = 0;
                    }
                    z3 = false;
                }
                if (z3) {
                    i5 += 4;
                }
                if (jM134785w < i5) {
                    ca1Var.m134766e(iM134763d);
                    return false;
                }
                if (ca1Var.m134753a() < jM134785w) {
                    ca1Var.m134766e(iM134763d);
                    return false;
                }
                ca1Var.m134768f((int) jM134785w);
            } catch (Throwable th) {
                ca1Var.m134766e(iM134763d);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static int m138543b(int i3, byte[] bArr) {
        while (i3 < bArr.length) {
            if (bArr[i3] == 0) {
                return i3;
            }
            i3++;
        }
        return bArr.length;
    }

    /* JADX INFO: renamed from: b */
    private static ChapterTocFrame m138544b(ca1 ca1Var, int i3, int i4, boolean z2, int i5, @Nullable InterfaceC21989a interfaceC21989a) throws UnsupportedEncodingException {
        int iM134763d = ca1Var.m134763d();
        int iM138543b = m138543b(iM134763d, ca1Var.m134762c());
        String str = new String(ca1Var.m134762c(), iM134763d, iM138543b - iM134763d, "ISO-8859-1");
        ca1Var.m134766e(iM138543b + 1);
        int iM134782t = ca1Var.m134782t();
        boolean z3 = (iM134782t & 2) != 0;
        boolean z4 = (iM134782t & 1) != 0;
        int iM134782t2 = ca1Var.m134782t();
        String[] strArr = new String[iM134782t2];
        for (int i6 = 0; i6 < iM134782t2; i6++) {
            int iM134763d2 = ca1Var.m134763d();
            int iM138543b2 = m138543b(iM134763d2, ca1Var.m134762c());
            strArr[i6] = new String(ca1Var.m134762c(), iM134763d2, iM138543b2 - iM134763d2, "ISO-8859-1");
            ca1Var.m134766e(iM138543b2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i7 = iM134763d + i3;
        while (ca1Var.m134763d() < i7) {
            Id3Frame id3FrameM138538a = m138538a(i4, ca1Var, z2, i5, interfaceC21989a);
            if (id3FrameM138538a != null) {
                arrayList.add(id3FrameM138538a);
            }
        }
        return new ChapterTocFrame(str, z3, z4, strArr, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    /* JADX INFO: renamed from: b */
    private static GeobFrame m138545b(int i3, ca1 ca1Var) throws UnsupportedEncodingException {
        int iM134782t = ca1Var.m134782t();
        String strM138547b = m138547b(iM134782t);
        int i4 = i3 - 1;
        byte[] bArr = new byte[i4];
        ca1Var.m134758a(bArr, 0, i4);
        int iM138543b = m138543b(0, bArr);
        String str = new String(bArr, 0, iM138543b, "ISO-8859-1");
        int i5 = iM138543b + 1;
        int iM138534a = m138534a(bArr, i5, iM134782t);
        String strM138541a = m138541a(i5, iM138534a, strM138547b, bArr);
        int iM138533a = iM138534a + m138533a(iM134782t);
        int iM138534a2 = m138534a(bArr, iM138533a, iM134782t);
        String strM138541a2 = m138541a(iM138533a, iM138534a2, strM138547b, bArr);
        int iM138533a2 = iM138534a2 + m138533a(iM134782t);
        return new GeobFrame(str, strM138541a, strM138541a2, i4 <= iM138533a2 ? u12.f159074f : Arrays.copyOfRange(bArr, iM138533a2, i4));
    }

    /* JADX INFO: renamed from: b */
    private static UrlLinkFrame m138546b(int i3, ca1 ca1Var, String str) throws UnsupportedEncodingException {
        byte[] bArr = new byte[i3];
        ca1Var.m134758a(bArr, 0, i3);
        return new UrlLinkFrame(str, null, new String(bArr, 0, m138543b(0, bArr), "ISO-8859-1"));
    }

    /* JADX INFO: renamed from: b */
    private static String m138547b(int i3) {
        if (i3 == 1) {
            return C16907C.UTF16_NAME;
        }
        if (i3 != 2) {
            return i3 != 3 ? "ISO-8859-1" : C16907C.UTF8_NAME;
        }
        return "UTF-16BE";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m138548b(int i3, int i4, int i5, int i6, int i7) {
        return false;
    }

    /* JADX INFO: renamed from: c */
    private static MlltFrame m138549c(int i3, ca1 ca1Var) {
        int iM134788z = ca1Var.m134788z();
        int iM134785w = ca1Var.m134785w();
        int iM134785w2 = ca1Var.m134785w();
        int iM134782t = ca1Var.m134782t();
        int iM134782t2 = ca1Var.m134782t();
        ba1 ba1Var = new ba1();
        ba1Var.m134266a(ca1Var.m134765e(), ca1Var.m134762c());
        ba1Var.m134272c(ca1Var.m134763d() * 8);
        int i4 = ((i3 - 10) * 8) / (iM134782t + iM134782t2);
        int[] iArr = new int[i4];
        int[] iArr2 = new int[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            int iM134269b = ba1Var.m134269b(iM134782t);
            int iM134269b2 = ba1Var.m134269b(iM134782t2);
            iArr[i5] = iM134269b;
            iArr2[i5] = iM134269b2;
        }
        return new MlltFrame(iM134788z, iM134785w, iM134785w2, iArr, iArr2);
    }

    /* JADX INFO: renamed from: d */
    private static PrivFrame m138551d(int i3, ca1 ca1Var) throws UnsupportedEncodingException {
        byte[] bArr = new byte[i3];
        ca1Var.m134758a(bArr, 0, i3);
        int iM138543b = m138543b(0, bArr);
        String str = new String(bArr, 0, iM138543b, "ISO-8859-1");
        int i4 = iM138543b + 1;
        return new PrivFrame(str, i3 <= i4 ? u12.f159074f : Arrays.copyOfRange(bArr, i4, i3));
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    private static TextInformationFrame m138552e(int i3, ca1 ca1Var) throws UnsupportedEncodingException {
        if (i3 < 1) {
            return null;
        }
        int iM134782t = ca1Var.m134782t();
        String strM138547b = m138547b(iM134782t);
        int i4 = i3 - 1;
        byte[] bArr = new byte[i4];
        ca1Var.m134758a(bArr, 0, i4);
        int iM138534a = m138534a(bArr, 0, iM134782t);
        String str = new String(bArr, 0, iM138534a, strM138547b);
        int iM138533a = iM138534a + m138533a(iM134782t);
        return new TextInformationFrame("TXXX", str, m138541a(iM138533a, m138534a(bArr, iM138533a, iM134782t), strM138547b, bArr));
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    private static UrlLinkFrame m138553f(int i3, ca1 ca1Var) throws UnsupportedEncodingException {
        if (i3 < 1) {
            return null;
        }
        int iM134782t = ca1Var.m134782t();
        String strM138547b = m138547b(iM134782t);
        int i4 = i3 - 1;
        byte[] bArr = new byte[i4];
        ca1Var.m134758a(bArr, 0, i4);
        int iM138534a = m138534a(bArr, 0, iM134782t);
        String str = new String(bArr, 0, iM138534a, strM138547b);
        int iM138533a = iM138534a + m138533a(iM134782t);
        return new UrlLinkFrame("WXXX", str, m138541a(iM138533a, m138543b(iM138533a, bArr), "ISO-8859-1", bArr));
    }

    /* JADX INFO: renamed from: g */
    private static int m138554g(int i3, ca1 ca1Var) {
        byte[] bArrM134762c = ca1Var.m134762c();
        int iM134763d = ca1Var.m134763d();
        int i4 = iM134763d;
        while (true) {
            int i5 = i4 + 1;
            if (i5 >= iM134763d + i3) {
                return i3;
            }
            if ((bArrM134762c[i4] & 255) == 255 && bArrM134762c[i5] == 0) {
                System.arraycopy(bArrM134762c, i4 + 2, bArrM134762c, i5, (i3 - (i4 - iM134763d)) - 2);
                i3--;
            }
            i4 = i5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x008c  */
    /* JADX WARN: Code duplicated, block: B:34:0x009b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x009c  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00e7 A[SYNTHETIC] */
    @Nullable
    /* JADX INFO: renamed from: a */
    public final Metadata m138555a(int i3, byte[] bArr) {
        boolean z2;
        C21990b c21990b;
        int i4;
        int iM138554g;
        Id3Frame id3FrameM138538a;
        ArrayList arrayList = new ArrayList();
        ca1 ca1Var = new ca1(i3, bArr);
        boolean z3 = false;
        if (ca1Var.m134753a() < 10) {
            oo0.m139506d("Id3Decoder", "Data too short to be an ID3 tag");
        } else {
            int iM134785w = ca1Var.m134785w();
            if (iM134785w == 4801587) {
                int iM134782t = ca1Var.m134782t();
                ca1Var.m134768f(1);
                int iM134782t2 = ca1Var.m134782t();
                int iM134781s = ca1Var.m134781s();
                if (iM134782t != 2) {
                    if (iM134782t == 3) {
                        if ((iM134782t2 & 64) != 0) {
                            int iM134770h = ca1Var.m134770h();
                            ca1Var.m134768f(iM134770h);
                            iM134781s -= iM134770h + 4;
                        }
                    } else if (iM134782t == 4) {
                        if ((iM134782t2 & 64) != 0) {
                            int iM134781s2 = ca1Var.m134781s();
                            ca1Var.m134768f(iM134781s2 - 4);
                            iM134781s -= iM134781s2;
                        }
                        if ((iM134782t2 & 16) != 0) {
                            iM134781s -= 10;
                        }
                    } else {
                        hn0.m137068a("Skipped ID3 tag with unsupported majorVersion=", iM134782t, "Id3Decoder");
                    }
                    if (iM134782t < 4) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    c21990b = new C21990b(iM134782t, iM134781s, z2);
                } else if ((iM134782t2 & 64) != 0) {
                    oo0.m139506d("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                } else {
                    if (iM134782t < 4 || (iM134782t2 & 128) == 0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    c21990b = new C21990b(iM134782t, iM134781s, z2);
                }
                if (c21990b == null) {
                    return null;
                }
                int iM134763d = ca1Var.m134763d();
                i4 = c21990b.f155059a == 2 ? 6 : 10;
                iM138554g = c21990b.f155061c;
                if (c21990b.f155060b) {
                    iM138554g = m138554g(iM138554g, ca1Var);
                }
                ca1Var.m134764d(iM134763d + iM138554g);
                if (!m138542a(ca1Var, c21990b.f155059a, i4, false)) {
                    if (c21990b.f155059a == 4 || !m138542a(ca1Var, 4, i4, true)) {
                        oo0.m139506d("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + c21990b.f155059a);
                        return null;
                    }
                    z3 = true;
                }
                while (ca1Var.m134753a() >= i4) {
                    id3FrameM138538a = m138538a(c21990b.f155059a, ca1Var, z3, i4, this.f155058a);
                    if (id3FrameM138538a != null) {
                        arrayList.add(id3FrameM138538a);
                    }
                }
                return new Metadata(arrayList);
            }
            oo0.m139506d("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x".concat(String.format("%06X", Integer.valueOf(iM134785w))));
        }
        c21990b = null;
        if (c21990b == null) {
            return null;
        }
        int iM134763d2 = ca1Var.m134763d();
        if (c21990b.f155059a == 2) {
        }
        iM138554g = c21990b.f155061c;
        if (c21990b.f155060b) {
            iM138554g = m138554g(iM138554g, ca1Var);
        }
        ca1Var.m134764d(iM134763d2 + iM138554g);
        if (!m138542a(ca1Var, c21990b.f155059a, i4, false)) {
            if (c21990b.f155059a == 4) {
            }
            oo0.m139506d("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + c21990b.f155059a);
            return null;
        }
        while (ca1Var.m134753a() >= i4) {
            id3FrameM138538a = m138538a(c21990b.f155059a, ca1Var, z3, i4, this.f155058a);
            if (id3FrameM138538a != null) {
                arrayList.add(id3FrameM138538a);
            }
        }
        return new Metadata(arrayList);
    }

    @Override // com.yandex.mobile.ads.impl.yr1
    @Nullable
    /* JADX INFO: renamed from: a */
    protected final Metadata mo116276a(mv0 mv0Var, ByteBuffer byteBuffer) {
        return m138555a(byteBuffer.limit(), byteBuffer.array());
    }
}
