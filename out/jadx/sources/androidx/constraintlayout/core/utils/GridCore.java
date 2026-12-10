package androidx.constraintlayout.core.utils;

import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.utils.GridCore;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.VirtualLayout;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes13.dex */
public class GridCore extends VirtualLayout {

    /* JADX INFO: renamed from: B1 */
    private int[][] f32938B1;

    /* JADX INFO: renamed from: C1 */
    private int f32939C1;

    /* JADX INFO: renamed from: D1 */
    private int[][] f32940D1;

    /* JADX INFO: renamed from: k1 */
    ConstraintWidgetContainer f32942k1;

    /* JADX INFO: renamed from: l1 */
    private ConstraintWidget[] f32943l1;

    /* JADX INFO: renamed from: n1 */
    private int f32945n1;

    /* JADX INFO: renamed from: o1 */
    private int f32946o1;

    /* JADX INFO: renamed from: p1 */
    private int f32947p1;

    /* JADX INFO: renamed from: q1 */
    private int f32948q1;

    /* JADX INFO: renamed from: r1 */
    private float f32949r1;

    /* JADX INFO: renamed from: s1 */
    private float f32950s1;

    /* JADX INFO: renamed from: t1 */
    private String f32951t1;

    /* JADX INFO: renamed from: u1 */
    private String f32952u1;

    /* JADX INFO: renamed from: v1 */
    private String f32953v1;

    /* JADX INFO: renamed from: w1 */
    private String f32954w1;

    /* JADX INFO: renamed from: x1 */
    private int f32955x1;

    /* JADX INFO: renamed from: z1 */
    private boolean[][] f32957z1;

    /* JADX INFO: renamed from: m1 */
    private boolean f32944m1 = false;

    /* JADX INFO: renamed from: y1 */
    private int f32956y1 = 0;

    /* JADX INFO: renamed from: A1 */
    Set f32937A1 = new HashSet();

    /* JADX INFO: renamed from: E1 */
    private int f32941E1 = 0;

    public GridCore() {
        m25135F2();
        m25149j2();
    }

    /* JADX INFO: renamed from: E2 */
    private void m25134E2(boolean z2) {
        int[][] iArrM25156q2;
        if (this.f32945n1 < 1 || this.f32947p1 < 1) {
            return;
        }
        if (z2) {
            for (int i3 = 0; i3 < this.f32957z1.length; i3++) {
                int i4 = 0;
                while (true) {
                    boolean[][] zArr = this.f32957z1;
                    if (i4 < zArr[0].length) {
                        zArr[i3][i4] = true;
                        i4++;
                    }
                }
            }
            this.f32937A1.clear();
        }
        this.f32956y1 = 0;
        String str = this.f32954w1;
        if (str != null && !str.trim().isEmpty() && (iArrM25156q2 = m25156q2(this.f32954w1, false)) != null) {
            m25147h2(iArrM25156q2);
        }
        String str2 = this.f32953v1;
        if (str2 != null && !str2.trim().isEmpty()) {
            this.f32940D1 = m25156q2(this.f32953v1, true);
        }
        m25142c2();
        int[][] iArr = this.f32940D1;
        if (iArr != null) {
            m25148i2(iArr);
        }
    }

    /* JADX INFO: renamed from: F2 */
    private void m25135F2() {
        int i3;
        int i4 = this.f32946o1;
        if (i4 != 0 && (i3 = this.f32948q1) != 0) {
            this.f32945n1 = i4;
            this.f32947p1 = i3;
            return;
        }
        int i5 = this.f32948q1;
        if (i5 > 0) {
            this.f32947p1 = i5;
            this.f32945n1 = ((this.f33192W0 + i5) - 1) / i5;
        } else if (i4 > 0) {
            this.f32945n1 = i4;
            this.f32947p1 = ((this.f33192W0 + i4) - 1) / i4;
        } else {
            int iSqrt = (int) (Math.sqrt(this.f33192W0) + 1.5d);
            this.f32945n1 = iSqrt;
            this.f32947p1 = ((this.f33192W0 + iSqrt) - 1) / iSqrt;
        }
    }

