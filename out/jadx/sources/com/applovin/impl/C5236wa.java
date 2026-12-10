package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.applovin.impl.wa */
/* JADX INFO: loaded from: classes6.dex */
public final class C5236wa extends AbstractC4292dk {

    /* JADX INFO: renamed from: b */
    public static final a f60035b = new a() { // from class: com.applovin.impl.f80
        @Override // com.applovin.impl.C5236wa.a
        /* JADX INFO: renamed from: a */
        public final boolean mo47792a(int i3, int i4, int i5, int i6, int i7) {
            return C5236wa.m53424b(i3, i4, i5, i6, i7);
        }
    };

    /* JADX INFO: renamed from: a */
    private final a f60036a;

    /* JADX INFO: renamed from: com.applovin.impl.wa$a */
    /* JADX INFO: loaded from: classes7.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        boolean mo47792a(int i3, int i4, int i5, int i6, int i7);
    }

    /* JADX INFO: renamed from: com.applovin.impl.wa$b */
    /* JADX INFO: loaded from: classes5.dex */
    private static final class b {

        /* JADX INFO: renamed from: a */
        private final int f60037a;

        /* JADX INFO: renamed from: b */
        private final boolean f60038b;

        /* JADX INFO: renamed from: c */
        private final int f60039c;

        public b(int i3, boolean z2, int i4) {
            this.f60037a = i3;
            this.f60038b = z2;
            this.f60039c = i4;
        }
    }

    public C5236wa() {
        this(null);
    }

    public C5236wa(a aVar) {
        this.f60036a = aVar;
    }

    /* JADX INFO: renamed from: a */
    private static int m53407a(int i3) {
        return (i3 == 0 || i3 == 3) ? 1 : 2;
    }

    /* JADX INFO: renamed from: a */
    private static C4312e3 m53408a(C4177ah c4177ah, int i3, int i4, boolean z2, int i5, a aVar) {
        int iM46088d = c4177ah.m46088d();
        int iM53418b = m53418b(c4177ah.m46087c(), iM46088d);
        String str = new String(c4177ah.m46087c(), iM46088d, iM53418b - iM46088d, "ISO-8859-1");
        c4177ah.m46093f(iM53418b + 1);
        int iM46098j = c4177ah.m46098j();
        int iM46098j2 = c4177ah.m46098j();
        long jM46113y = c4177ah.m46113y();
        long j3 = jM46113y == 4294967295L ? -1L : jM46113y;
        long jM46113y2 = c4177ah.m46113y();
        long j4 = jM46113y2 == 4294967295L ? -1L : jM46113y2;
        ArrayList arrayList = new ArrayList();
        int i6 = iM46088d + i3;
        while (c4177ah.m46088d() < i6) {
            AbstractC5273xa abstractC5273xaM53413a = m53413a(i4, c4177ah, z2, i5, aVar);
            if (abstractC5273xaM53413a != null) {
                arrayList.add(abstractC5273xaM53413a);
            }
        }
        return new C4312e3(str, iM46098j, iM46098j2, j3, j4, (AbstractC5273xa[]) arrayList.toArray(new AbstractC5273xa[0]));
    }

    /* JADX INFO: renamed from: a */
    private static C4422h2 m53409a(C4177ah c4177ah, int i3, String str) {
        byte[] bArr = new byte[i3];
        c4177ah.m46083a(bArr, 0, i3);
        return new C4422h2(str, bArr);
    }

