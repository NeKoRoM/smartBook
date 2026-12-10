package com.bytedance.adsdk.ugeno.yoga;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.InterfaceC5887tN;
import com.bytedance.adsdk.ugeno.YFl.C5867vc;
import com.bytedance.adsdk.ugeno.YFl.InterfaceC5868wN;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class qsH extends ViewGroup implements InterfaceC5868wN {
    private C5867vc AlY;

    /* JADX INFO: renamed from: Sg */
    private final YoT f63823Sg;
    private final Map<View, YoT> YFl;

    /* JADX INFO: renamed from: tN */
    private InterfaceC5887tN f63824tN;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.yoga.qsH$Sg */
    /* JADX INFO: loaded from: classes10.dex */
    public static class C5906Sg implements NjR {
        private int YFl(EnumC5905nc enumC5905nc) {
            if (enumC5905nc == EnumC5905nc.AT_MOST) {
                return Integer.MIN_VALUE;
            }
            return enumC5905nc == EnumC5905nc.EXACTLY ? 1073741824 : 0;
        }

        @Override // com.bytedance.adsdk.ugeno.yoga.NjR
        public long YFl(YoT yoT, float f3, EnumC5905nc enumC5905nc, float f4, EnumC5905nc enumC5905nc2) {
            View view = (View) yoT.NjR();
            if (view == null || (view instanceof qsH)) {
                return C5904eT.YFl(0, 0);
            }
            view.measure(View.MeasureSpec.makeMeasureSpec((int) f3, YFl(enumC5905nc)), View.MeasureSpec.makeMeasureSpec((int) f4, YFl(enumC5905nc2)));
            return C5904eT.YFl(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public static class YFl extends ViewGroup.LayoutParams {
        private float AlY;
        private float DSW;

        /* JADX INFO: renamed from: EH */
        private float f63825EH;

        /* JADX INFO: renamed from: GA */
        private float f63826GA;
        private float NjR;

        /* JADX INFO: renamed from: Sg */
        SparseArray<String> f63827Sg;
        SparseArray<Float> YFl;
        private float YoT;

        /* JADX INFO: renamed from: eT */
        private float f63828eT;

        /* JADX INFO: renamed from: lG */
        private float f63829lG;

        /* JADX INFO: renamed from: nc */
        private float f63830nc;
        private float pDU;
        private float qsH;
        private float rkt;

        /* JADX INFO: renamed from: tN */
        private float f63831tN;

        /* JADX INFO: renamed from: vc */
        private float f63832vc;

        /* JADX INFO: renamed from: wN */
        private float f63833wN;

        public YFl(int i3, int i4) {
            super(i3, i4);
            this.YFl = new SparseArray<>();
            this.f63827Sg = new SparseArray<>();
            if (i3 == -2 || i3 == -1 || i3 >= 0) {
                this.YFl.put(15, Float.valueOf(i3));
            }
            if (i4 == -2 || i4 == -1 || i4 >= 0) {
                this.YFl.put(16, Float.valueOf(i4));
            }
        }

        public YFl(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            if (layoutParams instanceof YFl) {
                YFl yFl = (YFl) layoutParams;
                this.YFl = yFl.YFl.clone();
                this.f63827Sg = yFl.f63827Sg.clone();
                return;
            }
            this.YFl = new SparseArray<>();
            this.f63827Sg = new SparseArray<>();
            if (layoutParams.width >= 0) {
                this.YFl.put(15, Float.valueOf(((ViewGroup.LayoutParams) this).width));
            }
            if (layoutParams.height >= 0) {
                this.YFl.put(16, Float.valueOf(((ViewGroup.LayoutParams) this).height));
            }
        }

        public void AlY(float f3) {
            this.f63830nc = f3;
            this.YFl.put(8, Float.valueOf(f3));
        }

        public void DSW(float f3) {
            this.f63826GA = f3;
            this.YFl.put(10, Float.valueOf(f3));
        }

        /* JADX INFO: renamed from: EH */
        public void m56709EH(float f3) {
            this.f63829lG = f3;
            this.YFl.put(25, Float.valueOf(f3));
        }

        /* JADX INFO: renamed from: GA */
        public void m56710GA(float f3) {
            this.f63833wN = f3;
            this.YFl.put(19, Float.valueOf(f3));
        }

        public void NjR(float f3) {
            this.f63825EH = f3;
            this.YFl.put(12, Float.valueOf(f3));
        }

        /* JADX INFO: renamed from: Sg */
        public void m56711Sg(float f3) {
            this.qsH = f3;
            this.YFl.put(6, Float.valueOf(f3));
        }

        public void YFl(float f3) {
            this.DSW = f3;
            this.YFl.put(5, Float.valueOf(f3));
        }

        public void YoT(float f3) {
            this.AlY = f3;
            this.YFl.put(18, Float.valueOf(f3));
        }

        /* JADX INFO: renamed from: eT */
        public void m56712eT(float f3) {
            this.f63831tN = f3;
            this.YFl.put(17, Float.valueOf(f3));
        }

        /* JADX INFO: renamed from: nc */
        public void m56713nc(float f3) {
            this.rkt = f3;
            this.YFl.put(13, Float.valueOf(f3));
        }

        public void pDU(float f3) {
            this.f63832vc = f3;
            this.YFl.put(20, Float.valueOf(f3));
        }

        public void qsH(float f3) {
            this.pDU = f3;
            this.YFl.put(11, Float.valueOf(f3));
        }

        /* JADX INFO: renamed from: tN */
        public void m56714tN(float f3) {
            this.NjR = f3;
            this.YFl.put(7, Float.valueOf(f3));
        }

        /* JADX INFO: renamed from: vc */
        public void m56715vc(float f3) {
            this.YoT = f3;
            this.YFl.put(14, Float.valueOf(f3));
        }

        /* JADX INFO: renamed from: wN */
        public void m56716wN(float f3) {
            this.f63828eT = f3;
            this.YFl.put(9, Float.valueOf(f3));
        }
    }

    public qsH(Context context) {
        this(context, null, 0);
    }

    public qsH(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.AlY = new C5867vc(this);
        YoT yoTYFl = AbstractC5901GA.YFl();
        this.f63823Sg = yoTYFl;
        this.YFl = new HashMap();
        yoTYFl.YFl(this);
        yoTYFl.YFl((NjR) new C5906Sg());
        YFl((YFl) generateDefaultLayoutParams(), yoTYFl, this);
    }

    private void YFl(int i3, int i4) {
        int size = View.MeasureSpec.getSize(i3);
        int size2 = View.MeasureSpec.getSize(i4);
        int mode = View.MeasureSpec.getMode(i3);
        int mode2 = View.MeasureSpec.getMode(i4);
        if (mode2 == 1073741824) {
            this.f63823Sg.mo56703vc(size2);
        }
        if (mode == 1073741824) {
            this.f63823Sg.AlY(size);
        }
        if (mode2 == Integer.MIN_VALUE) {
            this.f63823Sg.NjR(size2);
        }
        if (mode == Integer.MIN_VALUE) {
            this.f63823Sg.qsH(size);
        }
        this.f63823Sg.YFl(Float.NaN, Float.NaN);
    }

    private void YFl(View view, boolean z2) {
        YoT yoT = this.YFl.get(view);
        if (yoT == null) {
            return;
        }
        YoT yoTMo56692Sg = yoT.mo56692Sg();
        for (int i3 = 0; i3 < yoTMo56692Sg.YFl(); i3++) {
            if (yoTMo56692Sg.YFl(i3).equals(yoT)) {
                yoTMo56692Sg.mo56693Sg(i3);
                break;
            }
        }
        yoT.YFl((Object) null);
        this.YFl.remove(view);
        if (z2) {
            this.f63823Sg.YFl(Float.NaN, Float.NaN);
        }
    }

    private void YFl(YoT yoT, float f3, float f4) {
        View view = (View) yoT.NjR();
        if (view != null && view != this) {
            if (view.getVisibility() == 8) {
                return;
            }
            int iRound = Math.round(yoT.mo56704wN() + f3);
            int iRound2 = Math.round(yoT.mo56702vc() + f4);
            view.measure(View.MeasureSpec.makeMeasureSpec(Math.round(yoT.DSW()), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.round(yoT.qsH()), 1073741824));
            view.layout(iRound, iRound2, view.getMeasuredWidth() + iRound, view.getMeasuredHeight() + iRound2);
        }
        int iYFl = yoT.YFl();
        for (int i3 = 0; i3 < iYFl; i3++) {
            if (equals(view)) {
                YFl(yoT.YFl(i3), f3, f4);
            } else if (!(view instanceof qsH)) {
                YFl(yoT.YFl(i3), yoT.mo56704wN() + f3, yoT.mo56702vc() + f4);
            }
        }
    }

    protected static void YFl(YFl yFl, YoT yoT, View view) {
        if (view.getResources().getConfiguration().getLayoutDirection() == 1) {
            yoT.YFl(AlY.RTL);
        }
        Drawable background = view.getBackground();
        if (background != null) {
            Rect rect = new Rect();
            if (background.getPadding(rect)) {
                yoT.mo56696Sg(EnumC5909wN.LEFT, rect.left);
                yoT.mo56696Sg(EnumC5909wN.TOP, rect.top);
                yoT.mo56696Sg(EnumC5909wN.RIGHT, rect.right);
                yoT.mo56696Sg(EnumC5909wN.BOTTOM, rect.bottom);
            }
        }
        for (int i3 = 0; i3 < yFl.YFl.size(); i3++) {
            int iKeyAt = yFl.YFl.keyAt(i3);
            float fFloatValue = yFl.YFl.valueAt(i3).floatValue();
            if (iKeyAt == 4) {
                yoT.mo56700tN(EnumC5902Sg.YFl(Math.round(fFloatValue)));
            } else if (iKeyAt == 0) {
                yoT.YFl(EnumC5902Sg.YFl(Math.round(fFloatValue)));
            } else if (iKeyAt == 9) {
                yoT.mo56695Sg(EnumC5902Sg.YFl(Math.round(fFloatValue)));
            } else if (iKeyAt == 25) {
                yoT.mo56697nc(fFloatValue);
            } else if (iKeyAt == 8) {
                yoT.mo56699tN(fFloatValue);
            } else if (iKeyAt == 1) {
                yoT.YFl(EnumC5908vc.YFl(Math.round(fFloatValue)));
            } else if (iKeyAt == 6) {
                yoT.YFl(fFloatValue);
            } else if (iKeyAt == 7) {
                yoT.mo56694Sg(fFloatValue);
            } else if (iKeyAt == 16) {
                if (fFloatValue == -1.0f) {
                    yoT.DSW(100.0f);
                } else if (fFloatValue == -2.0f) {
                    yoT.AlY();
                } else {
                    yoT.mo56703vc(fFloatValue);
                }
            } else if (iKeyAt == 18) {
                yoT.YFl(EnumC5909wN.LEFT, fFloatValue);
            } else if (iKeyAt == 3) {
                yoT.YFl(DSW.YFl(Math.round(fFloatValue)));
            } else if (iKeyAt == 17) {
                yoT.YFl(EnumC5909wN.TOP, fFloatValue);
            } else if (iKeyAt == 20) {
                yoT.YFl(EnumC5909wN.RIGHT, fFloatValue);
            } else if (iKeyAt == 19) {
                yoT.YFl(EnumC5909wN.BOTTOM, fFloatValue);
            } else if (iKeyAt == 22) {
                yoT.mo56696Sg(EnumC5909wN.LEFT, fFloatValue);
            } else if (iKeyAt == 21) {
                yoT.mo56696Sg(EnumC5909wN.TOP, fFloatValue);
            } else if (iKeyAt == 24) {
                yoT.mo56696Sg(EnumC5909wN.RIGHT, fFloatValue);
            } else if (iKeyAt == 23) {
                yoT.mo56696Sg(EnumC5909wN.BOTTOM, fFloatValue);
            } else if (iKeyAt == 11) {
                yoT.mo56701tN(EnumC5909wN.LEFT, fFloatValue);
            } else if (iKeyAt == 10) {
                yoT.mo56701tN(EnumC5909wN.TOP, fFloatValue);
            } else if (iKeyAt == 13) {
                yoT.mo56701tN(EnumC5909wN.RIGHT, fFloatValue);
            } else if (iKeyAt == 12) {
                yoT.mo56701tN(EnumC5909wN.BOTTOM, fFloatValue);
            } else if (iKeyAt == 14) {
                yoT.YFl(EnumC5900EH.YFl(Math.round(fFloatValue)));
            } else if (iKeyAt == 15) {
                if (fFloatValue == -1.0f) {
                    yoT.mo56705wN(100.0f);
                } else if (fFloatValue == -2.0f) {
                    yoT.mo56698tN();
                } else {
                    yoT.AlY(fFloatValue);
                }
            } else if (iKeyAt == 2) {
                yoT.YFl(rkt.YFl(Math.round(fFloatValue)));
            }
        }
    }

    public void YFl(AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg) {
        this.f63824tN = abstractViewOnTouchListenerC5858Sg;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        YoT yoTYFl;
        this.f63823Sg.YFl((NjR) null);
        if (view instanceof com.bytedance.adsdk.ugeno.yoga.YFl) {
            throw null;
        }
        super.addView(view, i3, layoutParams);
        if (this.YFl.containsKey(view)) {
            return;
        }
        if (view instanceof qsH) {
            yoTYFl = ((qsH) view).getYogaNode();
        } else {
            yoTYFl = this.YFl.containsKey(view) ? this.YFl.get(view) : AbstractC5901GA.YFl();
            yoTYFl.YFl(view);
            yoTYFl.YFl((NjR) new C5906Sg());
        }
        YFl((YFl) view.getLayoutParams(), yoTYFl, view);
        this.YFl.put(view, yoTYFl);
        YoT yoT = this.f63823Sg;
        yoT.YFl(yoTYFl, yoT.YFl());
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof YFl;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new YFl(-1, -1);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new YFl(layoutParams);
    }

    public float getBorderRadius() {
        return this.AlY.YFl();
    }

    @Override // com.bytedance.adsdk.ugeno.YFl.InterfaceC5868wN, com.bytedance.adsdk.ugeno.core.IAnimation
    public float getRipple() {
        return this.AlY.getRipple();
    }

    @Override // com.bytedance.adsdk.ugeno.YFl.InterfaceC5868wN
    public float getShine() {
        return this.AlY.getShine();
    }

    public YoT getYogaNode() {
        return this.f63823Sg;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC5887tN interfaceC5887tN = this.f63824tN;
        if (interfaceC5887tN != null) {
            interfaceC5887tN.DSW();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC5887tN interfaceC5887tN = this.f63824tN;
        if (interfaceC5887tN != null) {
            interfaceC5887tN.qsH();
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        InterfaceC5887tN interfaceC5887tN = this.f63824tN;
        if (interfaceC5887tN != null) {
            interfaceC5887tN.YFl(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        InterfaceC5887tN interfaceC5887tN = this.f63824tN;
        if (interfaceC5887tN != null) {
            interfaceC5887tN.mo56544vc();
        }
        if (!(getParent() instanceof qsH)) {
            YFl(View.MeasureSpec.makeMeasureSpec(i5 - i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i6 - i4, 1073741824));
        }
        YFl(this.f63823Sg, 0.0f, 0.0f);
        InterfaceC5887tN interfaceC5887tN2 = this.f63824tN;
        if (interfaceC5887tN2 != null) {
            interfaceC5887tN2.YFl(i3, i4, i5, i6);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        if (!(getParent() instanceof qsH)) {
            YFl(i3, i4);
        }
        InterfaceC5887tN interfaceC5887tN = this.f63824tN;
        if (interfaceC5887tN != null) {
            int[] iArrYFl = interfaceC5887tN.YFl(i3, i4);
            setMeasuredDimension(iArrYFl[0], iArrYFl[1]);
        } else {
            setMeasuredDimension(Math.round(this.f63823Sg.DSW()), Math.round(this.f63823Sg.qsH()));
        }
        InterfaceC5887tN interfaceC5887tN2 = this.f63824tN;
        if (interfaceC5887tN2 != null) {
            interfaceC5887tN2.mo56545wN();
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        InterfaceC5887tN interfaceC5887tN = this.f63824tN;
        if (interfaceC5887tN != null) {
            interfaceC5887tN.mo56527Sg(i3, i4, i5, i6);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            YFl(getChildAt(i3), false);
        }
        super.removeAllViews();
    }

    @Override // android.view.ViewGroup
    public void removeAllViewsInLayout() {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            YFl(getChildAt(i3), true);
        }
        super.removeAllViewsInLayout();
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        YFl(view, false);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int i3) {
        YFl(getChildAt(i3), false);
        super.removeViewAt(i3);
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(View view) {
        YFl(view, true);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public void removeViews(int i3, int i4) {
        for (int i5 = i3; i5 < i3 + i4; i5++) {
            YFl(getChildAt(i5), false);
        }
        super.removeViews(i3, i4);
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int i3, int i4) {
        for (int i5 = i3; i5 < i3 + i4; i5++) {
            YFl(getChildAt(i5), true);
        }
        super.removeViewsInLayout(i3, i4);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i3) {
        this.AlY.YFl(i3);
    }

    public void setBorderRadius(float f3) {
        this.AlY.YFl(f3);
    }

    public void setRipple(float f3) {
        C5867vc c5867vc = this.AlY;
        if (c5867vc != null) {
            c5867vc.m56567Sg(f3);
        }
    }

    public void setShine(float f3) {
        C5867vc c5867vc = this.AlY;
        if (c5867vc != null) {
            c5867vc.m56568tN(f3);
        }
    }
}