    /* JADX INFO: renamed from: X1 */
    private void m25137X1() {
        m25159t2();
        m25158s2();
        m25138Y1();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0066  */
    /* JADX INFO: renamed from: Y1 */
    private void m25138Y1() {
        int[][] iArr;
        int i3;
        for (int i4 = 0; i4 < this.f33192W0; i4++) {
            if (!this.f32937A1.contains(this.f33191V0[i4].f33078o)) {
                int iM25145f2 = m25145f2();
                int iM25146g2 = m25146g2(iM25145f2);
                int iM25144e2 = m25144e2(iM25145f2);
                if (iM25145f2 == -1) {
                    return;
                }
                if (!m25152m2() || (iArr = this.f32940D1) == null || (i3 = this.f32941E1) >= iArr.length) {
                    m25141b2(this.f33191V0[i4], iM25146g2, iM25144e2, 1, 1);
                } else {
                    int[] iArr2 = iArr[i3];
                    if (iArr2[0] == iM25145f2) {
                        this.f32957z1[iM25146g2][iM25144e2] = true;
                        if (m25151l2(iM25146g2, iM25144e2, iArr2[1], iArr2[2])) {
                            ConstraintWidget constraintWidget = this.f33191V0[i4];
                            int[] iArr3 = this.f32940D1[this.f32941E1];
                            m25141b2(constraintWidget, iM25146g2, iM25144e2, iArr3[1], iArr3[2]);
                            this.f32941E1++;
                        }
                    } else {
                        m25141b2(this.f33191V0[i4], iM25146g2, iM25144e2, 1, 1);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: Z1 */
    private void m25139Z1(ConstraintWidget constraintWidget) {
        constraintWidget.m25264Y0(-1.0f);
        constraintWidget.f33036Q.m25206q();
        constraintWidget.f33040S.m25206q();
    }

    /* JADX INFO: renamed from: a2 */
    private void m25140a2(ConstraintWidget constraintWidget) {
        constraintWidget.m25305p1(-1.0f);
        constraintWidget.f33038R.m25206q();
        constraintWidget.f33042T.m25206q();
        constraintWidget.f33044U.m25206q();
    }

    /* JADX INFO: renamed from: b2 */
    private void m25141b2(ConstraintWidget constraintWidget, int i3, int i4, int i5, int i6) {
        constraintWidget.f33036Q.m25190a(this.f32943l1[i4].f33036Q, 0);
        constraintWidget.f33038R.m25190a(this.f32943l1[i3].f33038R, 0);
        constraintWidget.f33040S.m25190a(this.f32943l1[(i4 + i6) - 1].f33040S, 0);
        constraintWidget.f33042T.m25190a(this.f32943l1[(i3 + i5) - 1].f33042T, 0);
    }

    /* JADX INFO: renamed from: c2 */
    private void m25142c2() {
        int iMax = Math.max(this.f32945n1, this.f32947p1);
        ConstraintWidget[] constraintWidgetArr = this.f32943l1;
        int i3 = 0;
        if (constraintWidgetArr == null) {
            this.f32943l1 = new ConstraintWidget[iMax];
            while (true) {
                ConstraintWidget[] constraintWidgetArr2 = this.f32943l1;
                if (i3 >= constraintWidgetArr2.length) {
                    return;
                }
                constraintWidgetArr2[i3] = m25155p2();
                i3++;
            }
        } else {
            if (iMax == constraintWidgetArr.length) {
                return;
            }
            ConstraintWidget[] constraintWidgetArr3 = new ConstraintWidget[iMax];
            while (i3 < iMax) {
                ConstraintWidget[] constraintWidgetArr4 = this.f32943l1;
                if (i3 < constraintWidgetArr4.length) {
                    constraintWidgetArr3[i3] = constraintWidgetArr4[i3];
                } else {
                    constraintWidgetArr3[i3] = m25155p2();
                }
                i3++;
            }
            while (true) {
                ConstraintWidget[] constraintWidgetArr5 = this.f32943l1;
                if (iMax >= constraintWidgetArr5.length) {
                    this.f32943l1 = constraintWidgetArr3;
                    return;
                } else {
                    this.f32942k1.m25461B1(constraintWidgetArr5[iMax]);
                    iMax++;
                }
            }
        }
    }

    /* JADX INFO: renamed from: d2 */
    private void m25143d2(boolean z2) {
        int[][] iArrM25156q2;
        int[][] iArrM25156q3;
        if (z2) {
            for (int i3 = 0; i3 < this.f32957z1.length; i3++) {
                int i4 = 0;
                while (true) {
                    boolean[][] zArr = this.f32957z1;
                    if (i4 < zArr[0].length) {
                        zArr[i3][i4] = true;
                        i4++;
                    }
                }
            }
            for (int i5 = 0; i5 < this.f32938B1.length; i5++) {
                int i6 = 0;
                while (true) {
                    int[][] iArr = this.f32938B1;
                    if (i6 < iArr[0].length) {
                        iArr[i5][i6] = -1;
                        i6++;
                    }
                }
            }
        }
        this.f32956y1 = 0;
        String str = this.f32954w1;
        if (str != null && !str.trim().isEmpty() && (iArrM25156q3 = m25156q2(this.f32954w1, false)) != null) {
            m25147h2(iArrM25156q3);
        }
        String str2 = this.f32953v1;
        if (str2 == null || str2.trim().isEmpty() || (iArrM25156q2 = m25156q2(this.f32953v1, true)) == null) {
            return;
        }
        m25148i2(iArrM25156q2);
    }

    /* JADX INFO: renamed from: e2 */
    private int m25144e2(int i3) {
        return this.f32955x1 == 1 ? i3 / this.f32945n1 : i3 % this.f32947p1;
    }

    /* JADX INFO: renamed from: f2 */
    private int m25145f2() {
        boolean z2 = false;
        int i3 = 0;
        while (!z2) {
            i3 = this.f32956y1;
            if (i3 >= this.f32945n1 * this.f32947p1) {
                return -1;
            }
            int iM25146g2 = m25146g2(i3);
            int iM25144e2 = m25144e2(this.f32956y1);
            boolean[] zArr = this.f32957z1[iM25146g2];
            if (zArr[iM25144e2]) {
                zArr[iM25144e2] = false;
                z2 = true;
            }
            this.f32956y1++;
        }
        return i3;
    }

    /* JADX INFO: renamed from: g2 */
    private int m25146g2(int i3) {
        return this.f32955x1 == 1 ? i3 % this.f32945n1 : i3 / this.f32947p1;
    }

    /* JADX INFO: renamed from: h2 */
    private void m25147h2(int[][] iArr) {
        for (int[] iArr2 : iArr) {
            if (!m25151l2(m25146g2(iArr2[0]), m25144e2(iArr2[0]), iArr2[1], iArr2[2])) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: i2 */
    private void m25148i2(int[][] iArr) {
        if (m25152m2()) {
            return;
        }
        for (int i3 = 0; i3 < iArr.length; i3++) {
            int iM25146g2 = m25146g2(iArr[i3][0]);
            int iM25144e2 = m25144e2(iArr[i3][0]);
            int[] iArr2 = iArr[i3];
            if (!m25151l2(iM25146g2, iM25144e2, iArr2[1], iArr2[2])) {
                return;
            }
            ConstraintWidget constraintWidget = this.f33191V0[i3];
            int[] iArr3 = iArr[i3];
            m25141b2(constraintWidget, iM25146g2, iM25144e2, iArr3[1], iArr3[2]);
            this.f32937A1.add(this.f33191V0[i3].f33078o);
        }
    }

    /* JADX INFO: renamed from: j2 */
    private void m25149j2() {
        boolean[][] zArr;
        int[][] iArr = this.f32938B1;
        boolean z2 = false;
        if (iArr != null && iArr.length == this.f33192W0 && (zArr = this.f32957z1) != null && zArr.length == this.f32945n1 && zArr[0].length == this.f32947p1) {
            z2 = true;
        }
        if (!z2) {
            m25150k2();
        }
        m25143d2(z2);
    }

    /* JADX INFO: renamed from: k2 */
    private void m25150k2() {
        boolean[][] zArr = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, this.f32945n1, this.f32947p1);
        this.f32957z1 = zArr;
        for (boolean[] zArr2 : zArr) {
            Arrays.fill(zArr2, true);
        }
        int i3 = this.f33192W0;
        if (i3 > 0) {
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i3, 4);
            this.f32938B1 = iArr;
            for (int[] iArr2 : iArr) {
                Arrays.fill(iArr2, -1);
            }
        }
    }

    /* JADX INFO: renamed from: l2 */
    private boolean m25151l2(int i3, int i4, int i5, int i6) {
        for (int i7 = i3; i7 < i3 + i5; i7++) {
            for (int i8 = i4; i8 < i4 + i6; i8++) {
                boolean[][] zArr = this.f32957z1;
                if (i7 < zArr.length && i8 < zArr[0].length) {
                    boolean[] zArr2 = zArr[i7];
                    if (zArr2[i8]) {
                        zArr2[i8] = false;
                    }
                }
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: m2 */
    private boolean m25152m2() {
        return (this.f32939C1 & 2) > 0;
    }

    /* JADX INFO: renamed from: n2 */
    private boolean m25153n2() {
        return (this.f32939C1 & 1) > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o2 */
    public static /* synthetic */ int m25154o2(String str, String str2) {
        return Integer.parseInt(str.split(StringUtils.PROCESS_POSTFIX_DELIMITER)[0]) - Integer.parseInt(str2.split(StringUtils.PROCESS_POSTFIX_DELIMITER)[0]);
    }

    /* JADX INFO: renamed from: p2 */
    private ConstraintWidget m25155p2() {
        ConstraintWidget constraintWidget = new ConstraintWidget();
        ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.f33053b0;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        dimensionBehaviourArr[0] = dimensionBehaviour;
        dimensionBehaviourArr[1] = dimensionBehaviour;
        constraintWidget.f33078o = String.valueOf(constraintWidget.hashCode());
        return constraintWidget;
    }

    /* JADX INFO: renamed from: q2 */
    private int[][] m25156q2(String str, boolean z2) {
        try {
            String[] strArrSplit = str.split(StringUtils.COMMA);
            Arrays.sort(strArrSplit, new Comparator() { // from class: g.a
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return GridCore.m25154o2((String) obj, (String) obj2);
                }
            });
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, strArrSplit.length, 3);
            if (this.f32945n1 == 1 || this.f32947p1 == 1) {
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < strArrSplit.length; i5++) {
                    String[] strArrSplit2 = strArrSplit[i5].trim().split(StringUtils.PROCESS_POSTFIX_DELIMITER);
                    iArr[i5][0] = Integer.parseInt(strArrSplit2[0]);
                    int[] iArr2 = iArr[i5];
                    iArr2[1] = 1;
                    iArr2[2] = 1;
                    if (this.f32947p1 == 1) {
                        iArr2[1] = Integer.parseInt(strArrSplit2[1]);
                        i3 += iArr[i5][1];
                        if (z2) {
                            i3--;
                        }
                    }
                    if (this.f32945n1 == 1) {
                        iArr[i5][2] = Integer.parseInt(strArrSplit2[1]);
                        i4 += iArr[i5][2];
                        if (z2) {
                            i4--;
                        }
                    }
                }
                if (i3 != 0 && !this.f32944m1) {
                    m25160A2(this.f32945n1 + i3);
                }
                if (i4 != 0 && !this.f32944m1) {
                    m25167v2(this.f32947p1 + i4);
                }
                this.f32944m1 = true;
            } else {
                for (int i6 = 0; i6 < strArrSplit.length; i6++) {
                    String[] strArrSplit3 = strArrSplit[i6].trim().split(StringUtils.PROCESS_POSTFIX_DELIMITER);
                    String[] strArrSplit4 = strArrSplit3[1].split("x");
                    iArr[i6][0] = Integer.parseInt(strArrSplit3[0]);
                    if (m25153n2()) {
                        iArr[i6][1] = Integer.parseInt(strArrSplit4[1]);
                        iArr[i6][2] = Integer.parseInt(strArrSplit4[0]);
                    } else {
                        iArr[i6][1] = Integer.parseInt(strArrSplit4[0]);
                        iArr[i6][2] = Integer.parseInt(strArrSplit4[1]);
                    }
                }
            }
            return iArr;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: r2 */
    private float[] m25157r2(int i3, String str) {
        if (str == null || str.trim().isEmpty()) {
            return null;
        }
        String[] strArrSplit = str.split(StringUtils.COMMA);
        float[] fArr = new float[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            if (i4 < strArrSplit.length) {
                try {
                    fArr[i4] = Float.parseFloat(strArrSplit[i4]);
                } catch (Exception e3) {
                    System.err.println("Error parsing `" + strArrSplit[i4] + "`: " + e3.getMessage());
                    fArr[i4] = 1.0f;
                }
            } else {
                fArr[i4] = 1.0f;
            }
        }
        return fArr;
    }

    /* JADX INFO: renamed from: s2 */
    private void m25158s2() {
        int i3;
        int iMax = Math.max(this.f32945n1, this.f32947p1);
        ConstraintWidget constraintWidget = this.f32943l1[0];
        float[] fArrM25157r2 = m25157r2(this.f32947p1, this.f32952u1);
        if (this.f32947p1 == 1) {
            m25139Z1(constraintWidget);
            constraintWidget.f33036Q.m25190a(this.f33036Q, 0);
            constraintWidget.f33040S.m25190a(this.f33040S, 0);
            return;
        }
        int i4 = 0;
        while (true) {
            i3 = this.f32947p1;
            if (i4 >= i3) {
                break;
            }
            ConstraintWidget constraintWidget2 = this.f32943l1[i4];
            m25139Z1(constraintWidget2);
            if (fArrM25157r2 != null) {
                constraintWidget2.m25264Y0(fArrM25157r2[i4]);
            }
            if (i4 > 0) {
                constraintWidget2.f33036Q.m25190a(this.f32943l1[i4 - 1].f33040S, 0);
            } else {
                constraintWidget2.f33036Q.m25190a(this.f33036Q, 0);
            }
            if (i4 < this.f32947p1 - 1) {
                constraintWidget2.f33040S.m25190a(this.f32943l1[i4 + 1].f33036Q, 0);
            } else {
                constraintWidget2.f33040S.m25190a(this.f33040S, 0);
            }
            if (i4 > 0) {
                constraintWidget2.f33036Q.f32990g = (int) this.f32949r1;
            }
            i4++;
        }
        while (i3 < iMax) {
            ConstraintWidget constraintWidget3 = this.f32943l1[i3];
            m25139Z1(constraintWidget3);
            constraintWidget3.f33036Q.m25190a(this.f33036Q, 0);
            constraintWidget3.f33040S.m25190a(this.f33040S, 0);
            i3++;
        }
    }

    /* JADX INFO: renamed from: t2 */
    private void m25159t2() {
        int i3;
        int iMax = Math.max(this.f32945n1, this.f32947p1);
        ConstraintWidget constraintWidget = this.f32943l1[0];
        float[] fArrM25157r2 = m25157r2(this.f32945n1, this.f32951t1);
        if (this.f32945n1 == 1) {
            m25140a2(constraintWidget);
            constraintWidget.f33038R.m25190a(this.f33038R, 0);
            constraintWidget.f33042T.m25190a(this.f33042T, 0);
            return;
        }
        int i4 = 0;
        while (true) {
            i3 = this.f32945n1;
            if (i4 >= i3) {
                break;
            }
            ConstraintWidget constraintWidget2 = this.f32943l1[i4];
            m25140a2(constraintWidget2);
            if (fArrM25157r2 != null) {
                constraintWidget2.m25305p1(fArrM25157r2[i4]);
            }
            if (i4 > 0) {
                constraintWidget2.f33038R.m25190a(this.f32943l1[i4 - 1].f33042T, 0);
            } else {
                constraintWidget2.f33038R.m25190a(this.f33038R, 0);
            }
            if (i4 < this.f32945n1 - 1) {
                constraintWidget2.f33042T.m25190a(this.f32943l1[i4 + 1].f33038R, 0);
            } else {
                constraintWidget2.f33042T.m25190a(this.f33042T, 0);
            }
            if (i4 > 0) {
                constraintWidget2.f33038R.f32990g = (int) this.f32950s1;
            }
            i4++;
        }
        while (i3 < iMax) {
            ConstraintWidget constraintWidget3 = this.f32943l1[i3];
            m25140a2(constraintWidget3);
            constraintWidget3.f33038R.m25190a(this.f33038R, 0);
            constraintWidget3.f33042T.m25190a(this.f33042T, 0);
            i3++;
        }
    }

    /* JADX INFO: renamed from: A2 */
    public void m25160A2(int i3) {
        if (i3 <= 50 && this.f32946o1 != i3) {
            this.f32946o1 = i3;
            m25135F2();
            m25150k2();
        }
    }

    /* JADX INFO: renamed from: B2 */
    public void m25161B2(String str) {
        String str2 = this.f32954w1;
        if (str2 == null || !str2.equals(str)) {
            this.f32944m1 = false;
            this.f32954w1 = str;
        }
    }

    /* JADX INFO: renamed from: C2 */
    public void m25162C2(CharSequence charSequence) {
        String str = this.f32953v1;
        if (str == null || !str.equals(charSequence.toString())) {
            this.f32944m1 = false;
            this.f32953v1 = charSequence.toString();
        }
    }

    /* JADX INFO: renamed from: D2 */
    public void m25163D2(float f3) {
        if (f3 >= 0.0f && this.f32950s1 != f3) {
            this.f32950s1 = f3;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.VirtualLayout
    /* JADX INFO: renamed from: J1 */
    public void mo25164J1(int i3, int i4, int i5, int i6) {
        super.mo25164J1(i3, i4, i5, i6);
        this.f32942k1 = (ConstraintWidgetContainer) m25243N();
        m25134E2(false);
        this.f32942k1.m25464y1(this.f32943l1);
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: g */
    public void mo25165g(LinearSystem linearSystem, boolean z2) {
        super.mo25165g(linearSystem, z2);
        m25137X1();
    }

    /* JADX INFO: renamed from: u2 */
    public void m25166u2(String str) {
        String str2 = this.f32952u1;
        if (str2 == null || !str2.equals(str)) {
            this.f32952u1 = str;
        }
    }

    /* JADX INFO: renamed from: v2 */
    public void m25167v2(int i3) {
        if (i3 <= 50 && this.f32948q1 != i3) {
            this.f32948q1 = i3;
            m25135F2();
            m25150k2();
        }
    }

    /* JADX INFO: renamed from: w2 */
    public void m25168w2(int i3) {
        this.f32939C1 = i3;
    }

    /* JADX INFO: renamed from: x2 */
    public void m25169x2(float f3) {
        if (f3 >= 0.0f && this.f32949r1 != f3) {
            this.f32949r1 = f3;
        }
    }

    /* JADX INFO: renamed from: y2 */
    public void m25170y2(int i3) {
        if ((i3 == 0 || i3 == 1) && this.f32955x1 != i3) {
            this.f32955x1 = i3;
        }
    }

    /* JADX INFO: renamed from: z2 */
    public void m25171z2(String str) {
        String str2 = this.f32951t1;
        if (str2 == null || !str2.equals(str)) {
            this.f32951t1 = str;
        }
    }
}
