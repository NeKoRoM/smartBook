package com.google.android.material.button;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.ripple.RippleDrawableCompat;
import com.google.android.material.ripple.RippleUtils;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.Shapeable;

/* JADX INFO: loaded from: classes14.dex */
@RestrictTo
class MaterialButtonHelper {

    /* JADX INFO: renamed from: u */
    private static final boolean f82587u;

    /* JADX INFO: renamed from: v */
    private static final boolean f82588v;

    /* JADX INFO: renamed from: a */
    private final MaterialButton f82589a;

    /* JADX INFO: renamed from: b */
    private ShapeAppearanceModel f82590b;

    /* JADX INFO: renamed from: c */
    private int f82591c;

    /* JADX INFO: renamed from: d */
    private int f82592d;

    /* JADX INFO: renamed from: e */
    private int f82593e;

    /* JADX INFO: renamed from: f */
    private int f82594f;

    /* JADX INFO: renamed from: g */
    private int f82595g;

    /* JADX INFO: renamed from: h */
    private int f82596h;

    /* JADX INFO: renamed from: i */
    private PorterDuff.Mode f82597i;

    /* JADX INFO: renamed from: j */
    private ColorStateList f82598j;

    /* JADX INFO: renamed from: k */
    private ColorStateList f82599k;

    /* JADX INFO: renamed from: l */
    private ColorStateList f82600l;

    /* JADX INFO: renamed from: m */
    private Drawable f82601m;

    /* JADX INFO: renamed from: q */
    private boolean f82605q;

    /* JADX INFO: renamed from: s */
    private LayerDrawable f82607s;

    /* JADX INFO: renamed from: t */
    private int f82608t;

    /* JADX INFO: renamed from: n */
    private boolean f82602n = false;

    /* JADX INFO: renamed from: o */
    private boolean f82603o = false;

    /* JADX INFO: renamed from: p */
    private boolean f82604p = false;

    /* JADX INFO: renamed from: r */
    private boolean f82606r = true;

    static {
        int i3 = Build.VERSION.SDK_INT;
        f82587u = true;
        f82588v = i3 <= 22;
    }

    MaterialButtonHelper(MaterialButton materialButton, ShapeAppearanceModel shapeAppearanceModel) {
        this.f82589a = materialButton;
        this.f82590b = shapeAppearanceModel;
    }

    /* JADX INFO: renamed from: G */
    private void m75301G(int i3, int i4) {
        int iM27880K = ViewCompat.m27880K(this.f82589a);
        int paddingTop = this.f82589a.getPaddingTop();
        int iM27878J = ViewCompat.m27878J(this.f82589a);
        int paddingBottom = this.f82589a.getPaddingBottom();
        int i5 = this.f82593e;
        int i6 = this.f82594f;
        this.f82594f = i4;
        this.f82593e = i3;
        if (!this.f82603o) {
            m75302H();
        }
        ViewCompat.m27889O0(this.f82589a, iM27880K, (paddingTop + i3) - i5, iM27878J, (paddingBottom + i4) - i6);
    }

    /* JADX INFO: renamed from: H */
    private void m75302H() {
        this.f82589a.setInternalBackground(m75306a());
        MaterialShapeDrawable materialShapeDrawableM75320f = m75320f();
        if (materialShapeDrawableM75320f != null) {
            materialShapeDrawableM75320f.m77559Z(this.f82608t);
            materialShapeDrawableM75320f.setState(this.f82589a.getDrawableState());
        }
    }

    /* JADX INFO: renamed from: I */
    private void m75303I(ShapeAppearanceModel shapeAppearanceModel) {
        if (f82588v && !this.f82603o) {
            int iM27880K = ViewCompat.m27880K(this.f82589a);
            int paddingTop = this.f82589a.getPaddingTop();
            int iM27878J = ViewCompat.m27878J(this.f82589a);
            int paddingBottom = this.f82589a.getPaddingBottom();
            m75302H();
            ViewCompat.m27889O0(this.f82589a, iM27880K, paddingTop, iM27878J, paddingBottom);
            return;
        }
        if (m75320f() != null) {
            m75320f().setShapeAppearanceModel(shapeAppearanceModel);
        }
        if (m75308n() != null) {
            m75308n().setShapeAppearanceModel(shapeAppearanceModel);
        }
        if (m75319e() != null) {
            m75319e().setShapeAppearanceModel(shapeAppearanceModel);
        }
    }

    /* JADX INFO: renamed from: K */
    private void m75304K() {
        MaterialShapeDrawable materialShapeDrawableM75320f = m75320f();
        MaterialShapeDrawable materialShapeDrawableM75308n = m75308n();
        if (materialShapeDrawableM75320f != null) {
            materialShapeDrawableM75320f.m77571k0(this.f82596h, this.f82599k);
            if (materialShapeDrawableM75308n != null) {
                materialShapeDrawableM75308n.m77570j0(this.f82596h, this.f82602n ? MaterialColors.m75901d(this.f82589a, R.attr.f81238u) : 0);
            }
        }
    }

