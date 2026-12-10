package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.TextUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.component.sdk.annotation.ColorInt;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.C6004vc;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.C6005wN;
import com.bytedance.sdk.component.adexpress.dynamic.animation.YFl.C6016Sg;
import com.bytedance.sdk.component.adexpress.dynamic.animation.view.C6023tN;
import com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation;
import com.bytedance.sdk.component.adexpress.p116Sg.C5982GA;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.wN */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractC6044wN extends FrameLayout implements IAnimation, InterfaceC6029GS, Sco {

    /* JADX INFO: renamed from: Ne */
    private static final View.OnTouchListener f64345Ne = new View.OnTouchListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.wN.1
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    };
    private static final View.OnClickListener VOe = new View.OnClickListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.wN.2
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    };
    protected float AlY;
    protected int DSW;

    /* JADX INFO: renamed from: EH */
    protected View f64346EH;

    /* JADX INFO: renamed from: GA */
    protected com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH f64347GA;
    protected int NjR;

    /* JADX INFO: renamed from: Sg */
    private float f64348Sg;
    C6023tN Wwa;
    private float YFl;
    protected com.bytedance.sdk.component.adexpress.dynamic.AlY.DSW YoT;
    private float aIu;

    /* JADX INFO: renamed from: eT */
    protected Context f64349eT;

    /* JADX INFO: renamed from: lG */
    protected C6016Sg f64350lG;

    /* JADX INFO: renamed from: nc */
    protected int f64351nc;
    protected DynamicRootView pDU;

    /* JADX INFO: renamed from: qO */
    private float f64352qO;
    protected int qsH;
    protected boolean rkt;

    /* JADX INFO: renamed from: tN */
    protected float f64353tN;

    /* JADX INFO: renamed from: vc */
    protected float f64354vc;

    /* JADX INFO: renamed from: wN */
    protected float f64355wN;
    private com.bytedance.sdk.component.utils.aIu wXo;

    public AbstractC6044wN(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh) {
        super(context);
        this.f64349eT = context;
        this.pDU = dynamicRootView;
        this.f64347GA = qsh;
        this.f64353tN = qsh.m57172vc();
        this.AlY = qsh.DSW();
        this.f64355wN = qsh.qsH();
        this.f64354vc = qsh.NjR();
        this.NjR = (int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(this.f64349eT, this.f64353tN);
        this.f64351nc = (int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(this.f64349eT, this.AlY);
        this.DSW = (int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(this.f64349eT, this.f64355wN);
        this.qsH = (int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(this.f64349eT, this.f64354vc);
        com.bytedance.sdk.component.adexpress.dynamic.AlY.DSW dsw = new com.bytedance.sdk.component.adexpress.dynamic.AlY.DSW(qsh.m57167nc());
        this.YoT = dsw;
        if (dsw.Wwa() > 0) {
            this.DSW += this.YoT.Wwa() * 2;
            this.qsH += this.YoT.Wwa() * 2;
            this.NjR -= this.YoT.Wwa();
            this.f64351nc -= this.YoT.Wwa();
            List<com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH> listM57165eT = qsh.m57165eT();
            if (listM57165eT != null) {
                for (com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh2 : listM57165eT) {
                    qsh2.m57170tN(qsh2.m57172vc() + com.bytedance.sdk.component.adexpress.AlY.qsH.m56895Sg(this.f64349eT, this.YoT.Wwa()));
                    qsh2.AlY(qsh2.DSW() + com.bytedance.sdk.component.adexpress.AlY.qsH.m56895Sg(this.f64349eT, this.YoT.Wwa()));
                    qsh2.YFl(com.bytedance.sdk.component.adexpress.AlY.qsH.m56895Sg(this.f64349eT, this.YoT.Wwa()));
                    qsh2.m57161Sg(com.bytedance.sdk.component.adexpress.AlY.qsH.m56895Sg(this.f64349eT, this.YoT.Wwa()));
                }
            }
        }
        this.rkt = this.YoT.pDU() > 0.0d;
        this.Wwa = new C6023tN();
    }

    /* JADX INFO: renamed from: Sg */
    private List<String> m57314Sg(String str) {
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        boolean z2 = false;
        int i4 = 0;
        for (int i5 = 0; i5 < str.length(); i5++) {
            if (str.charAt(i5) == '(') {
                i3++;
                z2 = true;
            } else if (str.charAt(i5) == ')' && (i3 = i3 - 1) == 0 && z2) {
                int i6 = i5 + 1;
                arrayList.add(str.substring(i4, i6));
                i4 = i6;
                z2 = false;
            }
        }
        return arrayList;
    }

    private void YFl() {
        if (isShown()) {
            int iYFl = com.bytedance.sdk.component.adexpress.dynamic.p119Sg.YFl.YFl(this.YoT);
            if (iYFl == 2) {
                if (this.wXo == null) {
                    this.wXo = new com.bytedance.sdk.component.utils.aIu(getContext().getApplicationContext(), 1);
                }
                new Object() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.wN.3
                };
                C5982GA renderRequest = this.pDU.getRenderRequest();
                if (renderRequest != null) {
                    renderRequest.m56941EH();
                    renderRequest.wXo();
                    renderRequest.m56949qO();
                }
            } else if (iYFl == 3) {
                if (this.wXo == null) {
                    this.wXo = new com.bytedance.sdk.component.utils.aIu(getContext().getApplicationContext(), 2);
                }
                new Object() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.wN.4
                };
                C5982GA renderRequest2 = this.pDU.getRenderRequest();
                if (renderRequest2 != null) {
                    renderRequest2.m56947lG();
                    renderRequest2.m56943Ne();
                    renderRequest2.Wwa();
                    renderRequest2.aIu();
                }
            }
            com.bytedance.sdk.component.utils.aIu aiu = this.wXo;
            if (aiu != null) {
                aiu.onResume();
            }
        }
    }

    private Drawable[] YFl(List<String> list) {
        Drawable[] drawableArr = new Drawable[list.size()];
        for (int i3 = 0; i3 < list.size(); i3++) {
            String str = list.get(i3);
            if (str.contains("linear-gradient")) {
                String[] strArrSplit = str.substring(str.indexOf("(") + 1, str.length() - 1).split(", ");
                int length = strArrSplit.length - 1;
                int[] iArr = new int[length];
                int i4 = 0;
                while (i4 < length) {
                    int i5 = i4 + 1;
                    iArr[i4] = com.bytedance.sdk.component.adexpress.dynamic.AlY.DSW.YFl(strArrSplit[i5].substring(0, 7));
                    i4 = i5;
                }
                GradientDrawable gradientDrawableYFl = YFl(YFl(strArrSplit[0]), iArr);
                gradientDrawableYFl.setShape(0);
                gradientDrawableYFl.setCornerRadius(com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(this.f64349eT, this.YoT.m57088EH()));
                drawableArr[(list.size() - 1) - i3] = gradientDrawableYFl;
            }
        }
        return drawableArr;
    }

    protected boolean AlY() {
        View.OnTouchListener onTouchListener;
        View.OnClickListener onClickListener;
        View view = this.f64346EH;
        View view2 = view;
        if (view == null) {
            view2 = this;
        }
        if (mo57312wN()) {
            onTouchListener = (View.OnTouchListener) getDynamicClickListener();
            onClickListener = (View.OnClickListener) getDynamicClickListener();
        } else {
            onTouchListener = f64345Ne;
            onClickListener = VOe;
        }
        if (onTouchListener != null && onClickListener != null) {
            view2.setOnTouchListener(onTouchListener);
            view2.setOnClickListener(onClickListener);
            int iYFl = com.bytedance.sdk.component.adexpress.dynamic.p119Sg.YFl.YFl(this.YoT);
            if (iYFl == 2 || iYFl == 3) {
                view2.setOnClickListener(VOe);
            } else {
                view2.setOnClickListener(onClickListener);
            }
        }
        YFl(view2);
        m57315Sg(view2);
        return true;
    }

    public void DSW() {
        if (qsH()) {
            return;
        }
        View view = this.f64346EH;
        if (view == null) {
            view = this;
        }
        C6016Sg c6016Sg = new C6016Sg(view, this.f64347GA.m57167nc().m57294wN().m57217ZS());
        this.f64350lG = c6016Sg;
        c6016Sg.YFl();
    }

    /* JADX INFO: renamed from: Sg */
    public void mo57304Sg() {
        C6016Sg c6016Sg = this.f64350lG;
        if (c6016Sg != null) {
            c6016Sg.mo57304Sg();
        }
    }

    /* JADX INFO: renamed from: Sg */
    protected void m57315Sg(View view) {
        C6004vc c6004vcM57294wN;
        com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh = this.f64347GA;
        if (qsh == null || (c6004vcM57294wN = qsh.m57167nc().m57294wN()) == null) {
            return;
        }
        view.setTag(2097610716, Boolean.valueOf(c6004vcM57294wN.m57193JT()));
    }

    protected Drawable YFl(boolean z2, String str) {
        String[] strArrSplit;
        int[] iArr;
        if (!TextUtils.isEmpty(this.YoT.m57090GS())) {
            try {
                String strM57090GS = this.YoT.m57090GS();
                String strSubstring = strM57090GS.substring(strM57090GS.indexOf("(") + 1, strM57090GS.length() - 1);
                if (strSubstring.contains("rgba") && strSubstring.contains("%")) {
                    strArrSplit = new String[]{strSubstring.substring(0, strSubstring.indexOf(StringUtils.COMMA)).trim(), strSubstring.substring(strSubstring.indexOf(StringUtils.COMMA) + 1, strSubstring.indexOf("%") + 1).trim(), strSubstring.substring(strSubstring.indexOf("%") + 2).trim()};
                    iArr = new int[]{com.bytedance.sdk.component.adexpress.dynamic.AlY.DSW.YFl(strArrSplit[1]), com.bytedance.sdk.component.adexpress.dynamic.AlY.DSW.YFl(strArrSplit[2])};
                } else {
                    strArrSplit = strSubstring.split(", ");
                    iArr = new int[]{com.bytedance.sdk.component.adexpress.dynamic.AlY.DSW.YFl(strArrSplit[1].substring(0, 7)), com.bytedance.sdk.component.adexpress.dynamic.AlY.DSW.YFl(strArrSplit[2].substring(0, 7))};
                }
                try {
                    double d3 = Double.parseDouble(strSubstring.substring(strSubstring.indexOf("linear-gradient(") + 1, strSubstring.indexOf("deg")));
                    if (d3 > 225.0d && d3 < 315.0d) {
                        int i3 = iArr[1];
                        iArr[1] = iArr[0];
                        iArr[0] = i3;
                    }
                } catch (Exception unused) {
                }
                GradientDrawable gradientDrawableYFl = YFl(YFl(strArrSplit[0]), iArr);
                gradientDrawableYFl.setShape(0);
                gradientDrawableYFl.setCornerRadius(com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(this.f64349eT, this.YoT.m57088EH()));
                return gradientDrawableYFl;
            } catch (Exception unused2) {
                Drawable mutilBackgroundDrawable = getMutilBackgroundDrawable();
                if (mutilBackgroundDrawable != null) {
                    return mutilBackgroundDrawable;
                }
            }
        }
        GradientDrawable drawable = getDrawable();
        drawable.setShape(0);
        float fYFl = com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(this.f64349eT, this.YoT.m57088EH());
        drawable.setCornerRadius(fYFl);
        if (fYFl < 1.0f) {
            float fYFl2 = com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(this.f64349eT, this.YoT.m57106hQ());
            float fYFl3 = com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(this.f64349eT, this.YoT.m57117pq());
            float fYFl4 = com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(this.f64349eT, this.YoT.m57115mn());
            float fYFl5 = com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(this.f64349eT, this.YoT.m57124zB());
            float[] fArr = new float[8];
            if (fYFl2 > 0.0f) {
                fArr[0] = fYFl2;
                fArr[1] = fYFl2;
            }
            if (fYFl3 > 0.0f) {
                fArr[2] = fYFl3;
                fArr[3] = fYFl3;
            }
            if (fYFl4 > 0.0f) {
                fArr[4] = fYFl4;
                fArr[5] = fYFl4;
            }
            if (fYFl5 > 0.0f) {
                fArr[6] = fYFl5;
                fArr[7] = fYFl5;
            }
            drawable.setCornerRadii(fArr);
        }
        drawable.setColor(z2 ? Color.parseColor(str) : this.YoT.dXO());
        if (this.YoT.m57111lG() > 0.0f) {
            drawable.setStroke((int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(this.f64349eT, this.YoT.m57111lG()), this.YoT.rkt());
        } else if (this.YoT.Wwa() > 0) {
            drawable.setStroke(this.YoT.Wwa(), this.YoT.rkt());
            drawable.setAlpha(50);
            if (TextUtils.equals(this.f64347GA.m57167nc().m57288Sg(), "video-vd")) {
                setLayerType(1, null);
                return new C6041qO((int) fYFl, this.YoT.Wwa());
            }
        }
        return drawable;
    }

    protected GradientDrawable.Orientation YFl(String str) {
        try {
            int i3 = (int) Float.parseFloat(str.substring(0, str.length() - 3));
            if (i3 <= 90) {
                return GradientDrawable.Orientation.LEFT_RIGHT;
            }
            if (i3 <= 180) {
                return GradientDrawable.Orientation.TOP_BOTTOM;
            }
            return i3 <= 270 ? GradientDrawable.Orientation.RIGHT_LEFT : GradientDrawable.Orientation.BOTTOM_TOP;
        } catch (Exception unused) {
            return GradientDrawable.Orientation.LEFT_RIGHT;
        }
    }

    protected GradientDrawable YFl(GradientDrawable.Orientation orientation, @ColorInt int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            return new GradientDrawable();
        }
        if (iArr.length != 1) {
            return new GradientDrawable(orientation, iArr);
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(iArr[0]);
        return gradientDrawable;
    }

    protected C6031Sg YFl(Bitmap bitmap) {
        return new YFl(bitmap, null);
    }

    public void YFl(int i3) {
        com.bytedance.sdk.component.adexpress.dynamic.AlY.DSW dsw = this.YoT;
        if (dsw != null && dsw.YFl(i3)) {
            NjR();
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                if (childAt != null && (getChildAt(i4) instanceof AbstractC6044wN)) {
                    ((AbstractC6044wN) childAt).YFl(i3);
                }
            }
        }
    }

    protected void YFl(View view) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", this.f64347GA.qsH());
            jSONObject.put("height", this.f64347GA.NjR());
            if (com.bytedance.sdk.component.adexpress.AlY.m56889Sg()) {
                view.setTag(com.bytedance.sdk.component.adexpress.dynamic.YFl.aIu, this.YoT.m57113lu());
                view.setTag(com.bytedance.sdk.component.adexpress.dynamic.YFl.wXo, this.f64347GA.m57167nc().m57288Sg());
                view.setTag(com.bytedance.sdk.component.adexpress.dynamic.YFl.f64274Ne, this.f64347GA.m57169tN());
                view.setTag(com.bytedance.sdk.component.adexpress.dynamic.YFl.VOe, jSONObject.toString());
                return;
            }
            view.setTag(2097610717, this.YoT.m57113lu());
            view.setTag(2097610715, this.f64347GA.m57167nc().m57288Sg());
            view.setTag(2097610714, this.f64347GA.m57169tN());
            view.setTag(2097610713, jSONObject.toString());
            int iYFl = com.bytedance.sdk.component.adexpress.dynamic.p119Sg.YFl.YFl(this.YoT);
            if (iYFl == 1) {
                view.setTag(2097610707, new Pair(this.YoT.UZM(), Long.valueOf(this.YoT.m57100YI())));
                view.setTag(2097610708, Integer.valueOf(iYFl));
            }
        } catch (JSONException unused) {
        }
    }

    protected Drawable getBackgroundDrawable() {
        return YFl(false, "");
    }

    public boolean getBeginInvisibleAndShow() {
        return this.rkt;
    }

    public int getClickArea() {
        return this.YoT.m57091Ga();
    }

    protected GradientDrawable getDrawable() {
        return new GradientDrawable();
    }

    public com.bytedance.sdk.component.adexpress.dynamic.p121vc.YFl getDynamicClickListener() {
        return this.pDU.getDynamicClickListener();
    }

    public int getDynamicHeight() {
        return this.qsH;
    }

    public C6004vc getDynamicLayoutBrickValue() {
        C6005wN c6005wNM57167nc;
        com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh = this.f64347GA;
        if (qsh == null || (c6005wNM57167nc = qsh.m57167nc()) == null) {
            return null;
        }
        return c6005wNM57167nc.m57294wN();
    }

    public int getDynamicWidth() {
        return this.DSW;
    }

    public String getImageObjectFit() {
        return this.YoT.m57099VB();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getMarqueeValue() {
        return this.f64352qO;
    }

    protected Drawable getMutilBackgroundDrawable() {
        try {
            return new LayerDrawable(YFl(m57314Sg(this.YoT.m57090GS().replaceAll("/\\*.*\\*/", ""))));
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getRippleValue() {
        return this.YFl;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getShineValue() {
        return this.f64348Sg;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getStretchValue() {
        return this.aIu;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        DSW();
        YFl();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        mo57304Sg();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.Wwa.YFl(canvas, this, this);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        C6023tN c6023tN = this.Wwa;
        View view = this.f64346EH;
        if (view == null) {
            view = this;
        }
        c6023tN.YFl(view, i3, i4);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z2) {
        com.bytedance.sdk.component.utils.aIu aiu = this.wXo;
        if (aiu == null || !z2) {
            return;
        }
        aiu.onResume();
    }

    protected boolean qsH() {
        com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh = this.f64347GA;
        return qsh == null || qsh.m57167nc() == null || this.f64347GA.m57167nc().m57294wN() == null || this.f64347GA.m57167nc().m57294wN().m57217ZS() == null;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setMarqueeValue(float f3) {
        this.f64352qO = f3;
        postInvalidate();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setRippleValue(float f3) {
        this.YFl = f3;
        postInvalidate();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setShineValue(float f3) {
        this.f64348Sg = f3;
        postInvalidate();
    }

    public void setShouldInvisible(boolean z2) {
        this.rkt = z2;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setStretchValue(float f3) {
        this.aIu = f3;
        this.Wwa.YFl(this, f3);
    }

    /* JADX INFO: renamed from: tN */
    public boolean m57316tN() {
        NjR();
        mo57309vc();
        AlY();
        return true;
    }

    /* JADX INFO: renamed from: vc */
    public void mo57309vc() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.DSW, this.qsH);
        layoutParams.topMargin = this.f64351nc;
        int i3 = this.NjR;
        layoutParams.leftMargin = i3;
        layoutParams.setMarginStart(i3);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: wN */
    public boolean mo57312wN() {
        com.bytedance.sdk.component.adexpress.dynamic.AlY.DSW dsw = this.YoT;
        return (dsw == null || dsw.m57091Ga() == 0) ? false : true;
    }
}