    /* JADX INFO: renamed from: a */
    private static C5155u3 m53410a(C4177ah c4177ah, int i3) {
        if (i3 < 4) {
            return null;
        }
        int iM46111w = c4177ah.m46111w();
        String strM53423b = m53423b(iM46111w);
        byte[] bArr = new byte[3];
        c4177ah.m46083a(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i4 = i3 - 4;
        byte[] bArr2 = new byte[i4];
        c4177ah.m46083a(bArr2, 0, i4);
        int iM53419b = m53419b(bArr2, 0, iM46111w);
        String str2 = new String(bArr2, 0, iM53419b, strM53423b);
        int iM53407a = iM53419b + m53407a(iM46111w);
        return new C5155u3(str, str2, m53415a(bArr2, iM53407a, m53419b(bArr2, iM53407a, iM46111w), strM53423b));
    }

    /* JADX INFO: renamed from: a */
    private static C5189v0 m53411a(C4177ah c4177ah, int i3, int i4) {
        int iM53418b;
        String lowerCase;
        int iM46111w = c4177ah.m46111w();
        String strM53423b = m53423b(iM46111w);
        int i5 = i3 - 1;
        byte[] bArr = new byte[i5];
        c4177ah.m46083a(bArr, 0, i5);
        if (i4 == 2) {
            lowerCase = "image/" + Ascii.toLowerCase(new String(bArr, 0, 3, "ISO-8859-1"));
            if ("image/jpg".equals(lowerCase)) {
                lowerCase = "image/jpeg";
            }
            iM53418b = 2;
        } else {
            iM53418b = m53418b(bArr, 0);
            lowerCase = Ascii.toLowerCase(new String(bArr, 0, iM53418b, "ISO-8859-1"));
            if (lowerCase.indexOf(47) == -1) {
                lowerCase = "image/" + lowerCase;
            }
        }
        int i6 = bArr[iM53418b + 1] & 255;
        int i7 = iM53418b + 2;
        int iM53419b = m53419b(bArr, i7, iM46111w);
        return new C5189v0(lowerCase, new String(bArr, i7, iM53419b - i7, strM53423b), i6, m53417a(bArr, iM53419b + m53407a(iM46111w), i5));
    }

    /* JADX INFO: renamed from: a */
    private static b m53412a(C4177ah c4177ah) {
        boolean z2 = false;
        if (c4177ah.m46076a() < 10) {
            AbstractC4791oc.m50452d("Id3Decoder", "Data too short to be an ID3 tag");
            return null;
        }
        int iM46114z = c4177ah.m46114z();
        if (iM46114z != 4801587) {
            AbstractC4791oc.m50452d("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x" + String.format("%06X", Integer.valueOf(iM46114z)));
            return null;
        }
        int iM46111w = c4177ah.m46111w();
        c4177ah.m46095g(1);
        int iM46111w2 = c4177ah.m46111w();
        int iM46110v = c4177ah.m46110v();
        if (iM46111w == 2) {
            if ((iM46111w2 & 64) != 0) {
                AbstractC4791oc.m50452d("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                return null;
            }
        } else if (iM46111w == 3) {
            if ((iM46111w2 & 64) != 0) {
                int iM46098j = c4177ah.m46098j();
                c4177ah.m46095g(iM46098j);
                iM46110v -= iM46098j + 4;
            }
        } else {
            if (iM46111w != 4) {
                AbstractC4791oc.m50452d("Id3Decoder", "Skipped ID3 tag with unsupported majorVersion=" + iM46111w);
                return null;
            }
            if ((iM46111w2 & 64) != 0) {
                int iM46110v2 = c4177ah.m46110v();
                c4177ah.m46095g(iM46110v2 - 4);
                iM46110v -= iM46110v2;
            }
            if ((iM46111w2 & 16) != 0) {
                iM46110v -= 10;
            }
        }
        if (iM46111w < 4 && (iM46111w2 & 128) != 0) {
            z2 = true;
        }
        return new b(iM46111w, z2, iM46110v);
    }

    /* JADX WARN: Code duplicated, block: B:132:0x0195  */
    /* JADX WARN: Code duplicated, block: B:139:0x01a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:145:0x01c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:146:0x01c2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:150:0x01d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:151:0x01da  */
    /* JADX WARN: Code duplicated, block: B:156:0x01e7 A[Catch: all -> 0x011f, UnsupportedEncodingException -> 0x0215, Merged into TryCatch #1 {all -> 0x011f, UnsupportedEncodingException -> 0x0215, blocks: (B:90:0x0119, B:158:0x01f1, B:161:0x0215, B:94:0x0124, B:101:0x013a, B:103:0x0142, B:111:0x015c, B:120:0x0174, B:131:0x018f, B:138:0x01a1, B:144:0x01b0, B:149:0x01c8, B:155:0x01e2, B:156:0x01e7), top: B:168:0x010f }] */
    /* JADX INFO: renamed from: a */
    private static AbstractC5273xa m53413a(int i3, C4177ah c4177ah, boolean z2, int i4, a aVar) {
        int iM46072A;
        int i5;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        AbstractC5273xa abstractC5273xaM53409a;
        int iM46111w = c4177ah.m46111w();
        int iM46111w2 = c4177ah.m46111w();
        int iM46111w3 = c4177ah.m46111w();
        int iM46111w4 = i3 >= 3 ? c4177ah.m46111w() : 0;
        if (i3 == 4) {
            iM46072A = c4177ah.m46072A();
            if (!z2) {
                iM46072A = (((iM46072A >> 24) & 255) << 21) | (iM46072A & 255) | (((iM46072A >> 8) & 255) << 7) | (((iM46072A >> 16) & 255) << 14);
            }
        } else {
            iM46072A = i3 == 3 ? c4177ah.m46072A() : c4177ah.m46114z();
        }
        int iM53431g = iM46072A;
        int iM46074C = i3 >= 3 ? c4177ah.m46074C() : 0;
        if (iM46111w == 0 && iM46111w2 == 0 && iM46111w3 == 0 && iM46111w4 == 0 && iM53431g == 0 && iM46074C == 0) {
            c4177ah.m46093f(c4177ah.m46090e());
            return null;
        }
        int iM46088d = c4177ah.m46088d() + iM53431g;
        if (iM46088d > c4177ah.m46090e()) {
            AbstractC4791oc.m50452d("Id3Decoder", "Frame size exceeds remaining tag data");
            c4177ah.m46093f(c4177ah.m46090e());
            return null;
        }
        if (aVar != null) {
            i5 = iM46088d;
            if (!aVar.mo47792a(i3, iM46111w, iM46111w2, iM46111w3, iM46111w4)) {
                c4177ah.m46093f(i5);
                return null;
            }
        } else {
            i5 = iM46088d;
        }
        if (i3 == 3) {
            int i6 = iM46074C;
            z7 = (i6 & 128) != 0;
            z5 = (i6 & 64) != 0;
            z6 = false;
            z3 = (i6 & 32) != 0;
            z4 = z7;
        } else {
            int i7 = iM46074C;
            if (i3 == 4) {
                z3 = (i7 & 64) != 0;
                z4 = (i7 & 8) != 0;
                z5 = (i7 & 4) != 0;
                z6 = (i7 & 2) != 0;
                if ((i7 & 1) != 0) {
                    z7 = true;
                }
            } else {
                z3 = false;
                z4 = false;
                z5 = false;
                z6 = false;
            }
            z7 = false;
        }
        if (z4 || z5) {
            AbstractC4791oc.m50452d(r4, "Skipping unsupported compressed or encrypted frame");
            c4177ah.m46093f(i5);
            return null;
        }
        if (z3) {
            iM53431g--;
            c4177ah.m46095g(1);
        }
        if (z7) {
            iM53431g -= 4;
            c4177ah.m46095g(4);
        }
        if (z6) {
            iM53431g = m53431g(c4177ah, iM53431g);
        }
        try {
            if (iM46111w == 84 && iM46111w2 == 88 && iM46111w3 == 88 && (i3 == 2 || iM46111w4 == 88)) {
                abstractC5273xaM53409a = m53429e(c4177ah, iM53431g);
            } else if (iM46111w == 84) {
                abstractC5273xaM53409a = m53422b(c4177ah, iM53431g, m53414a(i3, iM46111w, iM46111w2, iM46111w3, iM46111w4));
            } else if (iM46111w == 87 && iM46111w2 == 88 && iM46111w3 == 88 && (i3 == 2 || iM46111w4 == 88)) {
                abstractC5273xaM53409a = m53430f(c4177ah, iM53431g);
            } else if (iM46111w == 87) {
                abstractC5273xaM53409a = m53426c(c4177ah, iM53431g, m53414a(i3, iM46111w, iM46111w2, iM46111w3, iM46111w4));
            } else if (iM46111w == 80 && iM46111w2 == 82 && iM46111w3 == 73 && iM46111w4 == 86) {
                abstractC5273xaM53409a = m53428d(c4177ah, iM53431g);
            } else if (iM46111w == 71 && iM46111w2 == 69 && iM46111w3 == 79 && (iM46111w4 == 66 || i3 == 2)) {
                abstractC5273xaM53409a = m53421b(c4177ah, iM53431g);
            } else if (i3 == 2) {
                if (iM46111w == 80 && iM46111w2 == 73 && iM46111w3 == 67) {
                    abstractC5273xaM53409a = m53411a(c4177ah, iM53431g, i3);
                } else if (iM46111w != 67 && iM46111w2 == 79 && iM46111w3 == 77 && (iM46111w4 == 77 || i3 == 2)) {
                    abstractC5273xaM53409a = m53410a(c4177ah, iM53431g);
                } else if (iM46111w != 67 && iM46111w2 == 72 && iM46111w3 == 65 && iM46111w4 == 80) {
                    abstractC5273xaM53409a = m53408a(c4177ah, iM53431g, i3, z2, i4, aVar);
                } else if (iM46111w != 67 && iM46111w2 == 84 && iM46111w3 == 79 && iM46111w4 == 67) {
                    abstractC5273xaM53409a = m53420b(c4177ah, iM53431g, i3, z2, i4, aVar);
                } else if (iM46111w != 77 && iM46111w2 == 76 && iM46111w3 == 76 && iM46111w4 == 84) {
                    abstractC5273xaM53409a = m53425c(c4177ah, iM53431g);
                } else {
                    abstractC5273xaM53409a = m53409a(c4177ah, iM53431g, m53414a(i3, iM46111w, iM46111w2, iM46111w3, iM46111w4));
                }
            } else if (iM46111w == 65 && iM46111w2 == 80 && iM46111w3 == 73 && iM46111w4 == 67) {
                abstractC5273xaM53409a = m53411a(c4177ah, iM53431g, i3);
            } else if (iM46111w != 67) {
                if (iM46111w != 67) {
                    if (iM46111w != 67) {
                        if (iM46111w != 77) {
                            abstractC5273xaM53409a = m53409a(c4177ah, iM53431g, m53414a(i3, iM46111w, iM46111w2, iM46111w3, iM46111w4));
                        } else {
                            abstractC5273xaM53409a = m53409a(c4177ah, iM53431g, m53414a(i3, iM46111w, iM46111w2, iM46111w3, iM46111w4));
                        }
                    } else if (iM46111w != 77) {
                        abstractC5273xaM53409a = m53409a(c4177ah, iM53431g, m53414a(i3, iM46111w, iM46111w2, iM46111w3, iM46111w4));
                    } else {
                        abstractC5273xaM53409a = m53409a(c4177ah, iM53431g, m53414a(i3, iM46111w, iM46111w2, iM46111w3, iM46111w4));
                    }
                } else if (iM46111w != 67) {
                    if (iM46111w != 77) {
                        abstractC5273xaM53409a = m53409a(c4177ah, iM53431g, m53414a(i3, iM46111w, iM46111w2, iM46111w3, iM46111w4));
                    } else {
                        abstractC5273xaM53409a = m53409a(c4177ah, iM53431g, m53414a(i3, iM46111w, iM46111w2, iM46111w3, iM46111w4));
                    }
                } else if (iM46111w != 77) {
                    abstractC5273xaM53409a = m53409a(c4177ah, iM53431g, m53414a(i3, iM46111w, iM46111w2, iM46111w3, iM46111w4));
                } else {
                    abstractC5273xaM53409a = m53409a(c4177ah, iM53431g, m53414a(i3, iM46111w, iM46111w2, iM46111w3, iM46111w4));
                }
            } else if (iM46111w != 67) {
                if (iM46111w != 67) {
                    if (iM46111w != 77) {
                        abstractC5273xaM53409a = m53409a(c4177ah, iM53431g, m53414a(i3, iM46111w, iM46111w2, iM46111w3, iM46111w4));
                    } else {
                        abstractC5273xaM53409a = m53409a(c4177ah, iM53431g, m53414a(i3, iM46111w, iM46111w2, iM46111w3, iM46111w4));
                    }
                } else if (iM46111w != 77) {
                    abstractC5273xaM53409a = m53409a(c4177ah, iM53431g, m53414a(i3, iM46111w, iM46111w2, iM46111w3, iM46111w4));
                } else {
                    abstractC5273xaM53409a = m53409a(c4177ah, iM53431g, m53414a(i3, iM46111w, iM46111w2, iM46111w3, iM46111w4));
                }
            } else if (iM46111w != 67) {
                if (iM46111w != 77) {
                    abstractC5273xaM53409a = m53409a(c4177ah, iM53431g, m53414a(i3, iM46111w, iM46111w2, iM46111w3, iM46111w4));
                } else {
                    abstractC5273xaM53409a = m53409a(c4177ah, iM53431g, m53414a(i3, iM46111w, iM46111w2, iM46111w3, iM46111w4));
                }
            } else if (iM46111w != 77) {
                abstractC5273xaM53409a = m53409a(c4177ah, iM53431g, m53414a(i3, iM46111w, iM46111w2, iM46111w3, iM46111w4));
            } else {
                abstractC5273xaM53409a = m53409a(c4177ah, iM53431g, m53414a(i3, iM46111w, iM46111w2, iM46111w3, iM46111w4));
            }
            if (abstractC5273xaM53409a == null) {
                AbstractC4791oc.m50452d("Id3Decoder", "Failed to decode frame: id=" + m53414a(i3, iM46111w, iM46111w2, iM46111w3, iM46111w4) + ", frameSize=" + iM53431g);
            }
            c4177ah.m46093f(i5);
            return abstractC5273xaM53409a;
        } catch (UnsupportedEncodingException unused) {
            AbstractC4791oc.m50452d(r4, "Unsupported character encoding");
            return null;
        } finally {
            c4177ah.m46093f(i5);
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m53414a(int i3, int i4, int i5, int i6, int i7) {
        return i3 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7));
    }

    /* JADX INFO: renamed from: a */
    private static String m53415a(byte[] bArr, int i3, int i4, String str) {
        return (i4 <= i3 || i4 > bArr.length) ? "" : new String(bArr, i3, i4 - i3, str);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m53416a(C4177ah c4177ah, int i3, int i4, boolean z2) {
        int iM46114z;
        long jM46114z;
        int iM46074C;
        int i5;
        int iM46088d = c4177ah.m46088d();
        while (true) {
            try {
                boolean z3 = true;
                if (c4177ah.m46076a() < i4) {
                    c4177ah.m46093f(iM46088d);
                    return true;
                }
                if (i3 >= 3) {
                    iM46114z = c4177ah.m46098j();
                    jM46114z = c4177ah.m46113y();
                    iM46074C = c4177ah.m46074C();
                } else {
                    iM46114z = c4177ah.m46114z();
                    jM46114z = c4177ah.m46114z();
                    iM46074C = 0;
                }
                if (iM46114z == 0 && jM46114z == 0 && iM46074C == 0) {
                    c4177ah.m46093f(iM46088d);
                    return true;
                }
                if (i3 == 4 && !z2) {
                    if ((8421504 & jM46114z) != 0) {
                        c4177ah.m46093f(iM46088d);
                        return false;
                    }
                    jM46114z = (((jM46114z >> 24) & 255) << 21) | (jM46114z & 255) | (((jM46114z >> 8) & 255) << 7) | (((jM46114z >> 16) & 255) << 14);
                }
                if (i3 == 4) {
                    i5 = (iM46074C & 64) != 0 ? 1 : 0;
                    if ((iM46074C & 1) == 0) {
                        z3 = false;
                    }
                } else {
                    if (i3 == 3) {
                        i5 = (iM46074C & 32) != 0 ? 1 : 0;
                        if ((iM46074C & 128) == 0) {
                        }
                    } else {
                        i5 = 0;
                    }
                    z3 = false;
                }
                if (z3) {
                    i5 += 4;
                }
                if (jM46114z < i5) {
                    c4177ah.m46093f(iM46088d);
                    return false;
                }
                if (c4177ah.m46076a() < jM46114z) {
                    c4177ah.m46093f(iM46088d);
                    return false;
                }
                c4177ah.m46095g((int) jM46114z);
            } catch (Throwable th) {
                c4177ah.m46093f(iM46088d);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m53417a(byte[] bArr, int i3, int i4) {
        return i4 <= i3 ? AbstractC5288xp.f60492f : Arrays.copyOfRange(bArr, i3, i4);
    }

    /* JADX INFO: renamed from: b */
    private static int m53418b(byte[] bArr, int i3) {
        while (i3 < bArr.length) {
            if (bArr[i3] == 0) {
                return i3;
            }
            i3++;
        }
        return bArr.length;
    }

    /* JADX INFO: renamed from: b */
    private static int m53419b(byte[] bArr, int i3, int i4) {
        int iM53418b = m53418b(bArr, i3);
        if (i4 == 0 || i4 == 3) {
            return iM53418b;
        }
        while (iM53418b < bArr.length - 1) {
            if ((iM53418b - i3) % 2 == 0 && bArr[iM53418b + 1] == 0) {
                return iM53418b;
            }
            iM53418b = m53418b(bArr, iM53418b + 1);
        }
        return bArr.length;
    }

    /* JADX INFO: renamed from: b */
    private static C4349f3 m53420b(C4177ah c4177ah, int i3, int i4, boolean z2, int i5, a aVar) {
        int iM46088d = c4177ah.m46088d();
        int iM53418b = m53418b(c4177ah.m46087c(), iM46088d);
        String str = new String(c4177ah.m46087c(), iM46088d, iM53418b - iM46088d, "ISO-8859-1");
        c4177ah.m46093f(iM53418b + 1);
        int iM46111w = c4177ah.m46111w();
        boolean z3 = (iM46111w & 2) != 0;
        boolean z4 = (iM46111w & 1) != 0;
        int iM46111w2 = c4177ah.m46111w();
        String[] strArr = new String[iM46111w2];
        for (int i6 = 0; i6 < iM46111w2; i6++) {
            int iM46088d2 = c4177ah.m46088d();
            int iM53418b2 = m53418b(c4177ah.m46087c(), iM46088d2);
            strArr[i6] = new String(c4177ah.m46087c(), iM46088d2, iM53418b2 - iM46088d2, "ISO-8859-1");
            c4177ah.m46093f(iM53418b2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i7 = iM46088d + i3;
        while (c4177ah.m46088d() < i7) {
            AbstractC5273xa abstractC5273xaM53413a = m53413a(i4, c4177ah, z2, i5, aVar);
            if (abstractC5273xaM53413a != null) {
                arrayList.add(abstractC5273xaM53413a);
            }
        }
        return new C4349f3(str, z3, z4, strArr, (AbstractC5273xa[]) arrayList.toArray(new AbstractC5273xa[0]));
    }

    /* JADX INFO: renamed from: b */
    private static C5346z9 m53421b(C4177ah c4177ah, int i3) {
        int iM46111w = c4177ah.m46111w();
        String strM53423b = m53423b(iM46111w);
        int i4 = i3 - 1;
        byte[] bArr = new byte[i4];
        c4177ah.m46083a(bArr, 0, i4);
        int iM53418b = m53418b(bArr, 0);
        String str = new String(bArr, 0, iM53418b, "ISO-8859-1");
        int i5 = iM53418b + 1;
        int iM53419b = m53419b(bArr, i5, iM46111w);
        String strM53415a = m53415a(bArr, i5, iM53419b, strM53423b);
        int iM53407a = iM53419b + m53407a(iM46111w);
        int iM53419b2 = m53419b(bArr, iM53407a, iM46111w);
        return new C5346z9(str, strM53415a, m53415a(bArr, iM53407a, iM53419b2, strM53423b), m53417a(bArr, iM53419b2 + m53407a(iM46111w), i4));
    }

    /* JADX INFO: renamed from: b */
    private static C5360zn m53422b(C4177ah c4177ah, int i3, String str) {
        if (i3 < 1) {
            return null;
        }
        int iM46111w = c4177ah.m46111w();
        String strM53423b = m53423b(iM46111w);
        int i4 = i3 - 1;
        byte[] bArr = new byte[i4];
        c4177ah.m46083a(bArr, 0, i4);
        return new C5360zn(str, null, new String(bArr, 0, m53419b(bArr, 0, iM46111w), strM53423b));
    }

    /* JADX INFO: renamed from: b */
    private static String m53423b(int i3) {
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
    public static /* synthetic */ boolean m53424b(int i3, int i4, int i5, int i6, int i7) {
        return false;
    }

    /* JADX INFO: renamed from: c */
    private static C4472if m53425c(C4177ah c4177ah, int i3) {
        int iM46074C = c4177ah.m46074C();
        int iM46114z = c4177ah.m46114z();
        int iM46114z2 = c4177ah.m46114z();
        int iM46111w = c4177ah.m46111w();
        int iM46111w2 = c4177ah.m46111w();
        C5353zg c5353zg = new C5353zg();
        c5353zg.m54472a(c4177ah);
        int i4 = ((i3 - 10) * 8) / (iM46111w + iM46111w2);
        int[] iArr = new int[i4];
        int[] iArr2 = new int[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            int iM54469a = c5353zg.m54469a(iM46111w);
            int iM54469a2 = c5353zg.m54469a(iM46111w2);
            iArr[i5] = iM54469a;
            iArr2[i5] = iM54469a2;
        }
        return new C4472if(iM46074C, iM46114z, iM46114z2, iArr, iArr2);
    }

    /* JADX INFO: renamed from: c */
    private static C5177up m53426c(C4177ah c4177ah, int i3, String str) {
        byte[] bArr = new byte[i3];
        c4177ah.m46083a(bArr, 0, i3);
        return new C5177up(str, null, new String(bArr, 0, m53418b(bArr, 0), "ISO-8859-1"));
    }

    /* JADX INFO: renamed from: d */
    private static C5206vh m53428d(C4177ah c4177ah, int i3) {
        byte[] bArr = new byte[i3];
        c4177ah.m46083a(bArr, 0, i3);
        int iM53418b = m53418b(bArr, 0);
        return new C5206vh(new String(bArr, 0, iM53418b, "ISO-8859-1"), m53417a(bArr, iM53418b + 1, i3));
    }

    /* JADX INFO: renamed from: e */
    private static C5360zn m53429e(C4177ah c4177ah, int i3) {
        if (i3 < 1) {
            return null;
        }
        int iM46111w = c4177ah.m46111w();
        String strM53423b = m53423b(iM46111w);
        int i4 = i3 - 1;
        byte[] bArr = new byte[i4];
        c4177ah.m46083a(bArr, 0, i4);
        int iM53419b = m53419b(bArr, 0, iM46111w);
        String str = new String(bArr, 0, iM53419b, strM53423b);
        int iM53407a = iM53419b + m53407a(iM46111w);
        return new C5360zn("TXXX", str, m53415a(bArr, iM53407a, m53419b(bArr, iM53407a, iM46111w), strM53423b));
    }

    /* JADX INFO: renamed from: f */
    private static C5177up m53430f(C4177ah c4177ah, int i3) {
        if (i3 < 1) {
            return null;
        }
        int iM46111w = c4177ah.m46111w();
        String strM53423b = m53423b(iM46111w);
        int i4 = i3 - 1;
        byte[] bArr = new byte[i4];
        c4177ah.m46083a(bArr, 0, i4);
        int iM53419b = m53419b(bArr, 0, iM46111w);
        String str = new String(bArr, 0, iM53419b, strM53423b);
        int iM53407a = iM53419b + m53407a(iM46111w);
        return new C5177up("WXXX", str, m53415a(bArr, iM53407a, m53418b(bArr, iM53407a), "ISO-8859-1"));
    }

    /* JADX INFO: renamed from: g */
    private static int m53431g(C4177ah c4177ah, int i3) {
        byte[] bArrM46087c = c4177ah.m46087c();
        int iM46088d = c4177ah.m46088d();
        int i4 = iM46088d;
        while (true) {
            int i5 = i4 + 1;
            if (i5 >= iM46088d + i3) {
                return i3;
            }
            if ((bArrM46087c[i4] & 255) == 255 && bArrM46087c[i5] == 0) {
                System.arraycopy(bArrM46087c, i4 + 2, bArrM46087c, i5, (i3 - (i4 - iM46088d)) - 2);
                i3--;
            }
            i4 = i5;
        }
    }

    @Override // com.applovin.impl.AbstractC4292dk
    /* JADX INFO: renamed from: a */
    protected C4175af mo45732a(C4287df c4287df, ByteBuffer byteBuffer) {
        return m53432a(byteBuffer.array(), byteBuffer.limit());
    }

    /* JADX INFO: renamed from: a */
    public C4175af m53432a(byte[] bArr, int i3) {
        ArrayList arrayList = new ArrayList();
        C4177ah c4177ah = new C4177ah(bArr, i3);
        b bVarM53412a = m53412a(c4177ah);
        if (bVarM53412a == null) {
            return null;
        }
        int iM46088d = c4177ah.m46088d();
        int i4 = bVarM53412a.f60037a == 2 ? 6 : 10;
        int iM53431g = bVarM53412a.f60039c;
        if (bVarM53412a.f60038b) {
            iM53431g = m53431g(c4177ah, bVarM53412a.f60039c);
        }
        c4177ah.m46091e(iM46088d + iM53431g);
        boolean z2 = false;
        if (!m53416a(c4177ah, bVarM53412a.f60037a, i4, false)) {
            if (bVarM53412a.f60037a != 4 || !m53416a(c4177ah, 4, i4, true)) {
                AbstractC4791oc.m50452d("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + bVarM53412a.f60037a);
                return null;
            }
            z2 = true;
        }
        while (c4177ah.m46076a() >= i4) {
            AbstractC5273xa abstractC5273xaM53413a = m53413a(bVarM53412a.f60037a, c4177ah, z2, i4, this.f60036a);
            if (abstractC5273xaM53413a != null) {
                arrayList.add(abstractC5273xaM53413a);
            }
        }
        return new C4175af(arrayList);
    }
}
