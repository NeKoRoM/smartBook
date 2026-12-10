package com.facebook.ads.redexgen.core;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Region;
import android.util.Log;
import android.util.SparseArray;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.protobuf.DescriptorProtos;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.GC */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8031GC {
    public static byte[] A07;
    public static String[] A08 = {"8ynjxGuvqhEK6HfwGz4huo4aEJumTbl9", "NQLxoEekrmTrbdkQbYiEmw9U8A", "A7wePrDRFUe5oDe3z7CQumm14hMskdd5", "dWtbDx1", "U1JmOT8CtllLd5omv4HbWcgryxPwPNTJ", "82VKBP1", "VTB1AgJpGnH13J8WHYKYhxqoccEXo0Al", "jD6Ac3Tj6h7jGdKoRkcqzsP79IKcaoo7"};
    public static final byte[] A09;
    public static final byte[] A0A;
    public static final byte[] A0B;
    public Bitmap A00;
    public final Canvas A01;
    public final Paint A02 = new Paint();
    public final Paint A03;
    public final C8023G4 A04;
    public final C8024G5 A05;
    public final C8030GB A06;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C8023G4 A04(C8144I3 c8144i3, int i3) {
        int[] iArr;
        int iA04;
        int iA05;
        int iA06;
        int iA07;
        int i4 = 8;
        int iA08 = c8144i3.A04(8);
        c8144i3.A08(8);
        int i5 = i3 - 2;
        int[] iArrA0F = A0F();
        int[] iArrA0G = A0G();
        int[] iArrA0H = A0H();
        while (i5 > 0) {
            int iA09 = c8144i3.A04(i4);
            int iA010 = c8144i3.A04(i4);
            int i6 = i5 - 2;
            if ((iA010 & 128) != 0) {
                iArr = iArrA0F;
            } else {
                iArr = (iA010 & 64) != 0 ? iArrA0G : iArrA0H;
            }
            if ((iA010 & 1) != 0) {
                iA04 = c8144i3.A04(i4);
                iA05 = c8144i3.A04(i4);
                iA06 = c8144i3.A04(i4);
                iA07 = c8144i3.A04(i4);
                i5 = i6 - 4;
            } else {
                iA04 = c8144i3.A04(6) << 2;
                iA05 = c8144i3.A04(4) << 4;
                iA06 = c8144i3.A04(4) << 4;
                iA07 = c8144i3.A04(2) << 6;
                i5 = i6 - 2;
            }
            if (iA04 == 0) {
                iA05 = 0;
                iA06 = 0;
                iA07 = 255;
            }
            iArr[iA09] = A00((byte) (255 - (iA07 & 255)), AbstractC8161IK.A06((int) (((double) iA04) + (((double) (iA05 - 128)) * 1.402d)), 0, 255), AbstractC8161IK.A06((int) ((((double) iA04) - (((double) (iA06 - 128)) * 0.34414d)) - (((double) (iA05 - 128)) * 0.71414d)), 0, 255), AbstractC8161IK.A06((int) (((double) iA04) + (((double) (iA06 - 128)) * 1.772d)), 0, 255));
            i4 = 8;
        }
        return new C8023G4(iA08, iArrA0F, iArrA0G, iArrA0H);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C8024G5 A05(C8144I3 c8144i3) {
        int iA04;
        int iA05;
        int iA06;
        int iA07;
        c8144i3.A08(4);
        boolean zA0F = c8144i3.A0F();
        c8144i3.A08(3);
        int iA08 = c8144i3.A04(16);
        int iA09 = c8144i3.A04(16);
        if (zA0F) {
            iA04 = c8144i3.A04(16);
            iA07 = c8144i3.A04(16);
            iA05 = c8144i3.A04(16);
            iA06 = c8144i3.A04(16);
        } else {
            iA04 = 0;
            iA05 = 0;
            iA06 = iA09;
            iA07 = iA08;
        }
        return new C8024G5(iA08, iA09, iA04, iA07, iA05, iA06);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C8028G9 A08(C8144I3 c8144i3, int i3) {
        int i4 = 8;
        int iA04 = c8144i3.A04(8);
        c8144i3.A08(4);
        boolean zA0F = c8144i3.A0F();
        c8144i3.A08(3);
        int iA05 = c8144i3.A04(16);
        int iA06 = c8144i3.A04(16);
        int iA07 = c8144i3.A04(3);
        int iA08 = c8144i3.A04(3);
        c8144i3.A08(2);
        int iA09 = c8144i3.A04(8);
        int iA010 = c8144i3.A04(8);
        int iA011 = c8144i3.A04(4);
        int iA012 = c8144i3.A04(2);
        c8144i3.A08(2);
        int i5 = i3 - 10;
        SparseArray sparseArray = new SparseArray();
        while (i5 > 0) {
            int iA013 = c8144i3.A04(16);
            int iA014 = c8144i3.A04(2);
            int iA015 = c8144i3.A04(2);
            int iA016 = c8144i3.A04(12);
            c8144i3.A08(4);
            int iA017 = c8144i3.A04(12);
            i5 -= 6;
            int iA018 = 0;
            int iA019 = 0;
            if (iA014 == 1 || iA014 == 2) {
                iA018 = c8144i3.A04(i4);
                iA019 = c8144i3.A04(i4);
                i5 -= 2;
                String[] strArr = A08;
                if (strArr[5].length() != strArr[3].length()) {
                    throw new RuntimeException();
                }
                A08[1] = "TVBzy0qXZAp8MmoWSjJzaLxcgs";
            }
            sparseArray.put(iA013, new C8029GA(iA014, iA015, iA016, iA017, iA018, iA019));
            i4 = 8;
        }
        return new C8028G9(iA04, zA0F, iA05, iA06, iA07, iA08, iA09, iA010, iA011, iA012, sparseArray);
    }

    public static String A09(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 2);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0A() {
        A07 = new byte[]{121, -106, -87, -106, 85, -101, -98, -102, -95, -103, 85, -95, -102, -93, -100, -87, -99, 85, -102, -83, -104, -102, -102, -103, -88, 85, -95, -98, -94, -98, -87, -74, -24, -44, -62, -45, -28, -27, -41, -28};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final List<C8011Fs> A0I(byte[] bArr, int i3) {
        C8144I3 c8144i3 = new C8144I3(bArr, i3);
        while (c8144i3.A01() >= 48 && c8144i3.A04(8) == 15) {
            A0C(c8144i3, this.A06);
        }
        if (this.A06.A01 == null) {
            return Collections.emptyList();
        }
        C8024G5 c8024g5 = this.A06.A00 != null ? this.A06.A00 : this.A05;
        if (this.A00 == null || c8024g5.A05 + 1 != this.A00.getWidth() || c8024g5.A00 + 1 != this.A00.getHeight()) {
            this.A00 = Bitmap.createBitmap(c8024g5.A05 + 1, c8024g5.A00 + 1, Bitmap.Config.ARGB_8888);
            this.A01.setBitmap(this.A00);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray<C8027G8> sparseArray = this.A06.A01.A03;
        for (int i4 = 0; i4 < sparseArray.size(); i4++) {
            C8027G8 c8027g8ValueAt = sparseArray.valueAt(i4);
            C8028G9 c8028g9 = this.A06.A08.get(sparseArray.keyAt(i4));
            int i5 = c8027g8ValueAt.A00 + c8024g5.A02;
            int i6 = c8027g8ValueAt.A01 + c8024g5.A04;
            int iMin = Math.min(c8028g9.A08 + i5, c8024g5.A01);
            int i7 = c8028g9.A02 + i6;
            int i8 = c8024g5.A03;
            if (A08[4].charAt(24) == 'N') {
                throw new RuntimeException();
            }
            A08[4] = "3k1bLSmeVMMbgOcaW30zy1SdV300Zn1R";
            this.A01.clipRect(i5, i6, iMin, Math.min(i7, i8), Region.Op.REPLACE);
            C8023G4 c8023g4 = this.A06.A06.get(c8028g9.A00);
            if (c8023g4 == null && (c8023g4 = this.A06.A04.get(c8028g9.A00)) == null) {
                c8023g4 = this.A04;
            }
            SparseArray<C8029GA> sparseArray2 = c8028g9.A09;
            String[] strArr = A08;
            if (strArr[5].length() != strArr[3].length()) {
                throw new RuntimeException();
            }
            A08[1] = "JjoMguGs1qt7GN1pTvjIzDQaCf";
            int i9 = 0;
            while (i9 < sparseArray2.size()) {
                int iKeyAt = sparseArray2.keyAt(i9);
                C8029GA c8029gaValueAt = sparseArray2.valueAt(i9);
                C8025G6 c8025g6 = this.A06.A07.get(iKeyAt);
                if (c8025g6 == null) {
                    c8025g6 = this.A06.A05.get(iKeyAt);
                }
                if (c8025g6 != null) {
                    A0B(c8025g6, c8023g4, c8028g9.A01, i5 + c8029gaValueAt.A02, i6 + c8029gaValueAt.A05, c8025g6.A01 ? null : this.A02, this.A01);
                }
                i9++;
                if (A08[2].charAt(19) != '3') {
                    String[] strArr2 = A08;
                    strArr2[5] = "xSTCNLC";
                    strArr2[3] = "SHujbXn";
                } else {
                    A08[6] = "3gGlAGYtRyGpn5rL0vQCRHGDsmQahIPQ";
                }
            }
            if (c8028g9.A0A) {
                this.A03.setColor(c8028g9.A01 == 3 ? c8023g4.A03[c8028g9.A07] : c8028g9.A01 == 2 ? c8023g4.A02[c8028g9.A06] : c8023g4.A01[c8028g9.A05]);
                this.A01.drawRect(i5, i6, c8028g9.A08 + i5, c8028g9.A02 + i6, this.A03);
            }
            arrayList.add(new C8011Fs(Bitmap.createBitmap(this.A00, i5, i6, c8028g9.A08, c8028g9.A02), i5 / c8024g5.A05, 0, i6 / c8024g5.A00, 0, c8028g9.A08 / c8024g5.A05, c8028g9.A02 / c8024g5.A00));
            this.A01.drawColor(0, PorterDuff.Mode.CLEAR);
        }
        return arrayList;
    }

    static {
        A0A();
        A09 = new byte[]{0, 7, 8, Ascii.f52489SI};
        A0A = new byte[]{0, 119, -120, -1};
        A0B = new byte[]{0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    }

    public C8031GC(int i3, int i4) {
        this.A02.setStyle(Paint.Style.FILL_AND_STROKE);
        this.A02.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        this.A02.setPathEffect(null);
        this.A03 = new Paint();
        this.A03.setStyle(Paint.Style.FILL);
        this.A03.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        this.A03.setPathEffect(null);
        this.A01 = new Canvas();
        this.A05 = new C8024G5(719, 575, 0, 719, 0, 575);
        this.A04 = new C8023G4(0, A0F(), A0G(), A0H());
        this.A06 = new C8030GB(i3, i4);
    }

    public static int A00(int i3, int i4, int i5, int i6) {
        return (i3 << 24) | (i4 << 16) | (i5 << 8) | i6;
    }

    public static int A01(C8144I3 c8144i3, int[] iArr, byte[] bArr, int i3, int i4, Paint paint, Canvas canvas) {
        int i5 = i3;
        boolean z2 = false;
        do {
            int iA04 = 0;
            int iA05 = c8144i3.A04(2);
            if (A08[4].charAt(24) != 'N') {
                A08[4] = "HrbNpNFlv98dQSYIGN1QikeC8F3JgSwg";
                if (iA05 != 0) {
                    iA04 = 1;
                } else if (c8144i3.A0F()) {
                    iA04 = c8144i3.A04(3) + 3;
                    iA05 = c8144i3.A04(2);
                } else if (c8144i3.A0F()) {
                    iA04 = 1;
                    if (A08[2].charAt(19) != '3') {
                        A08[4] = "HLIBFdOcBcQ13vsz9vC4X3h7S8RvBqZM";
                        iA05 = 0;
                    }
                } else {
                    switch (c8144i3.A04(2)) {
                        case 0:
                            z2 = true;
                            iA05 = 0;
                            break;
                        case 1:
                            iA04 = 2;
                            iA05 = 0;
                            break;
                        case 2:
                            iA04 = c8144i3.A04(4) + 12;
                            iA05 = c8144i3.A04(2);
                            break;
                        case 3:
                            iA04 = c8144i3.A04(8) + 29;
                            iA05 = c8144i3.A04(2);
                            break;
                        default:
                            iA05 = 0;
                            break;
                    }
                }
                if (iA04 != 0 && paint != null) {
                    if (bArr != null) {
                        iA05 = bArr[iA05];
                    }
                    paint.setColor(iArr[iA05]);
                    canvas.drawRect(i5, i4, i5 + iA04, i4 + 1, paint);
                }
                i5 += iA04;
            }
            throw new RuntimeException();
        } while (!z2);
        return i5;
    }

    public static int A02(C8144I3 c8144i3, int[] iArr, byte[] bArr, int i3, int i4, Paint paint, Canvas canvas) {
        int i5 = i3;
        boolean z2 = false;
        do {
            int peek = 0;
            int iA04 = c8144i3.A04(4);
            if (iA04 != 0) {
                peek = 1;
            } else if (!c8144i3.A0F()) {
                int iA05 = c8144i3.A04(3);
                if (iA05 != 0) {
                    peek = iA05 + 2;
                    iA04 = 0;
                } else {
                    z2 = true;
                    iA04 = 0;
                }
            } else if (!c8144i3.A0F()) {
                peek = c8144i3.A04(2) + 4;
                iA04 = c8144i3.A04(4);
            } else {
                switch (c8144i3.A04(2)) {
                    case 0:
                        peek = 1;
                        iA04 = 0;
                        break;
                    case 1:
                        peek = 2;
                        iA04 = 0;
                        break;
                    case 2:
                        peek = c8144i3.A04(4) + 9;
                        iA04 = c8144i3.A04(4);
                        break;
                    case 3:
                        peek = c8144i3.A04(8) + 25;
                        iA04 = c8144i3.A04(4);
                        break;
                    default:
                        iA04 = 0;
                        break;
                }
            }
            if (peek != 0 && paint != null) {
                if (bArr != null) {
                    iA04 = bArr[iA04];
                }
                int i6 = iArr[iA04];
                String[] strArr = A08;
                if (strArr[5].length() != strArr[3].length()) {
                    throw new RuntimeException();
                }
                A08[6] = "99qTAMz5ObSXEsnosFsE0iIiJXmhlgSb";
                paint.setColor(i6);
                canvas.drawRect(i5, i4, i5 + peek, i4 + 1, paint);
            }
            i5 += peek;
        } while (!z2);
        return i5;
    }

    public static int A03(C8144I3 c8144i3, int[] iArr, byte[] bArr, int i3, int i4, Paint paint, Canvas canvas) {
        int iA04;
        boolean z2 = false;
        do {
            int iA05 = c8144i3.A04(8);
            if (iA05 != 0) {
                iA04 = 1;
            } else if (!c8144i3.A0F()) {
                iA04 = c8144i3.A04(7);
                if (iA04 != 0) {
                    iA05 = 0;
                } else {
                    z2 = true;
                    iA04 = 0;
                    iA05 = 0;
                }
            } else {
                iA04 = c8144i3.A04(7);
                iA05 = c8144i3.A04(8);
            }
            if (iA04 != 0 && paint != null) {
                if (bArr != null) {
                    iA05 = bArr[iA05];
                }
                paint.setColor(iArr[iA05]);
                canvas.drawRect(i3, i4, i3 + iA04, i4 + 1, paint);
            }
            i3 += iA04;
            if (A08[2].charAt(19) == '3') {
                throw new RuntimeException();
            }
            A08[6] = "VUlHAiRwnKVSYNNIm22gyVEFvpJ5tK4N";
        } while (!z2);
        return i3;
    }

    public static C8025G6 A06(C8144I3 c8144i3) {
        int iA04 = c8144i3.A04(16);
        c8144i3.A08(4);
        int objectCodingMethod = c8144i3.A04(2);
        boolean zA0F = c8144i3.A0F();
        c8144i3.A08(1);
        byte[] bottomFieldData = null;
        byte[] bArr = null;
        if (objectCodingMethod == 1) {
            int numberOfCodes = c8144i3.A04(8);
            c8144i3.A08(numberOfCodes * 16);
        } else if (objectCodingMethod == 0) {
            int iA05 = c8144i3.A04(16);
            int topFieldDataLength = c8144i3.A04(16);
            if (iA05 > 0) {
                bottomFieldData = new byte[iA05];
                int objectId = A08[2].charAt(19);
                if (objectId == 51) {
                    throw new RuntimeException();
                }
                A08[6] = "RKYJA8yEMhap3nvsTUFIJMEemn1r9hAW";
                c8144i3.A0E(bottomFieldData, 0, iA05);
            }
            if (topFieldDataLength > 0) {
                bArr = new byte[topFieldDataLength];
                c8144i3.A0E(bArr, 0, topFieldDataLength);
            } else {
                bArr = bottomFieldData;
            }
        }
        return new C8025G6(iA04, zA0F, bottomFieldData, bArr);
    }

    public static C8026G7 A07(C8144I3 c8144i3, int i3) {
        int iA04 = c8144i3.A04(8);
        int iA05 = c8144i3.A04(4);
        int iA06 = c8144i3.A04(2);
        c8144i3.A08(2);
        int i4 = i3 - 2;
        SparseArray sparseArray = new SparseArray();
        while (i4 > 0) {
            int remainingLength = c8144i3.A04(8);
            c8144i3.A08(8);
            int version = c8144i3.A04(16);
            int timeoutSecs = c8144i3.A04(16);
            i4 -= 6;
            sparseArray.put(remainingLength, new C8027G8(version, timeoutSecs));
        }
        return new C8026G7(iA04, iA05, iA06, sparseArray);
    }

    public static void A0B(C8025G6 c8025g6, C8023G4 c8023g4, int i3, int i4, int i5, Paint paint, Canvas canvas) {
        int[] iArr;
        if (i3 == 3) {
            iArr = c8023g4.A03;
        } else if (i3 == 2) {
            iArr = c8023g4.A02;
        } else {
            iArr = c8023g4.A01;
        }
        A0D(c8025g6.A03, iArr, i3, i4, i5, paint, canvas);
        A0D(c8025g6.A02, iArr, i3, i4, i5 + 1, paint, canvas);
    }

    public static void A0C(C8144I3 c8144i3, C8030GB c8030gb) {
        int pageId = c8144i3.A04(8);
        int iA04 = c8144i3.A04(16);
        int iA05 = c8144i3.A04(16);
        int dataFieldLimit = c8144i3.A02() + iA05;
        int dataFieldLength = iA05 * 8;
        int segmentType = c8144i3.A01();
        if (dataFieldLength > segmentType) {
            Log.w(A09(31, 9, InterfaceC13347c3.d.b.f99519j), A09(0, 31, 51));
            int segmentType2 = c8144i3.A01();
            c8144i3.A08(segmentType2);
            return;
        }
        switch (pageId) {
            case 16:
                int segmentType3 = c8030gb.A03;
                if (iA04 == segmentType3) {
                    C8026G7 c8026g7 = c8030gb.A01;
                    C8026G7 c8026g7A07 = A07(c8144i3, iA05);
                    int segmentType4 = c8026g7A07.A00;
                    if (segmentType4 != 0) {
                        c8030gb.A01 = c8026g7A07;
                        c8030gb.A08.clear();
                        c8030gb.A06.clear();
                        c8030gb.A07.clear();
                    } else if (c8026g7 != null) {
                        int dataFieldLength2 = c8026g7.A02;
                        int segmentType5 = c8026g7A07.A02;
                        if (dataFieldLength2 != segmentType5) {
                            c8030gb.A01 = c8026g7A07;
                        }
                    }
                }
                break;
            case 17:
                C8026G7 pageComposition = c8030gb.A01;
                int i3 = c8030gb.A03;
                String[] strArr = A08;
                String str = strArr[5];
                String str2 = strArr[3];
                int dataFieldLength3 = str.length();
                int segmentType6 = str2.length();
                if (dataFieldLength3 != segmentType6) {
                    throw new RuntimeException();
                }
                A08[4] = "q1WJVeOMaGnpbtvlIttdST2Iz5tS8l4c";
                if (iA04 == i3 && pageComposition != null) {
                    C8028G9 c8028g9A08 = A08(c8144i3, iA05);
                    int segmentType7 = pageComposition.A00;
                    if (segmentType7 == 0) {
                        SparseArray<C8028G9> sparseArray = c8030gb.A08;
                        int segmentType8 = c8028g9A08.A03;
                        c8028g9A08.A00(sparseArray.get(segmentType8));
                    }
                    SparseArray<C8028G9> sparseArray2 = c8030gb.A08;
                    int segmentType9 = c8028g9A08.A03;
                    sparseArray2.put(segmentType9, c8028g9A08);
                }
                break;
            case 18:
                int segmentType10 = c8030gb.A03;
                if (iA04 == segmentType10) {
                    C8023G4 c8023g4A04 = A04(c8144i3, iA05);
                    SparseArray<C8023G4> sparseArray3 = c8030gb.A06;
                    int segmentType11 = c8023g4A04.A00;
                    sparseArray3.put(segmentType11, c8023g4A04);
                } else {
                    int segmentType12 = c8030gb.A02;
                    if (iA04 == segmentType12) {
                        C8023G4 c8023g4A05 = A04(c8144i3, iA05);
                        SparseArray<C8023G4> sparseArray4 = c8030gb.A04;
                        int segmentType13 = c8023g4A05.A00;
                        sparseArray4.put(segmentType13, c8023g4A05);
                    }
                }
                break;
            case 19:
                int segmentType14 = c8030gb.A03;
                if (iA04 == segmentType14) {
                    C8025G6 c8025g6A06 = A06(c8144i3);
                    SparseArray<C8025G6> sparseArray5 = c8030gb.A07;
                    int segmentType15 = c8025g6A06.A00;
                    sparseArray5.put(segmentType15, c8025g6A06);
                } else {
                    int segmentType16 = c8030gb.A02;
                    if (iA04 == segmentType16) {
                        C8025G6 c8025g6A07 = A06(c8144i3);
                        SparseArray<C8025G6> sparseArray6 = c8030gb.A05;
                        int segmentType17 = c8025g6A07.A00;
                        sparseArray6.put(segmentType17, c8025g6A07);
                    }
                }
                break;
            case 20:
                int segmentType18 = c8030gb.A03;
                if (iA04 == segmentType18) {
                    c8030gb.A00 = A05(c8144i3);
                }
                break;
        }
        int segmentType19 = c8144i3.A02();
        c8144i3.A09(dataFieldLimit - segmentType19);
    }

    public static void A0D(byte[] bArr, int[] iArr, int i3, int i4, int i5, Paint paint, Canvas canvas) {
        byte[] clutMapTable4To8;
        byte[] clutMapTable4To9;
        int line = i5;
        C8144I3 c8144i3 = new C8144I3(bArr);
        byte[] clutMapTable2To8 = null;
        byte[] clutMapTable2To4 = null;
        int column = i4;
        while (c8144i3.A01() != 0) {
            switch (c8144i3.A04(8)) {
                case 16:
                    if (i3 == 3) {
                        clutMapTable4To8 = clutMapTable2To4 == null ? A0A : clutMapTable2To4;
                    } else if (i3 == 2) {
                        clutMapTable4To8 = clutMapTable2To8 == null ? A09 : clutMapTable2To8;
                    } else {
                        clutMapTable4To8 = null;
                    }
                    column = A01(c8144i3, iArr, clutMapTable4To8, column, line, paint, canvas);
                    c8144i3.A05();
                    break;
                case 17:
                    if (i3 == 3) {
                        clutMapTable4To9 = 0 == 0 ? A0B : null;
                    } else {
                        clutMapTable4To9 = null;
                    }
                    column = A02(c8144i3, iArr, clutMapTable4To9, column, line, paint, canvas);
                    c8144i3.A05();
                    break;
                case 18:
                    column = A03(c8144i3, iArr, null, column, line, paint, canvas);
                    break;
                case 32:
                    clutMapTable2To8 = A0E(4, 4, c8144i3);
                    break;
                case 33:
                    clutMapTable2To4 = A0E(4, 8, c8144i3);
                    break;
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    clutMapTable2To4 = A0E(16, 8, c8144i3);
                    break;
                case PsExtractor.VIDEO_STREAM_MASK /* 240 */:
                    line += 2;
                    column = i4;
                    break;
            }
        }
    }

    public static byte[] A0E(int i3, int i4, C8144I3 c8144i3) {
        byte[] bArr = new byte[i3];
        for (int i5 = 0; i5 < i3; i5++) {
            bArr[i5] = (byte) c8144i3.A04(i4);
        }
        return bArr;
    }

    public static int[] A0F() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    public static int[] A0G() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i3 = 1; i3 < iArr.length; i3++) {
            if (i3 < 8) {
                int i4 = (i3 & 1) != 0 ? 255 : 0;
                iArr[i3] = A00(255, i4, (i3 & 2) != 0 ? 255 : 0, (i3 & 4) != 0 ? 255 : 0);
            } else {
                int i5 = (i3 & 1) != 0 ? 127 : 0;
                iArr[i3] = A00(255, i5, (i3 & 2) != 0 ? 127 : 0, (i3 & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x017e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0094  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c3  */
    public static int[] A0H() {
        int i3;
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i4 = 0; i4 < iArr.length; i4++) {
            if (i4 < 8) {
                int i5 = (i4 & 1) != 0 ? 255 : 0;
                int iA00 = A00(63, i5, (i4 & 2) != 0 ? 255 : 0, (i4 & 4) == 0 ? 0 : 255);
                if (A08[6].charAt(4) != 'A') {
                    throw new RuntimeException();
                }
                A08[1] = "X1Qzc3lkSIAACAur5pziOlBMQi";
                iArr[i4] = iA00;
            } else {
                int i6 = 85;
                switch (i4 & 136) {
                    case 0:
                        int i7 = ((i4 & 1) != 0 ? 85 : 0) + ((i4 & 16) != 0 ? 170 : 0);
                        int i8 = ((i4 & 2) != 0 ? 85 : 0) + ((i4 & 32) != 0 ? 170 : 0);
                        int i9 = i4 & 4;
                        if (A08[4].charAt(24) != 'N') {
                            A08[4] = "YCPt22nRdDcph01ZNLJ7L2Ow6MLwEEpk";
                            if (i9 == 0) {
                                i6 = 0;
                            }
                        } else if (i9 == 0) {
                            i6 = 0;
                        }
                        iArr[i4] = A00(255, i7, i8, i6 + ((i4 & 64) == 0 ? 0 : 170));
                        break;
                    case 8:
                        int i10 = (i4 & 1) != 0 ? 85 : 0;
                        iArr[i4] = A00(127, i10 + ((i4 & 16) != 0 ? 170 : 0), ((i4 & 2) != 0 ? 85 : 0) + ((i4 & 32) != 0 ? 170 : 0), ((i4 & 4) == 0 ? 0 : 85) + ((i4 & 64) == 0 ? 0 : 170));
                        break;
                    case 128:
                        int i11 = (i4 & 1) != 0 ? 43 : 0;
                        iArr[i4] = A00(255, i11 + 127 + ((i4 & 16) != 0 ? 85 : 0), ((i4 & 2) != 0 ? 43 : 0) + 127 + ((i4 & 32) != 0 ? 85 : 0), ((i4 & 4) == 0 ? 0 : 43) + 127 + ((i4 & 64) == 0 ? 0 : 85));
                        break;
                    case 136:
                        int i12 = i4 & 1;
                        if (A08[1].length() != 26) {
                            throw new RuntimeException();
                        }
                        String[] strArr = A08;
                        strArr[5] = "3lOI1FG";
                        strArr[3] = "zLQhduM";
                        int i13 = (i12 != 0 ? 43 : 0) + ((i4 & 16) != 0 ? 85 : 0);
                        int i14 = i4 & 2;
                        if (A08[1].length() != 26) {
                            A08[4] = "AwGV3c3oOplrMbEgDNy3qBlqdtsQqZKh";
                            if (i14 != 0) {
                                i3 = 43;
                            } else {
                                i3 = 0;
                            }
                        } else {
                            String[] strArr2 = A08;
                            strArr2[5] = "wwsoNzc";
                            strArr2[3] = "qAXwulQ";
                            if (i14 != 0) {
                                i3 = 43;
                            } else {
                                i3 = 0;
                            }
                        }
                        iArr[i4] = A00(255, i13, i3 + ((i4 & 32) != 0 ? 85 : 0), ((i4 & 4) == 0 ? 0 : 43) + ((i4 & 64) == 0 ? 0 : 85));
                        break;
                        break;
                }
            }
        }
        return iArr;
    }

    public final void A0J() {
        this.A06.A00();
    }
}
