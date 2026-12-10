package com.google.android.material.card;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.cardview.widget.CardView;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.Shapeable;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes8.dex */
public class MaterialCardView extends CardView implements Checkable, Shapeable {

    /* JADX INFO: renamed from: q */
    private static final int[] f82628q = {R.attr.state_checkable};

    /* JADX INFO: renamed from: r */
    private static final int[] f82629r = {R.attr.state_checked};

    /* JADX INFO: renamed from: s */
    private static final int[] f82630s = {com.google.android.material.R.attr.f81237t0};

    /* JADX INFO: renamed from: t */
    private static final int f82631t = com.google.android.material.R.style.f81566E;

    /* JADX INFO: renamed from: l */
    private final MaterialCardViewHelper f82632l;

    /* JADX INFO: renamed from: m */
    private boolean f82633m;

    /* JADX INFO: renamed from: n */
    private boolean f82634n;

    /* JADX INFO: renamed from: o */
    private boolean f82635o;

    /* JADX INFO: renamed from: p */
    private OnCheckedChangeListener f82636p;

    /* JADX INFO: loaded from: classes13.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface CheckedIconGravity {
    }

    /* JADX INFO: loaded from: classes13.dex */
    public interface OnCheckedChangeListener {
        /* JADX INFO: renamed from: a */
        void m75378a(MaterialCardView materialCardView, boolean z2);
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.google.android.material.R.attr.f81186O);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialCardView(Context context, AttributeSet attributeSet, int i3) {
        int i4 = f82631t;
        super(MaterialThemeOverlay.m78534c(context, attributeSet, i3, i4), attributeSet, i3);
        this.f82634n = false;
        this.f82635o = false;
        this.f82633m = true;
        TypedArray typedArrayM77018i = ThemeEnforcement.m77018i(getContext(), attributeSet, com.google.android.material.R.styleable.f82000k4, i3, i4, new int[0]);
        MaterialCardViewHelper materialCardViewHelper = new MaterialCardViewHelper(this, attributeSet, i3, i4);
        this.f82632l = materialCardViewHelper;
        materialCardViewHelper.m75407M(super.getCardBackgroundColor());
        materialCardViewHelper.m75424c0(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        materialCardViewHelper.m75404J(typedArrayM77018i);
        typedArrayM77018i.recycle();
    }

    @NonNull
    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.f82632l.m75430l().getBounds());
        return rectF;
    }

    /* JADX INFO: renamed from: j */
    private void m75374j() {
        if (Build.VERSION.SDK_INT > 26) {
            this.f82632l.m75428k();
        }
    }

    @Override // androidx.cardview.widget.CardView
    @NonNull
    public ColorStateList getCardBackgroundColor() {
        return this.f82632l.m75431m();
    }

    @NonNull
    public ColorStateList getCardForegroundColor() {
        return this.f82632l.m75433n();
    }

    float getCardViewRadius() {
        return super.getRadius();
    }

    @Nullable
    public Drawable getCheckedIcon() {
        return this.f82632l.m75434o();
    }

    public int getCheckedIconGravity() {
        return this.f82632l.m75435p();
    }

    @Dimension
    public int getCheckedIconMargin() {
        return this.f82632l.m75436q();
    }

    @Dimension
    public int getCheckedIconSize() {
        return this.f82632l.m75437r();
    }

    @Nullable
    public ColorStateList getCheckedIconTint() {
        return this.f82632l.m75438s();
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.f82632l.m75401C().bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.f82632l.m75401C().left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.f82632l.m75401C().right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.f82632l.m75401C().top;
    }

    @FloatRange
    public float getProgress() {
        return this.f82632l.m75440w();
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.f82632l.m75439u();
    }

    public ColorStateList getRippleColor() {
        return this.f82632l.m75441x();
    }

    @Override // com.google.android.material.shape.Shapeable
    @NonNull
    public ShapeAppearanceModel getShapeAppearanceModel() {
        return this.f82632l.m75442y();
    }

    @ColorInt
    @Deprecated
    public int getStrokeColor() {
        return this.f82632l.m75443z();
    }

    @Nullable
    public ColorStateList getStrokeColorStateList() {
        return this.f82632l.m75399A();
    }

    @Dimension
    public int getStrokeWidth() {
        return this.f82632l.m75400B();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f82634n;
    }

    /* JADX INFO: renamed from: k */
    public boolean m75375k() {
        MaterialCardViewHelper materialCardViewHelper = this.f82632l;
        return materialCardViewHelper != null && materialCardViewHelper.m75403F();
    }

    /* JADX INFO: renamed from: l */
    public boolean m75376l() {
        return this.f82635o;
    }

    /* JADX INFO: renamed from: m */
    void m75377m(int i3, int i4, int i5, int i6) {
        super.m2123h(i3, i4, i5, i6);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f82632l.m75425g0();
        MaterialShapeUtils.m77591f(this, this.f82632l.m75430l());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i3) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i3 + 3);
        if (m75375k()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f82628q);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f82629r);
        }
        if (m75376l()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f82630s);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        accessibilityNodeInfo.setCheckable(m75375k());
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(isChecked());
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        this.f82632l.m75405K(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.f82633m) {
            if (!this.f82632l.m75402E()) {
                Log.i("MaterialCardView", "Setting a custom background is not supported.");
                this.f82632l.m75406L(true);
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(@ColorInt int i3) {
        this.f82632l.m75407M(ColorStateList.valueOf(i3));
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(@Nullable ColorStateList colorStateList) {
        this.f82632l.m75407M(colorStateList);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f3) {
        super.setCardElevation(f3);
        this.f82632l.m75427i0();
    }

    public void setCardForegroundColor(@Nullable ColorStateList colorStateList) {
        this.f82632l.m75408N(colorStateList);
    }

    public void setCheckable(boolean z2) {
        this.f82632l.m75409O(z2);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z2) {
        if (this.f82634n != z2) {
            toggle();
        }
    }

    public void setCheckedIcon(@Nullable Drawable drawable) {
        this.f82632l.m75412R(drawable);
    }

    public void setCheckedIconGravity(int i3) {
        if (this.f82632l.m75435p() != i3) {
            this.f82632l.m75413S(i3);
        }
    }

    public void setCheckedIconMargin(@Dimension int i3) {
        this.f82632l.m75414T(i3);
    }

    public void setCheckedIconMarginResource(@DimenRes int i3) {
        if (i3 != -1) {
            this.f82632l.m75414T(getResources().getDimensionPixelSize(i3));
        }
    }

    public void setCheckedIconResource(@DrawableRes int i3) {
        this.f82632l.m75412R(AppCompatResources.m875b(getContext(), i3));
    }

    public void setCheckedIconSize(@Dimension int i3) {
        this.f82632l.m75415U(i3);
    }

    public void setCheckedIconSizeResource(@DimenRes int i3) {
        if (i3 != 0) {
            this.f82632l.m75415U(getResources().getDimensionPixelSize(i3));
        }
    }

    public void setCheckedIconTint(@Nullable ColorStateList colorStateList) {
        this.f82632l.m75416V(colorStateList);
    }

    @Override // android.view.View
    public void setClickable(boolean z2) {
        super.setClickable(z2);
        MaterialCardViewHelper materialCardViewHelper = this.f82632l;
        if (materialCardViewHelper != null) {
            materialCardViewHelper.m75425g0();
        }
    }

    public void setDragged(boolean z2) {
        if (this.f82635o != z2) {
            this.f82635o = z2;
            refreshDrawableState();
            m75374j();
            invalidate();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f3) {
        super.setMaxCardElevation(f3);
        this.f82632l.m75429k0();
    }

    public void setOnCheckedChangeListener(@Nullable OnCheckedChangeListener onCheckedChangeListener) {
        this.f82636p = onCheckedChangeListener;
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z2) {
        super.setPreventCornerOverlap(z2);
        this.f82632l.m75429k0();
        this.f82632l.m75426h0();
    }

    public void setProgress(@FloatRange float f3) {
        this.f82632l.m75418X(f3);
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f3) {
        super.setRadius(f3);
        this.f82632l.m75417W(f3);
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        this.f82632l.m75419Y(colorStateList);
    }

    public void setRippleColorResource(@ColorRes int i3) {
        this.f82632l.m75419Y(AppCompatResources.m874a(getContext(), i3));
    }

    @Override // com.google.android.material.shape.Shapeable
    public void setShapeAppearanceModel(@NonNull ShapeAppearanceModel shapeAppearanceModel) {
        setClipToOutline(shapeAppearanceModel.m77614u(getBoundsAsRectF()));
        this.f82632l.m75420Z(shapeAppearanceModel);
    }

    public void setStrokeColor(@ColorInt int i3) {
        setStrokeColor(ColorStateList.valueOf(i3));
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.f82632l.m75421a0(colorStateList);
        invalidate();
    }

    public void setStrokeWidth(@Dimension int i3) {
        this.f82632l.m75423b0(i3);
        invalidate();
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z2) {
        super.setUseCompatPadding(z2);
        this.f82632l.m75429k0();
        this.f82632l.m75426h0();
    }

    @Override // android.widget.Checkable
    public void toggle() {
        if (m75375k() && isEnabled()) {
            this.f82634n = !this.f82634n;
            refreshDrawableState();
            m75374j();
            this.f82632l.m75411Q(this.f82634n, true);
            OnCheckedChangeListener onCheckedChangeListener = this.f82636p;
            if (onCheckedChangeListener != null) {
                onCheckedChangeListener.m75378a(this, this.f82634n);
            }
        }
    }
}
