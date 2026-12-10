package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.UiThread;
import androidx.appcompat.R;
import androidx.core.view.ContentInfoCompat;
import androidx.core.view.OnReceiveContentViewBehavior;
import androidx.core.view.TintableBackgroundView;
import androidx.core.view.ViewCompat;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.core.view.inputmethod.InputConnectionCompat;
import androidx.core.widget.TextViewCompat;
import androidx.core.widget.TextViewOnReceiveContentListener;
import androidx.core.widget.TintableCompoundDrawablesView;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatEditText extends EditText implements TintableBackgroundView, OnReceiveContentViewBehavior, EmojiCompatConfigurationView, TintableCompoundDrawablesView {

    /* JADX INFO: renamed from: b */
    private final AppCompatBackgroundHelper f3104b;

    /* JADX INFO: renamed from: c */
    private final AppCompatTextHelper f3105c;

    /* JADX INFO: renamed from: d */
    private final AppCompatTextClassifierHelper f3106d;

    /* JADX INFO: renamed from: f */
    private final TextViewOnReceiveContentListener f3107f;

    /* JADX INFO: renamed from: g */
    private final AppCompatEmojiEditTextHelper f3108g;

    /* JADX INFO: renamed from: h */
    private SuperCaller f3109h;

    /* JADX INFO: loaded from: classes5.dex */
    @RequiresApi
    class SuperCaller {
        SuperCaller() {
        }

        /* JADX INFO: renamed from: a */
        public TextClassifier m1382a() {
            return AppCompatEditText.super.getTextClassifier();
        }

        /* JADX INFO: renamed from: b */
        public void m1383b(TextClassifier textClassifier) {
            AppCompatEditText.super.setTextClassifier(textClassifier);
        }
    }

    public AppCompatEditText(Context context) {
        this(context, null);
    }

    public AppCompatEditText(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.f1659E);
    }

    public AppCompatEditText(Context context, AttributeSet attributeSet, int i3) {
        super(TintContextWrapper.m1826b(context), attributeSet, i3);
        ThemeUtils.m1819a(this, getContext());
        AppCompatBackgroundHelper appCompatBackgroundHelper = new AppCompatBackgroundHelper(this);
        this.f3104b = appCompatBackgroundHelper;
        appCompatBackgroundHelper.m1335e(attributeSet, i3);
        AppCompatTextHelper appCompatTextHelper = new AppCompatTextHelper(this);
        this.f3105c = appCompatTextHelper;
        appCompatTextHelper.m1473m(attributeSet, i3);
        appCompatTextHelper.m1463b();
        this.f3106d = new AppCompatTextClassifierHelper(this);
        this.f3107f = new TextViewOnReceiveContentListener();
        AppCompatEmojiEditTextHelper appCompatEmojiEditTextHelper = new AppCompatEmojiEditTextHelper(this);
        this.f3108g = appCompatEmojiEditTextHelper;
        appCompatEmojiEditTextHelper.m1386c(attributeSet, i3);
        m1381k(appCompatEmojiEditTextHelper);
    }

    @NonNull
    @RequiresApi
    @UiThread
    private SuperCaller getSuperCaller() {
        if (this.f3109h == null) {
            this.f3109h = new SuperCaller();
        }
        return this.f3109h;
    }

    @Override // androidx.core.view.OnReceiveContentViewBehavior
    /* JADX INFO: renamed from: a */
    public ContentInfoCompat mo1380a(ContentInfoCompat contentInfoCompat) {
        return this.f3107f.mo27829a(this, contentInfoCompat);
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3104b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1332b();
        }
        AppCompatTextHelper appCompatTextHelper = this.f3105c;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1463b();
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
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3104b;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.m1333c();
        }
        return null;
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3104b;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.m1334d();
        }
        return null;
    }

    @Nullable
    @RestrictTo
    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f3105c.m1470j();
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f3105c.m1471k();
    }

    @Override // android.widget.EditText, android.widget.TextView
    @Nullable
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : super.getEditableText();
    }

    @Override // android.widget.TextView
    @NonNull
    @RequiresApi
    public TextClassifier getTextClassifier() {
        AppCompatTextClassifierHelper appCompatTextClassifierHelper;
        return (Build.VERSION.SDK_INT >= 28 || (appCompatTextClassifierHelper = this.f3106d) == null) ? getSuperCaller().m1382a() : appCompatTextClassifierHelper.m1453a();
    }

    /* JADX INFO: renamed from: k */
    void m1381k(AppCompatEmojiEditTextHelper appCompatEmojiEditTextHelper) {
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
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        String[] strArrM27876I;
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f3105c.m1478r(this, inputConnectionOnCreateInputConnection, editorInfo);
        InputConnection inputConnectionM1395a = AppCompatHintHelper.m1395a(inputConnectionOnCreateInputConnection, editorInfo, this);
        if (inputConnectionM1395a != null && Build.VERSION.SDK_INT <= 30 && (strArrM27876I = ViewCompat.m27876I(this)) != null) {
            EditorInfoCompat.m28553d(editorInfo, strArrM27876I);
            inputConnectionM1395a = InputConnectionCompat.m28562c(this, inputConnectionM1395a, editorInfo);
        }
        return this.f3108g.m1387d(inputConnectionM1395a, editorInfo);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onDragEvent(DragEvent dragEvent) {
        if (AppCompatReceiveContentHelper.m1417a(this, dragEvent)) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i3) {
        if (AppCompatReceiveContentHelper.m1418b(this, i3)) {
            return true;
        }
        return super.onTextContextMenuItem(i3);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(@Nullable Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3104b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1336f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int i3) {
        super.setBackgroundResource(i3);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3104b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1337g(i3);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper appCompatTextHelper = this.f3105c;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1476p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper appCompatTextHelper = this.f3105c;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1476p();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(@Nullable ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(TextViewCompat.m28770r(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z2) {
        this.f3108g.m1388e(z2);
    }

    @Override // android.widget.TextView
    public void setKeyListener(@Nullable KeyListener keyListener) {
        super.setKeyListener(this.f3108g.m1384a(keyListener));
    }

    @RestrictTo
    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3104b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1339i(colorStateList);
        }
    }

    @RestrictTo
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3104b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1340j(mode);
        }
    }

    @Override // androidx.core.widget.TintableCompoundDrawablesView
    @RestrictTo
    public void setSupportCompoundDrawablesTintList(@Nullable ColorStateList colorStateList) {
        this.f3105c.m1483w(colorStateList);
        this.f3105c.m1463b();
    }

    @Override // androidx.core.widget.TintableCompoundDrawablesView
    @RestrictTo
    public void setSupportCompoundDrawablesTintMode(@Nullable PorterDuff.Mode mode) {
        this.f3105c.m1484x(mode);
        this.f3105c.m1463b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i3) {
        super.setTextAppearance(context, i3);
        AppCompatTextHelper appCompatTextHelper = this.f3105c;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1477q(context, i3);
        }
    }

    @Override // android.widget.TextView
    @RequiresApi
    public void setTextClassifier(@Nullable TextClassifier textClassifier) {
        AppCompatTextClassifierHelper appCompatTextClassifierHelper;
        if (Build.VERSION.SDK_INT >= 28 || (appCompatTextClassifierHelper = this.f3106d) == null) {
            getSuperCaller().m1383b(textClassifier);
        } else {
            appCompatTextClassifierHelper.m1454b(textClassifier);
        }
    }
}
