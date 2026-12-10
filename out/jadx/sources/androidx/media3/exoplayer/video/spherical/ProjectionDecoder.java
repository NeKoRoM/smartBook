package androidx.media3.exoplayer.video.spherical;

import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import java.util.ArrayList;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes2.dex */
final class ProjectionDecoder {
    /* JADX INFO: renamed from: a */
    public static Projection m37125a(byte[] bArr, int i3) {
        ArrayList arrayListM37130f;
        ParsableByteArray parsableByteArray = new ParsableByteArray(bArr);
        try {
            arrayListM37130f = m37127c(parsableByteArray) ? m37130f(parsableByteArray) : m37129e(parsableByteArray);
        } catch (ArrayIndexOutOfBoundsException unused) {
            arrayListM37130f = null;
        }
        if (arrayListM37130f == null) {
            return null;
        }
        int size = arrayListM37130f.size();
        if (size == 1) {
            return new Projection((Projection.Mesh) arrayListM37130f.get(0), i3);
        }
        if (size != 2) {
            return null;
        }
        return new Projection((Projection.Mesh) arrayListM37130f.get(0), (Projection.Mesh) arrayListM37130f.get(1), i3);
    }

    /* JADX INFO: renamed from: b */
    private static int m37126b(int i3) {
        return (-(i3 & 1)) ^ (i3 >> 1);
    }

    /* JADX INFO: renamed from: c */
    private static boolean m37127c(ParsableByteArray parsableByteArray) {
        parsableByteArray.m32853V(4);
        int iM32867q = parsableByteArray.m32867q();
        parsableByteArray.m32852U(0);
        return iM32867q == 1886547818;
    }

    /* JADX INFO: renamed from: d */
    private static Projection.Mesh m37128d(ParsableByteArray parsableByteArray) {
        int iM32867q = parsableByteArray.m32867q();
        if (iM32867q > 10000) {
            return null;
        }
        float[] fArr = new float[iM32867q];
        for (int i3 = 0; i3 < iM32867q; i3++) {
            fArr[i3] = parsableByteArray.m32866p();
        }
        int iM32867q2 = parsableByteArray.m32867q();
        if (iM32867q2 > 32000) {
            return null;
        }
        double d3 = 2.0d;
        double dLog = Math.log(2.0d);
        int iCeil = (int) Math.ceil(Math.log(((double) iM32867q) * 2.0d) / dLog);
        ParsableBitArray parsableBitArray = new ParsableBitArray(parsableByteArray.m32857e());
        int i4 = 8;
        parsableBitArray.m32824p(parsableByteArray.m32858f() * 8);
        float[] fArr2 = new float[iM32867q2 * 5];
        int i5 = 5;
        int[] iArr = new int[5];
        int i6 = 0;
        int i7 = 0;
        while (i6 < iM32867q2) {
            int i8 = 0;
            while (i8 < i5) {
                int iM37126b = iArr[i8] + m37126b(parsableBitArray.m32816h(iCeil));
                if (iM37126b >= iM32867q || iM37126b < 0) {
                    return null;
                }
                fArr2[i7] = fArr[iM37126b];
                iArr[i8] = iM37126b;
                i8++;
                i7++;
                i5 = 5;
            }
            i6++;
            i5 = 5;
        }
        parsableBitArray.m32824p((parsableBitArray.m32813e() + 7) & (-8));
        int i9 = 32;
        int iM32816h = parsableBitArray.m32816h(32);
        Projection.SubMesh[] subMeshArr = new Projection.SubMesh[iM32816h];
        int i10 = 0;
        while (i10 < iM32816h) {
            int iM32816h2 = parsableBitArray.m32816h(i4);
            int iM32816h3 = parsableBitArray.m32816h(i4);
            int iM32816h4 = parsableBitArray.m32816h(i9);
            if (iM32816h4 > 128000) {
                return null;
            }
            int iCeil2 = (int) Math.ceil(Math.log(((double) iM32867q2) * d3) / dLog);
            float[] fArr3 = new float[iM32816h4 * 3];
            float[] fArr4 = new float[iM32816h4 * 2];
            int iM37126b2 = 0;
            for (int i11 = 0; i11 < iM32816h4; i11++) {
                iM37126b2 += m37126b(parsableBitArray.m32816h(iCeil2));
                if (iM37126b2 < 0 || iM37126b2 >= iM32867q2) {
                    return null;
                }
                int i12 = i11 * 3;
                int i13 = iM37126b2 * 5;
                fArr3[i12] = fArr2[i13];
                fArr3[i12 + 1] = fArr2[i13 + 1];
                fArr3[i12 + 2] = fArr2[i13 + 2];
                int i14 = i11 * 2;
                fArr4[i14] = fArr2[i13 + 3];
                fArr4[i14 + 1] = fArr2[i13 + 4];
            }
            subMeshArr[i10] = new Projection.SubMesh(iM32816h2, fArr3, fArr4, iM32816h3);
            i10++;
            i9 = 32;
            d3 = 2.0d;
            i4 = 8;
        }
        return new Projection.Mesh(subMeshArr);
    }

    /* JADX INFO: renamed from: e */
    private static ArrayList m37129e(ParsableByteArray parsableByteArray) {
        if (parsableByteArray.m32839H() != 0) {
            return null;
        }
        parsableByteArray.m32853V(7);
        int iM32867q = parsableByteArray.m32867q();
        if (iM32867q == 1684433976) {
            ParsableByteArray parsableByteArray2 = new ParsableByteArray();
            Inflater inflater = new Inflater(true);
            try {
                if (!Util.m33027s0(parsableByteArray, parsableByteArray2, inflater)) {
                    inflater.end();
                    return null;
                }
                inflater.end();
                parsableByteArray = parsableByteArray2;
            } catch (Throwable th) {
                inflater.end();
                throw th;
            }
        } else if (iM32867q != 1918990112) {
            return null;
        }
        return m37131g(parsableByteArray);
    }

    /* JADX INFO: renamed from: f */
    private static ArrayList m37130f(ParsableByteArray parsableByteArray) {
        int iM32867q;
        parsableByteArray.m32853V(8);
        int iM32858f = parsableByteArray.m32858f();
        int iM32859g = parsableByteArray.m32859g();
        while (iM32858f < iM32859g && (iM32867q = parsableByteArray.m32867q() + iM32858f) > iM32858f && iM32867q <= iM32859g) {
            int iM32867q2 = parsableByteArray.m32867q();
            if (iM32867q2 == 2037673328 || iM32867q2 == 1836279920) {
                parsableByteArray.m32851T(iM32867q);
                return m37129e(parsableByteArray);
            }
            parsableByteArray.m32852U(iM32867q);
            iM32858f = iM32867q;
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    private static ArrayList m37131g(ParsableByteArray parsableByteArray) {
        ArrayList arrayList = new ArrayList();
        int iM32858f = parsableByteArray.m32858f();
        int iM32859g = parsableByteArray.m32859g();
        while (iM32858f < iM32859g) {
            int iM32867q = parsableByteArray.m32867q() + iM32858f;
            if (iM32867q <= iM32858f || iM32867q > iM32859g) {
                return null;
            }
            if (parsableByteArray.m32867q() == 1835365224) {
                Projection.Mesh meshM37128d = m37128d(parsableByteArray);
                if (meshM37128d == null) {
                    return null;
                }
                arrayList.add(meshM37128d);
            }
            parsableByteArray.m32852U(iM32867q);
            iM32858f = iM32867q;
        }
        return arrayList;
    }
}
