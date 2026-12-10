package androidx.constraintlayout.core.state.helpers;

import androidx.constraintlayout.core.state.ConstraintReference;
import androidx.constraintlayout.core.state.HelperReference;
import androidx.constraintlayout.core.state.State;
import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public class AlignHorizontallyReference extends HelperReference {

    /* JADX INFO: renamed from: q0 */
    private float f32875q0;

    public AlignHorizontallyReference(State state) {
        super(state, State.Helper.ALIGN_VERTICALLY);
        this.f32875q0 = 0.5f;
    }

    @Override // androidx.constraintlayout.core.state.HelperReference, androidx.constraintlayout.core.state.ConstraintReference, androidx.constraintlayout.core.state.Reference
    public void apply() {
        Iterator it = this.f32726o0.iterator();
        while (it.hasNext()) {
            ConstraintReference constraintReferenceM24956d = this.f32724m0.m24956d(it.next());
            constraintReferenceM24956d.m24873u();
            Object obj = this.f32629O;
            if (obj != null) {
                constraintReferenceM24956d.m24852i0(obj);
            } else {
                Object obj2 = this.f32630P;
                if (obj2 != null) {
                    constraintReferenceM24956d.m24850h0(obj2);
                } else {
                    constraintReferenceM24956d.m24852i0(State.f32730k);
                }
            }
            Object obj3 = this.f32631Q;
            if (obj3 != null) {
                constraintReferenceM24956d.m24812A(obj3);
            } else {
                Object obj4 = this.f32632R;
                if (obj4 != null) {
                    constraintReferenceM24956d.m24877z(obj4);
                } else {
                    constraintReferenceM24956d.m24877z(State.f32730k);
                }
            }
            float f3 = this.f32875q0;
            if (f3 != 0.5f) {
                constraintReferenceM24956d.m24815F(f3);
            }
        }
    }
}
