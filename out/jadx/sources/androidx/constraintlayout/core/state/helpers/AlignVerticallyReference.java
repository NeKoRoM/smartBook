package androidx.constraintlayout.core.state.helpers;

import androidx.constraintlayout.core.state.ConstraintReference;
import androidx.constraintlayout.core.state.HelperReference;
import androidx.constraintlayout.core.state.State;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class AlignVerticallyReference extends HelperReference {

    /* JADX INFO: renamed from: q0 */
    private float f32876q0;

    public AlignVerticallyReference(State state) {
        super(state, State.Helper.ALIGN_VERTICALLY);
        this.f32876q0 = 0.5f;
    }

    @Override // androidx.constraintlayout.core.state.HelperReference, androidx.constraintlayout.core.state.ConstraintReference, androidx.constraintlayout.core.state.Reference
    public void apply() {
        Iterator it = this.f32726o0.iterator();
        while (it.hasNext()) {
            ConstraintReference constraintReferenceM24956d = this.f32724m0.m24956d(it.next());
            constraintReferenceM24956d.m24874v();
            Object obj = this.f32633S;
            if (obj != null) {
                constraintReferenceM24956d.m24860m0(obj);
            } else {
                Object obj2 = this.f32634T;
                if (obj2 != null) {
                    constraintReferenceM24956d.m24858l0(obj2);
                } else {
                    constraintReferenceM24956d.m24860m0(State.f32730k);
                }
            }
            Object obj3 = this.f32636V;
            if (obj3 != null) {
                constraintReferenceM24956d.m24867q(obj3);
            } else {
                Object obj4 = this.f32637W;
                if (obj4 != null) {
                    constraintReferenceM24956d.m24865p(obj4);
                } else {
                    constraintReferenceM24956d.m24865p(State.f32730k);
                }
            }
            float f3 = this.f32876q0;
            if (f3 != 0.5f) {
                constraintReferenceM24956d.m24868q0(f3);
            }
        }
    }
}
