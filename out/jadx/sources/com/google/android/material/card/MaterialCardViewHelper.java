package com.google.android.material.card;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.motion.MotionUtils;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.ripple.RippleUtils;
import com.google.android.material.shape.CornerTreatment;
import com.google.android.material.shape.CutCornerTreatment;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.RoundedCornerTreatment;
import com.google.android.material.shape.ShapeAppearanceModel;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo
class MaterialCardViewHelper {

    /* JADX INFO: renamed from: A */
    private static final Drawable f82637A;

    /* JADX INFO: renamed from: z */
    private static final double f82638z = Math.cos(Math.toRadians(45.0d));

    /* JADX INFO: renamed from: a */
    private final MaterialCardView f82639a;

    /* JADX INFO: renamed from: c */
    private final MaterialShapeDrawable f82641c;

    /* JADX INFO: renamed from: d */
    private final MaterialShapeDrawable f82642d;

    /* JADX INFO: renamed from: e */
    private int f82643e;

    /* JADX INFO: renamed from: f */
    private int f82644f;

    /* JADX INFO: renamed from: g */
    private int f82645g;

    /* JADX INFO: renamed from: h */
    private int f82646h;

    /* JADX INFO: renamed from: i */
    private Drawable f82647i;

    /* JADX INFO: renamed from: j */
    private Drawable f82648j;

    /* JADX INFO: renamed from: k */
    private ColorStateList f82649k;

    /* JADX INFO: renamed from: l */
    private ColorStateList f82650l;

    /* JADX INFO: renamed from: m */
    private ShapeAppearanceModel f82651m;

    /* JADX INFO: renamed from: n */
    private ColorStateList f82652n;

    /* JADX INFO: renamed from: o */
    private Drawable f82653o;

    /* JADX INFO: renamed from: p */
    private LayerDrawable f82654p;

    /* JADX INFO: renamed from: q */
    private MaterialShapeDrawable f82655q;

    /* JADX INFO: renamed from: r */
    private MaterialShapeDrawable f82656r;

    /* JADX INFO: renamed from: t */
    private boolean f82658t;

    /* JADX INFO: renamed from: u */
    private ValueAnimator f82659u;

    /* JADX INFO: renamed from: v */
    private final TimeInterpolator f82660v;

    /* JADX INFO: renamed from: w */
    private final int f82661w;

    /* JADX INFO: renamed from: x */
    private final int f82662x;

    /* JADX INFO: renamed from: b */
    private final Rect f82640b = new Rect();

    /* JADX INFO: renamed from: s */
    private boolean f82657s = false;

    /* JADX INFO: renamed from: y */
    private float f82663y = 0.0f;

    static {
        f82637A = Build.VERSION.SDK_INT <= 28 ? new ColorDrawable() : null;
    }

