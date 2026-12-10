package com.google.android.material.badge;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.OptIn;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.internal.TextDrawableHelper;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.resources.TextAppearance;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;

/* JADX INFO: loaded from: classes3.dex */
@OptIn
public class BadgeDrawable extends Drawable implements TextDrawableHelper.TextDrawableDelegate {

    /* JADX INFO: renamed from: p */
    private static final int f82293p = R.style.f81563B;

    /* JADX INFO: renamed from: q */
    private static final int f82294q = R.attr.f81204d;

    /* JADX INFO: renamed from: b */
    private final WeakReference f82295b;

    /* JADX INFO: renamed from: c */
    private final MaterialShapeDrawable f82296c;

    /* JADX INFO: renamed from: d */
    private final TextDrawableHelper f82297d;

    /* JADX INFO: renamed from: f */
    private final Rect f82298f;

    /* JADX INFO: renamed from: g */
    private final BadgeState f82299g;

    /* JADX INFO: renamed from: h */
    private float f82300h;

    /* JADX INFO: renamed from: i */
    private float f82301i;

    /* JADX INFO: renamed from: j */
    private int f82302j;

    /* JADX INFO: renamed from: k */
    private float f82303k;

    /* JADX INFO: renamed from: l */
    private float f82304l;

    /* JADX INFO: renamed from: m */
    private float f82305m;

    /* JADX INFO: renamed from: n */
    private WeakReference f82306n;

    /* JADX INFO: renamed from: o */
    private WeakReference f82307o;

    /* JADX INFO: loaded from: classes14.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface BadgeGravity {
    }

    private BadgeDrawable(Context context, int i3, int i4, int i5, BadgeState.State state) {
        this.f82295b = new WeakReference(context);
        ThemeEnforcement.m77012c(context);
        this.f82298f = new Rect();
        TextDrawableHelper textDrawableHelper = new TextDrawableHelper(this);
        this.f82297d = textDrawableHelper;
        textDrawableHelper.m77002g().setTextAlign(Paint.Align.CENTER);
        BadgeState badgeState = new BadgeState(context, i3, i4, i5, state);
        this.f82299g = badgeState;
        this.f82296c = new MaterialShapeDrawable(ShapeAppearanceModel.m77595b(context, m74895A() ? badgeState.m74965m() : badgeState.m74961i(), m74895A() ? badgeState.m74964l() : badgeState.m74960h()).m77641m());
        m74906N();
    }

    /* JADX INFO: renamed from: A */
    private boolean m74895A() {
        return m74929C() || m74928B();
    }

    /* JADX INFO: renamed from: D */
    private boolean m74896D() {
        FrameLayout frameLayoutM74935j = m74935j();
        return frameLayoutM74935j != null && frameLayoutM74935j.getId() == R.id.f81403I;
    }

    /* JADX INFO: renamed from: E */
    private void m74897E() {
        this.f82297d.m77002g().setAlpha(getAlpha());
        invalidateSelf();
    }

