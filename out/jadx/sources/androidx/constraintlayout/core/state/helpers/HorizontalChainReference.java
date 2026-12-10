package androidx.constraintlayout.core.state.helpers;

import androidx.constraintlayout.core.state.ConstraintReference;
import androidx.constraintlayout.core.state.State;
import java.util.Iterator;

/* JADX INFO: loaded from: classes12.dex */
public class HorizontalChainReference extends ChainReference {

    /* JADX INFO: renamed from: androidx.constraintlayout.core.state.helpers.HorizontalChainReference$1 */
    static /* synthetic */ class C19061 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f32935a;

        static {
            int[] iArr = new int[State.Chain.values().length];
            f32935a = iArr;
            try {
                iArr[State.Chain.SPREAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32935a[State.Chain.SPREAD_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f32935a[State.Chain.PACKED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public HorizontalChainReference(State state) {
        super(state, State.Helper.HORIZONTAL_CHAIN);
    }

    @Override // androidx.constraintlayout.core.state.HelperReference, androidx.constraintlayout.core.state.ConstraintReference, androidx.constraintlayout.core.state.Reference
    public void apply() {
        Iterator it = this.f32726o0.iterator();
        while (it.hasNext()) {
            this.f32724m0.m24956d(it.next()).m24873u();
        }
        ConstraintReference constraintReference = null;
        ConstraintReference constraintReference2 = null;
        for (Object obj : this.f32726o0) {
            ConstraintReference constraintReferenceM24956d = this.f32724m0.m24956d(obj);
            if (constraintReference2 == null) {
                Object obj2 = this.f32629O;
                if (obj2 != null) {
                    constraintReferenceM24956d.m24852i0(obj2).mo24819J(this.f32665m).m24821L(this.f32671s);
                } else {
                    Object obj3 = this.f32630P;
                    if (obj3 != null) {
                        constraintReferenceM24956d.m24850h0(obj3).mo24819J(this.f32665m).m24821L(this.f32671s);
                    } else {
                        Object obj4 = this.f32625K;
                        if (obj4 != null) {
                            constraintReferenceM24956d.m24852i0(obj4).mo24819J(this.f32661k).m24821L(this.f32669q);
                        } else {
                            Object obj5 = this.f32626L;
                            if (obj5 != null) {
                                constraintReferenceM24956d.m24850h0(obj5).mo24819J(this.f32661k).m24821L(this.f32669q);
                            } else {
                                String string = constraintReferenceM24956d.getKey().toString();
                                constraintReferenceM24956d.m24852i0(State.f32730k).mo24820K(Float.valueOf(m25086B0(string))).m24822M(Float.valueOf(m25085A0(string)));
                            }
                        }
                    }
                }
                constraintReference2 = constraintReferenceM24956d;
            }
            if (constraintReference != null) {
                String string2 = constraintReference.getKey().toString();
                String string3 = constraintReferenceM24956d.getKey().toString();
                constraintReference.m24812A(constraintReferenceM24956d.getKey()).mo24820K(Float.valueOf(m25092z0(string2))).m24822M(Float.valueOf(m25091y0(string2)));
                constraintReferenceM24956d.m24850h0(constraintReference.getKey()).mo24820K(Float.valueOf(m25086B0(string3))).m24822M(Float.valueOf(m25085A0(string3)));
            }
            float fM25087C0 = m25087C0(obj.toString());
            if (fM25087C0 != -1.0f) {
                constraintReferenceM24956d.m24837a0(fM25087C0);
            }
            constraintReference = constraintReferenceM24956d;
        }
        if (constraintReference != null) {
            Object obj6 = this.f32631Q;
            if (obj6 != null) {
                constraintReference.m24812A(obj6).mo24819J(this.f32666n).m24821L(this.f32672t);
            } else {
                Object obj7 = this.f32632R;
                if (obj7 != null) {
                    constraintReference.m24877z(obj7).mo24819J(this.f32666n).m24821L(this.f32672t);
                } else {
                    Object obj8 = this.f32627M;
                    if (obj8 != null) {
                        constraintReference.m24812A(obj8).mo24819J(this.f32663l).m24821L(this.f32670r);
                    } else {
                        Object obj9 = this.f32628N;
                        if (obj9 != null) {
                            constraintReference.m24877z(obj9).mo24819J(this.f32663l).m24821L(this.f32670r);
                        } else {
                            String string4 = constraintReference.getKey().toString();
                            constraintReference.m24877z(State.f32730k).mo24820K(Float.valueOf(m25092z0(string4))).m24822M(Float.valueOf(m25091y0(string4)));
                        }
                    }
                }
            }
        }
        if (constraintReference2 == null) {
            return;
        }
        float f3 = this.f32881q0;
        if (f3 != 0.5f) {
            constraintReference2.m24815F(f3);
        }
        int i3 = C19061.f32935a[this.f32887w0.ordinal()];
        if (i3 == 1) {
            constraintReference2.m24835Z(0);
        } else if (i3 == 2) {
            constraintReference2.m24835Z(1);
        } else {
            if (i3 != 3) {
                return;
            }
            constraintReference2.m24835Z(2);
        }
    }
}