    public MaterialCardViewHelper(MaterialCardView materialCardView, AttributeSet attributeSet, int i3, int i4) {
        this.f82639a = materialCardView;
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(materialCardView.getContext(), attributeSet, i3, i4);
        this.f82641c = materialShapeDrawable;
        materialShapeDrawable.m77553P(materialCardView.getContext());
        materialShapeDrawable.m77565f0(-12303292);
        ShapeAppearanceModel.Builder builderM77615v = materialShapeDrawable.getShapeAppearanceModel().m77615v();
        TypedArray typedArrayObtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, R.styleable.f81755N0, i3, R.style.f81587c);
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.f81766O0)) {
            builderM77615v.m77642o(typedArrayObtainStyledAttributes.getDimension(R.styleable.f81766O0, 0.0f));
        }
        this.f82642d = new MaterialShapeDrawable();
        m75420Z(builderM77615v.m77641m());
        this.f82660v = MotionUtils.m77124g(materialCardView.getContext(), R.attr.f81211g0, AnimationUtils.f82171a);
        this.f82661w = MotionUtils.m77123f(materialCardView.getContext(), R.attr.f81199a0, 300);
        this.f82662x = MotionUtils.m77123f(materialCardView.getContext(), R.attr.f81197Z, 300);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: D */
    private Drawable m75379D(Drawable drawable) {
        int iCeil;
        int iCeil2;
        if (this.f82639a.getUseCompatPadding()) {
            iCeil2 = (int) Math.ceil(m75389f());
            iCeil = (int) Math.ceil(m75387e());
        } else {
            iCeil = 0;
            iCeil2 = 0;
        }
        return new InsetDrawable(drawable, iCeil, iCeil2, iCeil, iCeil2) { // from class: com.google.android.material.card.MaterialCardViewHelper.1
            @Override // android.graphics.drawable.Drawable
            public int getMinimumHeight() {
                return -1;
            }

            @Override // android.graphics.drawable.Drawable
            public int getMinimumWidth() {
                return -1;
            }

            @Override // android.graphics.drawable.InsetDrawable, android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
            public boolean getPadding(Rect rect) {
                return false;
            }
        };
    }

    /* JADX INFO: renamed from: G */
    private boolean m75380G() {
        return (this.f82645g & 80) == 80;
    }

    /* JADX INFO: renamed from: H */
    private boolean m75381H() {
        return (this.f82645g & 8388613) == 8388613;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public /* synthetic */ void m75382I(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.f82648j.setAlpha((int) (255.0f * fFloatValue));
        this.f82663y = fFloatValue;
    }

    /* JADX INFO: renamed from: c */
    private float m75384c() {
        return Math.max(Math.max(m75385d(this.f82651m.m77610q(), this.f82641c.m77549I()), m75385d(this.f82651m.m77612s(), this.f82641c.m77550J())), Math.max(m75385d(this.f82651m.m77605k(), this.f82641c.m77578t()), m75385d(this.f82651m.m77603i(), this.f82641c.m77577s())));
    }

    /* JADX INFO: renamed from: d */
    private float m75385d(CornerTreatment cornerTreatment, float f3) {
        if (cornerTreatment instanceof RoundedCornerTreatment) {
            return (float) ((1.0d - f82638z) * ((double) f3));
        }
        if (cornerTreatment instanceof CutCornerTreatment) {
            return f3 / 2.0f;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: d0 */
    private boolean m75386d0() {
        return this.f82639a.getPreventCornerOverlap() && !m75391g();
    }

    /* JADX INFO: renamed from: e */
    private float m75387e() {
        return this.f82639a.getMaxCardElevation() + (m75388e0() ? m75384c() : 0.0f);
    }

    /* JADX INFO: renamed from: e0 */
    private boolean m75388e0() {
        return this.f82639a.getPreventCornerOverlap() && m75391g() && this.f82639a.getUseCompatPadding();
    }

    /* JADX INFO: renamed from: f */
    private float m75389f() {
        return (this.f82639a.getMaxCardElevation() * 1.5f) + (m75388e0() ? m75384c() : 0.0f);
    }

    /* JADX INFO: renamed from: f0 */
    private boolean m75390f0() {
        if (this.f82639a.isClickable()) {
            return true;
        }
        View view = this.f82639a;
        while (view.isDuplicateParentStateEnabled() && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        return view.isClickable();
    }

    /* JADX INFO: renamed from: g */
    private boolean m75391g() {
        return this.f82641c.m77555S();
    }

    /* JADX INFO: renamed from: h */
    private Drawable m75392h() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        MaterialShapeDrawable materialShapeDrawableM75394j = m75394j();
        this.f82655q = materialShapeDrawableM75394j;
        materialShapeDrawableM75394j.m77560a0(this.f82649k);
        stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, this.f82655q);
        return stateListDrawable;
    }

    /* JADX INFO: renamed from: i */
    private Drawable m75393i() {
        if (!RippleUtils.f84115a) {
            return m75392h();
        }
        this.f82656r = m75394j();
        return new RippleDrawable(this.f82649k, null, this.f82656r);
    }

    /* JADX INFO: renamed from: j */
    private MaterialShapeDrawable m75394j() {
        return new MaterialShapeDrawable(this.f82651m);
    }

    /* JADX INFO: renamed from: j0 */
    private void m75395j0(Drawable drawable) {
        if (Build.VERSION.SDK_INT < 23 || !(this.f82639a.getForeground() instanceof InsetDrawable)) {
            this.f82639a.setForeground(m75379D(drawable));
        } else {
            ((InsetDrawable) this.f82639a.getForeground()).setDrawable(drawable);
        }
    }

    /* JADX INFO: renamed from: l0 */
    private void m75396l0() {
        Drawable drawable;
        if (RippleUtils.f84115a && (drawable = this.f82653o) != null) {
            ((RippleDrawable) drawable).setColor(this.f82649k);
            return;
        }
        MaterialShapeDrawable materialShapeDrawable = this.f82655q;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.m77560a0(this.f82649k);
        }
    }

    /* JADX INFO: renamed from: t */
    private Drawable m75397t() {
        if (this.f82653o == null) {
            this.f82653o = m75393i();
        }
        if (this.f82654p == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.f82653o, this.f82642d, this.f82648j});
            this.f82654p = layerDrawable;
            layerDrawable.setId(2, R.id.f81410P);
        }
        return this.f82654p;
    }

    /* JADX INFO: renamed from: v */
    private float m75398v() {
        if (this.f82639a.getPreventCornerOverlap() && this.f82639a.getUseCompatPadding()) {
            return (float) ((1.0d - f82638z) * ((double) this.f82639a.getCardViewRadius()));
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: A */
    ColorStateList m75399A() {
        return this.f82652n;
    }

    /* JADX INFO: renamed from: B */
    int m75400B() {
        return this.f82646h;
    }

    /* JADX INFO: renamed from: C */
    Rect m75401C() {
        return this.f82640b;
    }

    /* JADX INFO: renamed from: E */
    boolean m75402E() {
        return this.f82657s;
    }

    /* JADX INFO: renamed from: F */
    boolean m75403F() {
        return this.f82658t;
    }

    /* JADX INFO: renamed from: J */
    void m75404J(TypedArray typedArray) {
        ColorStateList colorStateListM77339a = MaterialResources.m77339a(this.f82639a.getContext(), typedArray, R.styleable.f82099t4);
        this.f82652n = colorStateListM77339a;
        if (colorStateListM77339a == null) {
            this.f82652n = ColorStateList.valueOf(-1);
        }
        this.f82646h = typedArray.getDimensionPixelSize(R.styleable.f82110u4, 0);
        boolean z2 = typedArray.getBoolean(R.styleable.f82011l4, false);
        this.f82658t = z2;
        this.f82639a.setLongClickable(z2);
        this.f82650l = MaterialResources.m77339a(this.f82639a.getContext(), typedArray, R.styleable.f82077r4);
        m75412R(MaterialResources.m77343e(this.f82639a.getContext(), typedArray, R.styleable.f82033n4));
        m75415U(typedArray.getDimensionPixelSize(R.styleable.f82066q4, 0));
        m75414T(typedArray.getDimensionPixelSize(R.styleable.f82055p4, 0));
        this.f82645g = typedArray.getInteger(R.styleable.f82044o4, 8388661);
        ColorStateList colorStateListM77339a2 = MaterialResources.m77339a(this.f82639a.getContext(), typedArray, R.styleable.f82088s4);
        this.f82649k = colorStateListM77339a2;
        if (colorStateListM77339a2 == null) {
            this.f82649k = ColorStateList.valueOf(MaterialColors.m75901d(this.f82639a, R.attr.f81218k));
        }
        m75408N(MaterialResources.m77339a(this.f82639a.getContext(), typedArray, R.styleable.f82022m4));
        m75396l0();
        m75427i0();
        m75432m0();
        this.f82639a.setBackgroundInternal(m75379D(this.f82641c));
        Drawable drawableM75397t = m75390f0() ? m75397t() : this.f82642d;
        this.f82647i = drawableM75397t;
        this.f82639a.setForeground(m75379D(drawableM75397t));
    }

    /* JADX INFO: renamed from: K */
    void m75405K(int i3, int i4) {
        int iCeil;
        int iCeil2;
        int i5;
        int i6;
        if (this.f82654p != null) {
            if (this.f82639a.getUseCompatPadding()) {
                iCeil = (int) Math.ceil(m75389f() * 2.0f);
                iCeil2 = (int) Math.ceil(m75387e() * 2.0f);
            } else {
                iCeil = 0;
                iCeil2 = 0;
            }
            int i7 = m75381H() ? ((i3 - this.f82643e) - this.f82644f) - iCeil2 : this.f82643e;
            int i8 = m75380G() ? this.f82643e : ((i4 - this.f82643e) - this.f82644f) - iCeil;
            int i9 = m75381H() ? this.f82643e : ((i3 - this.f82643e) - this.f82644f) - iCeil2;
            int i10 = m75380G() ? ((i4 - this.f82643e) - this.f82644f) - iCeil : this.f82643e;
            if (ViewCompat.m27870F(this.f82639a) == 1) {
                i6 = i9;
                i5 = i7;
            } else {
                i5 = i9;
                i6 = i7;
            }
            this.f82654p.setLayerInset(2, i6, i10, i5, i8);
        }
    }

    /* JADX INFO: renamed from: L */
    void m75406L(boolean z2) {
        this.f82657s = z2;
    }

    /* JADX INFO: renamed from: M */
    void m75407M(ColorStateList colorStateList) {
        this.f82641c.m77560a0(colorStateList);
    }

    /* JADX INFO: renamed from: N */
    void m75408N(ColorStateList colorStateList) {
        MaterialShapeDrawable materialShapeDrawable = this.f82642d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        materialShapeDrawable.m77560a0(colorStateList);
    }

    /* JADX INFO: renamed from: O */
    void m75409O(boolean z2) {
        this.f82658t = z2;
    }

    /* JADX INFO: renamed from: P */
    public void m75410P(boolean z2) {
        m75411Q(z2, false);
    }

    /* JADX INFO: renamed from: Q */
    public void m75411Q(boolean z2, boolean z3) {
        Drawable drawable = this.f82648j;
        if (drawable != null) {
            if (z3) {
                m75422b(z2);
            } else {
                drawable.setAlpha(z2 ? 255 : 0);
                this.f82663y = z2 ? 1.0f : 0.0f;
            }
        }
    }

    /* JADX INFO: renamed from: R */
    void m75412R(Drawable drawable) {
        if (drawable != null) {
            Drawable drawableMutate = DrawableCompat.m27199r(drawable).mutate();
            this.f82648j = drawableMutate;
            DrawableCompat.m27196o(drawableMutate, this.f82650l);
            m75410P(this.f82639a.isChecked());
        } else {
            this.f82648j = f82637A;
        }
        LayerDrawable layerDrawable = this.f82654p;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(R.id.f81410P, this.f82648j);
        }
    }

    /* JADX INFO: renamed from: S */
    void m75413S(int i3) {
        this.f82645g = i3;
        m75405K(this.f82639a.getMeasuredWidth(), this.f82639a.getMeasuredHeight());
    }

    /* JADX INFO: renamed from: T */
    void m75414T(int i3) {
        this.f82643e = i3;
    }

    /* JADX INFO: renamed from: U */
    void m75415U(int i3) {
        this.f82644f = i3;
    }

    /* JADX INFO: renamed from: V */
    void m75416V(ColorStateList colorStateList) {
        this.f82650l = colorStateList;
        Drawable drawable = this.f82648j;
        if (drawable != null) {
            DrawableCompat.m27196o(drawable, colorStateList);
        }
    }

    /* JADX INFO: renamed from: W */
    void m75417W(float f3) {
        m75420Z(this.f82651m.m77616w(f3));
        this.f82647i.invalidateSelf();
        if (m75388e0() || m75386d0()) {
            m75426h0();
        }
        if (m75388e0()) {
            m75429k0();
        }
    }

    /* JADX INFO: renamed from: X */
    void m75418X(float f3) {
        this.f82641c.m77561b0(f3);
        MaterialShapeDrawable materialShapeDrawable = this.f82642d;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.m77561b0(f3);
        }
        MaterialShapeDrawable materialShapeDrawable2 = this.f82656r;
        if (materialShapeDrawable2 != null) {
            materialShapeDrawable2.m77561b0(f3);
        }
    }

    /* JADX INFO: renamed from: Y */
    void m75419Y(ColorStateList colorStateList) {
        this.f82649k = colorStateList;
        m75396l0();
    }

    /* JADX INFO: renamed from: Z */
    void m75420Z(ShapeAppearanceModel shapeAppearanceModel) {
        this.f82651m = shapeAppearanceModel;
        this.f82641c.setShapeAppearanceModel(shapeAppearanceModel);
        MaterialShapeDrawable materialShapeDrawable = this.f82641c;
        materialShapeDrawable.m77564e0(!materialShapeDrawable.m77555S());
        MaterialShapeDrawable materialShapeDrawable2 = this.f82642d;
        if (materialShapeDrawable2 != null) {
            materialShapeDrawable2.setShapeAppearanceModel(shapeAppearanceModel);
        }
        MaterialShapeDrawable materialShapeDrawable3 = this.f82656r;
        if (materialShapeDrawable3 != null) {
            materialShapeDrawable3.setShapeAppearanceModel(shapeAppearanceModel);
        }
        MaterialShapeDrawable materialShapeDrawable4 = this.f82655q;
        if (materialShapeDrawable4 != null) {
            materialShapeDrawable4.setShapeAppearanceModel(shapeAppearanceModel);
        }
    }

    /* JADX INFO: renamed from: a0 */
    void m75421a0(ColorStateList colorStateList) {
        if (this.f82652n == colorStateList) {
            return;
        }
        this.f82652n = colorStateList;
        m75432m0();
    }

    /* JADX INFO: renamed from: b */
    public void m75422b(boolean z2) {
        float f3 = z2 ? 1.0f : 0.0f;
        float f4 = z2 ? 1.0f - this.f82663y : this.f82663y;
        ValueAnimator valueAnimator = this.f82659u;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f82659u = null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f82663y, f3);
        this.f82659u = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.card.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                this.f82665a.m75382I(valueAnimator2);
            }
        });
        this.f82659u.setInterpolator(this.f82660v);
        this.f82659u.setDuration((long) ((z2 ? this.f82661w : this.f82662x) * f4));
        this.f82659u.start();
    }

    /* JADX INFO: renamed from: b0 */
    void m75423b0(int i3) {
        if (i3 == this.f82646h) {
            return;
        }
        this.f82646h = i3;
        m75432m0();
    }

    /* JADX INFO: renamed from: c0 */
    void m75424c0(int i3, int i4, int i5, int i6) {
        this.f82640b.set(i3, i4, i5, i6);
        m75426h0();
    }

    /* JADX INFO: renamed from: g0 */
    void m75425g0() {
        Drawable drawable = this.f82647i;
        Drawable drawableM75397t = m75390f0() ? m75397t() : this.f82642d;
        this.f82647i = drawableM75397t;
        if (drawable != drawableM75397t) {
            m75395j0(drawableM75397t);
        }
    }

    /* JADX INFO: renamed from: h0 */
    void m75426h0() {
        int iM75384c = (int) (((m75386d0() || m75388e0()) ? m75384c() : 0.0f) - m75398v());
        MaterialCardView materialCardView = this.f82639a;
        Rect rect = this.f82640b;
        materialCardView.m75377m(rect.left + iM75384c, rect.top + iM75384c, rect.right + iM75384c, rect.bottom + iM75384c);
    }

    /* JADX INFO: renamed from: i0 */
    void m75427i0() {
        this.f82641c.m77559Z(this.f82639a.getCardElevation());
    }

    /* JADX INFO: renamed from: k */
    void m75428k() {
        Drawable drawable = this.f82653o;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            int i3 = bounds.bottom;
            this.f82653o.setBounds(bounds.left, bounds.top, bounds.right, i3 - 1);
            this.f82653o.setBounds(bounds.left, bounds.top, bounds.right, i3);
        }
    }

    /* JADX INFO: renamed from: k0 */
    void m75429k0() {
        if (!m75402E()) {
            this.f82639a.setBackgroundInternal(m75379D(this.f82641c));
        }
        this.f82639a.setForeground(m75379D(this.f82647i));
    }

    /* JADX INFO: renamed from: l */
    MaterialShapeDrawable m75430l() {
        return this.f82641c;
    }

    /* JADX INFO: renamed from: m */
    ColorStateList m75431m() {
        return this.f82641c.m77581x();
    }

    /* JADX INFO: renamed from: m0 */
    void m75432m0() {
        this.f82642d.m77571k0(this.f82646h, this.f82652n);
    }

    /* JADX INFO: renamed from: n */
    ColorStateList m75433n() {
        return this.f82642d.m77581x();
    }

    /* JADX INFO: renamed from: o */
    Drawable m75434o() {
        return this.f82648j;
    }

    /* JADX INFO: renamed from: p */
    int m75435p() {
        return this.f82645g;
    }

    /* JADX INFO: renamed from: q */
    int m75436q() {
        return this.f82643e;
    }

    /* JADX INFO: renamed from: r */
    int m75437r() {
        return this.f82644f;
    }

    /* JADX INFO: renamed from: s */
    ColorStateList m75438s() {
        return this.f82650l;
    }

    /* JADX INFO: renamed from: u */
    float m75439u() {
        return this.f82641c.m77549I();
    }

    /* JADX INFO: renamed from: w */
    float m75440w() {
        return this.f82641c.m77582y();
    }

    /* JADX INFO: renamed from: x */
    ColorStateList m75441x() {
        return this.f82649k;
    }

    /* JADX INFO: renamed from: y */
    ShapeAppearanceModel m75442y() {
        return this.f82651m;
    }

    /* JADX INFO: renamed from: z */
    int m75443z() {
        ColorStateList colorStateList = this.f82652n;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }
}
