package com.applovin.impl;

import java.util.ArrayList;
import java.util.zip.Inflater;

/* JADX INFO: renamed from: com.applovin.impl.di */
/* JADX INFO: loaded from: classes6.dex */
abstract class AbstractC4290di {
    /* JADX INFO: renamed from: a */
    private static int m47343a(int i3) {
        return (-(i3 & 1)) ^ (i3 >> 1);
    }

    /* JADX INFO: renamed from: a */
    public static C4251ci m47344a(byte[] bArr, int i3) {
        ArrayList arrayListM47348d;
        C4177ah c4177ah = new C4177ah(bArr);
        try {
            arrayListM47348d = m47345a(c4177ah) ? m47348d(c4177ah) : m47347c(c4177ah);
        } catch (ArrayIndexOutOfBoundsException unused) {
            arrayListM47348d = null;
        }
        if (arrayListM47348d == null) {
            return null;
        }
        int size = arrayListM47348d.size();
        if (size == 1) {
            return new C4251ci((C4251ci.a) arrayListM47348d.get(0), i3);
        }
        if (size != 2) {
            return null;
        }
        return new C4251ci((C4251ci.a) arrayListM47348d.get(0), (C4251ci.a) arrayListM47348d.get(1), i3);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m47345a(C4177ah c4177ah) {
        c4177ah.m46095g(4);
        int iM46098j = c4177ah.m46098j();
        c4177ah.m46093f(0);
        return iM46098j == 1886547818;
    }

    /* JADX INFO: renamed from: b */
    private static C4251ci.a m47346b(C4177ah c4177ah) {
        int iM46098j = c4177ah.m46098j();
        if (iM46098j > 10000) {
            return null;
        }
        float[] fArr = new float[iM46098j];
        for (int i3 = 0; i3 < iM46098j; i3++) {
            fArr[i3] = c4177ah.m46097i();
        }
        int iM46098j2 = c4177ah.m46098j();
        if (iM46098j2 > 32000) {
            return null;
        }
        double d3 = 2.0d;
        double dLog = Math.log(2.0d);
        int iCeil = (int) Math.ceil(Math.log(((double) iM46098j) * 2.0d) / dLog);
        C5353zg c5353zg = new C5353zg(c4177ah.m46087c());
        int i4 = 8;
        c5353zg.m54480c(c4177ah.m46088d() * 8);
        float[] fArr2 = new float[iM46098j2 * 5];
        int i5 = 5;
        int[] iArr = new int[5];
        int i6 = 0;
        int i7 = 0;
        while (i6 < iM46098j2) {
            int i8 = 0;
            while (i8 < i5) {
                int iM47343a = iArr[i8] + m47343a(c5353zg.m54469a(iCeil));
                if (iM47343a >= iM46098j || iM47343a < 0) {
                    return null;
                }
                fArr2[i7] = fArr[iM47343a];
                iArr[i8] = iM47343a;
                i8++;
                i7++;
                i5 = 5;
            }
            i6++;
            i5 = 5;
        }
        c5353zg.m54480c((c5353zg.m54483e() + 7) & (-8));
        int i9 = 32;
        int iM54469a = c5353zg.m54469a(32);
        C4251ci.b[] bVarArr = new C4251ci.b[iM54469a];
        int i10 = 0;
        while (i10 < iM54469a) {
            int iM54469a2 = c5353zg.m54469a(i4);
            int iM54469a3 = c5353zg.m54469a(i4);
            int iM54469a4 = c5353zg.m54469a(i9);
            if (iM54469a4 > 128000) {
                return null;
            }
            int iCeil2 = (int) Math.ceil(Math.log(((double) iM46098j2) * d3) / dLog);
            float[] fArr3 = new float[iM54469a4 * 3];
            float[] fArr4 = new float[iM54469a4 * 2];
            int iM47343a2 = 0;
            for (int i11 = 0; i11 < iM54469a4; i11++) {
                iM47343a2 += m47343a(c5353zg.m54469a(iCeil2));
                if (iM47343a2 < 0 || iM47343a2 >= iM46098j2) {
                    return null;
                }
                int i12 = i11 * 3;
                int i13 = iM47343a2 * 5;
                fArr3[i12] = fArr2[i13];
                fArr3[i12 + 1] = fArr2[i13 + 1];
                fArr3[i12 + 2] = fArr2[i13 + 2];
                int i14 = i11 * 2;
                fArr4[i14] = fArr2[i13 + 3];
                fArr4[i14 + 1] = fArr2[i13 + 4];
            }
            bVarArr[i10] = new C4251ci.b(iM54469a2, fArr3, fArr4, iM54469a3);
            i10++;
            i9 = 32;
            d3 = 2.0d;
            i4 = 8;
        }
        return new C4251ci.a(bVarArr);
    }

    /* JADX INFO: renamed from: c */
    private static ArrayList m47347c(C4177ah c4177ah) {
        if (c4177ah.m46111w() != 0) {
            return null;
        }
        c4177ah.m46095g(7);
        int iM46098j = c4177ah.m46098j();
        if (iM46098j == 1684433976) {
            C4177ah c4177ah2 = new C4177ah();
            Inflater inflater = new Inflater(true);
            try {
                if (!AbstractC5288xp.m53948a(c4177ah, c4177ah2, inflater)) {
                    inflater.end();
                    return null;
                }
                inflater.end();
                c4177ah = c4177ah2;
            } catch (Throwable th) {
                inflater.end();
                throw th;
            }
        } else if (iM46098j != 1918990112) {
            return null;
        }
        return m47349e(c4177ah);
    }

    /* JADX INFO: renamed from: d */
    private static ArrayList m47348d(C4177ah c4177ah) {
        int iM46098j;
        c4177ah.m46095g(8);
        int iM46088d = c4177ah.m46088d();
        int iM46090e = c4177ah.m46090e();
        while (iM46088d < iM46090e && (iM46098j = c4177ah.m46098j() + iM46088d) > iM46088d && iM46098j <= iM46090e) {
            int iM46098j2 = c4177ah.m46098j();
            if (iM46098j2 == 2037673328 || iM46098j2 == 1836279920) {
                c4177ah.m46091e(iM46098j);
                return m47347c(c4177ah);
            }
            c4177ah.m46093f(iM46098j);
            iM46088d = iM46098j;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private static ArrayList m47349e(C4177ah c4177ah) {
        ArrayList arrayList = new ArrayList();
        int iM46088d = c4177ah.m46088d();
        int iM46090e = c4177ah.m46090e();
        while (iM46088d < iM46090e) {
            int iM46098j = c4177ah.m46098j() + iM46088d;
            if (iM46098j <= iM46088d || iM46098j > iM46090e) {
                return null;
            }
            if (c4177ah.m46098j() == 1835365224) {
                C4251ci.a aVarM47346b = m47346b(c4177ah);
                if (aVarM47346b == null) {
                    return null;
                }
                arrayList.add(aVarM47346b);
            }
            c4177ah.m46093f(iM46098j);
            iM46088d = iM46098j;
        }
        return arrayList;
    }
}
