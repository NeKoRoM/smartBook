package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.UiThread;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.TypefaceCompat;
import androidx.core.text.PrecomputedTextCompat;
import androidx.core.view.TintableBackgroundView;
import androidx.core.widget.AutoSizeableTextView;
import androidx.core.widget.TextViewCompat;
import androidx.core.widget.TintableCompoundDrawablesView;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatTextView extends TextView implements TintableBackgroundView, TintableCompoundDrawablesView, AutoSizeableTextView, EmojiCompatConfigurationView {

    /* JADX INFO: renamed from: b */
    private final AppCompatBackgroundHelper f3196b;

    /* JADX INFO: renamed from: c */
    private final AppCompatTextHelper f3197c;

    /* JADX INFO: renamed from: d */
    private final AppCompatTextClassifierHelper f3198d;

    /* JADX INFO: renamed from: f */
    private AppCompatEmojiTextHelper f3199f;

    /* JADX INFO: renamed from: g */
    private boolean f3200g;

    /* JADX INFO: renamed from: h */
    private SuperCaller f3201h;

    /* JADX INFO: renamed from: i */
    private Future f3202i;

    private interface SuperCaller {
        /* JADX INFO: renamed from: a */
        int mo1511a();

        /* JADX INFO: renamed from: b */
        TextClassifier mo1512b();

        /* JADX INFO: renamed from: c */
        int mo1513c();

        /* JADX INFO: renamed from: d */
        void mo1514d(int i3, int i4, int i5, int i6);

        /* JADX INFO: renamed from: e */
        void mo1515e(int i3);

        /* JADX INFO: renamed from: f */
        int mo1516f();

        /* JADX INFO: renamed from: g */
        void mo1517g(int i3);

        /* JADX INFO: renamed from: h */
        void mo1518h(int[] iArr, int i3);

        /* JADX INFO: renamed from: i */
        void mo1519i(int i3);

        /* JADX INFO: renamed from: j */
        int mo1520j();

        /* JADX INFO: renamed from: k */
        int[] mo1521k();

        /* JADX INFO: renamed from: l */
        void mo1522l(TextClassifier textClassifier);
    }

    @RequiresApi
    class SuperCallerApi26 implements SuperCaller {
        SuperCallerApi26() {
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
        /* JADX INFO: renamed from: a */
        public int mo1511a() {
            return AppCompatTextView.super.getAutoSizeMinTextSize();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
        /* JADX INFO: renamed from: b */
        public TextClassifier mo1512b() {
            return AppCompatTextView.super.getTextClassifier();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
        /* JADX INFO: renamed from: c */
        public int mo1513c() {
            return AppCompatTextView.super.getAutoSizeMaxTextSize();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
        /* JADX INFO: renamed from: d */
        public void mo1514d(int i3, int i4, int i5, int i6) {
            AppCompatTextView.super.setAutoSizeTextTypeUniformWithConfiguration(i3, i4, i5, i6);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
        /* JADX INFO: renamed from: e */
        public void mo1515e(int i3) {
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
        /* JADX INFO: renamed from: f */
        public int mo1516f() {
            return AppCompatTextView.super.getAutoSizeStepGranularity();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
        /* JADX INFO: renamed from: g */
        public void mo1517g(int i3) {
            AppCompatTextView.super.setAutoSizeTextTypeWithDefaults(i3);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
        /* JADX INFO: renamed from: h */
        public void mo1518h(int[] iArr, int i3) {
            AppCompatTextView.super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i3);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
        /* JADX INFO: renamed from: i */
        public void mo1519i(int i3) {
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
        /* JADX INFO: renamed from: j */
        public int mo1520j() {
            return AppCompatTextView.super.getAutoSizeTextType();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
        /* JADX INFO: renamed from: k */
        public int[] mo1521k() {
            return AppCompatTextView.super.getAutoSizeTextAvailableSizes();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
        /* JADX INFO: renamed from: l */
        public void mo1522l(TextClassifier textClassifier) {
            AppCompatTextView.super.setTextClassifier(textClassifier);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @RequiresApi
    class SuperCallerApi28 extends SuperCallerApi26 {
        SuperCallerApi28() {
            super();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCallerApi26, androidx.appcompat.widget.AppCompatTextView.SuperCaller
        /* JADX INFO: renamed from: e */
        public void mo1515e(int i3) {
            AppCompatTextView.super.setFirstBaselineToTopHeight(i3);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCallerApi26, androidx.appcompat.widget.AppCompatTextView.SuperCaller
        /* JADX INFO: renamed from: i */
        public void mo1519i(int i3) {
            AppCompatTextView.super.setLastBaselineToBottomHeight(i3);
        }
    }

    public AppCompatTextView(Context context) {
        this(context, null);
    }

    public AppCompatTextView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    public AppCompatTextView(Context context, AttributeSet attributeSet, int i3) {
        super(TintContextWrapper.m1826b(context), attributeSet, i3);
        this.f3200g = false;
        this.f3201h = null;
        ThemeUtils.m1819a(this, getContext());
        AppCompatBackgroundHelper appCompatBackgroundHelper = new AppCompatBackgroundHelper(this);
        this.f3196b = appCompatBackgroundHelper;
        appCompatBackgroundHelper.m1335e(attributeSet, i3);
        AppCompatTextHelper appCompatTextHelper = new AppCompatTextHelper(this);
        this.f3197c = appCompatTextHelper;
        appCompatTextHelper.m1473m(attributeSet, i3);
        appCompatTextHelper.m1463b();
        this.f3198d = new AppCompatTextClassifierHelper(this);
        getEmojiTextViewHelper().m1391c(attributeSet, i3);
    }

    @NonNull
    private AppCompatEmojiTextHelper getEmojiTextViewHelper() {
        if (this.f3199f == null) {
            this.f3199f = new AppCompatEmojiTextHelper(this);
        }
        return this.f3199f;
    }

    /* JADX INFO: renamed from: x */
    private void m1510x() {
        Future future = this.f3202i;
        if (future != null) {
            try {
                this.f3202i = null;
                TextViewCompat.m28766n(this, (PrecomputedTextCompat) future.get());
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3196b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1332b();
        }
        AppCompatTextHelper appCompatTextHelper = this.f3197c;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1463b();
        }
    }

    @Override // android.widget.TextView
    @RestrictTo
    public int getAutoSizeMaxTextSize() {
        if (ViewUtils.f3606b) {
            return getSuperCaller().mo1513c();
        }
        AppCompatTextHelper appCompatTextHelper = this.f3197c;
        if (appCompatTextHelper != null) {
            return appCompatTextHelper.m1465e();
        }
        return -1;
    }

    @Override // android.widget.TextView
    @RestrictTo
    public int getAutoSizeMinTextSize() {
        if (ViewUtils.f3606b) {
            return getSuperCaller().mo1511a();
        }
        AppCompatTextHelper appCompatTextHelper = this.f3197c;
        if (appCompatTextHelper != null) {
            return appCompatTextHelper.m1466f();
        }
        return -1;
    }

    @Override // android.widget.TextView
    @RestrictTo
    public int getAutoSizeStepGranularity() {
        if (ViewUtils.f3606b) {
            return getSuperCaller().mo1516f();
        }
        AppCompatTextHelper appCompatTextHelper = this.f3197c;
        if (appCompatTextHelper != null) {
            return appCompatTextHelper.m1467g();
        }
        return -1;
    }

    @Override // android.widget.TextView
    @RestrictTo
    public int[] getAutoSizeTextAvailableSizes() {
        if (ViewUtils.f3606b) {
            return getSuperCaller().mo1521k();
        }
        AppCompatTextHelper appCompatTextHelper = this.f3197c;
        return appCompatTextHelper != null ? appCompatTextHelper.m1468h() : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    @RestrictTo
    public int getAutoSizeTextType() {
        if (ViewUtils.f3606b) {
            return getSuperCaller().mo1520j() == 1 ? 1 : 0;
        }
        AppCompatTextHelper appCompatTextHelper = this.f3197c;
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

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return TextViewCompat.m28754b(this);
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return TextViewCompat.m28755c(this);
    }

    @RequiresApi
    @UiThread
    SuperCaller getSuperCaller() {
        if (this.f3201h == null) {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 28) {
                this.f3201h = new SuperCallerApi28();
            } else if (i3 >= 26) {
                this.f3201h = new SuperCallerApi26();
            }
        }
        return this.f3201h;
    }

    @Nullable
    @RestrictTo
    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3196b;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.m1333c();
        }
        return null;
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3196b;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.m1334d();
        }
        return null;
    }

    @Nullable
    @RestrictTo
    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f3197c.m1470j();
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f3197c.m1471k();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        m1510x();
        return super.getText();
    }

    @Override // android.widget.TextView
    @NonNull
    @RequiresApi
    public TextClassifier getTextClassifier() {
        AppCompatTextClassifierHelper appCompatTextClassifierHelper;
        return (Build.VERSION.SDK_INT >= 28 || (appCompatTextClassifierHelper = this.f3198d) == null) ? getSuperCaller().mo1512b() : appCompatTextClassifierHelper.m1453a();
    }

    @NonNull
    public PrecomputedTextCompat.Params getTextMetricsParamsCompat() {
        return TextViewCompat.m28759g(this);
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f3197c.m1478r(this, inputConnectionOnCreateInputConnection, editorInfo);
        return AppCompatHintHelper.m1395a(inputConnectionOnCreateInputConnection, editorInfo, this);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        super.onLayout(z2, i3, i4, i5, i6);
        AppCompatTextHelper appCompatTextHelper = this.f3197c;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1475o(z2, i3, i4, i5, i6);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i3, int i4) {
        m1510x();
        super.onMeasure(i3, i4);
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
        super.onTextChanged(charSequence, i3, i4, i5);
        AppCompatTextHelper appCompatTextHelper = this.f3197c;
        if (appCompatTextHelper == null || ViewUtils.f3606b || !appCompatTextHelper.m1472l()) {
            return;
        }
        this.f3197c.m1464c();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z2) {
        super.setAllCaps(z2);
        getEmojiTextViewHelper().m1392d(z2);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i3, int i4, int i5, int i6) {
        if (ViewUtils.f3606b) {
            getSuperCaller().mo1514d(i3, i4, i5, i6);
            return;
        }
        AppCompatTextHelper appCompatTextHelper = this.f3197c;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1480t(i3, i4, i5, i6);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i3) {
        if (ViewUtils.f3606b) {
            getSuperCaller().mo1518h(iArr, i3);
            return;
        }
        AppCompatTextHelper appCompatTextHelper = this.f3197c;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1481u(iArr, i3);
        }
    }

    @Override // android.widget.TextView
    @RestrictTo
    public void setAutoSizeTextTypeWithDefaults(int i3) {
        if (ViewUtils.f3606b) {
            getSuperCaller().mo1517g(i3);
            return;
        }
        AppCompatTextHelper appCompatTextHelper = this.f3197c;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1482v(i3);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(@Nullable Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3196b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1336f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int i3) {
        super.setBackgroundResource(i3);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3196b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1337g(i3);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper appCompatTextHelper = this.f3197c;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1476p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper appCompatTextHelper = this.f3197c;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1476p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i3, int i4, int i5, int i6) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i3 != 0 ? AppCompatResources.m875b(context, i3) : null, i4 != 0 ? AppCompatResources.m875b(context, i4) : null, i5 != 0 ? AppCompatResources.m875b(context, i5) : null, i6 != 0 ? AppCompatResources.m875b(context, i6) : null);
        AppCompatTextHelper appCompatTextHelper = this.f3197c;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1476p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper appCompatTextHelper = this.f3197c;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1476p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i3, int i4, int i5, int i6) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i3 != 0 ? AppCompatResources.m875b(context, i3) : null, i4 != 0 ? AppCompatResources.m875b(context, i4) : null, i5 != 0 ? AppCompatResources.m875b(context, i5) : null, i6 != 0 ? AppCompatResources.m875b(context, i6) : null);
        AppCompatTextHelper appCompatTextHelper = this.f3197c;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1476p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper appCompatTextHelper = this.f3197c;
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

    @Override // android.widget.TextView
    public void setFilters(@NonNull InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m1389a(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(@IntRange @Px int i3) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().mo1515e(i3);
        } else {
            TextViewCompat.m28763k(this, i3);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(@IntRange @Px int i3) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().mo1519i(i3);
        } else {
            TextViewCompat.m28764l(this, i3);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(@IntRange @Px int i3) {
        TextViewCompat.m28765m(this, i3);
    }

    public void setPrecomputedText(@NonNull PrecomputedTextCompat precomputedTextCompat) {
        TextViewCompat.m28766n(this, precomputedTextCompat);
    }

    @RestrictTo
    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3196b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1339i(colorStateList);
        }
    }

    @RestrictTo
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3196b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1340j(mode);
        }
    }

    @Override // androidx.core.widget.TintableCompoundDrawablesView
    @RestrictTo
    public void setSupportCompoundDrawablesTintList(@Nullable ColorStateList colorStateList) {
        this.f3197c.m1483w(colorStateList);
        this.f3197c.m1463b();
    }

    @Override // androidx.core.widget.TintableCompoundDrawablesView
    @RestrictTo
    public void setSupportCompoundDrawablesTintMode(@Nullable PorterDuff.Mode mode) {
        this.f3197c.m1484x(mode);
        this.f3197c.m1463b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i3) {
        super.setTextAppearance(context, i3);
        AppCompatTextHelper appCompatTextHelper = this.f3197c;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1477q(context, i3);
        }
    }

    @Override // android.widget.TextView
    @RequiresApi
    public void setTextClassifier(@Nullable TextClassifier textClassifier) {
        AppCompatTextClassifierHelper appCompatTextClassifierHelper;
        if (Build.VERSION.SDK_INT >= 28 || (appCompatTextClassifierHelper = this.f3198d) == null) {
            getSuperCaller().mo1522l(textClassifier);
        } else {
            appCompatTextClassifierHelper.m1454b(textClassifier);
        }
    }

    public void setTextFuture(@Nullable Future<PrecomputedTextCompat> future) {
        this.f3202i = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(@NonNull PrecomputedTextCompat.Params params) {
        TextViewCompat.m28768p(this, params);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i3, float f3) {
        if (ViewUtils.f3606b) {
            super.setTextSize(i3, f3);
            return;
        }
        AppCompatTextHelper appCompatTextHelper = this.f3197c;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1462A(i3, f3);
        }
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface, int i3) {
        if (this.f3200g) {
            return;
        }
        Typeface typefaceM27122a = (typeface == null || i3 <= 0) ? null : TypefaceCompat.m27122a(getContext(), typeface, i3);
        this.f3200g = true;
        if (typefaceM27122a != null) {
            typeface = typefaceM27122a;
        }
        try {
            super.setTypeface(typeface, i3);
        } finally {
            this.f3200g = false;
        }
    }
}
