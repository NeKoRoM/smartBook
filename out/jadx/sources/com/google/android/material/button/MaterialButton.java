package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.Shapeable;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes6.dex */
public class MaterialButton extends AppCompatButton implements Checkable, Shapeable {

    /* JADX INFO: renamed from: t */
    private static final int[] f82567t = {R.attr.state_checkable};

    /* JADX INFO: renamed from: u */
    private static final int[] f82568u = {R.attr.state_checked};

    /* JADX INFO: renamed from: v */
    private static final int f82569v = com.google.android.material.R.style.f81565D;

    /* JADX INFO: renamed from: f */
    private final MaterialButtonHelper f82570f;

    /* JADX INFO: renamed from: g */
    private final LinkedHashSet f82571g;

    /* JADX INFO: renamed from: h */
    private OnPressedChangeListener f82572h;

    /* JADX INFO: renamed from: i */
    private PorterDuff.Mode f82573i;

    /* JADX INFO: renamed from: j */
    private ColorStateList f82574j;

    /* JADX INFO: renamed from: k */
    private Drawable f82575k;

    /* JADX INFO: renamed from: l */
    private String f82576l;

    /* JADX INFO: renamed from: m */
    private int f82577m;

    /* JADX INFO: renamed from: n */
    private int f82578n;

    /* JADX INFO: renamed from: o */
    private int f82579o;

    /* JADX INFO: renamed from: p */
    private int f82580p;

    /* JADX INFO: renamed from: q */
    private boolean f82581q;

    /* JADX INFO: renamed from: r */
    private boolean f82582r;

    /* JADX INFO: renamed from: s */
    private int f82583s;

    @Retention(RetentionPolicy.SOURCE)
    public @interface IconGravity {
    }

    @RequiresApi
    @RestrictTo
    public final class InspectionCompanion implements android.view.inspector.InspectionCompanion<MaterialButton> {

        /* JADX INFO: renamed from: a */
        private boolean f82584a;

        /* JADX INFO: renamed from: b */
        private int f82585b;

        @Override // android.view.inspector.InspectionCompanion
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void readProperties(MaterialButton materialButton, PropertyReader propertyReader) {
            if (!this.f82584a) {
                throw AbstractC10463c.m75370a();
            }
            propertyReader.readInt(this.f82585b, materialButton.getIconPadding());
        }

        @Override // android.view.inspector.InspectionCompanion
        public void mapProperties(PropertyMapper propertyMapper) {
            this.f82585b = propertyMapper.mapInt("iconPadding", com.google.android.material.R.attr.f81172E);
            this.f82584a = true;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public interface OnCheckedChangeListener {
        /* JADX INFO: renamed from: a */
        void m75295a(MaterialButton materialButton, boolean z2);
    }

    /* JADX INFO: loaded from: classes3.dex */
    interface OnPressedChangeListener {
        /* JADX INFO: renamed from: a */
        void mo75296a(MaterialButton materialButton, boolean z2);
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: com.google.android.material.button.MaterialButton.SavedState.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i3) {
                return new SavedState[i3];
            }
        };

