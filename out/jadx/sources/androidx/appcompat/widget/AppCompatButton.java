package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;
import androidx.core.view.TintableBackgroundView;
import androidx.core.widget.AutoSizeableTextView;
import androidx.core.widget.TextViewCompat;
import androidx.core.widget.TintableCompoundDrawablesView;

/* JADX INFO: loaded from: classes12.dex */
public class AppCompatButton extends Button implements TintableBackgroundView, AutoSizeableTextView, TintableCompoundDrawablesView, EmojiCompatConfigurationView {

    /* JADX INFO: renamed from: b */
    private final AppCompatBackgroundHelper f3072b;

    /* JADX INFO: renamed from: c */
    private final AppCompatTextHelper f3073c;

    /* JADX INFO: renamed from: d */
    private AppCompatEmojiTextHelper f3074d;

    public AppCompatButton(Context context) {
        this(context, null);
    }

    public AppCompatButton(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.f1691r);
    }

    public AppCompatButton(Context context, AttributeSet attributeSet, int i3) {
        super(TintContextWrapper.m1826b(context), attributeSet, i3);
        ThemeUtils.m1819a(this, getContext());
        AppCompatBackgroundHelper appCompatBackgroundHelper = new AppCompatBackgroundHelper(this);
        this.f3072b = appCompatBackgroundHelper;
        appCompatBackgroundHelper.m1335e(attributeSet, i3);
        AppCompatTextHelper appCompatTextHelper = new AppCompatTextHelper(this);
        this.f3073c = appCompatTextHelper;
        appCompatTextHelper.m1473m(attributeSet, i3);
        appCompatTextHelper.m1463b();
        getEmojiTextViewHelper().m1391c(attributeSet, i3);
    }

    @NonNull
    private AppCompatEmojiTextHelper getEmojiTextViewHelper() {
        if (this.f3074d == null) {
            this.f3074d = new AppCompatEmojiTextHelper(this);
        }
        return this.f3074d;
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3072b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1332b();
        }
        AppCompatTextHelper appCompatTextHelper = this.f3073c;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1463b();
        }
    }

    @Override // android.widget.TextView
    @RestrictTo
    public int getAutoSizeMaxTextSize() {
        if (ViewUtils.f3606b) {
            return super.getAutoSizeMaxTextSize();
        }
        AppCompatTextHelper appCompatTextHelper = this.f3073c;
        if (appCompatTextHelper != null) {
            return appCompatTextHelper.m1465e();
        }
        return -1;
    }

    @Override // android.widget.TextView
    @RestrictTo
    public int getAutoSizeMinTextSize() {
        if (ViewUtils.f3606b) {
            return super.getAutoSizeMinTextSize();
        }
        AppCompatTextHelper appCompatTextHelper = this.f3073c;
        if (appCompatTextHelper != null) {
            return appCompatTextHelper.m1466f();
        }
        return -1;
    }

    @Override // android.widget.TextView
    @RestrictTo
    public int getAutoSizeStepGranularity() {
        if (ViewUtils.f3606b) {
            return super.getAutoSizeStepGranularity();
        }
        AppCompatTextHelper appCompatTextHelper = this.f3073c;
        if (appCompatTextHelper != null) {
            return appCompatTextHelper.m1467g();
        }
        return -1;
    }

    @Override // android.widget.TextView
    @RestrictTo
    public int[] getAutoSizeTextAvailableSizes() {
        if (ViewUtils.f3606b) {
            return super.getAutoSizeTextAvailableSizes();
        }
        AppCompatTextHelper appCompatTextHelper = this.f3073c;
        return appCompatTextHelper != null ? appCompatTextHelper.m1468h() : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    @RestrictTo
    public int getAutoSizeTextType() {
        if (ViewUtils.f3606b) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        AppCompatTextHelper appCompatTextHelper = this.f3073c;
        if (appCompatTextHelper != null) {
            return appCompatTextHelper.m1469i();
        }
        return 0;
    }

    @Override // android.widget.TextView
    @Nullable
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return TextViewCompat.m28769q(super.getCustomSelectionActionModeCallback());
    }

    @Nullable
    @RestrictTo
    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3072b;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.m1333c();
        }
        return null;
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3072b;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.m1334d();
        }
        return null;
    }

    @Nullable
    @RestrictTo
    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f3073c.m1470j();
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f3073c.m1471k();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        super.onLayout(z2, i3, i4, i5, i6);
        AppCompatTextHelper appCompatTextHelper = this.f3073c;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1475o(z2, i3, i4, i5, i6);
        }
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
        super.onTextChanged(charSequence, i3, i4, i5);
        AppCompatTextHelper appCompatTextHelper = this.f3073c;
        if (appCompatTextHelper == null || ViewUtils.f3606b || !appCompatTextHelper.m1472l()) {
            return;
        }
        this.f3073c.m1464c();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z2) {
        super.setAllCaps(z2);
        getEmojiTextViewHelper().m1392d(z2);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i3, int i4, int i5, int i6) {
        if (ViewUtils.f3606b) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i3, i4, i5, i6);
            return;
        }
        AppCompatTextHelper appCompatTextHelper = this.f3073c;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1480t(i3, i4, i5, i6);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i3) {
        if (ViewUtils.f3606b) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i3);
            return;
        }
        AppCompatTextHelper appCompatTextHelper = this.f3073c;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1481u(iArr, i3);
        }
    }

    @Override // android.widget.TextView
    @RestrictTo
    public void setAutoSizeTextTypeWithDefaults(int i3) {
        if (ViewUtils.f3606b) {
            super.setAutoSizeTextTypeWithDefaults(i3);
            return;
        }
        AppCompatTextHelper appCompatTextHelper = this.f3073c;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1482v(i3);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(@Nullable Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3072b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1336f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int i3) {
        super.setBackgroundResource(i3);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3072b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1337g(i3);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(@Nullable ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(TextViewCompat.m28770r(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z2) {
        getEmojiTextViewHelper().m1393e(z2);
    }

    @Override // android.widget.TextView
    public void setFilters(@NonNull InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m1389a(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z2) {
        AppCompatTextHelper appCompatTextHelper = this.f3073c;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1479s(z2);
        }
    }

    @RestrictTo
    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3072b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1339i(colorStateList);
        }
    }

    @RestrictTo
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3072b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1340j(mode);
        }
    }

    @Override // androidx.core.widget.TintableCompoundDrawablesView
    @RestrictTo
    public void setSupportCompoundDrawablesTintList(@Nullable ColorStateList colorStateList) {
        this.f3073c.m1483w(colorStateList);
        this.f3073c.m1463b();
    }

    @Override // androidx.core.widget.TintableCompoundDrawablesView
    @RestrictTo
    public void setSupportCompoundDrawablesTintMode(@Nullable PorterDuff.Mode mode) {
        this.f3073c.m1484x(mode);
        this.f3073c.m1463b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i3) {
        super.setTextAppearance(context, i3);
        AppCompatTextHelper appCompatTextHelper = this.f3073c;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1477q(context, i3);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i3, float f3) {
        if (ViewUtils.f3606b) {
            super.setTextSize(i3, f3);
            return;
        }
        AppCompatTextHelper appCompatTextHelper = this.f3073c;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1462A(i3, f3);
        }
    }
}