    /* JADX INFO: renamed from: F */
    private void m74898F() {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(this.f82299g.m74957e());
        if (this.f82296c.m77581x() != colorStateListValueOf) {
            this.f82296c.m77560a0(colorStateListValueOf);
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: G */
    private void m74899G() {
        this.f82297d.m77006l(true);
        m74901I();
        m74909T();
        invalidateSelf();
    }

    /* JADX INFO: renamed from: H */
    private void m74900H() {
        WeakReference weakReference = this.f82306n;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        View view = (View) this.f82306n.get();
        WeakReference weakReference2 = this.f82307o;
        m74932S(view, weakReference2 != null ? (FrameLayout) weakReference2.get() : null);
    }

    /* JADX INFO: renamed from: I */
    private void m74901I() {
        Context context = (Context) this.f82295b.get();
        if (context == null) {
            return;
        }
        this.f82296c.setShapeAppearanceModel(ShapeAppearanceModel.m77595b(context, m74895A() ? this.f82299g.m74965m() : this.f82299g.m74961i(), m74895A() ? this.f82299g.m74964l() : this.f82299g.m74960h()).m77641m());
        invalidateSelf();
    }

    /* JADX INFO: renamed from: J */
    private void m74902J() {
        TextAppearance textAppearance;
        Context context = (Context) this.f82295b.get();
        if (context == null || this.f82297d.m77000e() == (textAppearance = new TextAppearance(context, this.f82299g.m74944A()))) {
            return;
        }
        this.f82297d.m77005k(textAppearance, context);
        m74903K();
        m74909T();
        invalidateSelf();
    }

    /* JADX INFO: renamed from: K */
    private void m74903K() {
        this.f82297d.m77002g().setColor(this.f82299g.m74962j());
        invalidateSelf();
    }

    /* JADX INFO: renamed from: L */
    private void m74904L() {
        m74910U();
        this.f82297d.m77006l(true);
        m74909T();
        invalidateSelf();
    }

    /* JADX INFO: renamed from: M */
    private void m74905M() {
        boolean zM74950G = this.f82299g.m74950G();
        setVisible(zM74950G, false);
        if (!BadgeUtils.f82352a || m74935j() == null || zM74950G) {
            return;
        }
        ((ViewGroup) m74935j().getParent()).invalidate();
    }

    /* JADX INFO: renamed from: N */
    private void m74906N() {
        m74901I();
        m74902J();
        m74904L();
        m74899G();
        m74897E();
        m74898F();
        m74903K();
        m74900H();
        m74909T();
        m74905M();
    }

    /* JADX INFO: renamed from: Q */
    private void m74907Q(final View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup == null || viewGroup.getId() != R.id.f81403I) {
            WeakReference weakReference = this.f82307o;
            if (weakReference == null || weakReference.get() != viewGroup) {
                m74908R(view);
                final FrameLayout frameLayout = new FrameLayout(view.getContext());
                frameLayout.setId(R.id.f81403I);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                frameLayout.setLayoutParams(view.getLayoutParams());
                frameLayout.setMinimumWidth(view.getWidth());
                frameLayout.setMinimumHeight(view.getHeight());
                int iIndexOfChild = viewGroup.indexOfChild(view);
                viewGroup.removeViewAt(iIndexOfChild);
                view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                frameLayout.addView(view);
                viewGroup.addView(frameLayout, iIndexOfChild);
                this.f82307o = new WeakReference(frameLayout);
                frameLayout.post(new Runnable() { // from class: com.google.android.material.badge.BadgeDrawable.1
                    @Override // java.lang.Runnable
                    public void run() {
                        BadgeDrawable.this.m74932S(view, frameLayout);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: R */
    private static void m74908R(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
    }

    /* JADX INFO: renamed from: T */
    private void m74909T() {
        Context context = (Context) this.f82295b.get();
        WeakReference weakReference = this.f82306n;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        rect.set(this.f82298f);
        Rect rect2 = new Rect();
        view.getDrawingRect(rect2);
        WeakReference weakReference2 = this.f82307o;
        ViewGroup viewGroup = weakReference2 != null ? (ViewGroup) weakReference2.get() : null;
        if (viewGroup != null || BadgeUtils.f82352a) {
            if (viewGroup == null) {
                viewGroup = (ViewGroup) view.getParent();
            }
            viewGroup.offsetDescendantRectToMyCoords(view, rect2);
        }
        m74912c(rect2, view);
        BadgeUtils.m75049i(this.f82298f, this.f82300h, this.f82301i, this.f82304l, this.f82305m);
        float f3 = this.f82303k;
        if (f3 != -1.0f) {
            this.f82296c.m77557X(f3);
        }
        if (rect.equals(this.f82298f)) {
            return;
        }
        this.f82296c.setBounds(this.f82298f);
    }

    /* JADX INFO: renamed from: U */
    private void m74910U() {
        if (m74937n() != -2) {
            this.f82302j = ((int) Math.pow(10.0d, ((double) m74937n()) - 1.0d)) - 1;
        } else {
            this.f82302j = m74938o();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m74911b(View view) {
        float y2;
        float x2;
        View viewM74935j = m74935j();
        if (viewM74935j == null) {
            if (!(view.getParent() instanceof View)) {
                return;
            }
            float y3 = view.getY();
            x2 = view.getX();
            viewM74935j = (View) view.getParent();
            y2 = y3;
        } else if (!m74896D()) {
            y2 = 0.0f;
            x2 = 0.0f;
        } else {
            if (!(viewM74935j.getParent() instanceof View)) {
                return;
            }
            y2 = viewM74935j.getY();
            x2 = viewM74935j.getX();
            viewM74935j = (View) viewM74935j.getParent();
        }
        float fM74925x = m74925x(viewM74935j, y2);
        float fM74919m = m74919m(viewM74935j, x2);
        float fM74917h = m74917h(viewM74935j, y2);
        float fM74922s = m74922s(viewM74935j, x2);
        if (fM74925x < 0.0f) {
            this.f82301i += Math.abs(fM74925x);
        }
        if (fM74919m < 0.0f) {
            this.f82300h += Math.abs(fM74919m);
        }
        if (fM74917h > 0.0f) {
            this.f82301i -= Math.abs(fM74917h);
        }
        if (fM74922s > 0.0f) {
            this.f82300h -= Math.abs(fM74922s);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m74912c(Rect rect, View view) {
        float f3 = m74895A() ? this.f82299g.f82314d : this.f82299g.f82313c;
        this.f82303k = f3;
        if (f3 != -1.0f) {
            this.f82304l = f3;
            this.f82305m = f3;
        } else {
            this.f82304l = Math.round((m74895A() ? this.f82299g.f82317g : this.f82299g.f82315e) / 2.0f);
            this.f82305m = Math.round((m74895A() ? this.f82299g.f82318h : this.f82299g.f82316f) / 2.0f);
        }
        if (m74895A()) {
            String strM74916g = m74916g();
            this.f82304l = Math.max(this.f82304l, (this.f82297d.m77003h(strM74916g) / 2.0f) + this.f82299g.m74959g());
            float fMax = Math.max(this.f82305m, (this.f82297d.m77001f(strM74916g) / 2.0f) + this.f82299g.m74963k());
            this.f82305m = fMax;
            this.f82304l = Math.max(this.f82304l, fMax);
        }
        int iM74927z = m74927z();
        int iM74958f = this.f82299g.m74958f();
        if (iM74958f == 8388691 || iM74958f == 8388693) {
            this.f82301i = rect.bottom - iM74927z;
        } else {
            this.f82301i = rect.top + iM74927z;
        }
        int iM74926y = m74926y();
        int iM74958f2 = this.f82299g.m74958f();
        if (iM74958f2 == 8388659 || iM74958f2 == 8388691) {
            this.f82300h = ViewCompat.m27870F(view) == 0 ? (rect.left - this.f82304l) + iM74926y : (rect.right + this.f82304l) - iM74926y;
        } else {
            this.f82300h = ViewCompat.m27870F(view) == 0 ? (rect.right + this.f82304l) - iM74926y : (rect.left - this.f82304l) + iM74926y;
        }
        if (this.f82299g.m74949F()) {
            m74911b(view);
        }
    }

    /* JADX INFO: renamed from: d */
    public static BadgeDrawable m74913d(Context context) {
        return new BadgeDrawable(context, 0, f82294q, f82293p, null);
    }

    /* JADX INFO: renamed from: e */
    static BadgeDrawable m74914e(Context context, BadgeState.State state) {
        return new BadgeDrawable(context, 0, f82294q, f82293p, state);
    }

    /* JADX INFO: renamed from: f */
    private void m74915f(Canvas canvas) {
        String strM74916g = m74916g();
        if (strM74916g != null) {
            Rect rect = new Rect();
            this.f82297d.m77002g().getTextBounds(strM74916g, 0, strM74916g.length(), rect);
            float fExactCenterY = this.f82301i - rect.exactCenterY();
            canvas.drawText(strM74916g, this.f82300h, rect.bottom <= 0 ? (int) fExactCenterY : Math.round(fExactCenterY), this.f82297d.m77002g());
        }
    }

    /* JADX INFO: renamed from: g */
    private String m74916g() {
        if (m74929C()) {
            return m74923v();
        }
        if (m74928B()) {
            return m74920q();
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    private float m74917h(View view, float f3) {
        if (!(view.getParent() instanceof View)) {
            return 0.0f;
        }
        return ((this.f82301i + this.f82305m) - (((View) view.getParent()).getHeight() - view.getY())) + f3;
    }

    /* JADX INFO: renamed from: k */
    private CharSequence m74918k() {
        return this.f82299g.m74968p();
    }

    /* JADX INFO: renamed from: m */
    private float m74919m(View view, float f3) {
        return (this.f82300h - this.f82304l) + view.getX() + f3;
    }

    /* JADX INFO: renamed from: q */
    private String m74920q() {
        if (this.f82302j == -2 || m74939p() <= this.f82302j) {
            return NumberFormat.getInstance(this.f82299g.m74976x()).format(m74939p());
        }
        Context context = (Context) this.f82295b.get();
        return context == null ? "" : String.format(this.f82299g.m74976x(), context.getString(R.string.f81506B), Integer.valueOf(this.f82302j), "+");
    }

    /* JADX INFO: renamed from: r */
    private String m74921r() {
        Context context;
        if (this.f82299g.m74969q() == 0 || (context = (Context) this.f82295b.get()) == null) {
            return null;
        }
        return (this.f82302j == -2 || m74939p() <= this.f82302j) ? context.getResources().getQuantityString(this.f82299g.m74969q(), m74939p(), Integer.valueOf(m74939p())) : context.getString(this.f82299g.m74966n(), Integer.valueOf(this.f82302j));
    }

    /* JADX INFO: renamed from: s */
    private float m74922s(View view, float f3) {
        if (!(view.getParent() instanceof View)) {
            return 0.0f;
        }
        return ((this.f82300h + this.f82304l) - (((View) view.getParent()).getWidth() - view.getX())) + f3;
    }

    /* JADX INFO: renamed from: v */
    private String m74923v() {
        String strM74941u = m74941u();
        int iM74937n = m74937n();
        if (iM74937n == -2 || strM74941u == null || strM74941u.length() <= iM74937n) {
            return strM74941u;
        }
        Context context = (Context) this.f82295b.get();
        if (context == null) {
            return "";
        }
        return String.format(context.getString(R.string.f81544i), strM74941u.substring(0, iM74937n - 1), "…");
    }

    /* JADX INFO: renamed from: w */
    private CharSequence m74924w() {
        CharSequence charSequenceM74967o = this.f82299g.m74967o();
        return charSequenceM74967o != null ? charSequenceM74967o : m74941u();
    }

    /* JADX INFO: renamed from: x */
    private float m74925x(View view, float f3) {
        return (this.f82301i - this.f82305m) + view.getY() + f3;
    }

    /* JADX INFO: renamed from: y */
    private int m74926y() {
        int iM74970r = m74895A() ? this.f82299g.m74970r() : this.f82299g.m74971s();
        if (this.f82299g.f82321k == 1) {
            iM74970r += m74895A() ? this.f82299g.f82320j : this.f82299g.f82319i;
        }
        return iM74970r + this.f82299g.m74954b();
    }

    /* JADX INFO: renamed from: z */
    private int m74927z() {
        int iM74946C = this.f82299g.m74946C();
        if (m74895A()) {
            iM74946C = this.f82299g.m74945B();
            Context context = (Context) this.f82295b.get();
            if (context != null) {
                iM74946C = AnimationUtils.m74723c(iM74946C, iM74946C - this.f82299g.m74972t(), AnimationUtils.m74722b(0.0f, 1.0f, 0.3f, 1.0f, MaterialResources.m77344f(context) - 1.0f));
            }
        }
        if (this.f82299g.f82321k == 0) {
            iM74946C -= Math.round(this.f82305m);
        }
        return iM74946C + this.f82299g.m74955c();
    }

    /* JADX INFO: renamed from: B */
    public boolean m74928B() {
        return !this.f82299g.m74948E() && this.f82299g.m74947D();
    }

    /* JADX INFO: renamed from: C */
    public boolean m74929C() {
        return this.f82299g.m74948E();
    }

    /* JADX INFO: renamed from: O */
    void m74930O(int i3) {
        this.f82299g.m74951I(i3);
        m74909T();
    }

    /* JADX INFO: renamed from: P */
    void m74931P(int i3) {
        this.f82299g.m74952J(i3);
        m74909T();
    }

    /* JADX INFO: renamed from: S */
    public void m74932S(View view, FrameLayout frameLayout) {
        this.f82306n = new WeakReference(view);
        boolean z2 = BadgeUtils.f82352a;
        if (z2 && frameLayout == null) {
            m74907Q(view);
        } else {
            this.f82307o = new WeakReference(frameLayout);
        }
        if (!z2) {
            m74908R(view);
        }
        m74909T();
        invalidateSelf();
    }

    @Override // com.google.android.material.internal.TextDrawableHelper.TextDrawableDelegate
    /* JADX INFO: renamed from: a */
    public void mo74933a() {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.f82296c.draw(canvas);
        if (m74895A()) {
            m74915f(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f82299g.m74956d();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f82298f.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f82298f.width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* JADX INFO: renamed from: i */
    public CharSequence m74934i() {
        if (!isVisible()) {
            return null;
        }
        if (m74929C()) {
            return m74924w();
        }
        return m74928B() ? m74921r() : m74918k();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return false;
    }

    /* JADX INFO: renamed from: j */
    public FrameLayout m74935j() {
        WeakReference weakReference = this.f82307o;
        if (weakReference != null) {
            return (FrameLayout) weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public int m74936l() {
        return this.f82299g.m74971s();
    }

    /* JADX INFO: renamed from: n */
    public int m74937n() {
        return this.f82299g.m74973u();
    }

    /* JADX INFO: renamed from: o */
    public int m74938o() {
        return this.f82299g.m74974v();
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.TextDrawableHelper.TextDrawableDelegate
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    /* JADX INFO: renamed from: p */
    public int m74939p() {
        if (this.f82299g.m74947D()) {
            return this.f82299g.m74975w();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        this.f82299g.m74953K(i3);
        m74897E();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    /* JADX INFO: renamed from: t */
    BadgeState.State m74940t() {
        return this.f82299g.m74977y();
    }

    /* JADX INFO: renamed from: u */
    public String m74941u() {
        return this.f82299g.m74978z();
    }
}