        /* JADX INFO: renamed from: d */
        boolean f82586d;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                getClass().getClassLoader();
            }
            m75297d(parcel);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        /* JADX INFO: renamed from: d */
        private void m75297d(Parcel parcel) {
            this.f82586d = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeInt(this.f82586d ? 1 : 0);
        }
    }

    public MaterialButton(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, com.google.android.material.R.attr.f81181J);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButton(Context context, AttributeSet attributeSet, int i3) {
        int i4 = f82569v;
        super(MaterialThemeOverlay.m78534c(context, attributeSet, i3, i4), attributeSet, i3);
        this.f82571g = new LinkedHashSet();
        this.f82581q = false;
        this.f82582r = false;
        Context context2 = getContext();
        TypedArray typedArrayM77018i = ThemeEnforcement.m77018i(context2, attributeSet, com.google.android.material.R.styleable.f82054p3, i3, i4, new int[0]);
        this.f82580p = typedArrayM77018i.getDimensionPixelSize(com.google.android.material.R.styleable.f81637C3, 0);
        this.f82573i = ViewUtils.m77052q(typedArrayM77018i.getInt(com.google.android.material.R.styleable.f81670F3, -1), PorterDuff.Mode.SRC_IN);
        this.f82574j = MaterialResources.m77339a(getContext(), typedArrayM77018i, com.google.android.material.R.styleable.f81659E3);
        this.f82575k = MaterialResources.m77343e(getContext(), typedArrayM77018i, com.google.android.material.R.styleable.f81615A3);
        this.f82583s = typedArrayM77018i.getInteger(com.google.android.material.R.styleable.f81626B3, 1);
        this.f82577m = typedArrayM77018i.getDimensionPixelSize(com.google.android.material.R.styleable.f81648D3, 0);
        MaterialButtonHelper materialButtonHelper = new MaterialButtonHelper(this, ShapeAppearanceModel.m77598e(context2, attributeSet, i3, i4).m77641m());
        this.f82570f = materialButtonHelper;
        materialButtonHelper.m75330r(typedArrayM77018i);
        typedArrayM77018i.recycle();
        setCompoundDrawablePadding(this.f82580p);
        m75291h(this.f82575k != null);
    }

    /* JADX INFO: renamed from: b */
    private boolean m75285b() {
        int i3 = this.f82583s;
        return i3 == 3 || i3 == 4;
    }

    /* JADX INFO: renamed from: c */
    private boolean m75286c() {
        int i3 = this.f82583s;
        return i3 == 1 || i3 == 2;
    }

    /* JADX INFO: renamed from: d */
    private boolean m75287d() {
        int i3 = this.f82583s;
        return i3 == 16 || i3 == 32;
    }

    /* JADX INFO: renamed from: e */
    private boolean m75288e() {
        return ViewCompat.m27870F(this) == 1;
    }

    /* JADX INFO: renamed from: f */
    private boolean m75289f() {
        MaterialButtonHelper materialButtonHelper = this.f82570f;
        return (materialButtonHelper == null || materialButtonHelper.m75327o()) ? false : true;
    }

    /* JADX INFO: renamed from: g */
    private void m75290g() {
        if (m75286c()) {
            TextViewCompat.m28762j(this, this.f82575k, null, null, null);
        } else if (m75285b()) {
            TextViewCompat.m28762j(this, null, null, this.f82575k, null);
        } else if (m75287d()) {
            TextViewCompat.m28762j(this, null, this.f82575k, null, null);
        }
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        if (textAlignment == 1) {
            return getGravityTextAlignment();
        }
        if (textAlignment == 6 || textAlignment == 3) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        if (gravity != 1) {
            return (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float fMax = 0.0f;
        for (int i3 = 0; i3 < lineCount; i3++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i3));
        }
        return (int) Math.ceil(fMax);
    }

    /* JADX INFO: renamed from: h */
    private void m75291h(boolean z2) {
        Drawable drawable = this.f82575k;
        if (drawable != null) {
            Drawable drawableMutate = DrawableCompat.m27199r(drawable).mutate();
            this.f82575k = drawableMutate;
            DrawableCompat.m27196o(drawableMutate, this.f82574j);
            PorterDuff.Mode mode = this.f82573i;
            if (mode != null) {
                DrawableCompat.m27197p(this.f82575k, mode);
            }
            int intrinsicWidth = this.f82577m;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.f82575k.getIntrinsicWidth();
            }
            int intrinsicHeight = this.f82577m;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f82575k.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f82575k;
            int i3 = this.f82578n;
            int i4 = this.f82579o;
            drawable2.setBounds(i3, i4, intrinsicWidth + i3, intrinsicHeight + i4);
            this.f82575k.setVisible(true, z2);
        }
        if (z2) {
            m75290g();
            return;
        }
        Drawable[] drawableArrM28753a = TextViewCompat.m28753a(this);
        Drawable drawable3 = drawableArrM28753a[0];
        Drawable drawable4 = drawableArrM28753a[1];
        Drawable drawable5 = drawableArrM28753a[2];
        if ((!m75286c() || drawable3 == this.f82575k) && ((!m75285b() || drawable5 == this.f82575k) && (!m75287d() || drawable4 == this.f82575k))) {
            return;
        }
        m75290g();
    }

    /* JADX INFO: renamed from: i */
    private void m75292i(int i3, int i4) {
        if (this.f82575k == null || getLayout() == null) {
            return;
        }
        if (!m75286c() && !m75285b()) {
            if (m75287d()) {
                this.f82578n = 0;
                if (this.f82583s == 16) {
                    this.f82579o = 0;
                    m75291h(false);
                    return;
                }
                int intrinsicHeight = this.f82577m;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.f82575k.getIntrinsicHeight();
                }
                int iMax = Math.max(0, (((((i4 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.f82580p) - getPaddingBottom()) / 2);
                if (this.f82579o != iMax) {
                    this.f82579o = iMax;
                    m75291h(false);
                    return;
                }
                return;
            }
            return;
        }
        this.f82579o = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i5 = this.f82583s;
        if (i5 == 1 || i5 == 3 || ((i5 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i5 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.f82578n = 0;
            m75291h(false);
            return;
        }
        int intrinsicWidth = this.f82577m;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.f82575k.getIntrinsicWidth();
        }
        int textLayoutWidth = ((((i3 - getTextLayoutWidth()) - ViewCompat.m27878J(this)) - intrinsicWidth) - this.f82580p) - ViewCompat.m27880K(this);
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            textLayoutWidth /= 2;
        }
        if (m75288e() != (this.f82583s == 4)) {
            textLayoutWidth = -textLayoutWidth;
        }
        if (this.f82578n != textLayoutWidth) {
            this.f82578n = textLayoutWidth;
            m75291h(false);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m75293a() {
        MaterialButtonHelper materialButtonHelper = this.f82570f;
        return materialButtonHelper != null && materialButtonHelper.m75328p();
    }

    @NonNull
    String getA11yClassName() {
        if (TextUtils.isEmpty(this.f82576l)) {
            return (m75293a() ? CompoundButton.class : Button.class).getName();
        }
        return this.f82576l;
    }

    @Override // android.view.View
    @Nullable
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    @Nullable
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    @Px
    public int getCornerRadius() {
        if (m75289f()) {
            return this.f82570f.m75316b();
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f82575k;
    }

    public int getIconGravity() {
        return this.f82583s;
    }

    @Px
    public int getIconPadding() {
        return this.f82580p;
    }

    @Px
    public int getIconSize() {
        return this.f82577m;
    }

    public ColorStateList getIconTint() {
        return this.f82574j;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f82573i;
    }

    @Dimension
    public int getInsetBottom() {
        return this.f82570f.m75317c();
    }

    @Dimension
    public int getInsetTop() {
        return this.f82570f.m75318d();
    }

    @Nullable
    public ColorStateList getRippleColor() {
        if (m75289f()) {
            return this.f82570f.m75321h();
        }
        return null;
    }

    @Override // com.google.android.material.shape.Shapeable
    @NonNull
    public ShapeAppearanceModel getShapeAppearanceModel() {
        if (m75289f()) {
            return this.f82570f.m75322i();
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (m75289f()) {
            return this.f82570f.m75323j();
        }
        return null;
    }

    @Px
    public int getStrokeWidth() {
        if (m75289f()) {
            return this.f82570f.m75324k();
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    @Nullable
    @RestrictTo
    public ColorStateList getSupportBackgroundTintList() {
        return m75289f() ? this.f82570f.m75325l() : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return m75289f() ? this.f82570f.m75326m() : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f82581q;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (m75289f()) {
            MaterialShapeUtils.m77591f(this, this.f82570f.m75320f());
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i3) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i3 + 2);
        if (m75293a()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f82567t);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f82568u);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(m75293a());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        MaterialButtonHelper materialButtonHelper;
        super.onLayout(z2, i3, i4, i5, i6);
        if (Build.VERSION.SDK_INT == 21 && (materialButtonHelper = this.f82570f) != null) {
            materialButtonHelper.m75315J(i6 - i4, i5 - i3);
        }
        m75292i(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m28827c());
        setChecked(savedState.f82586d);
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f82586d = this.f82581q;
        return savedState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
        super.onTextChanged(charSequence, i3, i4, i5);
        m75292i(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public boolean performClick() {
        if (this.f82570f.m75329q()) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f82575k != null) {
            if (this.f82575k.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    void setA11yClassName(@Nullable String str) {
        this.f82576l = str;
    }

    @Override // android.view.View
    public void setBackground(@NonNull Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(@ColorInt int i3) {
        if (m75289f()) {
            this.f82570f.m75331s(i3);
        } else {
            super.setBackgroundColor(i3);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundDrawable(@NonNull Drawable drawable) {
        if (!m75289f()) {
            super.setBackgroundDrawable(drawable);
        } else {
            if (drawable == getBackground()) {
                getBackground().setState(drawable.getState());
                return;
            }
            Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
            this.f82570f.m75332t();
            super.setBackgroundDrawable(drawable);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundResource(@DrawableRes int i3) {
        setBackgroundDrawable(i3 != 0 ? AppCompatResources.m875b(getContext(), i3) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z2) {
        if (m75289f()) {
            this.f82570f.m75333u(z2);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z2) {
        if (m75293a() && isEnabled() && this.f82581q != z2) {
            this.f82581q = z2;
            refreshDrawableState();
            if (getParent() instanceof MaterialButtonToggleGroup) {
                ((MaterialButtonToggleGroup) getParent()).m75358n(this, this.f82581q);
            }
            if (this.f82582r) {
                return;
            }
            this.f82582r = true;
            Iterator it = this.f82571g.iterator();
            while (it.hasNext()) {
                ((OnCheckedChangeListener) it.next()).m75295a(this, this.f82581q);
            }
            this.f82582r = false;
        }
    }

    public void setCornerRadius(@Px int i3) {
        if (m75289f()) {
            this.f82570f.m75334v(i3);
        }
    }

    public void setCornerRadiusResource(@DimenRes int i3) {
        if (m75289f()) {
            setCornerRadius(getResources().getDimensionPixelSize(i3));
        }
    }

    @Override // android.view.View
    @RequiresApi
    public void setElevation(float f3) {
        super.setElevation(f3);
        if (m75289f()) {
            this.f82570f.m75320f().m77559Z(f3);
        }
    }

    public void setIcon(@Nullable Drawable drawable) {
        if (this.f82575k != drawable) {
            this.f82575k = drawable;
            m75291h(true);
            m75292i(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i3) {
        if (this.f82583s != i3) {
            this.f82583s = i3;
            m75292i(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(@Px int i3) {
        if (this.f82580p != i3) {
            this.f82580p = i3;
            setCompoundDrawablePadding(i3);
        }
    }

    public void setIconResource(@DrawableRes int i3) {
        setIcon(i3 != 0 ? AppCompatResources.m875b(getContext(), i3) : null);
    }

    public void setIconSize(@Px int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.f82577m != i3) {
            this.f82577m = i3;
            m75291h(true);
        }
    }

    public void setIconTint(@Nullable ColorStateList colorStateList) {
        if (this.f82574j != colorStateList) {
            this.f82574j = colorStateList;
            m75291h(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f82573i != mode) {
            this.f82573i = mode;
            m75291h(false);
        }
    }

    public void setIconTintResource(@ColorRes int i3) {
        setIconTint(AppCompatResources.m874a(getContext(), i3));
    }

    public void setInsetBottom(@Dimension int i3) {
        this.f82570f.m75335w(i3);
    }

    public void setInsetTop(@Dimension int i3) {
        this.f82570f.m75336x(i3);
    }

    void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    void setOnPressedChangeListenerInternal(@Nullable OnPressedChangeListener onPressedChangeListener) {
        this.f82572h = onPressedChangeListener;
    }

    @Override // android.view.View
    public void setPressed(boolean z2) {
        OnPressedChangeListener onPressedChangeListener = this.f82572h;
        if (onPressedChangeListener != null) {
            onPressedChangeListener.mo75296a(this, z2);
        }
        super.setPressed(z2);
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        if (m75289f()) {
            this.f82570f.m75337y(colorStateList);
        }
    }

    public void setRippleColorResource(@ColorRes int i3) {
        if (m75289f()) {
            setRippleColor(AppCompatResources.m874a(getContext(), i3));
        }
    }

    @Override // com.google.android.material.shape.Shapeable
    public void setShapeAppearanceModel(@NonNull ShapeAppearanceModel shapeAppearanceModel) {
        if (!m75289f()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.f82570f.m75338z(shapeAppearanceModel);
    }

    void setShouldDrawSurfaceColorStroke(boolean z2) {
        if (m75289f()) {
            this.f82570f.m75309A(z2);
        }
    }

    public void setStrokeColor(@Nullable ColorStateList colorStateList) {
        if (m75289f()) {
            this.f82570f.m75310B(colorStateList);
        }
    }

    public void setStrokeColorResource(@ColorRes int i3) {
        if (m75289f()) {
            setStrokeColor(AppCompatResources.m874a(getContext(), i3));
        }
    }

    public void setStrokeWidth(@Px int i3) {
        if (m75289f()) {
            this.f82570f.m75311C(i3);
        }
    }

    public void setStrokeWidthResource(@DimenRes int i3) {
        if (m75289f()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i3));
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    @RestrictTo
    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        if (m75289f()) {
            this.f82570f.m75312D(colorStateList);
        } else {
            super.setSupportBackgroundTintList(colorStateList);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    @RestrictTo
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        if (m75289f()) {
            this.f82570f.m75313E(mode);
        } else {
            super.setSupportBackgroundTintMode(mode);
        }
    }

    @Override // android.view.View
    @RequiresApi
    public void setTextAlignment(int i3) {
        super.setTextAlignment(i3);
        m75292i(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z2) {
        this.f82570f.m75314F(z2);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f82581q);
    }
}
