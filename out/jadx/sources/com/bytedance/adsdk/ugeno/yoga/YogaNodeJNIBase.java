package com.bytedance.adsdk.ugeno.yoga;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
@com.bytedance.adsdk.ugeno.yoga.YFl.YFl
public abstract class YogaNodeJNIBase extends YoT implements Cloneable {
    private NjR AlY;
    private boolean DSW;

    /* JADX INFO: renamed from: Sg */
    private YogaNodeJNIBase f63816Sg;
    protected long YFl;

    @com.bytedance.adsdk.ugeno.yoga.YFl.YFl
    private float[] arr;

    @com.bytedance.adsdk.ugeno.yoga.YFl.YFl
    private int mLayoutDirection;

    /* JADX INFO: renamed from: tN */
    private List<YogaNodeJNIBase> f63817tN;

    /* JADX INFO: renamed from: vc */
    private Object f63818vc;

    /* JADX INFO: renamed from: wN */
    private InterfaceC5907tN f63819wN;

    YogaNodeJNIBase() {
        this(YogaNative.jni_YGNodeNewJNI());
    }

    private YogaNodeJNIBase(long j3) {
        this.arr = null;
        this.mLayoutDirection = 0;
        this.DSW = true;
        if (j3 == 0) {
            throw new IllegalStateException("Failed to allocate native memory");
        }
        this.YFl = j3;
    }

    private void YFl(YoT yoT) {
        NjR();
    }

