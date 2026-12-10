package com.bytedance.adsdk.p085Sg.p088tN.p089Sg;

import com.bytedance.adsdk.p085Sg.p091vc.C5768Sg;
import com.bytedance.adsdk.p085Sg.p091vc.C5771wN;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class AlY {

    /* JADX INFO: renamed from: Sg */
    private final int[] f63185Sg;
    private final float[] YFl;

    public AlY(float[] fArr, int[] iArr) {
        this.YFl = fArr;
        this.f63185Sg = iArr;
    }

    private int YFl(float f3) {
        int iBinarySearch = Arrays.binarySearch(this.YFl, f3);
        if (iBinarySearch >= 0) {
            return this.f63185Sg[iBinarySearch];
        }
        int i3 = -(iBinarySearch + 1);
        if (i3 == 0) {
            return this.f63185Sg[0];
        }
        int[] iArr = this.f63185Sg;
        if (i3 == iArr.length - 1) {
            return iArr[iArr.length - 1];
        }
        float[] fArr = this.YFl;
        int i4 = i3 - 1;
        float f4 = fArr[i4];
        return C5768Sg.YFl((f3 - f4) / (fArr[i3] - f4), iArr[i4], iArr[i3]);
    }

    /* JADX INFO: renamed from: Sg */
    public int[] m56280Sg() {
        return this.f63185Sg;
    }

    public AlY YFl(float[] fArr) {
        int[] iArr = new int[fArr.length];
        for (int i3 = 0; i3 < fArr.length; i3++) {
            iArr[i3] = YFl(fArr[i3]);
        }
        return new AlY(fArr, iArr);
    }

    public void YFl(AlY alY, AlY alY2, float f3) {
        if (alY.f63185Sg.length == alY2.f63185Sg.length) {
            for (int i3 = 0; i3 < alY.f63185Sg.length; i3++) {
                this.YFl[i3] = C5771wN.YFl(alY.YFl[i3], alY2.YFl[i3], f3);
                this.f63185Sg[i3] = C5768Sg.YFl(f3, alY.f63185Sg[i3], alY2.f63185Sg[i3]);
            }
            return;
        }
        throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + alY.f63185Sg.length + " vs " + alY2.f63185Sg.length + ")");
    }

    public float[] YFl() {
        return this.YFl;
    }

    /* JADX INFO: renamed from: tN */
    public int m56281tN() {
        return this.f63185Sg.length;
    }
}
