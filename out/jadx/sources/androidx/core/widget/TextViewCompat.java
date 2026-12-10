package androidx.core.widget;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.icu.text.DecimalFormatSymbols;
import android.os.Build;
import android.text.Editable;
import android.text.PrecomputedText;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import androidx.annotation.DoNotInline;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.text.PrecomputedTextCompat;
import androidx.core.util.Preconditions;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes14.dex */
public final class TextViewCompat {

    /* JADX INFO: loaded from: classes3.dex */
    @RequiresApi
    static class Api23Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static int m28771a(TextView textView) {
            return textView.getBreakStrategy();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static ColorStateList m28772b(TextView textView) {
            return textView.getCompoundDrawableTintList();
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static PorterDuff.Mode m28773c(TextView textView) {
            return textView.getCompoundDrawableTintMode();
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static int m28774d(TextView textView) {
            return textView.getHyphenationFrequency();
        }

        @DoNotInline
        /* JADX INFO: renamed from: e */
        static void m28775e(TextView textView, int i3) {
            textView.setBreakStrategy(i3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: f */
        static void m28776f(TextView textView, ColorStateList colorStateList) {
            textView.setCompoundDrawableTintList(colorStateList);
        }

        @DoNotInline
        /* JADX INFO: renamed from: g */
        static void m28777g(TextView textView, PorterDuff.Mode mode) {
            textView.setCompoundDrawableTintMode(mode);
        }

        @DoNotInline
        /* JADX INFO: renamed from: h */
        static void m28778h(TextView textView, int i3) {
            textView.setHyphenationFrequency(i3);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @RequiresApi
    static class Api24Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static DecimalFormatSymbols m28779a(Locale locale) {
            return DecimalFormatSymbols.getInstance(locale);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @RequiresApi
    static class Api26Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static int m28780a(TextView textView) {
            return textView.getAutoSizeMaxTextSize();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static int m28781b(TextView textView) {
            return textView.getAutoSizeMinTextSize();
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static int m28782c(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static int[] m28783d(TextView textView) {
            return textView.getAutoSizeTextAvailableSizes();
        }

        @DoNotInline
        /* JADX INFO: renamed from: e */
        static int m28784e(TextView textView) {
            return textView.getAutoSizeTextType();
        }

        @DoNotInline
        /* JADX INFO: renamed from: f */
        static void m28785f(TextView textView, int i3, int i4, int i5, int i6) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i3, i4, i5, i6);
        }

        @DoNotInline
        /* JADX INFO: renamed from: g */
        static void m28786g(TextView textView, int[] iArr, int i3) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: h */
        static void m28787h(TextView textView, int i3) {
            textView.setAutoSizeTextTypeWithDefaults(i3);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @RequiresApi
    static class Api28Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static CharSequence m28788a(PrecomputedText precomputedText) {
            return precomputedText;
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static String[] m28789b(DecimalFormatSymbols decimalFormatSymbols) {
            return decimalFormatSymbols.getDigitStrings();
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static PrecomputedText.Params m28790c(TextView textView) {
            return textView.getTextMetricsParams();
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static void m28791d(TextView textView, int i3) {
            textView.setFirstBaselineToTopHeight(i3);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @RequiresApi
    static class Api34Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static void m28792a(@NonNull TextView textView, int i3, @FloatRange float f3) {
            textView.setLineHeight(i3, f3);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface AutoSizeTextType {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @RequiresApi
    private static class OreoCallback implements ActionMode.Callback {

        /* JADX INFO: renamed from: a */
        private final ActionMode.Callback f36261a;

        /* JADX INFO: renamed from: b */
        private final TextView f36262b;

        /* JADX INFO: renamed from: c */
        private Class f36263c;

        /* JADX INFO: renamed from: d */
        private Method f36264d;

        /* JADX INFO: renamed from: e */
        private boolean f36265e;

        /* JADX INFO: renamed from: f */
        private boolean f36266f = false;

        OreoCallback(ActionMode.Callback callback, TextView textView) {
            this.f36261a = callback;
            this.f36262b = textView;
        }

        /* JADX INFO: renamed from: a */
        private Intent m28793a() {
            return new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain");
        }

        /* JADX INFO: renamed from: b */
        private Intent m28794b(ResolveInfo resolveInfo, TextView textView) {
            Intent intentPutExtra = m28793a().putExtra("android.intent.extra.PROCESS_TEXT_READONLY", !m28796e(textView));
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            return intentPutExtra.setClassName(activityInfo.packageName, activityInfo.name);
        }

        /* JADX INFO: renamed from: c */
        private List m28795c(Context context, PackageManager packageManager) {
            ArrayList arrayList = new ArrayList();
            if (!(context instanceof Activity)) {
                return arrayList;
            }
            for (ResolveInfo resolveInfo : packageManager.queryIntentActivities(m28793a(), 0)) {
                if (m28797f(resolveInfo, context)) {
                    arrayList.add(resolveInfo);
                }
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: e */
        private boolean m28796e(TextView textView) {
            return (textView instanceof Editable) && textView.onCheckIsTextEditor() && textView.isEnabled();
        }

        /* JADX INFO: renamed from: f */
        private boolean m28797f(ResolveInfo resolveInfo, Context context) {
            if (context.getPackageName().equals(resolveInfo.activityInfo.packageName)) {
                return true;
            }
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            if (!activityInfo.exported) {
                return false;
            }
            String str = activityInfo.permission;
            return str == null || context.checkSelfPermission(str) == 0;
        }

        /* JADX INFO: renamed from: g */
        private void m28798g(Menu menu) {
            Context context = this.f36262b.getContext();
            PackageManager packageManager = context.getPackageManager();
            if (!this.f36266f) {
                this.f36266f = true;
                try {
                    Class<?> cls = Class.forName("com.android.internal.view.menu.MenuBuilder");
                    this.f36263c = cls;
                    this.f36264d = cls.getDeclaredMethod("removeItemAt", Integer.TYPE);
                    this.f36265e = true;
                } catch (ClassNotFoundException | NoSuchMethodException unused) {
                    this.f36263c = null;
                    this.f36264d = null;
                    this.f36265e = false;
                }
            }
            try {
                Method declaredMethod = (this.f36265e && this.f36263c.isInstance(menu)) ? this.f36264d : menu.getClass().getDeclaredMethod("removeItemAt", Integer.TYPE);
                for (int size = menu.size() - 1; size >= 0; size--) {
                    MenuItem item = menu.getItem(size);
                    if (item.getIntent() != null && "android.intent.action.PROCESS_TEXT".equals(item.getIntent().getAction())) {
                        declaredMethod.invoke(menu, Integer.valueOf(size));
                    }
                }
                List listM28795c = m28795c(context, packageManager);
                for (int i3 = 0; i3 < listM28795c.size(); i3++) {
                    ResolveInfo resolveInfo = (ResolveInfo) listM28795c.get(i3);
                    menu.add(0, 0, i3 + 100, resolveInfo.loadLabel(packageManager)).setIntent(m28794b(resolveInfo, this.f36262b)).setShowAsAction(1);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
            }
        }

        /* JADX INFO: renamed from: d */
        ActionMode.Callback m28799d() {
            return this.f36261a;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            return this.f36261a.onActionItemClicked(actionMode, menuItem);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            return this.f36261a.onCreateActionMode(actionMode, menu);
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode actionMode) {
            this.f36261a.onDestroyActionMode(actionMode);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            m28798g(menu);
            return this.f36261a.onPrepareActionMode(actionMode, menu);
        }
    }

    /* JADX INFO: renamed from: a */
    public static Drawable[] m28753a(TextView textView) {
        return textView.getCompoundDrawablesRelative();
    }

    /* JADX INFO: renamed from: b */
    public static int m28754b(TextView textView) {
        return textView.getPaddingTop() - textView.getPaint().getFontMetricsInt().top;
    }

    /* JADX INFO: renamed from: c */
    public static int m28755c(TextView textView) {
        return textView.getPaddingBottom() + textView.getPaint().getFontMetricsInt().bottom;
    }

    /* JADX INFO: renamed from: d */
    public static int m28756d(TextView textView) {
        return textView.getMaxLines();
    }

    /* JADX INFO: renamed from: e */
    private static int m28757e(TextDirectionHeuristic textDirectionHeuristic) {
        TextDirectionHeuristic textDirectionHeuristic2;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        if (textDirectionHeuristic == textDirectionHeuristic3 || textDirectionHeuristic == (textDirectionHeuristic2 = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            return 1;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.ANYRTL_LTR) {
            return 2;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.LTR) {
            return 3;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.RTL) {
            return 4;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.LOCALE) {
            return 5;
        }
        if (textDirectionHeuristic == textDirectionHeuristic2) {
            return 6;
        }
        return textDirectionHeuristic == textDirectionHeuristic3 ? 7 : 1;
    }

    /* JADX INFO: renamed from: f */
    private static TextDirectionHeuristic m28758f(TextView textView) {
        if (textView.getTransformationMethod() instanceof PasswordTransformationMethod) {
            return TextDirectionHeuristics.LTR;
        }
        if (Build.VERSION.SDK_INT >= 28 && (textView.getInputType() & 15) == 3) {
            byte directionality = Character.getDirectionality(Api28Impl.m28789b(Api24Impl.m28779a(textView.getTextLocale()))[0].codePointAt(0));
            return (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
        }
        boolean z2 = textView.getLayoutDirection() == 1;
        switch (textView.getTextDirection()) {
            case 2:
                return TextDirectionHeuristics.ANYRTL_LTR;
            case 3:
                return TextDirectionHeuristics.LTR;
            case 4:
                return TextDirectionHeuristics.RTL;
            case 5:
                return TextDirectionHeuristics.LOCALE;
            case 6:
                return TextDirectionHeuristics.FIRSTSTRONG_LTR;
            case 7:
                return TextDirectionHeuristics.FIRSTSTRONG_RTL;
            default:
                return z2 ? TextDirectionHeuristics.FIRSTSTRONG_RTL : TextDirectionHeuristics.FIRSTSTRONG_LTR;
        }
    }

    /* JADX INFO: renamed from: g */
    public static PrecomputedTextCompat.Params m28759g(TextView textView) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            return new PrecomputedTextCompat.Params(Api28Impl.m28790c(textView));
        }
        PrecomputedTextCompat.Params.Builder builder = new PrecomputedTextCompat.Params.Builder(new TextPaint(textView.getPaint()));
        if (i3 >= 23) {
            builder.m27595b(Api23Impl.m28771a(textView));
            builder.m27596c(Api23Impl.m28774d(textView));
        }
        builder.m27597d(m28758f(textView));
        return builder.m27594a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public static void m28760h(TextView textView, ColorStateList colorStateList) {
        Preconditions.m27670h(textView);
        if (Build.VERSION.SDK_INT >= 24) {
            Api23Impl.m28776f(textView, colorStateList);
        } else if (textView instanceof TintableCompoundDrawablesView) {
            ((TintableCompoundDrawablesView) textView).setSupportCompoundDrawablesTintList(colorStateList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public static void m28761i(TextView textView, PorterDuff.Mode mode) {
        Preconditions.m27670h(textView);
        if (Build.VERSION.SDK_INT >= 24) {
            Api23Impl.m28777g(textView, mode);
        } else if (textView instanceof TintableCompoundDrawablesView) {
            ((TintableCompoundDrawablesView) textView).setSupportCompoundDrawablesTintMode(mode);
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m28762j(TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        textView.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    /* JADX INFO: renamed from: k */
    public static void m28763k(TextView textView, int i3) {
        Preconditions.m27667e(i3);
        if (Build.VERSION.SDK_INT >= 28) {
            Api28Impl.m28791d(textView, i3);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i4 = textView.getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i3 > Math.abs(i4)) {
            textView.setPadding(textView.getPaddingLeft(), i3 + i4, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m28764l(TextView textView, int i3) {
        Preconditions.m27667e(i3);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i4 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i3 > Math.abs(i4)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i3 - i4);
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m28765m(TextView textView, int i3) {
        Preconditions.m27667e(i3);
        int fontMetricsInt = textView.getPaint().getFontMetricsInt(null);
        if (i3 != fontMetricsInt) {
            textView.setLineSpacing(i3 - fontMetricsInt, 1.0f);
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m28766n(TextView textView, PrecomputedTextCompat precomputedTextCompat) {
        if (Build.VERSION.SDK_INT >= 29) {
            textView.setText(Api28Impl.m28788a(precomputedTextCompat.m27587c()));
        } else {
            if (!m28759g(textView).m27589a(precomputedTextCompat.m27586b())) {
                throw new IllegalArgumentException("Given text can not be applied to TextView.");
            }
            textView.setText(precomputedTextCompat);
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m28767o(TextView textView, int i3) {
        if (Build.VERSION.SDK_INT >= 23) {
            textView.setTextAppearance(i3);
        } else {
            textView.setTextAppearance(textView.getContext(), i3);
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m28768p(TextView textView, PrecomputedTextCompat.Params params) {
        textView.setTextDirection(m28757e(params.m27592d()));
        if (Build.VERSION.SDK_INT >= 23) {
            textView.getPaint().set(params.m27593e());
            Api23Impl.m28775e(textView, params.m27590b());
            Api23Impl.m28778h(textView, params.m27591c());
        } else {
            float textScaleX = params.m27593e().getTextScaleX();
            textView.getPaint().set(params.m27593e());
            if (textScaleX == textView.getTextScaleX()) {
                textView.setTextScaleX((textScaleX / 2.0f) + 1.0f);
            }
            textView.setTextScaleX(textScaleX);
        }
    }

    /* JADX INFO: renamed from: q */
    public static ActionMode.Callback m28769q(ActionMode.Callback callback) {
        return (!(callback instanceof OreoCallback) || Build.VERSION.SDK_INT < 26) ? callback : ((OreoCallback) callback).m28799d();
    }

    /* JADX INFO: renamed from: r */
    public static ActionMode.Callback m28770r(TextView textView, ActionMode.Callback callback) {
        int i3 = Build.VERSION.SDK_INT;
        return (i3 < 26 || i3 > 27 || (callback instanceof OreoCallback) || callback == null) ? callback : new OreoCallback(callback, textView);
    }
}
