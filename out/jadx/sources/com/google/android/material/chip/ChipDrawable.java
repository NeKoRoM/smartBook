package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.ColorUtils;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.graphics.drawable.TintAwareDrawable;
import androidx.core.text.BidiFormatter;
import com.google.android.material.animation.MotionSpec;
import com.google.android.material.canvas.CanvasCompat;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.drawable.DrawableUtils;
import com.google.android.material.internal.TextDrawableHelper;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.resources.TextAppearance;
import com.google.android.material.ripple.RippleUtils;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public class ChipDrawable extends MaterialShapeDrawable implements TintAwareDrawable, Drawable.Callback, TextDrawableHelper.TextDrawableDelegate {

    /* JADX INFO: renamed from: L0 */
    private static final int[] f82803L0 = {R.attr.state_enabled};

    /* JADX INFO: renamed from: M0 */
    private static final ShapeDrawable f82804M0 = new ShapeDrawable(new OvalShape());

    /* JADX INFO: renamed from: A0 */
    private PorterDuffColorFilter f82805A0;

    /* JADX INFO: renamed from: B */
    private ColorStateList f82806B;

    /* JADX INFO: renamed from: B0 */
    private ColorStateList f82807B0;

    /* JADX INFO: renamed from: C */
    private ColorStateList f82808C;

    /* JADX INFO: renamed from: C0 */
    private PorterDuff.Mode f82809C0;

    /* JADX INFO: renamed from: D */
    private float f82810D;

    /* JADX INFO: renamed from: D0 */
    private int[] f82811D0;

    /* JADX INFO: renamed from: E */
    private float f82812E;

    /* JADX INFO: renamed from: E0 */
    private boolean f82813E0;

    /* JADX INFO: renamed from: F */
    private ColorStateList f82814F;

    /* JADX INFO: renamed from: F0 */
    private ColorStateList f82815F0;

    /* JADX INFO: renamed from: G */
    private float f82816G;

    /* JADX INFO: renamed from: G0 */
    private WeakReference f82817G0;

    /* JADX INFO: renamed from: H */
    private ColorStateList f82818H;

    /* JADX INFO: renamed from: H0 */
    private TextUtils.TruncateAt f82819H0;

    /* JADX INFO: renamed from: I */
    private CharSequence f82820I;

    /* JADX INFO: renamed from: I0 */
    private boolean f82821I0;

    /* JADX INFO: renamed from: J */
    private boolean f82822J;

    /* JADX INFO: renamed from: J0 */
    private int f82823J0;

    /* JADX INFO: renamed from: K */
    private Drawable f82824K;

    /* JADX INFO: renamed from: K0 */
    private boolean f82825K0;

    /* JADX INFO: renamed from: L */
    private ColorStateList f82826L;

    /* JADX INFO: renamed from: M */
    private float f82827M;

    /* JADX INFO: renamed from: N */
    private boolean f82828N;

    /* JADX INFO: renamed from: O */
    private boolean f82829O;

    /* JADX INFO: renamed from: P */
    private Drawable f82830P;

    /* JADX INFO: renamed from: Q */
    private Drawable f82831Q;

    /* JADX INFO: renamed from: R */
    private ColorStateList f82832R;

    /* JADX INFO: renamed from: S */
    private float f82833S;

    /* JADX INFO: renamed from: T */
    private CharSequence f82834T;

    /* JADX INFO: renamed from: U */
    private boolean f82835U;

    /* JADX INFO: renamed from: V */
    private boolean f82836V;

    /* JADX INFO: renamed from: W */
    private Drawable f82837W;

    /* JADX INFO: renamed from: X */
    private ColorStateList f82838X;

    /* JADX INFO: renamed from: Y */
    private MotionSpec f82839Y;

    /* JADX INFO: renamed from: Z */
    private MotionSpec f82840Z;

    /* JADX INFO: renamed from: a0 */
    private float f82841a0;

    /* JADX INFO: renamed from: b0 */
    private float f82842b0;

    /* JADX INFO: renamed from: c0 */
    private float f82843c0;

    /* JADX INFO: renamed from: d0 */
    private float f82844d0;

    /* JADX INFO: renamed from: e0 */
    private float f82845e0;

    /* JADX INFO: renamed from: f0 */
    private float f82846f0;

    /* JADX INFO: renamed from: g0 */
    private float f82847g0;

    /* JADX INFO: renamed from: h0 */
    private float f82848h0;

    /* JADX INFO: renamed from: i0 */
    private final Context f82849i0;

    /* JADX INFO: renamed from: j0 */
    private final Paint f82850j0;

    /* JADX INFO: renamed from: k0 */
    private final Paint f82851k0;

    /* JADX INFO: renamed from: l0 */
    private final Paint.FontMetrics f82852l0;

    /* JADX INFO: renamed from: m0 */
    private final RectF f82853m0;

    /* JADX INFO: renamed from: n0 */
    private final PointF f82854n0;

    /* JADX INFO: renamed from: o0 */
    private final Path f82855o0;

    /* JADX INFO: renamed from: p0 */
    private final TextDrawableHelper f82856p0;

    /* JADX INFO: renamed from: q0 */
    private int f82857q0;

    /* JADX INFO: renamed from: r0 */
    private int f82858r0;

    /* JADX INFO: renamed from: s0 */
    private int f82859s0;

    /* JADX INFO: renamed from: t0 */
    private int f82860t0;

    /* JADX INFO: renamed from: u0 */
    private int f82861u0;

    /* JADX INFO: renamed from: v0 */
    private int f82862v0;

    /* JADX INFO: renamed from: w0 */
    private boolean f82863w0;

    /* JADX INFO: renamed from: x0 */
    private int f82864x0;

    /* JADX INFO: renamed from: y0 */
    private int f82865y0;

    /* JADX INFO: renamed from: z0 */
    private ColorFilter f82866z0;

    /* JADX INFO: loaded from: classes12.dex */
    public interface Delegate {
        /* JADX INFO: renamed from: a */
        void mo75653a();
    }

    private ChipDrawable(Context context, AttributeSet attributeSet, int i3, int i4) {
        super(context, attributeSet, i3, i4);
        this.f82812E = -1.0f;
        this.f82850j0 = new Paint(1);
        this.f82852l0 = new Paint.FontMetrics();
        this.f82853m0 = new RectF();
        this.f82854n0 = new PointF();
        this.f82855o0 = new Path();
        this.f82865y0 = 255;
        this.f82809C0 = PorterDuff.Mode.SRC_IN;
        this.f82817G0 = new WeakReference(null);
        m77553P(context);
        this.f82849i0 = context;
        TextDrawableHelper textDrawableHelper = new TextDrawableHelper(this);
        this.f82856p0 = textDrawableHelper;
        this.f82820I = "";
        textDrawableHelper.m77002g().density = context.getResources().getDisplayMetrics().density;
        this.f82851k0 = null;
        int[] iArr = f82803L0;
        setState(iArr);
        m75784r2(iArr);
        this.f82821I0 = true;
        if (RippleUtils.f84115a) {
            f82804M0.setTint(-1);
        }
    }

    /* JADX INFO: renamed from: A0 */
    private boolean m75661A0() {
        return this.f82836V && this.f82837W != null && this.f82835U;
    }

    /* JADX INFO: renamed from: A1 */
    private void m75662A1(AttributeSet attributeSet, int i3, int i4) {
        TypedArray typedArrayM77018i = ThemeEnforcement.m77018i(this.f82849i0, attributeSet, com.google.android.material.R.styleable.f81806S0, i3, i4, new int[0]);
        this.f82825K0 = typedArrayM77018i.hasValue(com.google.android.material.R.styleable.f81657E1);
        m75682h2(MaterialResources.m77339a(this.f82849i0, typedArrayM77018i, com.google.android.material.R.styleable.f82074r1));
        m75716L1(MaterialResources.m77339a(this.f82849i0, typedArrayM77018i, com.google.android.material.R.styleable.f81931e1));
        m75752Z1(typedArrayM77018i.getDimension(com.google.android.material.R.styleable.f82019m1, 0.0f));
        if (typedArrayM77018i.hasValue(com.google.android.material.R.styleable.f81942f1)) {
            m75722N1(typedArrayM77018i.getDimension(com.google.android.material.R.styleable.f81942f1, 0.0f));
        }
        m75760d2(MaterialResources.m77339a(this.f82849i0, typedArrayM77018i, com.google.android.material.R.styleable.f82052p1));
        m75763f2(typedArrayM77018i.getDimension(com.google.android.material.R.styleable.f82063q1, 0.0f));
        m75702E2(MaterialResources.m77339a(this.f82849i0, typedArrayM77018i, com.google.android.material.R.styleable.f81646D1));
        m75712J2(typedArrayM77018i.getText(com.google.android.material.R.styleable.f81866Y0));
        TextAppearance textAppearanceM77346h = MaterialResources.m77346h(this.f82849i0, typedArrayM77018i, com.google.android.material.R.styleable.f81816T0);
        textAppearanceM77346h.m77362l(typedArrayM77018i.getDimension(com.google.android.material.R.styleable.f81826U0, textAppearanceM77346h.m77360j()));
        if (Build.VERSION.SDK_INT < 23) {
            textAppearanceM77346h.m77361k(MaterialResources.m77339a(this.f82849i0, typedArrayM77018i, com.google.android.material.R.styleable.f81836V0));
        }
        m75714K2(textAppearanceM77346h);
        int i5 = typedArrayM77018i.getInt(com.google.android.material.R.styleable.f81846W0, 0);
        if (i5 == 1) {
            m75795w2(TextUtils.TruncateAt.START);
        } else if (i5 == 2) {
            m75795w2(TextUtils.TruncateAt.MIDDLE);
        } else if (i5 == 3) {
            m75795w2(TextUtils.TruncateAt.END);
        }
        m75750Y1(typedArrayM77018i.getBoolean(com.google.android.material.R.styleable.f82008l1, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            m75750Y1(typedArrayM77018i.getBoolean(com.google.android.material.R.styleable.f81975i1, false));
        }
        m75734R1(MaterialResources.m77343e(this.f82849i0, typedArrayM77018i, com.google.android.material.R.styleable.f81964h1));
        if (typedArrayM77018i.hasValue(com.google.android.material.R.styleable.f81997k1)) {
            m75744V1(MaterialResources.m77339a(this.f82849i0, typedArrayM77018i, com.google.android.material.R.styleable.f81997k1));
        }
        m75740T1(typedArrayM77018i.getDimension(com.google.android.material.R.styleable.f81986j1, -1.0f));
        m75790u2(typedArrayM77018i.getBoolean(com.google.android.material.R.styleable.f82151y1, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            m75790u2(typedArrayM77018i.getBoolean(com.google.android.material.R.styleable.f82096t1, false));
        }
        m75767i2(MaterialResources.m77343e(this.f82849i0, typedArrayM77018i, com.google.android.material.R.styleable.f82085s1));
        m75787s2(MaterialResources.m77339a(this.f82849i0, typedArrayM77018i, com.google.android.material.R.styleable.f82140x1));
        m75777n2(typedArrayM77018i.getDimension(com.google.android.material.R.styleable.f82118v1, 0.0f));
        m75699D1(typedArrayM77018i.getBoolean(com.google.android.material.R.styleable.f81876Z0, false));
        m75713K1(typedArrayM77018i.getBoolean(com.google.android.material.R.styleable.f81920d1, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            m75713K1(typedArrayM77018i.getBoolean(com.google.android.material.R.styleable.f81898b1, false));
        }
        m75703F1(MaterialResources.m77343e(this.f82849i0, typedArrayM77018i, com.google.android.material.R.styleable.f81887a1));
        if (typedArrayM77018i.hasValue(com.google.android.material.R.styleable.f81909c1)) {
            m75707H1(MaterialResources.m77339a(this.f82849i0, typedArrayM77018i, com.google.android.material.R.styleable.f81909c1));
        }
        m75708H2(MotionSpec.m74736c(this.f82849i0, typedArrayM77018i, com.google.android.material.R.styleable.f81668F1));
        m75796x2(MotionSpec.m74736c(this.f82849i0, typedArrayM77018i, com.google.android.material.R.styleable.f81613A1));
        m75756b2(typedArrayM77018i.getDimension(com.google.android.material.R.styleable.f82041o1, 0.0f));
        m75697B2(typedArrayM77018i.getDimension(com.google.android.material.R.styleable.f81635C1, 0.0f));
        m75799z2(typedArrayM77018i.getDimension(com.google.android.material.R.styleable.f81624B1, 0.0f));
        m75729P2(typedArrayM77018i.getDimension(com.google.android.material.R.styleable.f81690H1, 0.0f));
        m75720M2(typedArrayM77018i.getDimension(com.google.android.material.R.styleable.f81679G1, 0.0f));
        m75781p2(typedArrayM77018i.getDimension(com.google.android.material.R.styleable.f82129w1, 0.0f));
        m75771k2(typedArrayM77018i.getDimension(com.google.android.material.R.styleable.f82107u1, 0.0f));
        m75728P1(typedArrayM77018i.getDimension(com.google.android.material.R.styleable.f81953g1, 0.0f));
        m75700D2(typedArrayM77018i.getDimensionPixelSize(com.google.android.material.R.styleable.f81856X0, Integer.MAX_VALUE));
        typedArrayM77018i.recycle();
    }

    /* JADX INFO: renamed from: B0 */
    public static ChipDrawable m75663B0(Context context, AttributeSet attributeSet, int i3, int i4) {
        ChipDrawable chipDrawable = new ChipDrawable(context, attributeSet, i3, i4);
        chipDrawable.m75662A1(attributeSet, i3, i4);
        return chipDrawable;
    }

    /* JADX INFO: renamed from: C0 */
    private void m75664C0(Canvas canvas, Rect rect) {
        if (m75674T2()) {
            m75684r0(rect, this.f82853m0);
            RectF rectF = this.f82853m0;
            float f3 = rectF.left;
            float f4 = rectF.top;
            canvas.translate(f3, f4);
            this.f82837W.setBounds(0, 0, (int) this.f82853m0.width(), (int) this.f82853m0.height());
            this.f82837W.draw(canvas);
            canvas.translate(-f3, -f4);
        }
    }

    /* JADX INFO: renamed from: C1 */
    private boolean m75665C1(int[] iArr, int[] iArr2) {
        boolean z2;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.f82806B;
        int iM77572l = m77572l(colorStateList != null ? colorStateList.getColorForState(iArr, this.f82857q0) : 0);
        boolean state = true;
        if (this.f82857q0 != iM77572l) {
            this.f82857q0 = iM77572l;
            zOnStateChange = true;
        }
        ColorStateList colorStateList2 = this.f82808C;
        int iM77572l2 = m77572l(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.f82858r0) : 0);
        if (this.f82858r0 != iM77572l2) {
            this.f82858r0 = iM77572l2;
            zOnStateChange = true;
        }
        int iM75908k = MaterialColors.m75908k(iM77572l, iM77572l2);
        if ((this.f82859s0 != iM75908k) | (m77581x() == null)) {
            this.f82859s0 = iM75908k;
            m77560a0(ColorStateList.valueOf(iM75908k));
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.f82814F;
        int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.f82860t0) : 0;
        if (this.f82860t0 != colorForState) {
            this.f82860t0 = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.f82815F0 == null || !RippleUtils.m77378f(iArr)) ? 0 : this.f82815F0.getColorForState(iArr, this.f82861u0);
        if (this.f82861u0 != colorForState2) {
            this.f82861u0 = colorForState2;
            if (this.f82813E0) {
                zOnStateChange = true;
            }
        }
        int colorForState3 = (this.f82856p0.m77000e() == null || this.f82856p0.m77000e().m77359i() == null) ? 0 : this.f82856p0.m77000e().m77359i().getColorForState(iArr, this.f82862v0);
        if (this.f82862v0 != colorForState3) {
            this.f82862v0 = colorForState3;
            zOnStateChange = true;
        }
        boolean z3 = m75687t1(getState(), R.attr.state_checked) && this.f82835U;
        if (this.f82863w0 == z3 || this.f82837W == null) {
            z2 = false;
        } else {
            float fM75785s0 = m75785s0();
            this.f82863w0 = z3;
            if (fM75785s0 != m75785s0()) {
                zOnStateChange = true;
                z2 = true;
            } else {
                zOnStateChange = true;
                z2 = false;
            }
        }
        ColorStateList colorStateList4 = this.f82807B0;
        int colorForState4 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.f82864x0) : 0;
        if (this.f82864x0 != colorForState4) {
            this.f82864x0 = colorForState4;
            this.f82805A0 = DrawableUtils.m76560o(this, this.f82807B0, this.f82809C0);
        } else {
            state = zOnStateChange;
        }
        if (m75693y1(this.f82824K)) {
            state |= this.f82824K.setState(iArr);
        }
        if (m75693y1(this.f82837W)) {
            state |= this.f82837W.setState(iArr);
        }
        if (m75693y1(this.f82830P)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.f82830P.setState(iArr3);
        }
        if (RippleUtils.f84115a && m75693y1(this.f82831Q)) {
            state |= this.f82831Q.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z2) {
            m75696B1();
        }
        return state;
    }

    /* JADX INFO: renamed from: D0 */
    private void m75666D0(Canvas canvas, Rect rect) {
        if (this.f82825K0) {
            return;
        }
        this.f82850j0.setColor(this.f82858r0);
        this.f82850j0.setStyle(Paint.Style.FILL);
        this.f82850j0.setColorFilter(m75685r1());
        this.f82853m0.set(rect);
        canvas.drawRoundRect(this.f82853m0, m75724O0(), m75724O0(), this.f82850j0);
    }

    /* JADX INFO: renamed from: E0 */
    private void m75667E0(Canvas canvas, Rect rect) {
        if (m75675U2()) {
            m75684r0(rect, this.f82853m0);
            RectF rectF = this.f82853m0;
            float f3 = rectF.left;
            float f4 = rectF.top;
            canvas.translate(f3, f4);
            this.f82824K.setBounds(0, 0, (int) this.f82853m0.width(), (int) this.f82853m0.height());
            this.f82824K.draw(canvas);
            canvas.translate(-f3, -f4);
        }
    }

    /* JADX INFO: renamed from: F0 */
    private void m75668F0(Canvas canvas, Rect rect) {
        if (this.f82816G <= 0.0f || this.f82825K0) {
            return;
        }
        this.f82850j0.setColor(this.f82860t0);
        this.f82850j0.setStyle(Paint.Style.STROKE);
        if (!this.f82825K0) {
            this.f82850j0.setColorFilter(m75685r1());
        }
        RectF rectF = this.f82853m0;
        float f3 = rect.left;
        float f4 = this.f82816G;
        rectF.set(f3 + (f4 / 2.0f), rect.top + (f4 / 2.0f), rect.right - (f4 / 2.0f), rect.bottom - (f4 / 2.0f));
        float f5 = this.f82812E - (this.f82816G / 2.0f);
        canvas.drawRoundRect(this.f82853m0, f5, f5, this.f82850j0);
    }

    /* JADX INFO: renamed from: G0 */
    private void m75669G0(Canvas canvas, Rect rect) {
        if (this.f82825K0) {
            return;
        }
        this.f82850j0.setColor(this.f82857q0);
        this.f82850j0.setStyle(Paint.Style.FILL);
        this.f82853m0.set(rect);
        canvas.drawRoundRect(this.f82853m0, m75724O0(), m75724O0(), this.f82850j0);
    }

    /* JADX INFO: renamed from: H0 */
    private void m75670H0(Canvas canvas, Rect rect) {
        if (m75676V2()) {
            m75688u0(rect, this.f82853m0);
            RectF rectF = this.f82853m0;
            float f3 = rectF.left;
            float f4 = rectF.top;
            canvas.translate(f3, f4);
            this.f82830P.setBounds(0, 0, (int) this.f82853m0.width(), (int) this.f82853m0.height());
            if (RippleUtils.f84115a) {
                this.f82831Q.setBounds(this.f82830P.getBounds());
                this.f82831Q.jumpToCurrentState();
                this.f82831Q.draw(canvas);
            } else {
                this.f82830P.draw(canvas);
            }
            canvas.translate(-f3, -f4);
        }
    }

    /* JADX INFO: renamed from: I0 */
    private void m75671I0(Canvas canvas, Rect rect) {
        this.f82850j0.setColor(this.f82861u0);
        this.f82850j0.setStyle(Paint.Style.FILL);
        this.f82853m0.set(rect);
        if (!this.f82825K0) {
            canvas.drawRoundRect(this.f82853m0, m75724O0(), m75724O0(), this.f82850j0);
        } else {
            m77567h(new RectF(rect), this.f82855o0);
            super.m77575p(canvas, this.f82850j0, this.f82855o0, m77579u());
        }
    }

    /* JADX INFO: renamed from: J0 */
    private void m75672J0(Canvas canvas, Rect rect) {
        Paint paint = this.f82851k0;
        if (paint != null) {
            paint.setColor(ColorUtils.m27088o(-16777216, 127));
            canvas.drawRect(rect, this.f82851k0);
            if (m75675U2() || m75674T2()) {
                m75684r0(rect, this.f82853m0);
                canvas.drawRect(this.f82853m0, this.f82851k0);
            }
            if (this.f82820I != null) {
                canvas.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.f82851k0);
            }
            if (m75676V2()) {
                m75688u0(rect, this.f82853m0);
                canvas.drawRect(this.f82853m0, this.f82851k0);
            }
            this.f82851k0.setColor(ColorUtils.m27088o(-65536, 127));
            m75686t0(rect, this.f82853m0);
            canvas.drawRect(this.f82853m0, this.f82851k0);
            this.f82851k0.setColor(ColorUtils.m27088o(-16711936, 127));
            m75689v0(rect, this.f82853m0);
            canvas.drawRect(this.f82853m0, this.f82851k0);
        }
    }

    /* JADX INFO: renamed from: K0 */
    private void m75673K0(Canvas canvas, Rect rect) {
        if (this.f82820I != null) {
            Paint.Align alignM75798z0 = m75798z0(rect, this.f82854n0);
            m75690x0(rect, this.f82853m0);
            if (this.f82856p0.m77000e() != null) {
                this.f82856p0.m77002g().drawableState = getState();
                this.f82856p0.m77008n(this.f82849i0);
            }
            this.f82856p0.m77002g().setTextAlign(alignM75798z0);
            int iSave = 0;
            boolean z2 = Math.round(this.f82856p0.m77003h(m75776n1().toString())) > Math.round(this.f82853m0.width());
            if (z2) {
                iSave = canvas.save();
                canvas.clipRect(this.f82853m0);
            }
            CharSequence charSequenceEllipsize = this.f82820I;
            if (z2 && this.f82819H0 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f82856p0.m77002g(), this.f82853m0.width(), this.f82819H0);
            }
            CharSequence charSequence = charSequenceEllipsize;
            int length = charSequence.length();
            PointF pointF = this.f82854n0;
            canvas.drawText(charSequence, 0, length, pointF.x, pointF.y, this.f82856p0.m77002g());
            if (z2) {
                canvas.restoreToCount(iSave);
            }
        }
    }

    /* JADX INFO: renamed from: T2 */
    private boolean m75674T2() {
        return this.f82836V && this.f82837W != null && this.f82863w0;
    }

    /* JADX INFO: renamed from: U2 */
    private boolean m75675U2() {
        return this.f82822J && this.f82824K != null;
    }

    /* JADX INFO: renamed from: V2 */
    private boolean m75676V2() {
        return this.f82829O && this.f82830P != null;
    }

    /* JADX INFO: renamed from: W2 */
    private void m75677W2(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    /* JADX INFO: renamed from: X2 */
    private void m75678X2() {
        this.f82815F0 = this.f82813E0 ? RippleUtils.m77377e(this.f82818H) : null;
    }

    /* JADX INFO: renamed from: Y2 */
    private void m75679Y2() {
        this.f82831Q = new RippleDrawable(RippleUtils.m77377e(m75772l1()), this.f82830P, f82804M0);
    }

    /* JADX INFO: renamed from: f1 */
    private float m75680f1() {
        Drawable drawable = this.f82863w0 ? this.f82837W : this.f82824K;
        float fCeil = this.f82827M;
        if (fCeil <= 0.0f && drawable != null) {
            fCeil = (float) Math.ceil(ViewUtils.m77042g(this.f82849i0, 24));
            if (drawable.getIntrinsicHeight() <= fCeil) {
                return drawable.getIntrinsicHeight();
            }
        }
        return fCeil;
    }

    /* JADX INFO: renamed from: g1 */
    private float m75681g1() {
        Drawable drawable = this.f82863w0 ? this.f82837W : this.f82824K;
        float f3 = this.f82827M;
        return (f3 > 0.0f || drawable == null) ? f3 : drawable.getIntrinsicWidth();
    }

    /* JADX INFO: renamed from: h2 */
    private void m75682h2(ColorStateList colorStateList) {
        if (this.f82806B != colorStateList) {
            this.f82806B = colorStateList;
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: q0 */
    private void m75683q0(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        DrawableCompat.m27194m(drawable, DrawableCompat.m27187f(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.f82830P) {
            if (drawable.isStateful()) {
                drawable.setState(m75757c1());
            }
            DrawableCompat.m27196o(drawable, this.f82832R);
            return;
        }
        Drawable drawable2 = this.f82824K;
        if (drawable == drawable2 && this.f82828N) {
            DrawableCompat.m27196o(drawable2, this.f82826L);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    /* JADX INFO: renamed from: r0 */
    private void m75684r0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m75675U2() || m75674T2()) {
            float f3 = this.f82841a0 + this.f82842b0;
            float fM75681g1 = m75681g1();
            if (DrawableCompat.m27187f(this) == 0) {
                float f4 = rect.left + f3;
                rectF.left = f4;
                rectF.right = f4 + fM75681g1;
            } else {
                float f5 = rect.right - f3;
                rectF.right = f5;
                rectF.left = f5 - fM75681g1;
            }
            float fM75680f1 = m75680f1();
            float fExactCenterY = rect.exactCenterY() - (fM75680f1 / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fM75680f1;
        }
    }

    /* JADX INFO: renamed from: r1 */
    private ColorFilter m75685r1() {
        ColorFilter colorFilter = this.f82866z0;
        return colorFilter != null ? colorFilter : this.f82805A0;
    }

    /* JADX INFO: renamed from: t0 */
    private void m75686t0(Rect rect, RectF rectF) {
        rectF.set(rect);
        if (m75676V2()) {
            float f3 = this.f82848h0 + this.f82847g0 + this.f82833S + this.f82846f0 + this.f82845e0;
            if (DrawableCompat.m27187f(this) == 0) {
                rectF.right = rect.right - f3;
            } else {
                rectF.left = rect.left + f3;
            }
        }
    }

    /* JADX INFO: renamed from: t1 */
    private static boolean m75687t1(int[] iArr, int i3) {
        if (iArr == null) {
            return false;
        }
        for (int i4 : iArr) {
            if (i4 == i3) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: u0 */
    private void m75688u0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m75676V2()) {
            float f3 = this.f82848h0 + this.f82847g0;
            if (DrawableCompat.m27187f(this) == 0) {
                float f4 = rect.right - f3;
                rectF.right = f4;
                rectF.left = f4 - this.f82833S;
            } else {
                float f5 = rect.left + f3;
                rectF.left = f5;
                rectF.right = f5 + this.f82833S;
            }
            float fExactCenterY = rect.exactCenterY();
            float f6 = this.f82833S;
            float f7 = fExactCenterY - (f6 / 2.0f);
            rectF.top = f7;
            rectF.bottom = f7 + f6;
        }
    }

    /* JADX INFO: renamed from: v0 */
    private void m75689v0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m75676V2()) {
            float f3 = this.f82848h0 + this.f82847g0 + this.f82833S + this.f82846f0 + this.f82845e0;
            if (DrawableCompat.m27187f(this) == 0) {
                float f4 = rect.right;
                rectF.right = f4;
                rectF.left = f4 - f3;
            } else {
                int i3 = rect.left;
                rectF.left = i3;
                rectF.right = i3 + f3;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    /* JADX INFO: renamed from: x0 */
    private void m75690x0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (this.f82820I != null) {
            float fM75785s0 = this.f82841a0 + m75785s0() + this.f82844d0;
            float fM75793w0 = this.f82848h0 + m75793w0() + this.f82845e0;
            if (DrawableCompat.m27187f(this) == 0) {
                rectF.left = rect.left + fM75785s0;
                rectF.right = rect.right - fM75793w0;
            } else {
                rectF.left = rect.left + fM75793w0;
                rectF.right = rect.right - fM75785s0;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    /* JADX INFO: renamed from: x1 */
    private static boolean m75691x1(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    /* JADX INFO: renamed from: y0 */
    private float m75692y0() {
        this.f82856p0.m77002g().getFontMetrics(this.f82852l0);
        Paint.FontMetrics fontMetrics = this.f82852l0;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    /* JADX INFO: renamed from: y1 */
    private static boolean m75693y1(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    /* JADX INFO: renamed from: z1 */
    private static boolean m75694z1(TextAppearance textAppearance) {
        return (textAppearance == null || textAppearance.m77359i() == null || !textAppearance.m77359i().isStateful()) ? false : true;
    }

    /* JADX INFO: renamed from: A2 */
    public void m75695A2(int i3) {
        m75799z2(this.f82849i0.getResources().getDimension(i3));
    }

    /* JADX INFO: renamed from: B1 */
    protected void m75696B1() {
        Delegate delegate = (Delegate) this.f82817G0.get();
        if (delegate != null) {
            delegate.mo75653a();
        }
    }

    /* JADX INFO: renamed from: B2 */
    public void m75697B2(float f3) {
        if (this.f82842b0 != f3) {
            float fM75785s0 = m75785s0();
            this.f82842b0 = f3;
            float fM75785s1 = m75785s0();
            invalidateSelf();
            if (fM75785s0 != fM75785s1) {
                m75696B1();
            }
        }
    }

    /* JADX INFO: renamed from: C2 */
    public void m75698C2(int i3) {
        m75697B2(this.f82849i0.getResources().getDimension(i3));
    }

    /* JADX INFO: renamed from: D1 */
    public void m75699D1(boolean z2) {
        if (this.f82835U != z2) {
            this.f82835U = z2;
            float fM75785s0 = m75785s0();
            if (!z2 && this.f82863w0) {
                this.f82863w0 = false;
            }
            float fM75785s1 = m75785s0();
            invalidateSelf();
            if (fM75785s0 != fM75785s1) {
                m75696B1();
            }
        }
    }

    /* JADX INFO: renamed from: D2 */
    public void m75700D2(int i3) {
        this.f82823J0 = i3;
    }

    /* JADX INFO: renamed from: E1 */
    public void m75701E1(int i3) {
        m75699D1(this.f82849i0.getResources().getBoolean(i3));
    }

    /* JADX INFO: renamed from: E2 */
    public void m75702E2(ColorStateList colorStateList) {
        if (this.f82818H != colorStateList) {
            this.f82818H = colorStateList;
            m75678X2();
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: F1 */
    public void m75703F1(Drawable drawable) {
        if (this.f82837W != drawable) {
            float fM75785s0 = m75785s0();
            this.f82837W = drawable;
            float fM75785s1 = m75785s0();
            m75677W2(this.f82837W);
            m75683q0(this.f82837W);
            invalidateSelf();
            if (fM75785s0 != fM75785s1) {
                m75696B1();
            }
        }
    }

    /* JADX INFO: renamed from: F2 */
    public void m75704F2(int i3) {
        m75702E2(AppCompatResources.m874a(this.f82849i0, i3));
    }

    /* JADX INFO: renamed from: G1 */
    public void m75705G1(int i3) {
        m75703F1(AppCompatResources.m875b(this.f82849i0, i3));
    }

    /* JADX INFO: renamed from: G2 */
    void m75706G2(boolean z2) {
        this.f82821I0 = z2;
    }

    /* JADX INFO: renamed from: H1 */
    public void m75707H1(ColorStateList colorStateList) {
        if (this.f82838X != colorStateList) {
            this.f82838X = colorStateList;
            if (m75661A0()) {
                DrawableCompat.m27196o(this.f82837W, colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: H2 */
    public void m75708H2(MotionSpec motionSpec) {
        this.f82839Y = motionSpec;
    }

    /* JADX INFO: renamed from: I1 */
    public void m75709I1(int i3) {
        m75707H1(AppCompatResources.m874a(this.f82849i0, i3));
    }

    /* JADX INFO: renamed from: I2 */
    public void m75710I2(int i3) {
        m75708H2(MotionSpec.m74737d(this.f82849i0, i3));
    }

    /* JADX INFO: renamed from: J1 */
    public void m75711J1(int i3) {
        m75713K1(this.f82849i0.getResources().getBoolean(i3));
    }

    /* JADX INFO: renamed from: J2 */
    public void m75712J2(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (TextUtils.equals(this.f82820I, charSequence)) {
            return;
        }
        this.f82820I = charSequence;
        this.f82856p0.m77007m(true);
        invalidateSelf();
        m75696B1();
    }

    /* JADX INFO: renamed from: K1 */
    public void m75713K1(boolean z2) {
        if (this.f82836V != z2) {
            boolean zM75674T2 = m75674T2();
            this.f82836V = z2;
            boolean zM75674T3 = m75674T2();
            if (zM75674T2 != zM75674T3) {
                if (zM75674T3) {
                    m75683q0(this.f82837W);
                } else {
                    m75677W2(this.f82837W);
                }
                invalidateSelf();
                m75696B1();
            }
        }
    }

    /* JADX INFO: renamed from: K2 */
    public void m75714K2(TextAppearance textAppearance) {
        this.f82856p0.m77005k(textAppearance, this.f82849i0);
    }

    /* JADX INFO: renamed from: L0 */
    public Drawable m75715L0() {
        return this.f82837W;
    }

    /* JADX INFO: renamed from: L1 */
    public void m75716L1(ColorStateList colorStateList) {
        if (this.f82808C != colorStateList) {
            this.f82808C = colorStateList;
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: L2 */
    public void m75717L2(int i3) {
        m75714K2(new TextAppearance(this.f82849i0, i3));
    }

    /* JADX INFO: renamed from: M0 */
    public ColorStateList m75718M0() {
        return this.f82838X;
    }

    /* JADX INFO: renamed from: M1 */
    public void m75719M1(int i3) {
        m75716L1(AppCompatResources.m874a(this.f82849i0, i3));
    }

    /* JADX INFO: renamed from: M2 */
    public void m75720M2(float f3) {
        if (this.f82845e0 != f3) {
            this.f82845e0 = f3;
            invalidateSelf();
            m75696B1();
        }
    }

    /* JADX INFO: renamed from: N0 */
    public ColorStateList m75721N0() {
        return this.f82808C;
    }

    /* JADX INFO: renamed from: N1 */
    public void m75722N1(float f3) {
        if (this.f82812E != f3) {
            this.f82812E = f3;
            setShapeAppearanceModel(getShapeAppearanceModel().m77616w(f3));
        }
    }

    /* JADX INFO: renamed from: N2 */
    public void m75723N2(int i3) {
        m75720M2(this.f82849i0.getResources().getDimension(i3));
    }

    /* JADX INFO: renamed from: O0 */
    public float m75724O0() {
        return this.f82825K0 ? m77549I() : this.f82812E;
    }

    /* JADX INFO: renamed from: O1 */
    public void m75725O1(int i3) {
        m75722N1(this.f82849i0.getResources().getDimension(i3));
    }

    /* JADX INFO: renamed from: O2 */
    public void m75726O2(float f3) {
        TextAppearance textAppearanceM75778o1 = m75778o1();
        if (textAppearanceM75778o1 != null) {
            textAppearanceM75778o1.m77362l(f3);
            this.f82856p0.m77002g().setTextSize(f3);
            mo74933a();
        }
    }

    /* JADX INFO: renamed from: P0 */
    public float m75727P0() {
        return this.f82848h0;
    }

    /* JADX INFO: renamed from: P1 */
    public void m75728P1(float f3) {
        if (this.f82848h0 != f3) {
            this.f82848h0 = f3;
            invalidateSelf();
            m75696B1();
        }
    }

    /* JADX INFO: renamed from: P2 */
    public void m75729P2(float f3) {
        if (this.f82844d0 != f3) {
            this.f82844d0 = f3;
            invalidateSelf();
            m75696B1();
        }
    }

    /* JADX INFO: renamed from: Q0 */
    public Drawable m75730Q0() {
        Drawable drawable = this.f82824K;
        if (drawable != null) {
            return DrawableCompat.m27198q(drawable);
        }
        return null;
    }

    /* JADX INFO: renamed from: Q1 */
    public void m75731Q1(int i3) {
        m75728P1(this.f82849i0.getResources().getDimension(i3));
    }

    /* JADX INFO: renamed from: Q2 */
    public void m75732Q2(int i3) {
        m75729P2(this.f82849i0.getResources().getDimension(i3));
    }

    /* JADX INFO: renamed from: R0 */
    public float m75733R0() {
        return this.f82827M;
    }

    /* JADX INFO: renamed from: R1 */
    public void m75734R1(Drawable drawable) {
        Drawable drawableM75730Q0 = m75730Q0();
        if (drawableM75730Q0 != drawable) {
            float fM75785s0 = m75785s0();
            this.f82824K = drawable != null ? DrawableCompat.m27199r(drawable).mutate() : null;
            float fM75785s1 = m75785s0();
            m75677W2(drawableM75730Q0);
            if (m75675U2()) {
                m75683q0(this.f82824K);
            }
            invalidateSelf();
            if (fM75785s0 != fM75785s1) {
                m75696B1();
            }
        }
    }

    /* JADX INFO: renamed from: R2 */
    public void m75735R2(boolean z2) {
        if (this.f82813E0 != z2) {
            this.f82813E0 = z2;
            m75678X2();
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: S0 */
    public ColorStateList m75736S0() {
        return this.f82826L;
    }

    /* JADX INFO: renamed from: S1 */
    public void m75737S1(int i3) {
        m75734R1(AppCompatResources.m875b(this.f82849i0, i3));
    }

    /* JADX INFO: renamed from: S2 */
    boolean m75738S2() {
        return this.f82821I0;
    }

    /* JADX INFO: renamed from: T0 */
    public float m75739T0() {
        return this.f82810D;
    }

    /* JADX INFO: renamed from: T1 */
    public void m75740T1(float f3) {
        if (this.f82827M != f3) {
            float fM75785s0 = m75785s0();
            this.f82827M = f3;
            float fM75785s1 = m75785s0();
            invalidateSelf();
            if (fM75785s0 != fM75785s1) {
                m75696B1();
            }
        }
    }

    /* JADX INFO: renamed from: U0 */
    public float m75741U0() {
        return this.f82841a0;
    }

    /* JADX INFO: renamed from: U1 */
    public void m75742U1(int i3) {
        m75740T1(this.f82849i0.getResources().getDimension(i3));
    }

    /* JADX INFO: renamed from: V0 */
    public ColorStateList m75743V0() {
        return this.f82814F;
    }

    /* JADX INFO: renamed from: V1 */
    public void m75744V1(ColorStateList colorStateList) {
        this.f82828N = true;
        if (this.f82826L != colorStateList) {
            this.f82826L = colorStateList;
            if (m75675U2()) {
                DrawableCompat.m27196o(this.f82824K, colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: W0 */
    public float m75745W0() {
        return this.f82816G;
    }

    /* JADX INFO: renamed from: W1 */
    public void m75746W1(int i3) {
        m75744V1(AppCompatResources.m874a(this.f82849i0, i3));
    }

    /* JADX INFO: renamed from: X0 */
    public Drawable m75747X0() {
        Drawable drawable = this.f82830P;
        if (drawable != null) {
            return DrawableCompat.m27198q(drawable);
        }
        return null;
    }

    /* JADX INFO: renamed from: X1 */
    public void m75748X1(int i3) {
        m75750Y1(this.f82849i0.getResources().getBoolean(i3));
    }

    /* JADX INFO: renamed from: Y0 */
    public CharSequence m75749Y0() {
        return this.f82834T;
    }

    /* JADX INFO: renamed from: Y1 */
    public void m75750Y1(boolean z2) {
        if (this.f82822J != z2) {
            boolean zM75675U2 = m75675U2();
            this.f82822J = z2;
            boolean zM75675U3 = m75675U2();
            if (zM75675U2 != zM75675U3) {
                if (zM75675U3) {
                    m75683q0(this.f82824K);
                } else {
                    m75677W2(this.f82824K);
                }
                invalidateSelf();
                m75696B1();
            }
        }
    }

    /* JADX INFO: renamed from: Z0 */
    public float m75751Z0() {
        return this.f82847g0;
    }

    /* JADX INFO: renamed from: Z1 */
    public void m75752Z1(float f3) {
        if (this.f82810D != f3) {
            this.f82810D = f3;
            invalidateSelf();
            m75696B1();
        }
    }

    @Override // com.google.android.material.internal.TextDrawableHelper.TextDrawableDelegate
    /* JADX INFO: renamed from: a */
    public void mo74933a() {
        m75696B1();
        invalidateSelf();
    }

    /* JADX INFO: renamed from: a1 */
    public float m75753a1() {
        return this.f82833S;
    }

    /* JADX INFO: renamed from: a2 */
    public void m75754a2(int i3) {
        m75752Z1(this.f82849i0.getResources().getDimension(i3));
    }

    /* JADX INFO: renamed from: b1 */
    public float m75755b1() {
        return this.f82846f0;
    }

    /* JADX INFO: renamed from: b2 */
    public void m75756b2(float f3) {
        if (this.f82841a0 != f3) {
            this.f82841a0 = f3;
            invalidateSelf();
            m75696B1();
        }
    }

    /* JADX INFO: renamed from: c1 */
    public int[] m75757c1() {
        return this.f82811D0;
    }

    /* JADX INFO: renamed from: c2 */
    public void m75758c2(int i3) {
        m75756b2(this.f82849i0.getResources().getDimension(i3));
    }

    /* JADX INFO: renamed from: d1 */
    public ColorStateList m75759d1() {
        return this.f82832R;
    }

    /* JADX INFO: renamed from: d2 */
    public void m75760d2(ColorStateList colorStateList) {
        if (this.f82814F != colorStateList) {
            this.f82814F = colorStateList;
            if (this.f82825K0) {
                m77573l0(colorStateList);
            }
            onStateChange(getState());
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        if (bounds.isEmpty() || getAlpha() == 0) {
            return;
        }
        int i3 = this.f82865y0;
        int iM75371a = i3 < 255 ? CanvasCompat.m75371a(canvas, bounds.left, bounds.top, bounds.right, bounds.bottom, i3) : 0;
        m75669G0(canvas, bounds);
        m75666D0(canvas, bounds);
        if (this.f82825K0) {
            super.draw(canvas);
        }
        m75668F0(canvas, bounds);
        m75671I0(canvas, bounds);
        m75667E0(canvas, bounds);
        m75664C0(canvas, bounds);
        if (this.f82821I0) {
            m75673K0(canvas, bounds);
        }
        m75670H0(canvas, bounds);
        m75672J0(canvas, bounds);
        if (this.f82865y0 < 255) {
            canvas.restoreToCount(iM75371a);
        }
    }

    /* JADX INFO: renamed from: e1 */
    public void m75761e1(RectF rectF) {
        m75689v0(getBounds(), rectF);
    }

    /* JADX INFO: renamed from: e2 */
    public void m75762e2(int i3) {
        m75760d2(AppCompatResources.m874a(this.f82849i0, i3));
    }

    /* JADX INFO: renamed from: f2 */
    public void m75763f2(float f3) {
        if (this.f82816G != f3) {
            this.f82816G = f3;
            this.f82850j0.setStrokeWidth(f3);
            if (this.f82825K0) {
                super.m77574m0(f3);
            }
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: g2 */
    public void m75764g2(int i3) {
        m75763f2(this.f82849i0.getResources().getDimension(i3));
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f82865y0;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f82866z0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.f82810D;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.f82841a0 + m75785s0() + this.f82844d0 + this.f82856p0.m77003h(m75776n1().toString()) + this.f82845e0 + m75793w0() + this.f82848h0), this.f82823J0);
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.f82825K0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.f82812E);
        } else {
            outline.setRoundRect(bounds, this.f82812E);
        }
        outline.setAlpha(getAlpha() / 255.0f);
    }

    /* JADX INFO: renamed from: h1 */
    public TextUtils.TruncateAt m75765h1() {
        return this.f82819H0;
    }

    /* JADX INFO: renamed from: i1 */
    public MotionSpec m75766i1() {
        return this.f82840Z;
    }

    /* JADX INFO: renamed from: i2 */
    public void m75767i2(Drawable drawable) {
        Drawable drawableM75747X0 = m75747X0();
        if (drawableM75747X0 != drawable) {
            float fM75793w0 = m75793w0();
            this.f82830P = drawable != null ? DrawableCompat.m27199r(drawable).mutate() : null;
            if (RippleUtils.f84115a) {
                m75679Y2();
            }
            float fM75793w1 = m75793w0();
            m75677W2(drawableM75747X0);
            if (m75676V2()) {
                m75683q0(this.f82830P);
            }
            invalidateSelf();
            if (fM75793w0 != fM75793w1) {
                m75696B1();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return m75691x1(this.f82806B) || m75691x1(this.f82808C) || m75691x1(this.f82814F) || (this.f82813E0 && m75691x1(this.f82815F0)) || m75694z1(this.f82856p0.m77000e()) || m75661A0() || m75693y1(this.f82824K) || m75693y1(this.f82837W) || m75691x1(this.f82807B0);
    }

    /* JADX INFO: renamed from: j1 */
    public float m75768j1() {
        return this.f82843c0;
    }

    /* JADX INFO: renamed from: j2 */
    public void m75769j2(CharSequence charSequence) {
        if (this.f82834T != charSequence) {
            this.f82834T = BidiFormatter.m27555c().m27560h(charSequence);
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: k1 */
    public float m75770k1() {
        return this.f82842b0;
    }

    /* JADX INFO: renamed from: k2 */
    public void m75771k2(float f3) {
        if (this.f82847g0 != f3) {
            this.f82847g0 = f3;
            invalidateSelf();
            if (m75676V2()) {
                m75696B1();
            }
        }
    }

    /* JADX INFO: renamed from: l1 */
    public ColorStateList m75772l1() {
        return this.f82818H;
    }

    /* JADX INFO: renamed from: l2 */
    public void m75773l2(int i3) {
        m75771k2(this.f82849i0.getResources().getDimension(i3));
    }

    /* JADX INFO: renamed from: m1 */
    public MotionSpec m75774m1() {
        return this.f82839Y;
    }

    /* JADX INFO: renamed from: m2 */
    public void m75775m2(int i3) {
        m75767i2(AppCompatResources.m875b(this.f82849i0, i3));
    }

    /* JADX INFO: renamed from: n1 */
    public CharSequence m75776n1() {
        return this.f82820I;
    }

    /* JADX INFO: renamed from: n2 */
    public void m75777n2(float f3) {
        if (this.f82833S != f3) {
            this.f82833S = f3;
            invalidateSelf();
            if (m75676V2()) {
                m75696B1();
            }
        }
    }

    /* JADX INFO: renamed from: o1 */
    public TextAppearance m75778o1() {
        return this.f82856p0.m77000e();
    }

    /* JADX INFO: renamed from: o2 */
    public void m75779o2(int i3) {
        m75777n2(this.f82849i0.getResources().getDimension(i3));
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i3) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i3);
        if (m75675U2()) {
            zOnLayoutDirectionChanged |= DrawableCompat.m27194m(this.f82824K, i3);
        }
        if (m75674T2()) {
            zOnLayoutDirectionChanged |= DrawableCompat.m27194m(this.f82837W, i3);
        }
        if (m75676V2()) {
            zOnLayoutDirectionChanged |= DrawableCompat.m27194m(this.f82830P, i3);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i3) {
        boolean zOnLevelChange = super.onLevelChange(i3);
        if (m75675U2()) {
            zOnLevelChange |= this.f82824K.setLevel(i3);
        }
        if (m75674T2()) {
            zOnLevelChange |= this.f82837W.setLevel(i3);
        }
        if (m75676V2()) {
            zOnLevelChange |= this.f82830P.setLevel(i3);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable, com.google.android.material.internal.TextDrawableHelper.TextDrawableDelegate
    public boolean onStateChange(int[] iArr) {
        if (this.f82825K0) {
            super.onStateChange(iArr);
        }
        return m75665C1(iArr, m75757c1());
    }

    /* JADX INFO: renamed from: p1 */
    public float m75780p1() {
        return this.f82845e0;
    }

    /* JADX INFO: renamed from: p2 */
    public void m75781p2(float f3) {
        if (this.f82846f0 != f3) {
            this.f82846f0 = f3;
            invalidateSelf();
            if (m75676V2()) {
                m75696B1();
            }
        }
    }

    /* JADX INFO: renamed from: q1 */
    public float m75782q1() {
        return this.f82844d0;
    }

    /* JADX INFO: renamed from: q2 */
    public void m75783q2(int i3) {
        m75781p2(this.f82849i0.getResources().getDimension(i3));
    }

    /* JADX INFO: renamed from: r2 */
    public boolean m75784r2(int[] iArr) {
        if (Arrays.equals(this.f82811D0, iArr)) {
            return false;
        }
        this.f82811D0 = iArr;
        if (m75676V2()) {
            return m75665C1(getState(), iArr);
        }
        return false;
    }

    /* JADX INFO: renamed from: s0 */
    float m75785s0() {
        if (m75675U2() || m75674T2()) {
            return this.f82842b0 + m75681g1() + this.f82843c0;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: s1 */
    public boolean m75786s1() {
        return this.f82813E0;
    }

    /* JADX INFO: renamed from: s2 */
    public void m75787s2(ColorStateList colorStateList) {
        if (this.f82832R != colorStateList) {
            this.f82832R = colorStateList;
            if (m75676V2()) {
                DrawableCompat.m27196o(this.f82830P, colorStateList);
            }
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j3) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j3);
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        if (this.f82865y0 != i3) {
            this.f82865y0 = i3;
            invalidateSelf();
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f82866z0 != colorFilter) {
            this.f82866z0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.f82807B0 != colorStateList) {
            this.f82807B0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.f82809C0 != mode) {
            this.f82809C0 = mode;
            this.f82805A0 = DrawableUtils.m76560o(this, this.f82807B0, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z2, boolean z3) {
        boolean visible = super.setVisible(z2, z3);
        if (m75675U2()) {
            visible |= this.f82824K.setVisible(z2, z3);
        }
        if (m75674T2()) {
            visible |= this.f82837W.setVisible(z2, z3);
        }
        if (m75676V2()) {
            visible |= this.f82830P.setVisible(z2, z3);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    /* JADX INFO: renamed from: t2 */
    public void m75788t2(int i3) {
        m75787s2(AppCompatResources.m874a(this.f82849i0, i3));
    }

    /* JADX INFO: renamed from: u1 */
    public boolean m75789u1() {
        return this.f82835U;
    }

    /* JADX INFO: renamed from: u2 */
    public void m75790u2(boolean z2) {
        if (this.f82829O != z2) {
            boolean zM75676V2 = m75676V2();
            this.f82829O = z2;
            boolean zM75676V3 = m75676V2();
            if (zM75676V2 != zM75676V3) {
                if (zM75676V3) {
                    m75683q0(this.f82830P);
                } else {
                    m75677W2(this.f82830P);
                }
                invalidateSelf();
                m75696B1();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    /* JADX INFO: renamed from: v1 */
    public boolean m75791v1() {
        return m75693y1(this.f82830P);
    }

    /* JADX INFO: renamed from: v2 */
    public void m75792v2(Delegate delegate) {
        this.f82817G0 = new WeakReference(delegate);
    }

    /* JADX INFO: renamed from: w0 */
    float m75793w0() {
        if (m75676V2()) {
            return this.f82846f0 + this.f82833S + this.f82847g0;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: w1 */
    public boolean m75794w1() {
        return this.f82829O;
    }

    /* JADX INFO: renamed from: w2 */
    public void m75795w2(TextUtils.TruncateAt truncateAt) {
        this.f82819H0 = truncateAt;
    }

    /* JADX INFO: renamed from: x2 */
    public void m75796x2(MotionSpec motionSpec) {
        this.f82840Z = motionSpec;
    }

    /* JADX INFO: renamed from: y2 */
    public void m75797y2(int i3) {
        m75796x2(MotionSpec.m74737d(this.f82849i0, i3));
    }

    /* JADX INFO: renamed from: z0 */
    Paint.Align m75798z0(Rect rect, PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.f82820I != null) {
            float fM75785s0 = this.f82841a0 + m75785s0() + this.f82844d0;
            if (DrawableCompat.m27187f(this) == 0) {
                pointF.x = rect.left + fM75785s0;
            } else {
                pointF.x = rect.right - fM75785s0;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - m75692y0();
        }
        return align;
    }

    /* JADX INFO: renamed from: z2 */
    public void m75799z2(float f3) {
        if (this.f82843c0 != f3) {
            float fM75785s0 = m75785s0();
            this.f82843c0 = f3;
            float fM75785s1 = m75785s0();
            invalidateSelf();
            if (fM75785s0 != fM75785s1) {
                m75696B1();
            }
        }
    }
}