    @com.bytedance.adsdk.ugeno.yoga.YFl.YFl
    private final long replaceChild(YogaNodeJNIBase yogaNodeJNIBase, int i3) {
        List<YogaNodeJNIBase> list = this.f63817tN;
        if (list == null) {
            throw new IllegalStateException("Cannot replace child. YogaNode does not have children");
        }
        list.remove(i3);
        this.f63817tN.add(i3, yogaNodeJNIBase);
        yogaNodeJNIBase.f63816Sg = this;
        return yogaNodeJNIBase.YFl;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.YoT
    /* JADX INFO: renamed from: AlY, reason: merged with bridge method [inline-methods] */
    public YogaNodeJNIBase mo56693Sg(int i3) {
        List<YogaNodeJNIBase> list = this.f63817tN;
        if (list == null) {
            throw new IllegalStateException("Trying to remove a child of a YogaNode that does not have children");
        }
        YogaNodeJNIBase yogaNodeJNIBaseRemove = list.remove(i3);
        yogaNodeJNIBaseRemove.f63816Sg = null;
        YogaNative.jni_YGNodeRemoveChildJNI(this.YFl, yogaNodeJNIBaseRemove.YFl);
        return yogaNodeJNIBaseRemove;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.YoT
    public void AlY() {
        YogaNative.jni_YGNodeStyleSetHeightAutoJNI(this.YFl);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.YoT
    public void AlY(float f3) {
        YogaNative.jni_YGNodeStyleSetWidthJNI(this.YFl, f3);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.YoT
    public float DSW() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[1];
        }
        return 0.0f;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.YoT
    public void DSW(float f3) {
        YogaNative.jni_YGNodeStyleSetHeightPercentJNI(this.YFl, f3);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.YoT
    public Object NjR() {
        return this.f63818vc;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.YoT
    public void NjR(float f3) {
        YogaNative.jni_YGNodeStyleSetMaxHeightJNI(this.YFl, f3);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.YoT
    /* JADX INFO: renamed from: Sg */
    public void mo56694Sg(float f3) {
        YogaNative.jni_YGNodeStyleSetFlexShrinkJNI(this.YFl, f3);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.YoT
    /* JADX INFO: renamed from: Sg */
    public void mo56695Sg(EnumC5902Sg enumC5902Sg) {
        YogaNative.jni_YGNodeStyleSetAlignSelfJNI(this.YFl, enumC5902Sg.YFl());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.YoT
    /* JADX INFO: renamed from: Sg */
    public void mo56696Sg(EnumC5909wN enumC5909wN, float f3) {
        YogaNative.jni_YGNodeStyleSetPaddingJNI(this.YFl, enumC5909wN.YFl(), f3);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.YoT
    public int YFl() {
        List<YogaNodeJNIBase> list = this.f63817tN;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.YoT
    public void YFl(float f3) {
        YogaNative.jni_YGNodeStyleSetFlexGrowJNI(this.YFl, f3);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.YoT
    public void YFl(float f3, float f4) {
        YFl((YoT) null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(this);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) arrayList.get(i3);
            List<YogaNodeJNIBase> list = yogaNodeJNIBase.f63817tN;
            if (list != null) {
                for (YogaNodeJNIBase yogaNodeJNIBase2 : list) {
                    yogaNodeJNIBase2.YFl((YoT) yogaNodeJNIBase);
                    arrayList.add(yogaNodeJNIBase2);
                }
            }
        }
        YogaNodeJNIBase[] yogaNodeJNIBaseArr = (YogaNodeJNIBase[]) arrayList.toArray(new YogaNodeJNIBase[arrayList.size()]);
        long[] jArr = new long[yogaNodeJNIBaseArr.length];
        for (int i4 = 0; i4 < yogaNodeJNIBaseArr.length; i4++) {
            jArr[i4] = yogaNodeJNIBaseArr[i4].YFl;
        }
        YogaNative.jni_YGNodeCalculateLayoutJNI(this.YFl, f3, f4, jArr, yogaNodeJNIBaseArr);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.YoT
    public void YFl(AlY alY) {
        YogaNative.jni_YGNodeStyleSetDirectionJNI(this.YFl, alY.YFl());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.YoT
    public void YFl(DSW dsw) {
        YogaNative.jni_YGNodeStyleSetJustifyContentJNI(this.YFl, dsw.YFl());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.YoT
    public void YFl(EnumC5900EH enumC5900EH) {
        YogaNative.jni_YGNodeStyleSetPositionTypeJNI(this.YFl, enumC5900EH.YFl());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.YoT
    public void YFl(NjR njR) {
        this.AlY = njR;
        YogaNative.jni_YGNodeSetHasMeasureFuncJNI(this.YFl, njR != null);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.YoT
    public void YFl(EnumC5902Sg enumC5902Sg) {
        YogaNative.jni_YGNodeStyleSetAlignItemsJNI(this.YFl, enumC5902Sg.YFl());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.YoT
    public void YFl(YoT yoT, int i3) {
        if (yoT instanceof YogaNodeJNIBase) {
            YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) yoT;
            if (yogaNodeJNIBase.f63816Sg != null) {
                throw new IllegalStateException("Child already has a parent, it must be removed first.");
            }
            if (this.f63817tN == null) {
                this.f63817tN = new ArrayList(4);
            }
            this.f63817tN.add(i3, yogaNodeJNIBase);
            yogaNodeJNIBase.f63816Sg = this;
            YogaNative.jni_YGNodeInsertChildJNI(this.YFl, yogaNodeJNIBase.YFl, i3);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.YoT
    public void YFl(rkt rktVar) {
        YogaNative.jni_YGNodeStyleSetFlexWrapJNI(this.YFl, rktVar.YFl());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.YoT
    public void YFl(EnumC5908vc enumC5908vc) {
        YogaNative.jni_YGNodeStyleSetFlexDirectionJNI(this.YFl, enumC5908vc.YFl());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.YoT
    public void YFl(EnumC5909wN enumC5909wN, float f3) {
        YogaNative.jni_YGNodeStyleSetMarginJNI(this.YFl, enumC5909wN.YFl(), f3);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.YoT
    public void YFl(Object obj) {
        this.f63818vc = obj;
    }

    @com.bytedance.adsdk.ugeno.yoga.YFl.YFl
    public final float baseline(float f3, float f4) {
        return this.f63819wN.YFl(this, f3, f4);
    }

    /* JADX INFO: renamed from: eT */
    public boolean m56706eT() {
        return this.AlY != null;
    }

    @com.bytedance.adsdk.ugeno.yoga.YFl.YFl
    public final long measure(float f3, int i3, float f4, int i4) {
        if (m56706eT()) {
            return this.AlY.YFl(this, f3, EnumC5905nc.YFl(i3), f4, EnumC5905nc.YFl(i4));
        }
        throw new RuntimeException("Measure function isn't defined!");
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.YoT
    /* JADX INFO: renamed from: nc, reason: merged with bridge method [inline-methods] */
    public YogaNodeJNIBase mo56692Sg() {
        return this.f63816Sg;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.YoT
    /* JADX INFO: renamed from: nc */
    public void mo56697nc(float f3) {
        YogaNative.jni_YGNodeStyleSetAspectRatioJNI(this.YFl, f3);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.YoT
    public float qsH() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[2];
        }
        return 0.0f;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.YoT
    public void qsH(float f3) {
        YogaNative.jni_YGNodeStyleSetMaxWidthJNI(this.YFl, f3);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.YoT
    /* JADX INFO: renamed from: tN, reason: merged with bridge method [inline-methods] */
    public YogaNodeJNIBase YFl(int i3) {
        List<YogaNodeJNIBase> list = this.f63817tN;
        if (list != null) {
            return list.get(i3);
        }
        throw new IllegalStateException("YogaNode does not have children");
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.YoT
    /* JADX INFO: renamed from: tN */
    public void mo56698tN() {
        YogaNative.jni_YGNodeStyleSetWidthAutoJNI(this.YFl);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.YoT
    /* JADX INFO: renamed from: tN */
    public void mo56699tN(float f3) {
        YogaNative.jni_YGNodeStyleSetFlexBasisJNI(this.YFl, f3);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.YoT
    /* JADX INFO: renamed from: tN */
    public void mo56700tN(EnumC5902Sg enumC5902Sg) {
        YogaNative.jni_YGNodeStyleSetAlignContentJNI(this.YFl, enumC5902Sg.YFl());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.YoT
    /* JADX INFO: renamed from: tN */
    public void mo56701tN(EnumC5909wN enumC5909wN, float f3) {
        YogaNative.jni_YGNodeStyleSetPositionJNI(this.YFl, enumC5909wN.YFl(), f3);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.YoT
    /* JADX INFO: renamed from: vc */
    public float mo56702vc() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[4];
        }
        return 0.0f;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.YoT
    /* JADX INFO: renamed from: vc */
    public void mo56703vc(float f3) {
        YogaNative.jni_YGNodeStyleSetHeightJNI(this.YFl, f3);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.YoT
    /* JADX INFO: renamed from: wN */
    public float mo56704wN() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[3];
        }
        return 0.0f;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.YoT
    /* JADX INFO: renamed from: wN */
    public void mo56705wN(float f3) {
        YogaNative.jni_YGNodeStyleSetWidthPercentJNI(this.YFl, f3);
    }
}
