package androidx.constraintlayout.core.state.helpers;

import androidx.constraintlayout.core.state.ConstraintReference;
import androidx.constraintlayout.core.state.State;
import java.util.Iterator;

/* JADX INFO: loaded from: classes12.dex */
public class VerticalChainReference extends ChainReference {

    /* JADX INFO: renamed from: androidx.constraintlayout.core.state.helpers.VerticalChainReference$1 */
    /* JADX INFO: loaded from: classes11.dex */
    static /* synthetic */ class C19071 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f32936a;

        static {
            int[] iArr = new int[State.Chain.values().length];
            f32936a = iArr;
            try {
                iArr[State.Chain.SPREAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32936a[State.Chain.SPREAD_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f32936a[State.Chain.PACKED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public VerticalChainReference(State state) {
        super(state, State.Helper.VERTICAL_CHAIN);
    }

    @Override // androidx.constraintlayout.core.state.HelperReference, androidx.constraintlayout.core.state.ConstraintReference, androidx.constraintlayout.core.state.Reference
    public void apply() {
        Iterator it = this.f32726o0.iterator();
        while (it.hasNext()) {
            this.f32724m0.m24956d(it.next()).m24874v();
        }
        ConstraintReference constraintReference = null;
        ConstraintReference constraintReference2 = null;
        for (Object obj : this.f32726o0) {
            ConstraintReference constraintReferenceM24956d = this.f32724m0.m24956d(obj);
            if (constraintReference2 == null) {
                Object obj2 = this.f32633S;
                if (obj2 != null) {
                    constraintReferenceM24956d.m24860m0(obj2).mo24819J(this.f32667o).m24821L(this.f32673u);
                } else {
                    Object obj3 = this.f32634T;
                    if (obj3 != null) {
                        constraintReferenceM24956d.m24858l0(obj3).mo24819J(this.f32667o).m24821L(this.f32673u);
                    } else {
                        String string = constraintReferenceM24956d.getKey().toString();
                        constraintReferenceM24956d.m24860m0(State.f32730k).mo24820K(Float.valueOf(m25086B0(string))).m24822M(Float.valueOf(m25085A0(string)));
                    }
                }
                constraintReference2 = constraintReferenceM24956d;
            }
            if (constraintReference != null) {
                String string2 = constraintReference.getKey().toString();
                String string3 = constraintReferenceM24956d.getKey().toString();
                constraintReference.m24867q(constraintReferenceM24956d.getKey()).mo24820K(Float.valueOf(m25092z0(string2))).m24822M(Float.valueOf(m25091y0(string2)));
                constraintReferenceM24956d.m24858l0(constraintReference.getKey()).mo24820K(Float.valueOf(m25086B0(string3))).m24822M(Float.valueOf(m25085A0(string3)));
            }
            float fM25087C0 = m25087C0(obj.toString());
            if (fM25087C0 != -1.0f) {
                constraintReferenceM24956d.m24843d0(fM25087C0);
            }
            constraintReference = constraintReferenceM24956d;
        }
        if (constraintReference != null) {
            Object obj4 = this.f32636V;
            if (obj4 != null) {
                constraintReference.m24867q(obj4).mo24819J(this.f32668p).m24821L(this.f32674v);
            } else {
                Object obj5 = this.f32637W;
                if (obj5 != null) {
                    constraintReference.m24865p(obj5).mo24819J(this.f32668p).m24821L(this.f32674v);
                } else {
                    String string4 = constraintReference.getKey().toString();
                    constraintReference.m24865p(State.f32730k).mo24820K(Float.valueOf(m25092z0(string4))).m24822M(Float.valueOf(m25091y0(string4)));
                }
            }
        }
        if (constraintReference2 == null) {
            return;
        }
        float f3 = this.f32881q0;
        if (f3 != 0.5f) {
            constraintReference2.m24868q0(f3);
        }
        int i3 = C19071.f32936a[this.f32887w0.ordinal()];
        if (i3 == 1) {
            constraintReference2.m24841c0(0);
        } else if (i3 == 2) {
            constraintReference2.m24841c0(1);
        } else {
            if (i3 != 3) {
                return;
            }
            constraintReference2.m24841c0(2);
        }
    }
}
