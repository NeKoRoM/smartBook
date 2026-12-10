package com.google.android.exoplayer2.video.spherical;

import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
final class ProjectionDecoder {
    /* JADX INFO: renamed from: a */
    public static Projection m74336a(byte[] bArr, int i3) {
        ArrayList arrayListM74341f;
        ParsableByteArray parsableByteArray = new ParsableByteArray(bArr);
        try {
            arrayListM74341f = m74338c(parsableByteArray) ? m74341f(parsableByteArray) : m74340e(parsableByteArray);
        } catch (ArrayIndexOutOfBoundsException unused) {
            arrayListM74341f = null;
        }
        if (arrayListM74341f == null) {
            return null;
        }
        int size = arrayListM74341f.size();
        if (size == 1) {
            return new Projection((Projection.Mesh) arrayListM74341f.get(0), i3);
        }
        if (size != 2) {
            return null;
        }
        return new Projection((Projection.Mesh) arrayListM74341f.get(0), (Projection.Mesh) arrayListM74341f.get(1), i3);
    }

    /* JADX INFO: renamed from: b */
    private static int m74337b(int i3) {
        return (-(i3 & 1)) ^ (i3 >> 1);
    }

    /* JADX INFO: renamed from: c */
    private static boolean m74338c(ParsableByteArray parsableByteArray) {
        parsableByteArray.m73854V(4);
        int iM73868q = parsableByteArray.m73868q();
        parsableByteArray.m73853U(0);
        return iM73868q == 1886547818;
    }

    /* JADX INFO: renamed from: d */
    private static Projection.Mesh m74339d(ParsableByteArray parsableByteArray) {
        int iM73868q = parsableByteArray.m73868q();
        if (iM73868q > 10000) {
            return null;
        }
        float[] fArr = new float[iM73868q];
        for (int i3 = 0; i3 < iM73868q; i3++) {
            fArr[i3] = parsableByteArray.m73867p();
        }
        int iM73868q2 = parsableByteArray.m73868q();
        if (iM73868q2 > 32000) {
            return null;
        }
        double d3 = 2.0d;
        double dLog = Math.log(2.0d);
        int iCeil = (int) Math.ceil(Math.log(((double) iM73868q) * 2.0d) / dLog);
        ParsableBitArray parsableBitArray = new ParsableBitArray(parsableByteArray.m73858e());
        int i4 = 8;
        parsableBitArray.m73825p(parsableByteArray.m73859f() * 8);
        float[] fArr2 = new float[iM73868q2 * 5];
        int i5 = 5;
        int[] iArr = new int[5];
        int i6 = 0;
        int i7 = 0;
        while (i6 < iM73868q2) {
            int i8 = 0;
            while (i8 < i5) {
                int iM74337b = iArr[i8] + m74337b(parsableBitArray.m73817h(iCeil));
                if (iM74337b >= iM73868q || iM74337b < 0) {
                    return null;
                }
                fArr2[i7] = fArr[iM74337b];
                iArr[i8] = iM74337b;
                i8++;
                i7++;
                i5 = 5;
            }
            i6++;
            i5 = 5;
        }
        parsableBitArray.m73825p((parsableBitArray.m73814e() + 7) & (-8));
        int i9 = 32;
        int iM73817h = parsableBitArray.m73817h(32);
        Projection.SubMesh[] subMeshArr = new Projection.SubMesh[iM73817h];
        int i10 = 0;
        while (i10 < iM73817h) {
            int iM73817h2 = parsableBitArray.m73817h(i4);
            int iM73817h3 = parsableBitArray.m73817h(i4);
            int iM73817h4 = parsableBitArray.m73817h(i9);
            if (iM73817h4 > 128000) {
                return null;
            }
            int iCeil2 = (int) Math.ceil(Math.log(((double) iM73868q2) * d3) / dLog);
            float[] fArr3 = new float[iM73817h4 * 3];
            float[] fArr4 = new float[iM73817h4 * 2];
            int iM74337b2 = 0;
            for (int i11 = 0; i11 < iM73817h4; i11++) {
                iM74337b2 += m74337b(parsableBitArray.m73817h(iCeil2));
                if (iM74337b2 < 0 || iM74337b2 >= iM73868q2) {
                    return null;
                }
                int i12 = i11 * 3;
                int i13 = iM74337b2 * 5;
                fArr3[i12] = fArr2[i13];
                fArr3[i12 + 1] = fArr2[i13 + 1];
                fArr3[i12 + 2] = fArr2[i13 + 2];
                int i14 = i11 * 2;
                fArr4[i14] = fArr2[i13 + 3];
                fArr4[i14 + 1] = fArr2[i13 + 4];
            }
            subMeshArr[i10] = new Projection.SubMesh(iM73817h2, fArr3, fArr4, iM73817h3);
            i10++;
            i9 = 32;
            d3 = 2.0d;
            i4 = 8;
        }
        return new Projection.Mesh(subMeshArr);
    }

    /* JADX INFO: renamed from: e */
    private static ArrayList m74340e(ParsableByteArray parsableByteArray) {
        if (parsableByteArray.m73840H() != 0) {
            return null;
        }
        parsableByteArray.m73854V(7);
        int iM73868q = parsableByteArray.m73868q();
        if (iM73868q == 1684433976) {
            ParsableByteArray parsableByteArray2 = new ParsableByteArray();
            Inflater inflater = new Inflater(true);
            try {
                if (!Util.m74049p0(parsableByteArray, parsableByteArray2, inflater)) {
                    inflater.end();
                    return null;
                }
                inflater.end();
                parsableByteArray = parsableByteArray2;
            } catch (Throwable th) {
                inflater.end();
                throw th;
            }
        } else if (iM73868q != 1918990112) {
            return null;
        }
        return m74342g(parsableByteArray);
    }

    /* JADX INFO: renamed from: f */
    private static ArrayList m74341f(ParsableByteArray parsableByteArray) {
        int iM73868q;
        parsableByteArray.m73854V(8);
        int iM73859f = parsableByteArray.m73859f();
        int iM73860g = parsableByteArray.m73860g();
        while (iM73859f < iM73860g && (iM73868q = parsableByteArray.m73868q() + iM73859f) > iM73859f && iM73868q <= iM73860g) {
            int iM73868q2 = parsableByteArray.m73868q();
            if (iM73868q2 == 2037673328 || iM73868q2 == 1836279920) {
                parsableByteArray.m73852T(iM73868q);
                return m74340e(parsableByteArray);
            }
            parsableByteArray.m73853U(iM73868q);
            iM73859f = iM73868q;
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    private static ArrayList m74342g(ParsableByteArray parsableByteArray) {
        ArrayList arrayList = new ArrayList();
        int iM73859f = parsableByteArray.m73859f();
        int iM73860g = parsableByteArray.m73860g();
        while (iM73859f < iM73860g) {
            int iM73868q = parsableByteArray.m73868q() + iM73859f;
            if (iM73868q <= iM73859f || iM73868q > iM73860g) {
                return null;
            }
            if (parsableByteArray.m73868q() == 1835365224) {
                Projection.Mesh meshM74339d = m74339d(parsableByteArray);
                if (meshM74339d == null) {
                    return null;
                }
                arrayList.add(meshM74339d);
            }
            parsableByteArray.m73853U(iM73868q);
            iM73859f = iM73868q;
        }
        return arrayList;
    }
}
