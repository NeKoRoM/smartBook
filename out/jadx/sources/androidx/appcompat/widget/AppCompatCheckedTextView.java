package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.TintableBackgroundView;
import androidx.core.widget.TextViewCompat;
import androidx.core.widget.TintableCheckedTextView;
import androidx.core.widget.TintableCompoundDrawablesView;

/* JADX INFO: loaded from: classes14.dex */
public class AppCompatCheckedTextView extends CheckedTextView implements TintableCheckedTextView, TintableBackgroundView, EmojiCompatConfigurationView, TintableCompoundDrawablesView {

    /* JADX INFO: renamed from: b */
    private final AppCompatCheckedTextViewHelper f3079b;

    /* JADX INFO: renamed from: c */
    private final AppCompatBackgroundHelper f3080c;

    /* JADX INFO: renamed from: d */
    private final AppCompatTextHelper f3081d;

    /* JADX INFO: renamed from: f */
    private AppCompatEmojiTextHelper f3082f;

    public AppCompatCheckedTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.f1693t);
    }

    public AppCompatCheckedTextView(Context context, AttributeSet attributeSet, int i3) {
        super(TintContextWrapper.m1826b(context), attributeSet, i3);
        ThemeUtils.m1819a(this, getContext());
        AppCompatTextHelper appCompatTextHelper = new AppCompatTextHelper(this);
        this.f3081d = appCompatTextHelper;
        appCompatTextHelper.m1473m(attributeSet, i3);
        appCompatTextHelper.m1463b();
        AppCompatBackgroundHelper appCompatBackgroundHelper = new AppCompatBackgroundHelper(this);
        this.f3080c = appCompatBackgroundHelper;
        appCompatBackgroundHelper.m1335e(attributeSet, i3);
        AppCompatCheckedTextViewHelper appCompatCheckedTextViewHelper = new AppCompatCheckedTextViewHelper(this);
        this.f3079b = appCompatCheckedTextViewHelper;
        appCompatCheckedTextViewHelper.m1344d(attributeSet, i3);
        getEmojiTextViewHelper().m1391c(attributeSet, i3);
    }

    @NonNull
    private AppCompatEmojiTextHelper getEmojiTextViewHelper() {
        if (this.f3082f == null) {
            this.f3082f = new AppCompatEmojiTextHelper(this);
        }
        return this.f3082f;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatTextHelper appCompatTextHelper = this.f3081d;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1463b();
        }
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3080c;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1332b();
        }
        AppCompatCheckedTextViewHelper appCompatCheckedTextViewHelper = this.f3079b;
        if (appCompatCheckedTextViewHelper != null) {
            appCompatCheckedTextViewHelper.m1341a();
        }
    }

    @Override // android.widget.TextView
    @Nullable
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return TextViewCompat.m28769q(super.getCustomSelectionActionModeCallback());
    }

    @Nullable
    @RestrictTo
    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3080c;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.m1333c();
        }
        return null;
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3080c;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.m1334d();
        }
        return null;
    }

    @Nullable
    @RestrictTo
    public ColorStateList getSupportCheckMarkTintList() {
        AppCompatCheckedTextViewHelper appCompatCheckedTextViewHelper = this.f3079b;
        if (appCompatCheckedTextViewHelper != null) {
            return appCompatCheckedTextViewHelper.m1342b();
        }
        return null;
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        AppCompatCheckedTextViewHelper appCompatCheckedTextViewHelper = this.f3079b;
        if (appCompatCheckedTextViewHelper != null) {
            return appCompatCheckedTextViewHelper.m1343c();
        }
        return null;
    }

    @Nullable
    @RestrictTo
    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f3081d.m1470j();
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f3081d.m1471k();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return AppCompatHintHelper.m1395a(super.onCreateInputConnection(editorInfo), editorInfo, this);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z2) {
        super.setAllCaps(z2);
        getEmojiTextViewHelper().m1392d(z2);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(@Nullable Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3080c;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1336f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int i3) {
        super.setBackgroundResource(i3);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3080c;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1337g(i3);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(@DrawableRes int i3) {
        setCheckMarkDrawable(AppCompatResources.m875b(getContext(), i3));
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(@Nullable Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        AppCompatCheckedTextViewHelper appCompatCheckedTextViewHelper = this.f3079b;
        if (appCompatCheckedTextViewHelper != null) {
            appCompatCheckedTextViewHelper.m1345e();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper appCompatTextHelper = this.f3081d;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1476p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper appCompatTextHelper = this.f3081d;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1476p();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(@Nullable ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(TextViewCompat.m28770r(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z2) {
        getEmojiTextViewHelper().m1393e(z2);
    }

    @RestrictTo
    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3080c;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1339i(colorStateList);
        }
    }

    @RestrictTo
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3080c;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1340j(mode);
        }
    }

    @RestrictTo
    public void setSupportCheckMarkTintList(@Nullable ColorStateList colorStateList) {
        AppCompatCheckedTextViewHelper appCompatCheckedTextViewHelper = this.f3079b;
        if (appCompatCheckedTextViewHelper != null) {
            appCompatCheckedTextViewHelper.m1346f(colorStateList);
        }
    }

    @RestrictTo
    public void setSupportCheckMarkTintMode(@Nullable PorterDuff.Mode mode) {
        AppCompatCheckedTextViewHelper appCompatCheckedTextViewHelper = this.f3079b;
        if (appCompatCheckedTextViewHelper != null) {
            appCompatCheckedTextViewHelper.m1347g(mode);
        }
    }

    @Override // androidx.core.widget.TintableCompoundDrawablesView
    @RestrictTo
    public void setSupportCompoundDrawablesTintList(@Nullable ColorStateList colorStateList) {
        this.f3081d.m1483w(colorStateList);
        this.f3081d.m1463b();
    }

    @Override // androidx.core.widget.TintableCompoundDrawablesView
    @RestrictTo
    public void setSupportCompoundDrawablesTintMode(@Nullable PorterDuff.Mode mode) {
        this.f3081d.m1484x(mode);
        this.f3081d.m1463b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i3) {
        super.setTextAppearance(context, i3);
        AppCompatTextHelper appCompatTextHelper = this.f3081d;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1477q(context, i3);
        }
    }
}
