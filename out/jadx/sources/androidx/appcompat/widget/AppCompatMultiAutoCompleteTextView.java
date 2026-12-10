package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.MultiAutoCompleteTextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.TintableBackgroundView;
import androidx.core.widget.TintableCompoundDrawablesView;

/* JADX INFO: loaded from: classes9.dex */
public class AppCompatMultiAutoCompleteTextView extends MultiAutoCompleteTextView implements TintableBackgroundView, EmojiCompatConfigurationView, TintableCompoundDrawablesView {

    /* JADX INFO: renamed from: f */
    private static final int[] f3123f = {R.attr.popupBackground};

    /* JADX INFO: renamed from: b */
    private final AppCompatBackgroundHelper f3124b;

    /* JADX INFO: renamed from: c */
    private final AppCompatTextHelper f3125c;

    /* JADX INFO: renamed from: d */
    private final AppCompatEmojiEditTextHelper f3126d;

    public AppCompatMultiAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, androidx.appcompat.R.attr.f1690q);
    }

    public AppCompatMultiAutoCompleteTextView(Context context, AttributeSet attributeSet, int i3) {
        super(TintContextWrapper.m1826b(context), attributeSet, i3);
        ThemeUtils.m1819a(this, getContext());
        TintTypedArray tintTypedArrayM1830v = TintTypedArray.m1830v(getContext(), attributeSet, f3123f, i3, 0);
        if (tintTypedArrayM1830v.m1849s(0)) {
            setDropDownBackgroundDrawable(tintTypedArrayM1830v.m1837g(0));
        }
        tintTypedArrayM1830v.m1850w();
        AppCompatBackgroundHelper appCompatBackgroundHelper = new AppCompatBackgroundHelper(this);
        this.f3124b = appCompatBackgroundHelper;
        appCompatBackgroundHelper.m1335e(attributeSet, i3);
        AppCompatTextHelper appCompatTextHelper = new AppCompatTextHelper(this);
        this.f3125c = appCompatTextHelper;
        appCompatTextHelper.m1473m(attributeSet, i3);
        appCompatTextHelper.m1463b();
        AppCompatEmojiEditTextHelper appCompatEmojiEditTextHelper = new AppCompatEmojiEditTextHelper(this);
        this.f3126d = appCompatEmojiEditTextHelper;
        appCompatEmojiEditTextHelper.m1386c(attributeSet, i3);
        m1408a(appCompatEmojiEditTextHelper);
    }

    /* JADX INFO: renamed from: a */
    void m1408a(AppCompatEmojiEditTextHelper appCompatEmojiEditTextHelper) {
        KeyListener keyListener = getKeyListener();
        if (appCompatEmojiEditTextHelper.m1385b(keyListener)) {
            boolean zIsFocusable = super.isFocusable();
            boolean zIsClickable = super.isClickable();
            boolean zIsLongClickable = super.isLongClickable();
            int inputType = super.getInputType();
            KeyListener keyListenerM1384a = appCompatEmojiEditTextHelper.m1384a(keyListener);
            if (keyListenerM1384a == keyListener) {
                return;
            }
            super.setKeyListener(keyListenerM1384a);
            super.setRawInputType(inputType);
            super.setFocusable(zIsFocusable);
            super.setClickable(zIsClickable);
            super.setLongClickable(zIsLongClickable);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3124b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1332b();
        }
        AppCompatTextHelper appCompatTextHelper = this.f3125c;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1463b();
        }
    }

    @Nullable
    @RestrictTo
    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3124b;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.m1333c();
        }
        return null;
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3124b;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.m1334d();
        }
        return null;
    }

    @Nullable
    @RestrictTo
    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f3125c.m1470j();
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f3125c.m1471k();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return this.f3126d.m1387d(AppCompatHintHelper.m1395a(super.onCreateInputConnection(editorInfo), editorInfo, this), editorInfo);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(@Nullable Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3124b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1336f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int i3) {
        super.setBackgroundResource(i3);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3124b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1337g(i3);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper appCompatTextHelper = this.f3125c;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1476p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper appCompatTextHelper = this.f3125c;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1476p();
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(@DrawableRes int i3) {
        setDropDownBackgroundDrawable(AppCompatResources.m875b(getContext(), i3));
    }

    public void setEmojiCompatEnabled(boolean z2) {
        this.f3126d.m1388e(z2);
    }

    @Override // android.widget.TextView
    public void setKeyListener(@Nullable KeyListener keyListener) {
        super.setKeyListener(this.f3126d.m1384a(keyListener));
    }

    @RestrictTo
    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3124b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1339i(colorStateList);
        }
    }

    @RestrictTo
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3124b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1340j(mode);
        }
    }

    @Override // androidx.core.widget.TintableCompoundDrawablesView
    @RestrictTo
    public void setSupportCompoundDrawablesTintList(@Nullable ColorStateList colorStateList) {
        this.f3125c.m1483w(colorStateList);
        this.f3125c.m1463b();
    }

    @Override // androidx.core.widget.TintableCompoundDrawablesView
    @RestrictTo
    public void setSupportCompoundDrawablesTintMode(@Nullable PorterDuff.Mode mode) {
        this.f3125c.m1484x(mode);
        this.f3125c.m1463b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i3) {
        super.setTextAppearance(context, i3);
        AppCompatTextHelper appCompatTextHelper = this.f3125c;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1477q(context, i3);
        }
    }
}
