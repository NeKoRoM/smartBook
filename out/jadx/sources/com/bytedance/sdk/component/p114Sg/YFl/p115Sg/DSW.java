package com.bytedance.sdk.component.p114Sg.YFl.p115Sg;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
final class DSW extends AlY {
    final transient byte[][] DSW;
    final transient int[] qsH;

    DSW(YFl yFl, int i3) {
        super(null);
        NjR.YFl(yFl.f63981Sg, 0L, i3);
        C5946wN c5946wN = yFl.YFl;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i5 < i3) {
            int i7 = c5946wN.f63984tN;
            int i8 = c5946wN.f63983Sg;
            if (i7 == i8) {
                throw new AssertionError("s.limit == s.pos");
            }
            i5 += i7 - i8;
            i6++;
            c5946wN = c5946wN.f63985vc;
        }
        this.DSW = new byte[i6][];
        this.qsH = new int[i6 * 2];
        C5946wN c5946wN2 = yFl.YFl;
        int i9 = 0;
        while (i4 < i3) {
            byte[][] bArr = this.DSW;
            bArr[i9] = c5946wN2.YFl;
            int i10 = c5946wN2.f63984tN;
            int i11 = c5946wN2.f63983Sg;
            i4 += i10 - i11;
            if (i4 > i3) {
                i4 = i3;
            }
            int[] iArr = this.qsH;
            iArr[i9] = i4;
            iArr[bArr.length + i9] = i11;
            c5946wN2.AlY = true;
            i9++;
            c5946wN2 = c5946wN2.f63985vc;
        }
    }

    /* JADX INFO: renamed from: Sg */
    private int m56836Sg(int i3) {
        int iBinarySearch = Arrays.binarySearch(this.qsH, 0, this.DSW.length, i3 + 1);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    /* JADX INFO: renamed from: wN */
    private AlY m56837wN() {
        return new AlY(AlY());
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.p115Sg.AlY
    public byte[] AlY() {
        int[] iArr = this.qsH;
        byte[][] bArr = this.DSW;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            int[] iArr2 = this.qsH;
            int i5 = iArr2[length + i3];
            int i6 = iArr2[i3];
            System.arraycopy(this.DSW[i3], i5, bArr2, i4, i6 - i4);
            i3++;
            i4 = i6;
        }
        return bArr2;
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.p115Sg.AlY
    /* JADX INFO: renamed from: Sg */
    public String mo56834Sg() {
        return m56837wN().mo56834Sg();
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.p115Sg.AlY
    public byte YFl(int i3) {
        NjR.YFl(this.qsH[this.DSW.length - 1], i3, 1L);
        int iM56836Sg = m56836Sg(i3);
        int i4 = iM56836Sg == 0 ? 0 : this.qsH[iM56836Sg - 1];
        int[] iArr = this.qsH;
        byte[][] bArr = this.DSW;
        return bArr[iM56836Sg][(i3 - i4) + iArr[bArr.length + iM56836Sg]];
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.p115Sg.AlY
    public AlY YFl(int i3, int i4) {
        return m56837wN().YFl(i3, i4);
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.p115Sg.AlY
    public String YFl() {
        return m56837wN().YFl();
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.p115Sg.AlY
    public boolean YFl(int i3, AlY alY, int i4, int i5) {
        if (i3 < 0 || i3 > mo56835tN() - i5) {
            return false;
        }
        int iM56836Sg = m56836Sg(i3);
        while (i5 > 0) {
            int i6 = iM56836Sg == 0 ? 0 : this.qsH[iM56836Sg - 1];
            int iMin = Math.min(i5, ((this.qsH[iM56836Sg] - i6) + i6) - i3);
            int[] iArr = this.qsH;
            byte[][] bArr = this.DSW;
            if (!alY.YFl(i4, bArr[iM56836Sg], (i3 - i6) + iArr[bArr.length + iM56836Sg], iMin)) {
                return false;
            }
            i3 += iMin;
            i4 += iMin;
            i5 -= iMin;
            iM56836Sg++;
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.p115Sg.AlY
    public boolean YFl(int i3, byte[] bArr, int i4, int i5) {
        if (i3 < 0 || i3 > mo56835tN() - i5 || i4 < 0 || i4 > bArr.length - i5) {
            return false;
        }
        int iM56836Sg = m56836Sg(i3);
        while (i5 > 0) {
            int i6 = iM56836Sg == 0 ? 0 : this.qsH[iM56836Sg - 1];
            int iMin = Math.min(i5, ((this.qsH[iM56836Sg] - i6) + i6) - i3);
            int[] iArr = this.qsH;
            byte[][] bArr2 = this.DSW;
            if (!NjR.YFl(bArr2[iM56836Sg], (i3 - i6) + iArr[bArr2.length + iM56836Sg], bArr, i4, iMin)) {
                return false;
            }
            i3 += iMin;
            i4 += iMin;
            i5 -= iMin;
            iM56836Sg++;
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.p115Sg.AlY
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AlY) {
            AlY alY = (AlY) obj;
            if (alY.mo56835tN() == mo56835tN() && YFl(0, alY, 0, mo56835tN())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.p115Sg.AlY
    public int hashCode() {
        int i3 = this.f63979wN;
        if (i3 != 0) {
            return i3;
        }
        int length = this.DSW.length;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1;
        while (i4 < length) {
            byte[] bArr = this.DSW[i4];
            int[] iArr = this.qsH;
            int i7 = iArr[length + i4];
            int i8 = iArr[i4];
            int i9 = (i8 - i5) + i7;
            while (i7 < i9) {
                i6 = (i6 * 31) + bArr[i7];
                i7++;
            }
            i4++;
            i5 = i8;
        }
        this.f63979wN = i6;
        return i6;
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.p115Sg.AlY
    /* JADX INFO: renamed from: tN */
    public int mo56835tN() {
        return this.qsH[this.DSW.length - 1];
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.p115Sg.AlY
    public String toString() {
        return m56837wN().toString();
    }
}
