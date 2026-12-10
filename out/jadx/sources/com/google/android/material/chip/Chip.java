package com.google.android.material.chip;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.AnimatorRes;
import androidx.annotation.BoolRes;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import com.google.android.material.R;
import com.google.android.material.animation.MotionSpec;
import com.google.android.material.internal.MaterialCheckable;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.resources.TextAppearance;
import com.google.android.material.resources.TextAppearanceFontCallback;
import com.google.android.material.ripple.RippleUtils;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.Shapeable;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import io.appmetrica.analytics.impl.C23480G2;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class Chip extends AppCompatCheckBox implements ChipDrawable.Delegate, Shapeable, MaterialCheckable<Chip> {

    /* JADX INFO: renamed from: g */
    private ChipDrawable f82781g;

    /* JADX INFO: renamed from: h */
    private InsetDrawable f82782h;

    /* JADX INFO: renamed from: i */
    private RippleDrawable f82783i;

    /* JADX INFO: renamed from: j */
    private View.OnClickListener f82784j;

    /* JADX INFO: renamed from: k */
    private CompoundButton.OnCheckedChangeListener f82785k;

    /* JADX INFO: renamed from: l */
    private MaterialCheckable.OnCheckedChangeListener f82786l;

    /* JADX INFO: renamed from: m */
    private boolean f82787m;

    /* JADX INFO: renamed from: n */
    private boolean f82788n;

    /* JADX INFO: renamed from: o */
    private boolean f82789o;

    /* JADX INFO: renamed from: p */
    private boolean f82790p;

    /* JADX INFO: renamed from: q */
    private boolean f82791q;

    /* JADX INFO: renamed from: r */
    private int f82792r;

    /* JADX INFO: renamed from: s */
    private int f82793s;

    /* JADX INFO: renamed from: t */
    private CharSequence f82794t;

    /* JADX INFO: renamed from: u */
    private final ChipTouchHelper f82795u;

    /* JADX INFO: renamed from: v */
    private boolean f82796v;

    /* JADX INFO: renamed from: w */
    private final Rect f82797w;

    /* JADX INFO: renamed from: x */
    private final RectF f82798x;

    /* JADX INFO: renamed from: y */
    private final TextAppearanceFontCallback f82799y;

    /* JADX INFO: renamed from: z */
    private static final int f82780z = R.style.f81568G;

    /* JADX INFO: renamed from: A */
    private static final Rect f82777A = new Rect();

    /* JADX INFO: renamed from: B */
    private static final int[] f82778B = {android.R.attr.state_selected};

    /* JADX INFO: renamed from: C */
    private static final int[] f82779C = {android.R.attr.state_checkable};

    /* JADX INFO: loaded from: classes13.dex */
    private class ChipTouchHelper extends ExploreByTouchHelper {
        ChipTouchHelper(Chip chip) {
            super(chip);
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        /* JADX INFO: renamed from: B */
        protected int mo28849B(float f3, float f4) {
            return (Chip.this.m75644n() && Chip.this.getCloseIconTouchBounds().contains(f3, f4)) ? 1 : 0;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        /* JADX INFO: renamed from: C */
        protected void mo28850C(List list) {
            list.add(0);
            if (Chip.this.m75644n() && Chip.this.m75656s() && Chip.this.f82784j != null) {
                list.add(1);
            }
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        /* JADX INFO: renamed from: M */
        protected boolean mo28856M(int i3, int i4, Bundle bundle) {
            if (i4 != 16) {
                return false;
            }
            if (i3 == 0) {
                return Chip.this.performClick();
            }
            if (i3 == 1) {
                return Chip.this.m75657u();
            }
            return false;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        /* JADX INFO: renamed from: P */
        protected void mo28859P(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            accessibilityNodeInfoCompat.m28379n0(Chip.this.m75655r());
            accessibilityNodeInfoCompat.m28385q0(Chip.this.isClickable());
            accessibilityNodeInfoCompat.m28383p0(Chip.this.getAccessibilityClassName());
            CharSequence text = Chip.this.getText();
            if (Build.VERSION.SDK_INT >= 23) {
                accessibilityNodeInfoCompat.m28351X0(text);
            } else {
                accessibilityNodeInfoCompat.m28390t0(text);
            }
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        /* JADX INFO: renamed from: Q */
        protected void mo28860Q(int i3, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            if (i3 != 1) {
                accessibilityNodeInfoCompat.m28390t0("");
                accessibilityNodeInfoCompat.m28374k0(Chip.f82777A);
                return;
            }
            CharSequence closeIconContentDescription = Chip.this.getCloseIconContentDescription();
            if (closeIconContentDescription != null) {
                accessibilityNodeInfoCompat.m28390t0(closeIconContentDescription);
            } else {
                CharSequence text = Chip.this.getText();
                accessibilityNodeInfoCompat.m28390t0(Chip.this.getContext().getString(R.string.f81561z, TextUtils.isEmpty(text) ? "" : text).trim());
            }
            accessibilityNodeInfoCompat.m28374k0(Chip.this.getCloseIconTouchBoundsInt());
            accessibilityNodeInfoCompat.m28358b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36134i);
            accessibilityNodeInfoCompat.m28398x0(Chip.this.isEnabled());
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        /* JADX INFO: renamed from: R */
        protected void mo28861R(int i3, boolean z2) {
            if (i3 == 1) {
                Chip.this.f82790p = z2;
                Chip.this.refreshDrawableState();
            }
        }
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.f81214i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Chip(Context context, AttributeSet attributeSet, int i3) {
        int i4 = f82780z;
        super(MaterialThemeOverlay.m78534c(context, attributeSet, i3, i4), attributeSet, i3);
        this.f82797w = new Rect();
        this.f82798x = new RectF();
        this.f82799y = new TextAppearanceFontCallback() { // from class: com.google.android.material.chip.Chip.1
            @Override // com.google.android.material.resources.TextAppearanceFontCallback
            /* JADX INFO: renamed from: a */
            public void mo75659a(int i5) {
            }

            @Override // com.google.android.material.resources.TextAppearanceFontCallback
            /* JADX INFO: renamed from: b */
            public void mo75660b(Typeface typeface, boolean z2) {
                Chip chip = Chip.this;
                chip.setText(chip.f82781g.m75738S2() ? Chip.this.f82781g.m75776n1() : Chip.this.getText());
                Chip.this.requestLayout();
                Chip.this.invalidate();
            }
        };
        Context context2 = getContext();
        m75632D(attributeSet);
        ChipDrawable chipDrawableM75663B0 = ChipDrawable.m75663B0(context2, attributeSet, i3, i4);
        m75645o(context2, attributeSet, i3);
        setChipDrawable(chipDrawableM75663B0);
        chipDrawableM75663B0.m77559Z(ViewCompat.m27963z(this));
        TypedArray typedArrayM77018i = ThemeEnforcement.m77018i(context2, attributeSet, R.styleable.f81806S0, i3, i4, new int[0]);
        if (Build.VERSION.SDK_INT < 23) {
            setTextColor(MaterialResources.m77339a(context2, typedArrayM77018i, R.styleable.f81836V0));
        }
        boolean zHasValue = typedArrayM77018i.hasValue(R.styleable.f81657E1);
        typedArrayM77018i.recycle();
        this.f82795u = new ChipTouchHelper(this);
        m75651y();
        if (!zHasValue) {
            m75646p();
        }
        setChecked(this.f82787m);
        setText(chipDrawableM75663B0.m75776n1());
        setEllipsize(chipDrawableM75663B0.m75765h1());
        m75631C();
        if (!this.f82781g.m75738S2()) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        m75630B();
        if (m75658w()) {
            setMinHeight(this.f82793s);
        }
        this.f82792r = ViewCompat.m27870F(this);
        super.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.google.android.material.chip.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                this.f82879a.m75648t(compoundButton, z2);
            }
        });
    }

    /* JADX INFO: renamed from: A */
    private void m75629A() {
        this.f82783i = new RippleDrawable(RippleUtils.m77377e(this.f82781g.m75772l1()), getBackgroundDrawable(), null);
        this.f82781g.m75735R2(false);
        ViewCompat.m27861A0(this, this.f82783i);
        m75630B();
    }

    /* JADX INFO: renamed from: B */
    private void m75630B() {
        ChipDrawable chipDrawable;
        if (TextUtils.isEmpty(getText()) || (chipDrawable = this.f82781g) == null) {
            return;
        }
        int iM75727P0 = (int) (chipDrawable.m75727P0() + this.f82781g.m75780p1() + this.f82781g.m75793w0());
        int iM75741U0 = (int) (this.f82781g.m75741U0() + this.f82781g.m75782q1() + this.f82781g.m75785s0());
        if (this.f82782h != null) {
            Rect rect = new Rect();
            this.f82782h.getPadding(rect);
            iM75741U0 += rect.left;
            iM75727P0 += rect.right;
        }
        ViewCompat.m27889O0(this, iM75741U0, getPaddingTop(), iM75727P0, getPaddingBottom());
    }

    /* JADX INFO: renamed from: C */
    private void m75631C() {
        TextPaint paint = getPaint();
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            paint.drawableState = chipDrawable.getState();
        }
        TextAppearance textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.m77363n(getContext(), paint, this.f82799y);
        }
    }

    /* JADX INFO: renamed from: D */
    private void m75632D(AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", C23480G2.f163257g) != null) {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public RectF getCloseIconTouchBounds() {
        this.f82798x.setEmpty();
        if (m75644n() && this.f82784j != null) {
            this.f82781g.m75761e1(this.f82798x);
        }
        return this.f82798x;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        this.f82797w.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return this.f82797w;
    }

    @Nullable
    private TextAppearance getTextAppearance() {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            return chipDrawable.m75778o1();
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    private void m75641j(ChipDrawable chipDrawable) {
        chipDrawable.m75792v2(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    /* JADX INFO: renamed from: k */
    private int[] m75642k() {
        ?? IsEnabled = isEnabled();
        int i3 = IsEnabled;
        if (this.f82790p) {
            i3 = IsEnabled + 1;
        }
        int i4 = i3;
        if (this.f82789o) {
            i4 = i3 + 1;
        }
        int i5 = i4;
        if (this.f82788n) {
            i5 = i4 + 1;
        }
        int i6 = i5;
        if (isChecked()) {
            i6 = i5 + 1;
        }
        int[] iArr = new int[i6];
        int i7 = 0;
        if (isEnabled()) {
            iArr[0] = 16842910;
            i7 = 1;
        }
        if (this.f82790p) {
            iArr[i7] = 16842908;
            i7++;
        }
        if (this.f82789o) {
            iArr[i7] = 16843623;
            i7++;
        }
        if (this.f82788n) {
            iArr[i7] = 16842919;
            i7++;
        }
        if (isChecked()) {
            iArr[i7] = 16842913;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: m */
    private void m75643m() {
        if (getBackgroundDrawable() == this.f82782h && this.f82781g.getCallback() == null) {
            this.f82781g.setCallback(this.f82782h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public boolean m75644n() {
        ChipDrawable chipDrawable = this.f82781g;
        return (chipDrawable == null || chipDrawable.m75747X0() == null) ? false : true;
    }

    /* JADX INFO: renamed from: o */
    private void m75645o(Context context, AttributeSet attributeSet, int i3) {
        TypedArray typedArrayM77018i = ThemeEnforcement.m77018i(context, attributeSet, R.styleable.f81806S0, i3, f82780z, new int[0]);
        this.f82791q = typedArrayM77018i.getBoolean(R.styleable.f82162z1, false);
        this.f82793s = (int) Math.ceil(typedArrayM77018i.getDimension(R.styleable.f82030n1, (float) Math.ceil(ViewUtils.m77042g(getContext(), 48))));
        typedArrayM77018i.recycle();
    }

    /* JADX INFO: renamed from: p */
    private void m75646p() {
        setOutlineProvider(new ViewOutlineProvider() { // from class: com.google.android.material.chip.Chip.2
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                if (Chip.this.f82781g != null) {
                    Chip.this.f82781g.getOutline(outline);
                } else {
                    outline.setAlpha(0.0f);
                }
            }
        });
    }

    /* JADX INFO: renamed from: q */
    private void m75647q(int i3, int i4, int i5, int i6) {
        this.f82782h = new InsetDrawable((Drawable) this.f82781g, i3, i4, i5, i6);
    }

    private void setCloseIconHovered(boolean z2) {
        if (this.f82789o != z2) {
            this.f82789o = z2;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z2) {
        if (this.f82788n != z2) {
            this.f82788n = z2;
            refreshDrawableState();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public /* synthetic */ void m75648t(CompoundButton compoundButton, boolean z2) {
        MaterialCheckable.OnCheckedChangeListener onCheckedChangeListener = this.f82786l;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.mo76771a(this, z2);
        }
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener2 = this.f82785k;
        if (onCheckedChangeListener2 != null) {
            onCheckedChangeListener2.onCheckedChanged(compoundButton, z2);
        }
    }

    /* JADX INFO: renamed from: v */
    private void m75649v() {
        if (this.f82782h != null) {
            this.f82782h = null;
            setMinWidth(0);
            setMinHeight((int) getChipMinHeight());
            m75652z();
        }
    }

    /* JADX INFO: renamed from: x */
    private void m75650x(ChipDrawable chipDrawable) {
        if (chipDrawable != null) {
            chipDrawable.m75792v2(null);
        }
    }

    /* JADX INFO: renamed from: y */
    private void m75651y() {
        if (m75644n() && m75656s() && this.f82784j != null) {
            ViewCompat.m27958w0(this, this.f82795u);
            this.f82796v = true;
        } else {
            ViewCompat.m27958w0(this, null);
            this.f82796v = false;
        }
    }

    /* JADX INFO: renamed from: z */
    private void m75652z() {
        if (RippleUtils.f84115a) {
            m75629A();
            return;
        }
        this.f82781g.m75735R2(true);
        ViewCompat.m27861A0(this, getBackgroundDrawable());
        m75630B();
        m75643m();
    }

    @Override // com.google.android.material.chip.ChipDrawable.Delegate
    /* JADX INFO: renamed from: a */
    public void mo75653a() {
        m75654l(this.f82793s);
        requestLayout();
        invalidateOutline();
    }

    @Override // android.view.View
    protected boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (this.f82796v) {
            return this.f82795u.m28866v(motionEvent) || super.dispatchHoverEvent(motionEvent);
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f82796v) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (!this.f82795u.m28867w(keyEvent) || this.f82795u.m28848A() == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        ChipDrawable chipDrawable = this.f82781g;
        if ((chipDrawable == null || !chipDrawable.m75791v1()) ? false : this.f82781g.m75784r2(m75642k())) {
            invalidate();
        }
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    @NonNull
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.f82794t)) {
            return this.f82794t;
        }
        if (!m75655r()) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        ViewParent parent = getParent();
        return ((parent instanceof ChipGroup) && ((ChipGroup) parent).m75805h()) ? "android.widget.RadioButton" : "android.widget.Button";
    }

    @Nullable
    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f82782h;
        return insetDrawable == null ? this.f82781g : insetDrawable;
    }

    @Nullable
    public Drawable getCheckedIcon() {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            return chipDrawable.m75715L0();
        }
        return null;
    }

    @Nullable
    public ColorStateList getCheckedIconTint() {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            return chipDrawable.m75718M0();
        }
        return null;
    }

    @Nullable
    public ColorStateList getChipBackgroundColor() {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            return chipDrawable.m75721N0();
        }
        return null;
    }

    public float getChipCornerRadius() {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            return Math.max(0.0f, chipDrawable.m75724O0());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f82781g;
    }

    public float getChipEndPadding() {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            return chipDrawable.m75727P0();
        }
        return 0.0f;
    }

    @Nullable
    public Drawable getChipIcon() {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            return chipDrawable.m75730Q0();
        }
        return null;
    }

    public float getChipIconSize() {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            return chipDrawable.m75733R0();
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getChipIconTint() {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            return chipDrawable.m75736S0();
        }
        return null;
    }

    public float getChipMinHeight() {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            return chipDrawable.m75739T0();
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            return chipDrawable.m75741U0();
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getChipStrokeColor() {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            return chipDrawable.m75743V0();
        }
        return null;
    }

    public float getChipStrokeWidth() {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            return chipDrawable.m75745W0();
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    @Nullable
    public Drawable getCloseIcon() {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            return chipDrawable.m75747X0();
        }
        return null;
    }

    @Nullable
    public CharSequence getCloseIconContentDescription() {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            return chipDrawable.m75749Y0();
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            return chipDrawable.m75751Z0();
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            return chipDrawable.m75753a1();
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            return chipDrawable.m75755b1();
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getCloseIconTint() {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            return chipDrawable.m75759d1();
        }
        return null;
    }

    @Override // android.widget.TextView
    @Nullable
    public TextUtils.TruncateAt getEllipsize() {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            return chipDrawable.m75765h1();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(Rect rect) {
        if (this.f82796v && (this.f82795u.m28848A() == 1 || this.f82795u.m28868x() == 1)) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super.getFocusedRect(rect);
        }
    }

    @Nullable
    public MotionSpec getHideMotionSpec() {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            return chipDrawable.m75766i1();
        }
        return null;
    }

    public float getIconEndPadding() {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            return chipDrawable.m75768j1();
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            return chipDrawable.m75770k1();
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getRippleColor() {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            return chipDrawable.m75772l1();
        }
        return null;
    }

    @Override // com.google.android.material.shape.Shapeable
    @NonNull
    public ShapeAppearanceModel getShapeAppearanceModel() {
        return this.f82781g.getShapeAppearanceModel();
    }

    @Nullable
    public MotionSpec getShowMotionSpec() {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            return chipDrawable.m75774m1();
        }
        return null;
    }

    public float getTextEndPadding() {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            return chipDrawable.m75780p1();
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            return chipDrawable.m75782q1();
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: l */
    public boolean m75654l(int i3) {
        this.f82793s = i3;
        if (!m75658w()) {
            if (this.f82782h != null) {
                m75649v();
            } else {
                m75652z();
            }
            return false;
        }
        int iMax = Math.max(0, i3 - this.f82781g.getIntrinsicHeight());
        int iMax2 = Math.max(0, i3 - this.f82781g.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            if (this.f82782h != null) {
                m75649v();
            } else {
                m75652z();
            }
            return false;
        }
        int i4 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i5 = iMax > 0 ? iMax / 2 : 0;
        if (this.f82782h != null) {
            Rect rect = new Rect();
            this.f82782h.getPadding(rect);
            if (rect.top == i5 && rect.bottom == i5 && rect.left == i4 && rect.right == i4) {
                m75652z();
                return true;
            }
        }
        if (getMinHeight() != i3) {
            setMinHeight(i3);
        }
        if (getMinWidth() != i3) {
            setMinWidth(i3);
        }
        m75647q(i4, i5, i4, i5);
        m75652z();
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        MaterialShapeUtils.m77591f(this, this.f82781g);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i3) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i3 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f82778B);
        }
        if (m75655r()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f82779C);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onFocusChanged(boolean z2, int i3, Rect rect) {
        super.onFocusChanged(z2, i3, rect);
        if (this.f82796v) {
            this.f82795u.m28855L(z2, i3, rect);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        accessibilityNodeInfo.setCheckable(m75655r());
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            AccessibilityNodeInfoCompat.m28299g1(accessibilityNodeInfo).m28388s0(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.m28434a(chipGroup.m76891b(this), 1, chipGroup.mo75803c() ? chipGroup.m75804f(this) : -1, 1, false, isChecked()));
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i3) {
        return (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) ? PointerIcon.getSystemIcon(getContext(), 1002) : super.onResolvePointerIcon(motionEvent, i3);
    }

    @Override // android.widget.TextView, android.view.View
    public void onRtlPropertiesChanged(int i3) {
        super.onRtlPropertiesChanged(i3);
        if (this.f82792r != i3) {
            this.f82792r = i3;
            m75630B();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z2;
        int actionMasked = motionEvent.getActionMasked();
        boolean zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                    }
                } else if (this.f82788n) {
                    if (!zContains) {
                        setCloseIconPressed(false);
                    }
                    z2 = true;
                }
                z2 = false;
            } else {
                if (this.f82788n) {
                    m75657u();
                    z2 = true;
                }
                setCloseIconPressed(false);
            }
            z2 = false;
            setCloseIconPressed(false);
        } else if (zContains) {
            setCloseIconPressed(true);
            z2 = true;
        } else {
            z2 = false;
        }
        return z2 || super.onTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: r */
    public boolean m75655r() {
        ChipDrawable chipDrawable = this.f82781g;
        return chipDrawable != null && chipDrawable.m75789u1();
    }

    /* JADX INFO: renamed from: s */
    public boolean m75656s() {
        ChipDrawable chipDrawable = this.f82781g;
        return chipDrawable != null && chipDrawable.m75794w1();
    }

    public void setAccessibilityClassName(@Nullable CharSequence charSequence) {
        this.f82794t = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f82783i) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i3) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f82783i) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundResource(int i3) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z2) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75699D1(z2);
        }
    }

    public void setCheckableResource(@BoolRes int i3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75701E1(i3);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z2) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable == null) {
            this.f82787m = z2;
        } else if (chipDrawable.m75789u1()) {
            super.setChecked(z2);
        }
    }

    public void setCheckedIcon(@Nullable Drawable drawable) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75703F1(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z2) {
        setCheckedIconVisible(z2);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(@BoolRes int i3) {
        setCheckedIconVisible(i3);
    }

    public void setCheckedIconResource(@DrawableRes int i3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75705G1(i3);
        }
    }

    public void setCheckedIconTint(@Nullable ColorStateList colorStateList) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75707H1(colorStateList);
        }
    }

    public void setCheckedIconTintResource(@ColorRes int i3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75709I1(i3);
        }
    }

    public void setCheckedIconVisible(@BoolRes int i3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75711J1(i3);
        }
    }

    public void setCheckedIconVisible(boolean z2) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75713K1(z2);
        }
    }

    public void setChipBackgroundColor(@Nullable ColorStateList colorStateList) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75716L1(colorStateList);
        }
    }

    public void setChipBackgroundColorResource(@ColorRes int i3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75719M1(i3);
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75722N1(f3);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(@DimenRes int i3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75725O1(i3);
        }
    }

    public void setChipDrawable(@NonNull ChipDrawable chipDrawable) {
        ChipDrawable chipDrawable2 = this.f82781g;
        if (chipDrawable2 != chipDrawable) {
            m75650x(chipDrawable2);
            this.f82781g = chipDrawable;
            chipDrawable.m75706G2(false);
            m75641j(this.f82781g);
            m75654l(this.f82793s);
        }
    }

    public void setChipEndPadding(float f3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75728P1(f3);
        }
    }

    public void setChipEndPaddingResource(@DimenRes int i3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75731Q1(i3);
        }
    }

    public void setChipIcon(@Nullable Drawable drawable) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75734R1(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z2) {
        setChipIconVisible(z2);
    }

    @Deprecated
    public void setChipIconEnabledResource(@BoolRes int i3) {
        setChipIconVisible(i3);
    }

    public void setChipIconResource(@DrawableRes int i3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75737S1(i3);
        }
    }

    public void setChipIconSize(float f3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75740T1(f3);
        }
    }

    public void setChipIconSizeResource(@DimenRes int i3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75742U1(i3);
        }
    }

    public void setChipIconTint(@Nullable ColorStateList colorStateList) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75744V1(colorStateList);
        }
    }

    public void setChipIconTintResource(@ColorRes int i3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75746W1(i3);
        }
    }

    public void setChipIconVisible(@BoolRes int i3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75748X1(i3);
        }
    }

    public void setChipIconVisible(boolean z2) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75750Y1(z2);
        }
    }

    public void setChipMinHeight(float f3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75752Z1(f3);
        }
    }

    public void setChipMinHeightResource(@DimenRes int i3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75754a2(i3);
        }
    }

    public void setChipStartPadding(float f3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75756b2(f3);
        }
    }

    public void setChipStartPaddingResource(@DimenRes int i3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75758c2(i3);
        }
    }

    public void setChipStrokeColor(@Nullable ColorStateList colorStateList) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75760d2(colorStateList);
        }
    }

    public void setChipStrokeColorResource(@ColorRes int i3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75762e2(i3);
        }
    }

    public void setChipStrokeWidth(float f3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75763f2(f3);
        }
    }

    public void setChipStrokeWidthResource(@DimenRes int i3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75764g2(i3);
        }
    }

    @Deprecated
    public void setChipText(@Nullable CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(@StringRes int i3) {
        setText(getResources().getString(i3));
    }

    public void setCloseIcon(@Nullable Drawable drawable) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75767i2(drawable);
        }
        m75651y();
    }

    public void setCloseIconContentDescription(@Nullable CharSequence charSequence) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75769j2(charSequence);
        }
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z2) {
        setCloseIconVisible(z2);
    }

    @Deprecated
    public void setCloseIconEnabledResource(@BoolRes int i3) {
        setCloseIconVisible(i3);
    }

    public void setCloseIconEndPadding(float f3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75771k2(f3);
        }
    }

    public void setCloseIconEndPaddingResource(@DimenRes int i3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75773l2(i3);
        }
    }

    public void setCloseIconResource(@DrawableRes int i3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75775m2(i3);
        }
        m75651y();
    }

    public void setCloseIconSize(float f3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75777n2(f3);
        }
    }

    public void setCloseIconSizeResource(@DimenRes int i3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75779o2(i3);
        }
    }

    public void setCloseIconStartPadding(float f3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75781p2(f3);
        }
    }

    public void setCloseIconStartPaddingResource(@DimenRes int i3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75783q2(i3);
        }
    }

    public void setCloseIconTint(@Nullable ColorStateList colorStateList) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75787s2(colorStateList);
        }
    }

    public void setCloseIconTintResource(@ColorRes int i3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75788t2(i3);
        }
    }

    public void setCloseIconVisible(@BoolRes int i3) {
        setCloseIconVisible(getResources().getBoolean(i3));
    }

    public void setCloseIconVisible(boolean z2) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75790u2(z2);
        }
        m75651y();
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i3, int i4, int i5, int i6) {
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i5 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i3, i4, i5, i6);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i3, int i4, int i5, int i6) {
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i5 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i3, i4, i5, i6);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.view.View
    @RequiresApi
    public void setElevation(float f3) {
        super.setElevation(f3);
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m77559Z(f3);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f82781g == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75795w2(truncateAt);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z2) {
        this.f82791q = z2;
        m75654l(this.f82793s);
    }

    @Override // android.widget.TextView
    public void setGravity(int i3) {
        if (i3 != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i3);
        }
    }

    public void setHideMotionSpec(@Nullable MotionSpec motionSpec) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75796x2(motionSpec);
        }
    }

    public void setHideMotionSpecResource(@AnimatorRes int i3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75797y2(i3);
        }
    }

    public void setIconEndPadding(float f3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75799z2(f3);
        }
    }

    public void setIconEndPaddingResource(@DimenRes int i3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75695A2(i3);
        }
    }

    public void setIconStartPadding(float f3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75697B2(f3);
        }
    }

    public void setIconStartPaddingResource(@DimenRes int i3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75698C2(i3);
        }
    }

    @Override // com.google.android.material.internal.MaterialCheckable
    @RestrictTo
    public void setInternalOnCheckedChangeListener(@Nullable MaterialCheckable.OnCheckedChangeListener<Chip> onCheckedChangeListener) {
        this.f82786l = onCheckedChangeListener;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i3) {
        if (this.f82781g == null) {
            return;
        }
        super.setLayoutDirection(i3);
    }

    @Override // android.widget.TextView
    public void setLines(int i3) {
        if (i3 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i3);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i3) {
        if (i3 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i3);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(@Px int i3) {
        super.setMaxWidth(i3);
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75700D2(i3);
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i3) {
        if (i3 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i3);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(@Nullable CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f82785k = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f82784j = onClickListener;
        m75651y();
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75702E2(colorStateList);
        }
        if (this.f82781g.m75786s1()) {
            return;
        }
        m75629A();
    }

    public void setRippleColorResource(@ColorRes int i3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75704F2(i3);
            if (this.f82781g.m75786s1()) {
                return;
            }
            m75629A();
        }
    }

    @Override // com.google.android.material.shape.Shapeable
    public void setShapeAppearanceModel(@NonNull ShapeAppearanceModel shapeAppearanceModel) {
        this.f82781g.setShapeAppearanceModel(shapeAppearanceModel);
    }

    public void setShowMotionSpec(@Nullable MotionSpec motionSpec) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75708H2(motionSpec);
        }
    }

    public void setShowMotionSpecResource(@AnimatorRes int i3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75710I2(i3);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z2) {
        if (!z2) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z2);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(chipDrawable.m75738S2() ? null : charSequence, bufferType);
        ChipDrawable chipDrawable2 = this.f82781g;
        if (chipDrawable2 != null) {
            chipDrawable2.m75712J2(charSequence);
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i3) {
        super.setTextAppearance(i3);
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75717L2(i3);
        }
        m75631C();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i3) {
        super.setTextAppearance(context, i3);
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75717L2(i3);
        }
        m75631C();
    }

    public void setTextAppearance(@Nullable TextAppearance textAppearance) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75714K2(textAppearance);
        }
        m75631C();
    }

    public void setTextAppearanceResource(@StyleRes int i3) {
        setTextAppearance(getContext(), i3);
    }

    public void setTextEndPadding(float f3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75720M2(f3);
        }
    }

    public void setTextEndPaddingResource(@DimenRes int i3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75723N2(i3);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i3, float f3) {
        super.setTextSize(i3, f3);
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75726O2(TypedValue.applyDimension(i3, f3, getResources().getDisplayMetrics()));
        }
        m75631C();
    }

    public void setTextStartPadding(float f3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75729P2(f3);
        }
    }

    public void setTextStartPaddingResource(@DimenRes int i3) {
        ChipDrawable chipDrawable = this.f82781g;
        if (chipDrawable != null) {
            chipDrawable.m75732Q2(i3);
        }
    }

    /* JADX INFO: renamed from: u */
    public boolean m75657u() {
        boolean z2 = false;
        playSoundEffect(0);
        View.OnClickListener onClickListener = this.f82784j;
        if (onClickListener != null) {
            onClickListener.onClick(this);
            z2 = true;
        }
        if (this.f82796v) {
            this.f82795u.m28864X(1, 1);
        }
        return z2;
    }

    /* JADX INFO: renamed from: w */
    public boolean m75658w() {
        return this.f82791q;
    }
}
