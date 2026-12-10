package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes4.dex */
final class bg1 {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static ag1 m134419a(int i3, byte[] bArr) {
        ArrayList<ag1.C21275a> arrayListM134420a;
        ca1 ca1Var = new ca1(bArr);
        try {
            ca1Var.m134768f(4);
            int iM134770h = ca1Var.m134770h();
            ca1Var.m134766e(0);
            if (iM134770h == 1886547818) {
                ca1Var.m134768f(8);
                int iM134763d = ca1Var.m134763d();
                int iM134765e = ca1Var.m134765e();
                while (true) {
                    if (iM134763d < iM134765e) {
                        int iM134770h2 = ca1Var.m134770h() + iM134763d;
                        if (iM134770h2 > iM134763d && iM134770h2 <= iM134765e) {
                            int iM134770h3 = ca1Var.m134770h();
                            if (iM134770h3 != 2037673328 && iM134770h3 != 1836279920) {
                                ca1Var.m134766e(iM134770h2);
                                iM134763d = iM134770h2;
                            }
                            ca1Var.m134764d(iM134770h2);
                            arrayListM134420a = m134420a(ca1Var);
                        }
                    }
                    arrayListM134420a = null;
                }
            } else {
                arrayListM134420a = m134420a(ca1Var);
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
        if (arrayListM134420a == null) {
            return null;
        }
        int size = arrayListM134420a.size();
        if (size == 1) {
            ag1.C21275a c21275a = arrayListM134420a.get(0);
            return new ag1(c21275a, c21275a, i3);
        }
        if (size != 2) {
            return null;
        }
        return new ag1(arrayListM134420a.get(0), arrayListM134420a.get(1), i3);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0068  */
    @Nullable
    /* JADX INFO: renamed from: a */
    private static ArrayList<ag1.C21275a> m134420a(ca1 ca1Var) {
        ArrayList<ag1.C21275a> arrayList;
        int i3;
        ArrayList<ag1.C21275a> arrayList2;
        ag1.C21275a c21275a;
        ca1 ca1Var2 = ca1Var;
        if (ca1Var.m134782t() != 0) {
            return null;
        }
        ca1Var2.m134768f(7);
        int iM134770h = ca1Var.m134770h();
        if (iM134770h == 1684433976) {
            ca1 ca1Var3 = new ca1();
            Inflater inflater = new Inflater(true);
            try {
                if (!u12.m141301a(ca1Var2, ca1Var3, inflater)) {
                    inflater.end();
                    return null;
                }
                inflater.end();
                ca1Var2 = ca1Var3;
            } catch (Throwable th) {
                inflater.end();
                throw th;
            }
        } else if (iM134770h != 1918990112) {
            return null;
        }
        ArrayList<ag1.C21275a> arrayList3 = new ArrayList<>();
        int iM134763d = ca1Var2.m134763d();
        int iM134765e = ca1Var2.m134765e();
        while (iM134763d < iM134765e) {
            int iM134770h2 = ca1Var2.m134770h() + iM134763d;
            if (iM134770h2 > iM134763d && iM134770h2 <= iM134765e) {
                if (ca1Var2.m134770h() == 1835365224) {
                    int iM134770h3 = ca1Var2.m134770h();
                    if (iM134770h3 > 10000) {
                        arrayList2 = arrayList3;
                        i3 = iM134765e;
                        c21275a = null;
                    } else {
                        float[] fArr = new float[iM134770h3];
                        for (int i4 = 0; i4 < iM134770h3; i4++) {
                            fArr[i4] = Float.intBitsToFloat(ca1Var2.m134770h());
                        }
                        int iM134770h4 = ca1Var2.m134770h();
                        if (iM134770h4 > 32000) {
                            arrayList2 = arrayList3;
                        } else {
                            double dLog = Math.log(2.0d);
                            arrayList2 = arrayList3;
                            int iCeil = (int) Math.ceil(Math.log(((double) iM134770h3) * 2.0d) / dLog);
                            byte[] bArrM134762c = ca1Var2.m134762c();
                            ba1 ba1Var = new ba1(bArrM134762c.length, bArrM134762c);
                            ba1Var.m134272c(ca1Var2.m134763d() * 8);
                            float[] fArr2 = new float[iM134770h4 * 5];
                            int i5 = 5;
                            int[] iArr = new int[5];
                            int i6 = 0;
                            int i7 = 0;
                            while (true) {
                                if (i6 < iM134770h4) {
                                    int i8 = 0;
                                    while (true) {
                                        if (i8 < i5) {
                                            int i9 = iArr[i8];
                                            int iM134269b = ba1Var.m134269b(iCeil);
                                            int i10 = i9 + ((iM134269b >> 1) ^ (-(iM134269b & 1)));
                                            if (i10 < iM134770h3 && i10 >= 0) {
                                                fArr2[i7] = fArr[i10];
                                                iArr[i8] = i10;
                                                i8++;
                                                i7++;
                                                i5 = 5;
                                            }
                                        } else {
                                            i6++;
                                            i5 = 5;
                                        }
                                    }
                                } else {
                                    ba1Var.m134272c((ba1Var.m134275e() + 7) & (-8));
                                    int i11 = 32;
                                    int iM134269b2 = ba1Var.m134269b(32);
                                    ag1.C21276b[] c21276bArr = new ag1.C21276b[iM134269b2];
                                    int i12 = 0;
                                    while (true) {
                                        if (i12 < iM134269b2) {
                                            int iM134269b3 = ba1Var.m134269b(8);
                                            int iM134269b4 = ba1Var.m134269b(8);
                                            int iM134269b5 = ba1Var.m134269b(i11);
                                            if (iM134269b5 <= 128000) {
                                                i3 = iM134765e;
                                                int iCeil2 = (int) Math.ceil(Math.log(((double) iM134770h4) * 2.0d) / dLog);
                                                float[] fArr3 = new float[iM134269b5 * 3];
                                                float[] fArr4 = new float[iM134269b5 * 2];
                                                int i13 = 0;
                                                int i14 = 0;
                                                while (true) {
                                                    if (i13 < iM134269b5) {
                                                        int iM134269b6 = ba1Var.m134269b(iCeil2);
                                                        ba1 ba1Var2 = ba1Var;
                                                        float[] fArr5 = fArr4;
                                                        int i15 = iM134269b2;
                                                        int i16 = i14 + ((iM134269b6 >> 1) ^ (-(iM134269b6 & 1)));
                                                        if (i16 >= 0 && i16 < iM134770h4) {
                                                            int i17 = i13 * 3;
                                                            int i18 = i16 * 5;
                                                            fArr3[i17] = fArr2[i18];
                                                            fArr3[i17 + 1] = fArr2[i18 + 1];
                                                            fArr3[i17 + 2] = fArr2[i18 + 2];
                                                            int i19 = i13 * 2;
                                                            fArr5[i19] = fArr2[i18 + 3];
                                                            fArr5[i19 + 1] = fArr2[i18 + 4];
                                                            i13++;
                                                            i14 = i16;
                                                            ba1Var = ba1Var2;
                                                            fArr4 = fArr5;
                                                            iM134269b2 = i15;
                                                        }
                                                    } else {
                                                        c21276bArr[i12] = new ag1.C21276b(iM134269b3, fArr3, fArr4, iM134269b4);
                                                        i12++;
                                                        iM134765e = i3;
                                                        iM134269b2 = iM134269b2;
                                                        i11 = 32;
                                                    }
                                                }
                                            }
                                            c21275a = null;
                                        } else {
                                            i3 = iM134765e;
                                            c21275a = new ag1.C21275a(c21276bArr);
                                        }
                                    }
                                }
                            }
                        }
                        i3 = iM134765e;
                        c21275a = null;
                    }
                    if (c21275a != null) {
                        arrayList = arrayList2;
                        arrayList.add(c21275a);
                    }
                } else {
                    arrayList = arrayList3;
                    i3 = iM134765e;
                }
                ca1Var2.m134766e(iM134770h2);
                arrayList3 = arrayList;
                iM134763d = iM134770h2;
                iM134765e = i3;
            }
            return null;
        }
        return arrayList3;
    }
}
