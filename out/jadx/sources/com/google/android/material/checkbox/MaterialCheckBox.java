package com.google.android.material.checkbox;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.widget.CompoundButtonCompat;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat;
import com.google.android.material.R;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.drawable.DrawableUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p359d.AbstractC22951a;
import p359d.AbstractC22953c;

/* JADX INFO: loaded from: classes14.dex */
public class MaterialCheckBox extends AppCompatCheckBox {

    /* JADX INFO: renamed from: A */
    private static final int f82750A = R.style.f81570I;

    /* JADX INFO: renamed from: B */
    private static final int[] f82751B = {R.attr.f81241v0};

    /* JADX INFO: renamed from: C */
    private static final int[] f82752C;

    /* JADX INFO: renamed from: D */
    private static final int[][] f82753D;

    /* JADX INFO: renamed from: E */
    private static final int f82754E;

    /* JADX INFO: renamed from: g */
    private final LinkedHashSet f82755g;

    /* JADX INFO: renamed from: h */
    private final LinkedHashSet f82756h;

    /* JADX INFO: renamed from: i */
    private ColorStateList f82757i;

    /* JADX INFO: renamed from: j */
    private boolean f82758j;

    /* JADX INFO: renamed from: k */
    private boolean f82759k;

    /* JADX INFO: renamed from: l */
    private boolean f82760l;

    /* JADX INFO: renamed from: m */
    private CharSequence f82761m;

    /* JADX INFO: renamed from: n */
    private Drawable f82762n;

    /* JADX INFO: renamed from: o */
    private Drawable f82763o;

    /* JADX INFO: renamed from: p */
    private boolean f82764p;

    /* JADX INFO: renamed from: q */
    ColorStateList f82765q;

    /* JADX INFO: renamed from: r */
    ColorStateList f82766r;

    /* JADX INFO: renamed from: s */
    private PorterDuff.Mode f82767s;

    /* JADX INFO: renamed from: t */
    private int f82768t;

    /* JADX INFO: renamed from: u */
    private int[] f82769u;

    /* JADX INFO: renamed from: v */
    private boolean f82770v;

    /* JADX INFO: renamed from: w */
    private CharSequence f82771w;

    /* JADX INFO: renamed from: x */
    private CompoundButton.OnCheckedChangeListener f82772x;

    /* JADX INFO: renamed from: y */
    private final AnimatedVectorDrawableCompat f82773y;

    /* JADX INFO: renamed from: z */
    private final Animatable2Compat.AnimationCallback f82774z;

    /* JADX INFO: loaded from: classes13.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface CheckedState {
    }

    /* JADX INFO: loaded from: classes13.dex */
    public interface OnCheckedStateChangedListener {
        /* JADX INFO: renamed from: a */
        void m75623a(MaterialCheckBox materialCheckBox, int i3);
    }

    /* JADX INFO: loaded from: classes13.dex */
    public interface OnErrorChangedListener {
        /* JADX INFO: renamed from: a */
        void m75624a(MaterialCheckBox materialCheckBox, boolean z2);
    }

    /* JADX INFO: loaded from: classes10.dex */
    static class SavedState extends View.BaseSavedState {