    /* JADX INFO: renamed from: L */
    private InsetDrawable m75305L(Drawable drawable) {
        return new InsetDrawable(drawable, this.f82591c, this.f82593e, this.f82592d, this.f82594f);
    }

    /* JADX INFO: renamed from: a */
    private Drawable m75306a() {
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(this.f82590b);
        materialShapeDrawable.m77553P(this.f82589a.getContext());
        DrawableCompat.m27196o(materialShapeDrawable, this.f82598j);
        PorterDuff.Mode mode = this.f82597i;
        if (mode != null) {
            DrawableCompat.m27197p(materialShapeDrawable, mode);
        }
        materialShapeDrawable.m77571k0(this.f82596h, this.f82599k);
        MaterialShapeDrawable materialShapeDrawable2 = new MaterialShapeDrawable(this.f82590b);
        materialShapeDrawable2.setTint(0);
        materialShapeDrawable2.m77570j0(this.f82596h, this.f82602n ? MaterialColors.m75901d(this.f82589a, R.attr.f81238u) : 0);
        if (f82587u) {
            MaterialShapeDrawable materialShapeDrawable3 = new MaterialShapeDrawable(this.f82590b);
            this.f82601m = materialShapeDrawable3;
            DrawableCompat.m27195n(materialShapeDrawable3, -1);
            RippleDrawable rippleDrawable = new RippleDrawable(RippleUtils.m77377e(this.f82600l), m75305L(new LayerDrawable(new Drawable[]{materialShapeDrawable2, materialShapeDrawable})), this.f82601m);
            this.f82607s = rippleDrawable;
            return rippleDrawable;
        }
        RippleDrawableCompat rippleDrawableCompat = new RippleDrawableCompat(this.f82590b);
        this.f82601m = rippleDrawableCompat;
        DrawableCompat.m27196o(rippleDrawableCompat, RippleUtils.m77377e(this.f82600l));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{materialShapeDrawable2, materialShapeDrawable, this.f82601m});
        this.f82607s = layerDrawable;
        return m75305L(layerDrawable);
    }

    /* JADX INFO: renamed from: g */
    private MaterialShapeDrawable m75307g(boolean z2) {
        LayerDrawable layerDrawable = this.f82607s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return f82587u ? (MaterialShapeDrawable) ((LayerDrawable) ((InsetDrawable) this.f82607s.getDrawable(0)).getDrawable()).getDrawable(!z2 ? 1 : 0) : (MaterialShapeDrawable) this.f82607s.getDrawable(!z2 ? 1 : 0);
    }

    /* JADX INFO: renamed from: n */
    private MaterialShapeDrawable m75308n() {
        return m75307g(true);
    }

    /* JADX INFO: renamed from: A */
    void m75309A(boolean z2) {
        this.f82602n = z2;
        m75304K();
    }

    /* JADX INFO: renamed from: B */
    void m75310B(ColorStateList colorStateList) {
        if (this.f82599k != colorStateList) {
            this.f82599k = colorStateList;
            m75304K();
        }
    }

    /* JADX INFO: renamed from: C */
    void m75311C(int i3) {
        if (this.f82596h != i3) {
            this.f82596h = i3;
            m75304K();
        }
    }

    /* JADX INFO: renamed from: D */
    void m75312D(ColorStateList colorStateList) {
        if (this.f82598j != colorStateList) {
            this.f82598j = colorStateList;
            if (m75320f() != null) {
                DrawableCompat.m27196o(m75320f(), this.f82598j);
            }
        }
    }

    /* JADX INFO: renamed from: E */
    void m75313E(PorterDuff.Mode mode) {
        if (this.f82597i != mode) {
            this.f82597i = mode;
            if (m75320f() == null || this.f82597i == null) {
                return;
            }
            DrawableCompat.m27197p(m75320f(), this.f82597i);
        }
    }

    /* JADX INFO: renamed from: F */
    void m75314F(boolean z2) {
        this.f82606r = z2;
    }

    /* JADX INFO: renamed from: J */
    void m75315J(int i3, int i4) {
        Drawable drawable = this.f82601m;
        if (drawable != null) {
            drawable.setBounds(this.f82591c, this.f82593e, i4 - this.f82592d, i3 - this.f82594f);
        }
    }

    /* JADX INFO: renamed from: b */
    int m75316b() {
        return this.f82595g;
    }

    /* JADX INFO: renamed from: c */
    public int m75317c() {
        return this.f82594f;
    }

    /* JADX INFO: renamed from: d */
    public int m75318d() {
        return this.f82593e;
    }

    /* JADX INFO: renamed from: e */
    public Shapeable m75319e() {
        LayerDrawable layerDrawable = this.f82607s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.f82607s.getNumberOfLayers() > 2 ? (Shapeable) this.f82607s.getDrawable(2) : (Shapeable) this.f82607s.getDrawable(1);
    }

    /* JADX INFO: renamed from: f */
    MaterialShapeDrawable m75320f() {
        return m75307g(false);
    }

    /* JADX INFO: renamed from: h */
    ColorStateList m75321h() {
        return this.f82600l;
    }

    /* JADX INFO: renamed from: i */
    ShapeAppearanceModel m75322i() {
        return this.f82590b;
    }

    /* JADX INFO: renamed from: j */
    ColorStateList m75323j() {
        return this.f82599k;
    }

    /* JADX INFO: renamed from: k */
    int m75324k() {
        return this.f82596h;
    }

    /* JADX INFO: renamed from: l */
    ColorStateList m75325l() {
        return this.f82598j;
    }

    /* JADX INFO: renamed from: m */
    PorterDuff.Mode m75326m() {
        return this.f82597i;
    }

    /* JADX INFO: renamed from: o */
    boolean m75327o() {
        return this.f82603o;
    }

    /* JADX INFO: renamed from: p */
    boolean m75328p() {
        return this.f82605q;
    }

    /* JADX INFO: renamed from: q */
    boolean m75329q() {
        return this.f82606r;
    }

    /* JADX INFO: renamed from: r */
    void m75330r(TypedArray typedArray) {
        this.f82591c = typedArray.getDimensionPixelOffset(R.styleable.f82076r3, 0);
        this.f82592d = typedArray.getDimensionPixelOffset(R.styleable.f82087s3, 0);
        this.f82593e = typedArray.getDimensionPixelOffset(R.styleable.f82098t3, 0);
        this.f82594f = typedArray.getDimensionPixelOffset(R.styleable.f82109u3, 0);
        if (typedArray.hasValue(R.styleable.f82153y3)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(R.styleable.f82153y3, -1);
            this.f82595g = dimensionPixelSize;
            m75338z(this.f82590b.m77616w(dimensionPixelSize));
            this.f82604p = true;
        }
        this.f82596h = typedArray.getDimensionPixelSize(R.styleable.f81703I3, 0);
        this.f82597i = ViewUtils.m77052q(typedArray.getInt(R.styleable.f82142x3, -1), PorterDuff.Mode.SRC_IN);
        this.f82598j = MaterialResources.m77339a(this.f82589a.getContext(), typedArray, R.styleable.f82131w3);
        this.f82599k = MaterialResources.m77339a(this.f82589a.getContext(), typedArray, R.styleable.f81692H3);
        this.f82600l = MaterialResources.m77339a(this.f82589a.getContext(), typedArray, R.styleable.f81681G3);
        this.f82605q = typedArray.getBoolean(R.styleable.f82120v3, false);
        this.f82608t = typedArray.getDimensionPixelSize(R.styleable.f82164z3, 0);
        this.f82606r = typedArray.getBoolean(R.styleable.f81714J3, true);
        int iM27880K = ViewCompat.m27880K(this.f82589a);
        int paddingTop = this.f82589a.getPaddingTop();
        int iM27878J = ViewCompat.m27878J(this.f82589a);
        int paddingBottom = this.f82589a.getPaddingBottom();
        if (typedArray.hasValue(R.styleable.f82065q3)) {
            m75332t();
        } else {
            m75302H();
        }
        ViewCompat.m27889O0(this.f82589a, iM27880K + this.f82591c, paddingTop + this.f82593e, iM27878J + this.f82592d, paddingBottom + this.f82594f);
    }

    /* JADX INFO: renamed from: s */
    void m75331s(int i3) {
        if (m75320f() != null) {
            m75320f().setTint(i3);
        }
    }

    /* JADX INFO: renamed from: t */
    void m75332t() {
        this.f82603o = true;
        this.f82589a.setSupportBackgroundTintList(this.f82598j);
        this.f82589a.setSupportBackgroundTintMode(this.f82597i);
    }

    /* JADX INFO: renamed from: u */
    void m75333u(boolean z2) {
        this.f82605q = z2;
    }

    /* JADX INFO: renamed from: v */
    void m75334v(int i3) {
        if (this.f82604p && this.f82595g == i3) {
            return;
        }
        this.f82595g = i3;
        this.f82604p = true;
        m75338z(this.f82590b.m77616w(i3));
    }

    /* JADX INFO: renamed from: w */
    public void m75335w(int i3) {
        m75301G(this.f82593e, i3);
    }

    /* JADX INFO: renamed from: x */
    public void m75336x(int i3) {
        m75301G(i3, this.f82594f);
    }

    /* JADX INFO: renamed from: y */
    void m75337y(ColorStateList colorStateList) {
        if (this.f82600l != colorStateList) {
            this.f82600l = colorStateList;
            boolean z2 = f82587u;
            if (z2 && (this.f82589a.getBackground() instanceof RippleDrawable)) {
                ((RippleDrawable) this.f82589a.getBackground()).setColor(RippleUtils.m77377e(colorStateList));
            } else {
                if (z2 || !(this.f82589a.getBackground() instanceof RippleDrawableCompat)) {
                    return;
                }
                ((RippleDrawableCompat) this.f82589a.getBackground()).setTintList(RippleUtils.m77377e(colorStateList));
            }
        }
    }

    /* JADX INFO: renamed from: z */
    void m75338z(ShapeAppearanceModel shapeAppearanceModel) {
        this.f82590b = shapeAppearanceModel;
        m75303I(shapeAppearanceModel);
    }
}
