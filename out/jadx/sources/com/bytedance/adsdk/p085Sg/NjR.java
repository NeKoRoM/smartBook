package com.bytedance.adsdk.p085Sg;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.bytedance.adsdk.p085Sg.p086Sg.C5694Sg;
import com.bytedance.adsdk.p085Sg.p088tN.C5755tN;
import com.bytedance.adsdk.p085Sg.p088tN.C5765vc;
import com.bytedance.adsdk.p085Sg.p088tN.p090tN.C5759Sg;
import com.bytedance.adsdk.p085Sg.p091vc.C5771wN;
import com.bytedance.adsdk.p085Sg.p091vc.ChoreographerFrameCallbackC5769tN;
import com.bytedance.adsdk.p085Sg.p092wN.C5776Ne;
import com.bytedance.component.sdk.annotation.FloatRange;
import com.bytedance.component.sdk.annotation.IntRange;
import com.bytedance.component.sdk.annotation.MainThread;
import com.bytedance.component.sdk.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class NjR extends Drawable implements Animatable, Drawable.Callback {
    private DSW AlY;
    private Canvas Cfr;
    private boolean DSW;

    /* JADX INFO: renamed from: EH */
    private com.bytedance.adsdk.p085Sg.p086Sg.YFl f62985EH;

    /* JADX INFO: renamed from: GA */
    private String f62986GA;

    /* JADX INFO: renamed from: GS */
    private RectF f62987GS;

    /* JADX INFO: renamed from: Ga */
    private final Matrix f62988Ga;

    /* JADX INFO: renamed from: Ne */
    private boolean f62989Ne;
    private EnumC5692Sg NjR;
    private Rect Sco;

    /* JADX INFO: renamed from: Sg */
    C5734tN f62990Sg;

    /* JADX INFO: renamed from: UI */
    private Matrix f62991UI;
    private EnumC5726qO UZM;
    private boolean VOe;
    private boolean Wwa;
    String YFl;

    /* JADX INFO: renamed from: YI */
    private boolean f62992YI;
    private C5694Sg YoT;

    /* JADX INFO: renamed from: ZU */
    private boolean f62993ZU;
    private C5759Sg aIu;

    /* JADX INFO: renamed from: bZ */
    private boolean f62994bZ;
    private Bitmap dXO;

    /* JADX INFO: renamed from: eT */
    private final ValueAnimator.AnimatorUpdateListener f62995eT;

    /* JADX INFO: renamed from: hQ */
    private Rect f62996hQ;

    /* JADX INFO: renamed from: lG */
    private boolean f62997lG;

    /* JADX INFO: renamed from: lu */
    private RectF f62998lu;

    /* JADX INFO: renamed from: mB */
    private Matrix f62999mB;

    /* JADX INFO: renamed from: mn */
    private Paint f63000mn;

    /* JADX INFO: renamed from: nc */
    private final ArrayList<YFl> f63001nc;
    private AlY pDU;

    /* JADX INFO: renamed from: pq */
    private RectF f63002pq;

    /* JADX INFO: renamed from: qO */
    private boolean f63003qO;
    private boolean qsH;
    private Map<String, Typeface> rkt;

    /* JADX INFO: renamed from: tN */
    aIu f63004tN;

    /* JADX INFO: renamed from: vc */
    private boolean f63005vc;

    /* JADX INFO: renamed from: wN */
    private final ChoreographerFrameCallbackC5769tN f63006wN;
    private int wXo;

    /* JADX INFO: renamed from: zB */
    private Rect f63007zB;

    /* JADX INFO: renamed from: com.bytedance.adsdk.Sg.NjR$Sg */
    /* JADX INFO: loaded from: classes4.dex */
    private enum EnumC5692Sg {
        NONE,
        PLAY,
        RESUME
    }

    /* JADX INFO: loaded from: classes13.dex */
    private interface YFl {
        void YFl(DSW dsw);
    }

    public NjR() {
        ChoreographerFrameCallbackC5769tN choreographerFrameCallbackC5769tN = new ChoreographerFrameCallbackC5769tN();
        this.f63006wN = choreographerFrameCallbackC5769tN;
        this.f63005vc = true;
        this.DSW = false;
        this.qsH = false;
        this.NjR = EnumC5692Sg.NONE;
        this.f63001nc = new ArrayList<>();
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.Sg.NjR.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (NjR.this.aIu != null) {
                    NjR.this.aIu.YFl(NjR.this.f63006wN.m56419vc());
                }
            }
        };
        this.f62995eT = animatorUpdateListener;
        this.Wwa = false;
        this.f63003qO = true;
        this.wXo = 255;
        this.UZM = EnumC5726qO.AUTOMATIC;
        this.f62992YI = false;
        this.f62988Ga = new Matrix();
        this.f62993ZU = false;
        choreographerFrameCallbackC5769tN.addUpdateListener(animatorUpdateListener);
    }

    private boolean Cfr() {
        return this.f63005vc || this.DSW;
    }

    private boolean Sco() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View)) {
            return false;
        }
        ViewParent parent = ((View) callback).getParent();
        return (parent instanceof ViewGroup) && !((ViewGroup) parent).getClipChildren();
    }

    /* JADX INFO: renamed from: Sg */
    private void m56167Sg(int i3, int i4) {
        Bitmap bitmap = this.dXO;
        if (bitmap == null || bitmap.getWidth() < i3 || this.dXO.getHeight() < i4) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i3, i4, Bitmap.Config.ARGB_8888);
            this.dXO = bitmapCreateBitmap;
            this.Cfr.setBitmap(bitmapCreateBitmap);
            this.f62993ZU = true;
            return;
        }
        if (this.dXO.getWidth() > i3 || this.dXO.getHeight() > i4) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.dXO, 0, 0, i3, i4);
            this.dXO = bitmapCreateBitmap2;
            this.Cfr.setBitmap(bitmapCreateBitmap2);
            this.f62993ZU = true;
        }
    }

    private void YFl(Context context) {
        DSW dsw = this.AlY;
        if (dsw == null) {
            return;
        }
        C5759Sg c5759Sg = new C5759Sg(this, C5776Ne.YFl(dsw), dsw.m56143GA(), dsw, context);
        this.aIu = c5759Sg;
        if (this.VOe) {
            c5759Sg.YFl(true);
        }
        this.aIu.m56350Sg(this.f63003qO);
    }

    private void YFl(Canvas canvas) {
        C5759Sg c5759Sg = this.aIu;
        DSW dsw = this.AlY;
        if (c5759Sg == null || dsw == null) {
            return;
        }
        this.f62988Ga.reset();
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            this.f62988Ga.preScale(bounds.width() / dsw.AlY().width(), bounds.height() / dsw.AlY().height());
            this.f62988Ga.preTranslate(bounds.left, bounds.top);
        }
        c5759Sg.YFl(canvas, this.f62988Ga, this.wXo);
    }

    private void YFl(Canvas canvas, C5759Sg c5759Sg) {
        if (this.AlY == null || c5759Sg == null) {
            return;
        }
        m56171zB();
        canvas.getMatrix(this.f62999mB);
        canvas.getClipBounds(this.f62996hQ);
        YFl(this.f62996hQ, this.f63002pq);
        this.f62999mB.mapRect(this.f63002pq);
        YFl(this.f63002pq, this.f62996hQ);
        if (this.f63003qO) {
            this.f62998lu.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            c5759Sg.YFl(this.f62998lu, (Matrix) null, false);
        }
        this.f62999mB.mapRect(this.f62998lu);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        YFl(this.f62998lu, fWidth, fHeight);
        if (!Sco()) {
            RectF rectF = this.f62998lu;
            Rect rect = this.f62996hQ;
            rectF.intersect(rect.left, rect.top, rect.right, rect.bottom);
        }
        int iCeil = (int) Math.ceil(this.f62998lu.width());
        int iCeil2 = (int) Math.ceil(this.f62998lu.height());
        if (iCeil == 0 || iCeil2 == 0) {
            return;
        }
        m56167Sg(iCeil, iCeil2);
        if (this.f62993ZU) {
            this.f62988Ga.set(this.f62999mB);
            this.f62988Ga.preScale(fWidth, fHeight);
            Matrix matrix = this.f62988Ga;
            RectF rectF2 = this.f62998lu;
            matrix.postTranslate(-rectF2.left, -rectF2.top);
            this.dXO.eraseColor(0);
            c5759Sg.YFl(this.Cfr, this.f62988Ga, this.wXo);
            this.f62999mB.invert(this.f62991UI);
            this.f62991UI.mapRect(this.f62987GS, this.f62998lu);
            YFl(this.f62987GS, this.Sco);
        }
        this.f63007zB.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.dXO, this.f63007zB, this.Sco, this.f63000mn);
    }

    private void YFl(Rect rect, RectF rectF) {
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
    }

    private void YFl(RectF rectF, float f3, float f4) {
        rectF.set(rectF.left * f3, rectF.top * f4, rectF.right * f3, rectF.bottom * f4);
    }

    private void YFl(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    private void dXO() {
        DSW dsw = this.AlY;
        if (dsw == null) {
            return;
        }
        this.f62992YI = this.UZM.YFl(Build.VERSION.SDK_INT, dsw.YFl(), dsw.m56144Sg());
    }

    /* JADX INFO: renamed from: hQ */
    private C5694Sg m56168hQ() {
        C5694Sg c5694Sg = this.YoT;
        if (c5694Sg != null && !c5694Sg.YFl(m56169mn())) {
            this.YoT = null;
        }
        if (this.YoT == null) {
            this.YoT = new C5694Sg(getCallback(), this.f62986GA, this.pDU, this.AlY.rkt());
        }
        return this.YoT;
    }

    /* JADX INFO: renamed from: mn */
    private Context m56169mn() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    /* JADX INFO: renamed from: pq */
    private com.bytedance.adsdk.p085Sg.p086Sg.YFl m56170pq() {
        if (getCallback() == null) {
            return null;
        }
        if (this.f62985EH == null) {
            com.bytedance.adsdk.p085Sg.p086Sg.YFl yFl = new com.bytedance.adsdk.p085Sg.p086Sg.YFl(getCallback(), this.f62990Sg);
            this.f62985EH = yFl;
            String str = this.YFl;
            if (str != null) {
                yFl.YFl(str);
            }
        }
        return this.f62985EH;
    }

    /* JADX INFO: renamed from: zB */
    private void m56171zB() {
        if (this.Cfr != null) {
            return;
        }
        this.Cfr = new Canvas();
        this.f62998lu = new RectF();
        this.f62999mB = new Matrix();
        this.f62991UI = new Matrix();
        this.f62996hQ = new Rect();
        this.f63002pq = new RectF();
        this.f63000mn = new com.bytedance.adsdk.p085Sg.YFl.YFl();
        this.f63007zB = new Rect();
        this.Sco = new Rect();
        this.f62987GS = new RectF();
    }

    public void AlY(@FloatRange(from = 0.0d, to = 1.0d) final float f3) {
        if (this.AlY == null) {
            this.f63001nc.add(new YFl() { // from class: com.bytedance.adsdk.Sg.NjR.5
                @Override // com.bytedance.adsdk.Sg.NjR.YFl
                public void YFl(DSW dsw) {
                    NjR.this.AlY(f3);
                }
            });
            return;
        }
        C5772wN.YFl("Drawable#setProgress");
        this.f63006wN.YFl(this.AlY.YFl(f3));
        C5772wN.m56424Sg("Drawable#setProgress");
    }

    public void AlY(int i3) {
        this.f63006wN.setRepeatMode(i3);
    }

    public void AlY(final String str) {
        DSW dsw = this.AlY;
        if (dsw == null) {
            this.f63001nc.add(new YFl() { // from class: com.bytedance.adsdk.Sg.NjR.2
                @Override // com.bytedance.adsdk.Sg.NjR.YFl
                public void YFl(DSW dsw2) {
                    NjR.this.AlY(str);
                }
            });
            return;
        }
        C5765vc c5765vcM56151tN = dsw.m56151tN(str);
        if (c5765vcM56151tN != null) {
            int i3 = (int) c5765vcM56151tN.YFl;
            YFl(i3, ((int) c5765vcM56151tN.f63323Sg) + i3);
        } else {
            throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
        }
    }

    public void AlY(boolean z2) {
        if (this.VOe == z2) {
            return;
        }
        this.VOe = z2;
        C5759Sg c5759Sg = this.aIu;
        if (c5759Sg != null) {
            c5759Sg.YFl(z2);
        }
    }

    public boolean AlY() {
        return this.Wwa;
    }

    public void DSW(String str) {
        this.YFl = str;
        com.bytedance.adsdk.p085Sg.p086Sg.YFl yFlM56170pq = m56170pq();
        if (yFlM56170pq != null) {
            yFlM56170pq.YFl(str);
        }
    }

    public void DSW(boolean z2) {
        this.DSW = z2;
    }

    public boolean DSW() {
        return this.f62994bZ;
    }

    /* JADX INFO: renamed from: EH */
    public void m56172EH() {
        this.f63006wN.removeAllUpdateListeners();
        this.f63006wN.addUpdateListener(this.f62995eT);
    }

    /* JADX INFO: renamed from: GA */
    public float m56173GA() {
        return this.f63006wN.rkt();
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    /* JADX INFO: renamed from: Ga */
    public float m56174Ga() {
        return this.f63006wN.m56419vc();
    }

    /* JADX INFO: renamed from: Ne */
    public aIu m56175Ne() {
        return this.f63004tN;
    }

    @MainThread
    public void NjR() {
        if (this.aIu == null) {
            this.f63001nc.add(new YFl() { // from class: com.bytedance.adsdk.Sg.NjR.6
                @Override // com.bytedance.adsdk.Sg.NjR.YFl
                public void YFl(DSW dsw) {
                    NjR.this.NjR();
                }
            });
            return;
        }
        dXO();
        if (Cfr() || m56188qO() == 0) {
            if (isVisible()) {
                this.f63006wN.m56414eT();
                this.NjR = EnumC5692Sg.NONE;
            } else {
                this.NjR = EnumC5692Sg.PLAY;
            }
        }
        if (Cfr()) {
            return;
        }
        m56191tN((int) (pDU() < 0.0f ? YoT() : m56173GA()));
        this.f63006wN.YoT();
        if (isVisible()) {
            return;
        }
        this.NjR = EnumC5692Sg.NONE;
    }

    /* JADX INFO: renamed from: Sg */
    public void m56176Sg(@FloatRange(from = 0.0d, to = 1.0d) final float f3) {
        DSW dsw = this.AlY;
        if (dsw == null) {
            this.f63001nc.add(new YFl() { // from class: com.bytedance.adsdk.Sg.NjR.11
                @Override // com.bytedance.adsdk.Sg.NjR.YFl
                public void YFl(DSW dsw2) {
                    NjR.this.m56176Sg(f3);
                }
            });
        } else {
            this.f63006wN.m56413Sg(C5771wN.YFl(dsw.m56152vc(), this.AlY.DSW(), f3));
        }
    }

    /* JADX INFO: renamed from: Sg */
    public void m56177Sg(final int i3) {
        if (this.AlY == null) {
            this.f63001nc.add(new YFl() { // from class: com.bytedance.adsdk.Sg.NjR.10
                @Override // com.bytedance.adsdk.Sg.NjR.YFl
                public void YFl(DSW dsw) {
                    NjR.this.m56177Sg(i3);
                }
            });
        } else {
            this.f63006wN.m56413Sg(i3 + 0.99f);
        }
    }

    /* JADX INFO: renamed from: Sg */
    public void m56178Sg(Animator.AnimatorListener animatorListener) {
        this.f63006wN.removeListener(animatorListener);
    }

    /* JADX INFO: renamed from: Sg */
    public void m56179Sg(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f63006wN.removeUpdateListener(animatorUpdateListener);
    }

    /* JADX INFO: renamed from: Sg */
    public void m56180Sg(final String str) {
        DSW dsw = this.AlY;
        if (dsw == null) {
            this.f63001nc.add(new YFl() { // from class: com.bytedance.adsdk.Sg.NjR.12
                @Override // com.bytedance.adsdk.Sg.NjR.YFl
                public void YFl(DSW dsw2) {
                    NjR.this.m56180Sg(str);
                }
            });
            return;
        }
        C5765vc c5765vcM56151tN = dsw.m56151tN(str);
        if (c5765vcM56151tN != null) {
            YFl((int) c5765vcM56151tN.YFl);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    /* JADX INFO: renamed from: Sg */
    public void m56181Sg(boolean z2) {
        this.Wwa = z2;
    }

    /* JADX INFO: renamed from: Sg */
    public boolean m56182Sg() {
        return this.f63003qO;
    }

    public void UZM() {
        this.f63001nc.clear();
        this.f63006wN.cancel();
        if (isVisible()) {
            return;
        }
        this.NjR = EnumC5692Sg.NONE;
    }

    public boolean VOe() {
        return this.rkt == null && this.f63004tN == null && this.AlY.pDU().size() > 0;
    }

    @SuppressLint({"WrongConstant"})
    public int Wwa() {
        return this.f63006wN.getRepeatMode();
    }

    public Bitmap YFl(String str, Bitmap bitmap) {
        C5694Sg c5694SgM56168hQ = m56168hQ();
        if (c5694SgM56168hQ == null) {
            return null;
        }
        Bitmap bitmapYFl = c5694SgM56168hQ.YFl(str, bitmap);
        invalidateSelf();
        return bitmapYFl;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public Typeface YFl(C5755tN c5755tN) {
        Map<String, Typeface> map = this.rkt;
        if (map != null) {
            String strYFl = c5755tN.YFl();
            if (map.containsKey(strYFl)) {
                return map.get(strYFl);
            }
            String strM56342Sg = c5755tN.m56342Sg();
            if (map.containsKey(strM56342Sg)) {
                return map.get(strM56342Sg);
            }
            String str = c5755tN.YFl() + "-" + c5755tN.m56343tN();
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        com.bytedance.adsdk.p085Sg.p086Sg.YFl yFlM56170pq = m56170pq();
        if (yFlM56170pq != null) {
            return yFlM56170pq.YFl(c5755tN);
        }
        return null;
    }

    public C5759Sg YFl() {
        return this.aIu;
    }

    public void YFl(final float f3) {
        DSW dsw = this.AlY;
        if (dsw == null) {
            this.f63001nc.add(new YFl() { // from class: com.bytedance.adsdk.Sg.NjR.9
                @Override // com.bytedance.adsdk.Sg.NjR.YFl
                public void YFl(DSW dsw2) {
                    NjR.this.YFl(f3);
                }
            });
        } else {
            YFl((int) C5771wN.YFl(dsw.m56152vc(), this.AlY.DSW(), f3));
        }
    }

    public void YFl(final int i3) {
        if (this.AlY == null) {
            this.f63001nc.add(new YFl() { // from class: com.bytedance.adsdk.Sg.NjR.8
                @Override // com.bytedance.adsdk.Sg.NjR.YFl
                public void YFl(DSW dsw) {
                    NjR.this.YFl(i3);
                }
            });
        } else {
            this.f63006wN.YFl(i3);
        }
    }

    public void YFl(final int i3, final int i4) {
        if (this.AlY == null) {
            this.f63001nc.add(new YFl() { // from class: com.bytedance.adsdk.Sg.NjR.3
                @Override // com.bytedance.adsdk.Sg.NjR.YFl
                public void YFl(DSW dsw) {
                    NjR.this.YFl(i3, i4);
                }
            });
        } else {
            this.f63006wN.YFl(i3, i4 + 0.99f);
        }
    }

    public void YFl(Animator.AnimatorListener animatorListener) {
        this.f63006wN.addListener(animatorListener);
    }

    public void YFl(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f63006wN.addUpdateListener(animatorUpdateListener);
    }

    public void YFl(AlY alY) {
        this.pDU = alY;
        C5694Sg c5694Sg = this.YoT;
        if (c5694Sg != null) {
            c5694Sg.YFl(alY);
        }
    }

    public void YFl(aIu aiu) {
        this.f63004tN = aiu;
    }

    public void YFl(EnumC5726qO enumC5726qO) {
        this.UZM = enumC5726qO;
        dXO();
    }

    public void YFl(C5734tN c5734tN) {
        this.f62990Sg = c5734tN;
        com.bytedance.adsdk.p085Sg.p086Sg.YFl yFl = this.f62985EH;
        if (yFl != null) {
            yFl.YFl(c5734tN);
        }
    }

    public void YFl(Boolean bool) {
        this.f63005vc = bool.booleanValue();
    }

    public void YFl(String str) {
        this.f62986GA = str;
    }

    public void YFl(Map<String, Typeface> map) {
        if (map == this.rkt) {
            return;
        }
        this.rkt = map;
        invalidateSelf();
    }

    public void YFl(boolean z2) {
        if (z2 != this.f63003qO) {
            this.f63003qO = z2;
            C5759Sg c5759Sg = this.aIu;
            if (c5759Sg != null) {
                c5759Sg.m56350Sg(z2);
            }
            invalidateSelf();
        }
    }

    public void YFl(boolean z2, Context context) {
        if (this.f62997lG == z2) {
            return;
        }
        this.f62997lG = z2;
        if (this.AlY != null) {
            YFl(context);
        }
    }

    public boolean YFl(DSW dsw, Context context) {
        if (this.AlY == dsw) {
            return false;
        }
        this.f62993ZU = true;
        qsH();
        this.AlY = dsw;
        YFl(context);
        this.f63006wN.YFl(dsw);
        AlY(this.f63006wN.getAnimatedFraction());
        Iterator it = new ArrayList(this.f63001nc).iterator();
        while (it.hasNext()) {
            YFl yFl = (YFl) it.next();
            if (yFl != null) {
                yFl.YFl(dsw);
            }
            it.remove();
        }
        this.f63001nc.clear();
        dsw.m56146Sg(this.f62989Ne);
        dXO();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    /* JADX INFO: renamed from: YI */
    public void m56183YI() {
        this.f63001nc.clear();
        this.f63006wN.m56412GA();
        if (isVisible()) {
            return;
        }
        this.NjR = EnumC5692Sg.NONE;
    }

    public float YoT() {
        return this.f63006wN.m56411EH();
    }

    public boolean aIu() {
        ChoreographerFrameCallbackC5769tN choreographerFrameCallbackC5769tN = this.f63006wN;
        if (choreographerFrameCallbackC5769tN == null) {
            return false;
        }
        return choreographerFrameCallbackC5769tN.isRunning();
    }

    /* JADX INFO: renamed from: bZ */
    public DSW m56184bZ() {
        return this.AlY;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C5772wN.YFl("Drawable#draw");
        try {
            if (this.f62992YI) {
                YFl(canvas, this.aIu);
            } else {
                YFl(canvas);
            }
        } catch (Throwable unused) {
        }
        this.f62993ZU = false;
        C5772wN.m56424Sg("Drawable#draw");
    }

    @MainThread
    /* JADX INFO: renamed from: eT */
    public void m56185eT() {
        if (this.aIu == null) {
            this.f63001nc.add(new YFl() { // from class: com.bytedance.adsdk.Sg.NjR.7
                @Override // com.bytedance.adsdk.Sg.NjR.YFl
                public void YFl(DSW dsw) {
                    NjR.this.m56185eT();
                }
            });
            return;
        }
        dXO();
        if (Cfr() || m56188qO() == 0) {
            if (isVisible()) {
                this.f63006wN.pDU();
                this.NjR = EnumC5692Sg.NONE;
            } else {
                this.NjR = EnumC5692Sg.RESUME;
            }
        }
        if (Cfr()) {
            return;
        }
        m56191tN((int) (pDU() < 0.0f ? YoT() : m56173GA()));
        this.f63006wN.YoT();
        if (isVisible()) {
            return;
        }
        this.NjR = EnumC5692Sg.NONE;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.wXo;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        DSW dsw = this.AlY;
        if (dsw == null) {
            return -1;
        }
        return dsw.AlY().height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        DSW dsw = this.AlY;
        if (dsw == null) {
            return -1;
        }
        return dsw.AlY().width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.f62993ZU) {
            return;
        }
        this.f62993ZU = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return aIu();
    }

    /* JADX INFO: renamed from: lG */
    public int m56186lG() {
        return (int) this.f63006wN.DSW();
    }

    @MainThread
    /* JADX INFO: renamed from: nc */
    public void m56187nc() {
        this.f63001nc.clear();
        this.f63006wN.YoT();
        if (isVisible()) {
            return;
        }
        this.NjR = EnumC5692Sg.NONE;
    }

    public float pDU() {
        return this.f63006wN.m56416nc();
    }

    /* JADX INFO: renamed from: qO */
    public int m56188qO() {
        return this.f63006wN.getRepeatCount();
    }

    public void qsH() {
        if (this.f63006wN.isRunning()) {
            this.f63006wN.cancel();
            if (!isVisible()) {
                this.NjR = EnumC5692Sg.NONE;
            }
        }
        this.AlY = null;
        this.aIu = null;
        this.YoT = null;
        this.f63006wN.qsH();
        invalidateSelf();
    }

    public void qsH(boolean z2) {
        this.f63006wN.m56418tN(z2);
    }

    public void rkt() {
        this.f63006wN.removeAllListeners();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j3) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@IntRange(from = 0, to = 255) int i3) {
        this.wXo = i3;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z2, boolean z3) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z2, z3);
        if (z2) {
            EnumC5692Sg enumC5692Sg = this.NjR;
            if (enumC5692Sg == EnumC5692Sg.PLAY) {
                NjR();
            } else if (enumC5692Sg == EnumC5692Sg.RESUME) {
                m56185eT();
            }
        } else if (this.f63006wN.isRunning()) {
            m56183YI();
            this.NjR = EnumC5692Sg.RESUME;
        } else if (zIsVisible) {
            this.NjR = EnumC5692Sg.NONE;
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        NjR();
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public void stop() {
        m56187nc();
    }

    /* JADX INFO: renamed from: tN */
    public String m56189tN() {
        return this.f62986GA;
    }

    /* JADX INFO: renamed from: tN */
    public void m56190tN(float f3) {
        this.f63006wN.m56417tN(f3);
    }

    /* JADX INFO: renamed from: tN */
    public void m56191tN(final int i3) {
        if (this.AlY == null) {
            this.f63001nc.add(new YFl() { // from class: com.bytedance.adsdk.Sg.NjR.4
                @Override // com.bytedance.adsdk.Sg.NjR.YFl
                public void YFl(DSW dsw) {
                    NjR.this.m56191tN(i3);
                }
            });
        } else {
            this.f63006wN.YFl(i3);
        }
    }

    /* JADX INFO: renamed from: tN */
    public void m56192tN(final String str) {
        DSW dsw = this.AlY;
        if (dsw == null) {
            this.f63001nc.add(new YFl() { // from class: com.bytedance.adsdk.Sg.NjR.13
                @Override // com.bytedance.adsdk.Sg.NjR.YFl
                public void YFl(DSW dsw2) {
                    NjR.this.m56192tN(str);
                }
            });
            return;
        }
        C5765vc c5765vcM56151tN = dsw.m56151tN(str);
        if (c5765vcM56151tN != null) {
            m56177Sg((int) (c5765vcM56151tN.YFl + c5765vcM56151tN.f63323Sg));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    /* JADX INFO: renamed from: tN */
    public void m56193tN(boolean z2) {
        this.f62989Ne = z2;
        DSW dsw = this.AlY;
        if (dsw != null) {
            dsw.m56146Sg(z2);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    /* JADX INFO: renamed from: vc */
    public Wwa m56194vc() {
        DSW dsw = this.AlY;
        if (dsw != null) {
            return dsw.m56150tN();
        }
        return null;
    }

    /* JADX INFO: renamed from: vc */
    public C5725nc m56195vc(String str) {
        DSW dsw = this.AlY;
        if (dsw == null) {
            return null;
        }
        return dsw.rkt().get(str);
    }

    /* JADX INFO: renamed from: vc */
    public void m56196vc(boolean z2) {
        this.qsH = z2;
    }

    /* JADX INFO: renamed from: wN */
    public Bitmap m56197wN(String str) {
        C5694Sg c5694SgM56168hQ = m56168hQ();
        if (c5694SgM56168hQ != null) {
            return c5694SgM56168hQ.YFl(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: wN */
    public EnumC5726qO m56198wN() {
        return this.f62992YI ? EnumC5726qO.SOFTWARE : EnumC5726qO.HARDWARE;
    }

    /* JADX INFO: renamed from: wN */
    public void m56199wN(int i3) {
        this.f63006wN.setRepeatCount(i3);
    }

    /* JADX INFO: renamed from: wN */
    public void m56200wN(boolean z2) {
        this.f62994bZ = z2;
    }

    boolean wXo() {
        if (isVisible()) {
            return this.f63006wN.isRunning();
        }
        EnumC5692Sg enumC5692Sg = this.NjR;
        return enumC5692Sg == EnumC5692Sg.PLAY || enumC5692Sg == EnumC5692Sg.RESUME;
    }
}
