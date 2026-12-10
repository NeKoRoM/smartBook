package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.LinearSystem;

/* JADX INFO: loaded from: classes6.dex */
public class Placeholder extends VirtualLayout {
    @Override // androidx.constraintlayout.core.widgets.VirtualLayout
    /* JADX INFO: renamed from: J1 */
    public void mo25164J1(int i3, int i4, int i5, int i6) {
        int iM25446G1 = m25446G1() + m25447H1();
        int iM25448I1 = m25448I1() + m25445F1();
        if (this.f33192W0 > 0) {
            iM25446G1 += this.f33191V0[0].m25267a0();
            iM25448I1 += this.f33191V0[0].m25330z();
        }
        int iMax = Math.max(m25239L(), iM25446G1);
        int iMax2 = Math.max(m25237K(), iM25448I1);
        if (i3 != 1073741824) {
            if (i3 == Integer.MIN_VALUE) {
                i4 = Math.min(iMax, i4);
            } else {
                i4 = i3 == 0 ? iMax : 0;
            }
        }
        if (i5 != 1073741824) {
            if (i5 == Integer.MIN_VALUE) {
                i6 = Math.min(iMax2, i6);
            } else {
                i6 = i5 == 0 ? iMax2 : 0;
            }
        }
        m25453O1(i4, i6);
        m25310r1(i4);
        m25253S0(i6);
        m25452N1(this.f33192W0 > 0);
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: g */
    public void mo25165g(LinearSystem linearSystem, boolean z2) {
        super.mo25165g(linearSystem, z2);
        if (this.f33192W0 > 0) {
            ConstraintWidget constraintWidget = this.f33191V0[0];
            constraintWidget.m25329y0();
            ConstraintAnchor.Type type = ConstraintAnchor.Type.LEFT;
            constraintWidget.m25287j(type, this, type);
            ConstraintAnchor.Type type2 = ConstraintAnchor.Type.RIGHT;
            constraintWidget.m25287j(type2, this, type2);
            ConstraintAnchor.Type type3 = ConstraintAnchor.Type.TOP;
            constraintWidget.m25287j(type3, this, type3);
            ConstraintAnchor.Type type4 = ConstraintAnchor.Type.BOTTOM;
            constraintWidget.m25287j(type4, this, type4);
        }
    }
}