        @NonNull
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.google.android.material.checkbox.MaterialCheckBox.SavedState.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i3) {
                return new SavedState[i3];
            }
        };

        /* JADX INFO: renamed from: b */
        int f82776b;

        private SavedState(Parcel parcel) {
            super(parcel);
            this.f82776b = ((Integer) parcel.readValue(getClass().getClassLoader())).intValue();
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        /* JADX INFO: renamed from: c */
        private String m75625c() {
            int i3 = this.f82776b;
            if (i3 != 1) {
                return i3 != 2 ? "unchecked" : "indeterminate";
            }
            return "checked";
        }

        public String toString() {
            return "MaterialCheckBox.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " CheckedState=" + m75625c() + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeValue(Integer.valueOf(this.f82776b));
        }
    }

    static {
        int i3 = R.attr.f81239u0;
        f82752C = new int[]{i3};
        f82753D = new int[][]{new int[]{android.R.attr.state_enabled, i3}, new int[]{android.R.attr.state_enabled, android.R.attr.state_checked}, new int[]{android.R.attr.state_enabled, -16842912}, new int[]{-16842910, android.R.attr.state_checked}, new int[]{-16842910, -16842912}};
        f82754E = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");
    }

    public MaterialCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.f81212h);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialCheckBox(Context context, AttributeSet attributeSet, int i3) {
        int i4 = f82750A;
        super(MaterialThemeOverlay.m78534c(context, attributeSet, i3, i4), attributeSet, i3);
        this.f82755g = new LinkedHashSet();
        this.f82756h = new LinkedHashSet();
        this.f82773y = AnimatedVectorDrawableCompat.m41137a(getContext(), R.drawable.mtrl_checkbox_button_checked_unchecked);
        this.f82774z = new Animatable2Compat.AnimationCallback() { // from class: com.google.android.material.checkbox.MaterialCheckBox.1
            @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat.AnimationCallback
            /* JADX INFO: renamed from: b */
            public void mo41135b(Drawable drawable) {
                super.mo41135b(drawable);
                ColorStateList colorStateList = MaterialCheckBox.this.f82765q;
                if (colorStateList != null) {
                    DrawableCompat.m27196o(drawable, colorStateList);
                }
            }

            @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat.AnimationCallback
            /* JADX INFO: renamed from: c */
            public void mo41136c(Drawable drawable) {
                super.mo41136c(drawable);
                MaterialCheckBox materialCheckBox = MaterialCheckBox.this;
                ColorStateList colorStateList = materialCheckBox.f82765q;
                if (colorStateList != null) {
                    DrawableCompat.m27195n(drawable, colorStateList.getColorForState(materialCheckBox.f82769u, MaterialCheckBox.this.f82765q.getDefaultColor()));
                }
            }
        };
        Context context2 = getContext();
        this.f82762n = CompoundButtonCompat.m28653a(this);
        this.f82765q = getSuperButtonTintList();
        setSupportButtonTintList(null);
        TintTypedArray tintTypedArrayM77019j = ThemeEnforcement.m77019j(context2, attributeSet, R.styleable.f82121v4, i3, i4, new int[0]);
        this.f82763o = tintTypedArrayM77019j.m1837g(R.styleable.f82154y4);
        if (this.f82762n != null && ThemeEnforcement.m77016g(context2) && m75616c(tintTypedArrayM77019j)) {
            super.setButtonDrawable((Drawable) null);
            this.f82762n = AppCompatResources.m875b(context2, R.drawable.mtrl_checkbox_button);
            this.f82764p = true;
            if (this.f82763o == null) {
                this.f82763o = AppCompatResources.m875b(context2, R.drawable.mtrl_checkbox_button_icon);
            }
        }
        this.f82766r = MaterialResources.m77340b(context2, tintTypedArrayM77019j, R.styleable.f82165z4);
        this.f82767s = ViewUtils.m77052q(tintTypedArrayM77019j.m1841k(R.styleable.f81616A4, -1), PorterDuff.Mode.SRC_IN);
        this.f82758j = tintTypedArrayM77019j.m1831a(R.styleable.f81671F4, false);
        this.f82759k = tintTypedArrayM77019j.m1831a(R.styleable.f81627B4, true);
        this.f82760l = tintTypedArrayM77019j.m1831a(R.styleable.f81660E4, false);
        this.f82761m = tintTypedArrayM77019j.m1846p(R.styleable.f81649D4);
        if (tintTypedArrayM77019j.m1849s(R.styleable.f81638C4)) {
            setCheckedState(tintTypedArrayM77019j.m1841k(R.styleable.f81638C4, 0));
        }
        tintTypedArrayM77019j.m1850w();
        m75617e();
    }

    /* JADX INFO: renamed from: c */
    private boolean m75616c(TintTypedArray tintTypedArray) {
        return tintTypedArray.m1844n(R.styleable.f82132w4, 0) == f82754E && tintTypedArray.m1844n(R.styleable.f82143x4, 0) == 0;
    }

    /* JADX INFO: renamed from: e */
    private void m75617e() {
        this.f82762n = DrawableUtils.m76549d(this.f82762n, this.f82765q, CompoundButtonCompat.m28655c(this));
        this.f82763o = DrawableUtils.m76549d(this.f82763o, this.f82766r, this.f82767s);
        m75619g();
        m75620h();
        super.setButtonDrawable(DrawableUtils.m76546a(this.f82762n, this.f82763o));
        refreshDrawableState();
    }

    /* JADX INFO: renamed from: f */
    private void m75618f() {
        if (Build.VERSION.SDK_INT < 30 || this.f82771w != null) {
            return;
        }
        super.setStateDescription(getButtonStateDescription());
    }

    /* JADX INFO: renamed from: g */
    private void m75619g() {
        AnimatedVectorDrawableCompat animatedVectorDrawableCompat;
        if (this.f82764p) {
            AnimatedVectorDrawableCompat animatedVectorDrawableCompat2 = this.f82773y;
            if (animatedVectorDrawableCompat2 != null) {
                animatedVectorDrawableCompat2.m41145h(this.f82774z);
                this.f82773y.m41144d(this.f82774z);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                Drawable drawable = this.f82762n;
                if (!(drawable instanceof AnimatedStateListDrawable) || (animatedVectorDrawableCompat = this.f82773y) == null) {
                    return;
                }
                ((AnimatedStateListDrawable) drawable).addTransition(R.id.f81423b, R.id.f81458s0, animatedVectorDrawableCompat, false);
                ((AnimatedStateListDrawable) this.f82762n).addTransition(R.id.f81441k, R.id.f81458s0, this.f82773y, false);
            }
        }
    }

    @NonNull
    private String getButtonStateDescription() {
        int i3 = this.f82768t;
        if (i3 == 1) {
            return getResources().getString(R.string.f81558w);
        }
        return i3 == 0 ? getResources().getString(R.string.f81560y) : getResources().getString(R.string.f81559x);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f82757i == null) {
            int[][] iArr = f82753D;
            int[] iArr2 = new int[iArr.length];
            int iM75901d = MaterialColors.m75901d(this, R.attr.f81216j);
            int iM75901d2 = MaterialColors.m75901d(this, R.attr.f81220l);
            int iM75901d3 = MaterialColors.m75901d(this, R.attr.f81238u);
            int iM75901d4 = MaterialColors.m75901d(this, R.attr.f81230q);
            iArr2[0] = MaterialColors.m75909l(iM75901d3, iM75901d2, 1.0f);
            iArr2[1] = MaterialColors.m75909l(iM75901d3, iM75901d, 1.0f);
            iArr2[2] = MaterialColors.m75909l(iM75901d3, iM75901d4, 0.54f);
            iArr2[3] = MaterialColors.m75909l(iM75901d3, iM75901d4, 0.38f);
            iArr2[4] = MaterialColors.m75909l(iM75901d3, iM75901d4, 0.38f);
            this.f82757i = new ColorStateList(iArr, iArr2);
        }
        return this.f82757i;
    }

    @Nullable
    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.f82765q;
        if (colorStateList != null) {
            return colorStateList;
        }
        return super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    /* JADX INFO: renamed from: h */
    private void m75620h() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        Drawable drawable = this.f82762n;
        if (drawable != null && (colorStateList2 = this.f82765q) != null) {
            DrawableCompat.m27196o(drawable, colorStateList2);
        }
        Drawable drawable2 = this.f82763o;
        if (drawable2 == null || (colorStateList = this.f82766r) == null) {
            return;
        }
        DrawableCompat.m27196o(drawable2, colorStateList);
    }

    /* JADX INFO: renamed from: i */
    private void m75621i() {
    }

    /* JADX INFO: renamed from: d */
    public boolean m75622d() {
        return this.f82760l;
    }

    @Override // android.widget.CompoundButton
    @Nullable
    public Drawable getButtonDrawable() {
        return this.f82762n;
    }

    @Nullable
    public Drawable getButtonIconDrawable() {
        return this.f82763o;
    }

    @Nullable
    public ColorStateList getButtonIconTintList() {
        return this.f82766r;
    }

    @NonNull
    public PorterDuff.Mode getButtonIconTintMode() {
        return this.f82767s;
    }

    @Override // android.widget.CompoundButton
    @Nullable
    public ColorStateList getButtonTintList() {
        return this.f82765q;
    }

    public int getCheckedState() {
        return this.f82768t;
    }

    @Nullable
    public CharSequence getErrorAccessibilityLabel() {
        return this.f82761m;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public boolean isChecked() {
        return this.f82768t == 1;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f82758j && this.f82765q == null && this.f82766r == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i3) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i3 + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f82751B);
        }
        if (m75622d()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f82752C);
        }
        this.f82769u = DrawableUtils.m76551f(iArrOnCreateDrawableState);
        m75621i();
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        Drawable drawableM28653a;
        if (!this.f82759k || !TextUtils.isEmpty(getText()) || (drawableM28653a = CompoundButtonCompat.m28653a(this)) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - drawableM28653a.getIntrinsicWidth()) / 2) * (ViewUtils.m77050o(this) ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = drawableM28653a.getBounds();
            DrawableCompat.m27193l(getBackground(), bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && m75622d()) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.f82761m));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setCheckedState(savedState.f82776b);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f82776b = getCheckedState();
        return savedState;
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(@DrawableRes int i3) {
        setButtonDrawable(AppCompatResources.m875b(getContext(), i3));
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(@Nullable Drawable drawable) {
        this.f82762n = drawable;
        this.f82764p = false;
        m75617e();
    }

    public void setButtonIconDrawable(@Nullable Drawable drawable) {
        this.f82763o = drawable;
        m75617e();
    }

    public void setButtonIconDrawableResource(@DrawableRes int i3) {
        setButtonIconDrawable(AppCompatResources.m875b(getContext(), i3));
    }

    public void setButtonIconTintList(@Nullable ColorStateList colorStateList) {
        if (this.f82766r == colorStateList) {
            return;
        }
        this.f82766r = colorStateList;
        m75617e();
    }

    public void setButtonIconTintMode(@NonNull PorterDuff.Mode mode) {
        if (this.f82767s == mode) {
            return;
        }
        this.f82767s = mode;
        m75617e();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(@Nullable ColorStateList colorStateList) {
        if (this.f82765q == colorStateList) {
            return;
        }
        this.f82765q = colorStateList;
        m75617e();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(@Nullable PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        m75617e();
    }

    public void setCenterIfNoTextEnabled(boolean z2) {
        this.f82759k = z2;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z2) {
        setCheckedState(z2 ? 1 : 0);
    }

    public void setCheckedState(int i3) {
        AutofillManager autofillManagerM143689a;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.f82768t != i3) {
            this.f82768t = i3;
            super.setChecked(i3 == 1);
            refreshDrawableState();
            m75618f();
            if (this.f82770v) {
                return;
            }
            this.f82770v = true;
            LinkedHashSet linkedHashSet = this.f82756h;
            if (linkedHashSet != null) {
                Iterator it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    ((OnCheckedStateChangedListener) it.next()).m75623a(this, this.f82768t);
                }
            }
            if (this.f82768t != 2 && (onCheckedChangeListener = this.f82772x) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            if (Build.VERSION.SDK_INT >= 26 && (autofillManagerM143689a = AbstractC22953c.m143689a(getContext().getSystemService(AbstractC22951a.m143687a()))) != null) {
                autofillManagerM143689a.notifyValueChanged(this);
            }
            this.f82770v = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z2) {
        super.setEnabled(z2);
        m75621i();
    }

    public void setErrorAccessibilityLabel(@Nullable CharSequence charSequence) {
        this.f82761m = charSequence;
    }

    public void setErrorAccessibilityLabelResource(@StringRes int i3) {
        setErrorAccessibilityLabel(i3 != 0 ? getResources().getText(i3) : null);
    }

    public void setErrorShown(boolean z2) {
        if (this.f82760l == z2) {
            return;
        }
        this.f82760l = z2;
        refreshDrawableState();
        Iterator it = this.f82755g.iterator();
        while (it.hasNext()) {
            ((OnErrorChangedListener) it.next()).m75624a(this, this.f82760l);
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(@Nullable CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f82772x = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    @RequiresApi
    public void setStateDescription(@Nullable CharSequence charSequence) {
        this.f82771w = charSequence;
        if (charSequence == null) {
            m75618f();
        } else {
            super.setStateDescription(charSequence);
        }
    }

    public void setUseMaterialThemeColors(boolean z2) {
        this.f82758j = z2;
        if (z2) {
            CompoundButtonCompat.m28656d(this, getMaterialThemeColorsTintList());
        } else {
            CompoundButtonCompat.m28656d(this, null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }
}
