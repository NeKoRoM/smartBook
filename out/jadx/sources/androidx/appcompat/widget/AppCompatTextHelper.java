package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.appcompat.R;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.core.widget.TextViewCompat;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* JADX INFO: loaded from: classes14.dex */
class AppCompatTextHelper {

    /* JADX INFO: renamed from: a */
    private final TextView f3175a;

    /* JADX INFO: renamed from: b */
    private TintInfo f3176b;

    /* JADX INFO: renamed from: c */
    private TintInfo f3177c;

    /* JADX INFO: renamed from: d */
    private TintInfo f3178d;

    /* JADX INFO: renamed from: e */
    private TintInfo f3179e;

    /* JADX INFO: renamed from: f */
    private TintInfo f3180f;

    /* JADX INFO: renamed from: g */
    private TintInfo f3181g;

    /* JADX INFO: renamed from: h */
    private TintInfo f3182h;

    /* JADX INFO: renamed from: i */
    private final AppCompatTextViewAutoSizeHelper f3183i;

    /* JADX INFO: renamed from: j */
    private int f3184j = 0;

    /* JADX INFO: renamed from: k */
    private int f3185k = -1;

    /* JADX INFO: renamed from: l */
    private Typeface f3186l;

    /* JADX INFO: renamed from: m */
    private boolean f3187m;

    /* JADX INFO: loaded from: classes5.dex */
    @RequiresApi
    static class Api17Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Drawable[] m1487a(TextView textView) {
            return textView.getCompoundDrawablesRelative();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static void m1488b(TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static void m1489c(TextView textView, Locale locale) {
            textView.setTextLocale(locale);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @RequiresApi
    static class Api21Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Locale m1490a(String str) {
            return Locale.forLanguageTag(str);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @RequiresApi
    static class Api24Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static LocaleList m1491a(String str) {
            return LocaleList.forLanguageTags(str);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static void m1492b(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @RequiresApi
    static class Api26Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static int m1493a(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static void m1494b(TextView textView, int i3, int i4, int i5, int i6) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i3, i4, i5, i6);
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static void m1495c(TextView textView, int[] iArr, int i3) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static boolean m1496d(TextView textView, String str) {
            return textView.setFontVariationSettings(str);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @RequiresApi
    static class Api28Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Typeface m1497a(Typeface typeface, int i3, boolean z2) {
            return Typeface.create(typeface, i3, z2);
        }
    }

    AppCompatTextHelper(TextView textView) {
        this.f3175a = textView;
        this.f3183i = new AppCompatTextViewAutoSizeHelper(textView);
    }

    /* JADX INFO: renamed from: B */
    private void m1456B(int i3, float f3) {
        this.f3183i.m1548t(i3, f3);
    }

    /* JADX INFO: renamed from: C */
    private void m1457C(Context context, TintTypedArray tintTypedArray) {
        String strM1845o;
        this.f3184j = tintTypedArray.m1841k(R.styleable.f2025f3, this.f3184j);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            int iM1841k = tintTypedArray.m1841k(R.styleable.f2050k3, -1);
            this.f3185k = iM1841k;
            if (iM1841k != -1) {
                this.f3184j &= 2;
            }
        }
        if (!tintTypedArray.m1849s(R.styleable.f2045j3) && !tintTypedArray.m1849s(R.styleable.f2055l3)) {
            if (tintTypedArray.m1849s(R.styleable.f2020e3)) {
                this.f3187m = false;
                int iM1841k2 = tintTypedArray.m1841k(R.styleable.f2020e3, 1);
                if (iM1841k2 == 1) {
                    this.f3186l = Typeface.SANS_SERIF;
                    return;
                } else if (iM1841k2 == 2) {
                    this.f3186l = Typeface.SERIF;
                    return;
                } else {
                    if (iM1841k2 != 3) {
                        return;
                    }
                    this.f3186l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f3186l = null;
        int i4 = tintTypedArray.m1849s(R.styleable.f2055l3) ? R.styleable.f2055l3 : R.styleable.f2045j3;
        final int i5 = this.f3185k;
        final int i6 = this.f3184j;
        if (!context.isRestricted()) {
            final WeakReference weakReference = new WeakReference(this.f3175a);
            try {
                Typeface typefaceM1840j = tintTypedArray.m1840j(i4, this.f3184j, new ResourcesCompat.FontCallback() { // from class: androidx.appcompat.widget.AppCompatTextHelper.1
                    @Override // androidx.core.content.res.ResourcesCompat.FontCallback
                    /* JADX INFO: renamed from: h */
                    public void m27031f(int i7) {
                    }

                    @Override // androidx.core.content.res.ResourcesCompat.FontCallback
                    /* JADX INFO: renamed from: i */
                    public void m27032g(Typeface typeface) {
                        int i7;
                        if (Build.VERSION.SDK_INT >= 28 && (i7 = i5) != -1) {
                            typeface = Api28Impl.m1497a(typeface, i7, (i6 & 2) != 0);
                        }
                        AppCompatTextHelper.this.m1474n(weakReference, typeface);
                    }
                });
                if (typefaceM1840j != null) {
                    if (i3 < 28 || this.f3185k == -1) {
                        this.f3186l = typefaceM1840j;
                    } else {
                        this.f3186l = Api28Impl.m1497a(Typeface.create(typefaceM1840j, 0), this.f3185k, (this.f3184j & 2) != 0);
                    }
                }
                this.f3187m = this.f3186l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f3186l != null || (strM1845o = tintTypedArray.m1845o(i4)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f3185k == -1) {
            this.f3186l = Typeface.create(strM1845o, this.f3184j);
        } else {
            this.f3186l = Api28Impl.m1497a(Typeface.create(strM1845o, 0), this.f3185k, (this.f3184j & 2) != 0);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m1458a(Drawable drawable, TintInfo tintInfo) {
        if (drawable == null || tintInfo == null) {
            return;
        }
        AppCompatDrawableManager.m1360i(drawable, tintInfo, this.f3175a.getDrawableState());
    }

    /* JADX INFO: renamed from: d */
    private static TintInfo m1459d(Context context, AppCompatDrawableManager appCompatDrawableManager, int i3) {
        ColorStateList colorStateListM1363f = appCompatDrawableManager.m1363f(context, i3);
        if (colorStateListM1363f == null) {
            return null;
        }
        TintInfo tintInfo = new TintInfo();
        tintInfo.f3496d = true;
        tintInfo.f3493a = colorStateListM1363f;
        return tintInfo;
    }

    /* JADX INFO: renamed from: y */
    private void m1460y(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] drawableArrM1487a = Api17Impl.m1487a(this.f3175a);
            TextView textView = this.f3175a;
            if (drawable5 == null) {
                drawable5 = drawableArrM1487a[0];
            }
            if (drawable2 == null) {
                drawable2 = drawableArrM1487a[1];
            }
            if (drawable6 == null) {
                drawable6 = drawableArrM1487a[2];
            }
            if (drawable4 == null) {
                drawable4 = drawableArrM1487a[3];
            }
            Api17Impl.m1488b(textView, drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] drawableArrM1487a2 = Api17Impl.m1487a(this.f3175a);
        Drawable drawable7 = drawableArrM1487a2[0];
        if (drawable7 != null || drawableArrM1487a2[2] != null) {
            TextView textView2 = this.f3175a;
            if (drawable2 == null) {
                drawable2 = drawableArrM1487a2[1];
            }
            Drawable drawable8 = drawableArrM1487a2[2];
            if (drawable4 == null) {
                drawable4 = drawableArrM1487a2[3];
            }
            Api17Impl.m1488b(textView2, drawable7, drawable2, drawable8, drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.f3175a.getCompoundDrawables();
        TextView textView3 = this.f3175a;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView3.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    /* JADX INFO: renamed from: z */
    private void m1461z() {
        TintInfo tintInfo = this.f3182h;
        this.f3176b = tintInfo;
        this.f3177c = tintInfo;
        this.f3178d = tintInfo;
        this.f3179e = tintInfo;
        this.f3180f = tintInfo;
        this.f3181g = tintInfo;
    }

    /* JADX INFO: renamed from: A */
    void m1462A(int i3, float f3) {
        if (ViewUtils.f3606b || m1472l()) {
            return;
        }
        m1456B(i3, f3);
    }

    /* JADX INFO: renamed from: b */
    void m1463b() {
        if (this.f3176b != null || this.f3177c != null || this.f3178d != null || this.f3179e != null) {
            Drawable[] compoundDrawables = this.f3175a.getCompoundDrawables();
            m1458a(compoundDrawables[0], this.f3176b);
            m1458a(compoundDrawables[1], this.f3177c);
            m1458a(compoundDrawables[2], this.f3178d);
            m1458a(compoundDrawables[3], this.f3179e);
        }
        if (this.f3180f == null && this.f3181g == null) {
            return;
        }
        Drawable[] drawableArrM1487a = Api17Impl.m1487a(this.f3175a);
        m1458a(drawableArrM1487a[0], this.f3180f);
        m1458a(drawableArrM1487a[2], this.f3181g);
    }

    /* JADX INFO: renamed from: c */
    void m1464c() {
        this.f3183i.m1535a();
    }

    /* JADX INFO: renamed from: e */
    int m1465e() {
        return this.f3183i.m1537f();
    }

    /* JADX INFO: renamed from: f */
    int m1466f() {
        return this.f3183i.m1538g();
    }

    /* JADX INFO: renamed from: g */
    int m1467g() {
        return this.f3183i.m1539h();
    }

    /* JADX INFO: renamed from: h */
    int[] m1468h() {
        return this.f3183i.m1540i();
    }

    /* JADX INFO: renamed from: i */
    int m1469i() {
        return this.f3183i.m1541j();
    }

    /* JADX INFO: renamed from: j */
    ColorStateList m1470j() {
        TintInfo tintInfo = this.f3182h;
        if (tintInfo != null) {
            return tintInfo.f3493a;
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    PorterDuff.Mode m1471k() {
        TintInfo tintInfo = this.f3182h;
        if (tintInfo != null) {
            return tintInfo.f3494b;
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    boolean m1472l() {
        return this.f3183i.m1543n();
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0118  */
    /* JADX WARN: Code duplicated, block: B:46:0x011f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0131  */
    /* JADX INFO: renamed from: m */
    void m1473m(AttributeSet attributeSet, int i3) {
        String strM1845o;
        String strM1845o2;
        ColorStateList colorStateListM1833c;
        boolean zM1831a;
        ColorStateList colorStateListM1833c2;
        ColorStateList colorStateListM1833c3;
        boolean z2;
        int i4;
        AppCompatDrawableManager appCompatDrawableManager;
        int i5;
        Context context = this.f3175a.getContext();
        AppCompatDrawableManager appCompatDrawableManagerM1357b = AppCompatDrawableManager.m1357b();
        TintTypedArray tintTypedArrayM1830v = TintTypedArray.m1830v(context, attributeSet, R.styleable.f1993a0, i3, 0);
        TextView textView = this.f3175a;
        ViewCompat.m27954u0(textView, textView.getContext(), R.styleable.f1993a0, attributeSet, tintTypedArrayM1830v.m1848r(), i3, 0);
        int iM1844n = tintTypedArrayM1830v.m1844n(R.styleable.f1999b0, -1);
        if (tintTypedArrayM1830v.m1849s(R.styleable.f2017e0)) {
            this.f3176b = m1459d(context, appCompatDrawableManagerM1357b, tintTypedArrayM1830v.m1844n(R.styleable.f2017e0, 0));
        }
        if (tintTypedArrayM1830v.m1849s(R.styleable.f2005c0)) {
            this.f3177c = m1459d(context, appCompatDrawableManagerM1357b, tintTypedArrayM1830v.m1844n(R.styleable.f2005c0, 0));
        }
        if (tintTypedArrayM1830v.m1849s(R.styleable.f2022f0)) {
            this.f3178d = m1459d(context, appCompatDrawableManagerM1357b, tintTypedArrayM1830v.m1844n(R.styleable.f2022f0, 0));
        }
        if (tintTypedArrayM1830v.m1849s(R.styleable.f2011d0)) {
            this.f3179e = m1459d(context, appCompatDrawableManagerM1357b, tintTypedArrayM1830v.m1844n(R.styleable.f2011d0, 0));
        }
        int i6 = Build.VERSION.SDK_INT;
        if (tintTypedArrayM1830v.m1849s(R.styleable.f2027g0)) {
            this.f3180f = m1459d(context, appCompatDrawableManagerM1357b, tintTypedArrayM1830v.m1844n(R.styleable.f2027g0, 0));
        }
        if (tintTypedArrayM1830v.m1849s(R.styleable.f2032h0)) {
            this.f3181g = m1459d(context, appCompatDrawableManagerM1357b, tintTypedArrayM1830v.m1844n(R.styleable.f2032h0, 0));
        }
        tintTypedArrayM1830v.m1850w();
        boolean z3 = this.f3175a.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (iM1844n != -1) {
            TintTypedArray tintTypedArrayM1828t = TintTypedArray.m1828t(context, iM1844n, R.styleable.f2008c3);
            if (z3 || !tintTypedArrayM1828t.m1849s(R.styleable.f2065n3)) {
                zM1831a = false;
                z2 = false;
            } else {
                zM1831a = tintTypedArrayM1828t.m1831a(R.styleable.f2065n3, false);
                z2 = true;
            }
            m1457C(context, tintTypedArrayM1828t);
            if (i6 < 23) {
                colorStateListM1833c = tintTypedArrayM1828t.m1849s(R.styleable.f2030g3) ? tintTypedArrayM1828t.m1833c(R.styleable.f2030g3) : null;
                colorStateListM1833c2 = tintTypedArrayM1828t.m1849s(R.styleable.f2035h3) ? tintTypedArrayM1828t.m1833c(R.styleable.f2035h3) : null;
                colorStateListM1833c3 = tintTypedArrayM1828t.m1849s(R.styleable.f2040i3) ? tintTypedArrayM1828t.m1833c(R.styleable.f2040i3) : null;
                if (tintTypedArrayM1828t.m1849s(R.styleable.f2070o3)) {
                    strM1845o2 = tintTypedArrayM1828t.m1845o(R.styleable.f2070o3);
                } else {
                    strM1845o2 = null;
                }
                if (i6 >= 26 || !tintTypedArrayM1828t.m1849s(R.styleable.f2060m3)) {
                    strM1845o = null;
                } else {
                    strM1845o = tintTypedArrayM1828t.m1845o(R.styleable.f2060m3);
                }
                tintTypedArrayM1828t.m1850w();
            } else {
                colorStateListM1833c = null;
                colorStateListM1833c2 = null;
            }
            if (tintTypedArrayM1828t.m1849s(R.styleable.f2070o3)) {
                strM1845o2 = tintTypedArrayM1828t.m1845o(R.styleable.f2070o3);
            } else {
                strM1845o2 = null;
            }
            if (i6 >= 26) {
                strM1845o = null;
            } else {
                strM1845o = null;
            }
            tintTypedArrayM1828t.m1850w();
        } else {
            strM1845o = null;
            strM1845o2 = null;
            colorStateListM1833c = null;
            zM1831a = false;
            colorStateListM1833c2 = null;
            colorStateListM1833c3 = null;
            z2 = false;
        }
        TintTypedArray tintTypedArrayM1830v2 = TintTypedArray.m1830v(context, attributeSet, R.styleable.f2008c3, i3, 0);
        if (z3 || !tintTypedArrayM1830v2.m1849s(R.styleable.f2065n3)) {
            i4 = 23;
        } else {
            zM1831a = tintTypedArrayM1830v2.m1831a(R.styleable.f2065n3, false);
            i4 = 23;
            z2 = true;
        }
        if (i6 < i4) {
            if (tintTypedArrayM1830v2.m1849s(R.styleable.f2030g3)) {
                colorStateListM1833c = tintTypedArrayM1830v2.m1833c(R.styleable.f2030g3);
            }
            if (tintTypedArrayM1830v2.m1849s(R.styleable.f2035h3)) {
                colorStateListM1833c2 = tintTypedArrayM1830v2.m1833c(R.styleable.f2035h3);
            }
            if (tintTypedArrayM1830v2.m1849s(R.styleable.f2040i3)) {
                colorStateListM1833c3 = tintTypedArrayM1830v2.m1833c(R.styleable.f2040i3);
            }
        }
        if (tintTypedArrayM1830v2.m1849s(R.styleable.f2070o3)) {
            strM1845o2 = tintTypedArrayM1830v2.m1845o(R.styleable.f2070o3);
        }
        if (i6 >= 26 && tintTypedArrayM1830v2.m1849s(R.styleable.f2060m3)) {
            strM1845o = tintTypedArrayM1830v2.m1845o(R.styleable.f2060m3);
        }
        if (i6 < 28 || !tintTypedArrayM1830v2.m1849s(R.styleable.f2014d3)) {
            appCompatDrawableManager = appCompatDrawableManagerM1357b;
        } else {
            appCompatDrawableManager = appCompatDrawableManagerM1357b;
            if (tintTypedArrayM1830v2.m1836f(R.styleable.f2014d3, -1) == 0) {
                this.f3175a.setTextSize(0, 0.0f);
            }
        }
        m1457C(context, tintTypedArrayM1830v2);
        tintTypedArrayM1830v2.m1850w();
        if (colorStateListM1833c != null) {
            this.f3175a.setTextColor(colorStateListM1833c);
        }
        if (colorStateListM1833c2 != null) {
            this.f3175a.setHintTextColor(colorStateListM1833c2);
        }
        if (colorStateListM1833c3 != null) {
            this.f3175a.setLinkTextColor(colorStateListM1833c3);
        }
        if (!z3 && z2) {
            m1479s(zM1831a);
        }
        Typeface typeface = this.f3186l;
        if (typeface != null) {
            if (this.f3185k == -1) {
                this.f3175a.setTypeface(typeface, this.f3184j);
            } else {
                this.f3175a.setTypeface(typeface);
            }
        }
        if (strM1845o != null) {
            Api26Impl.m1496d(this.f3175a, strM1845o);
        }
        if (strM1845o2 != null) {
            if (i6 >= 24) {
                Api24Impl.m1492b(this.f3175a, Api24Impl.m1491a(strM1845o2));
            } else {
                Api17Impl.m1489c(this.f3175a, Api21Impl.m1490a(strM1845o2.split(StringUtils.COMMA)[0]));
            }
        }
        this.f3183i.m1544o(attributeSet, i3);
        if (ViewUtils.f3606b && this.f3183i.m1541j() != 0) {
            int[] iArrM1540i = this.f3183i.m1540i();
            if (iArrM1540i.length > 0) {
                if (Api26Impl.m1493a(this.f3175a) != -1.0f) {
                    Api26Impl.m1494b(this.f3175a, this.f3183i.m1538g(), this.f3183i.m1537f(), this.f3183i.m1539h(), 0);
                } else {
                    Api26Impl.m1495c(this.f3175a, iArrM1540i, 0);
                }
            }
        }
        TintTypedArray tintTypedArrayM1829u = TintTypedArray.m1829u(context, attributeSet, R.styleable.f2037i0);
        int iM1844n2 = tintTypedArrayM1829u.m1844n(R.styleable.f2077q0, -1);
        AppCompatDrawableManager appCompatDrawableManager2 = appCompatDrawableManager;
        Drawable drawableM1361c = iM1844n2 != -1 ? appCompatDrawableManager2.m1361c(context, iM1844n2) : null;
        int iM1844n3 = tintTypedArrayM1829u.m1844n(R.styleable.f2102v0, -1);
        Drawable drawableM1361c2 = iM1844n3 != -1 ? appCompatDrawableManager2.m1361c(context, iM1844n3) : null;
        int iM1844n4 = tintTypedArrayM1829u.m1844n(R.styleable.f2082r0, -1);
        Drawable drawableM1361c3 = iM1844n4 != -1 ? appCompatDrawableManager2.m1361c(context, iM1844n4) : null;
        int iM1844n5 = tintTypedArrayM1829u.m1844n(R.styleable.f2067o0, -1);
        Drawable drawableM1361c4 = iM1844n5 != -1 ? appCompatDrawableManager2.m1361c(context, iM1844n5) : null;
        int iM1844n6 = tintTypedArrayM1829u.m1844n(R.styleable.f2087s0, -1);
        Drawable drawableM1361c5 = iM1844n6 != -1 ? appCompatDrawableManager2.m1361c(context, iM1844n6) : null;
        int iM1844n7 = tintTypedArrayM1829u.m1844n(R.styleable.f2072p0, -1);
        m1460y(drawableM1361c, drawableM1361c2, drawableM1361c3, drawableM1361c4, drawableM1361c5, iM1844n7 != -1 ? appCompatDrawableManager2.m1361c(context, iM1844n7) : null);
        if (tintTypedArrayM1829u.m1849s(R.styleable.f2092t0)) {
            TextViewCompat.m28760h(this.f3175a, tintTypedArrayM1829u.m1833c(R.styleable.f2092t0));
        }
        if (tintTypedArrayM1829u.m1849s(R.styleable.f2097u0)) {
            i5 = -1;
            TextViewCompat.m28761i(this.f3175a, DrawableUtils.m1587e(tintTypedArrayM1829u.m1841k(R.styleable.f2097u0, -1), null));
        } else {
            i5 = -1;
        }
        int iM1836f = tintTypedArrayM1829u.m1836f(R.styleable.f2112x0, i5);
        int iM1836f2 = tintTypedArrayM1829u.m1836f(R.styleable.f2117y0, i5);
        int iM1836f3 = tintTypedArrayM1829u.m1836f(R.styleable.f2122z0, i5);
        tintTypedArrayM1829u.m1850w();
        if (iM1836f != i5) {
            TextViewCompat.m28763k(this.f3175a, iM1836f);
        }
        if (iM1836f2 != i5) {
            TextViewCompat.m28764l(this.f3175a, iM1836f2);
        }
        if (iM1836f3 != i5) {
            TextViewCompat.m28765m(this.f3175a, iM1836f3);
        }
    }

    /* JADX INFO: renamed from: n */
    void m1474n(WeakReference weakReference, final Typeface typeface) {
        if (this.f3187m) {
            this.f3186l = typeface;
            final TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                if (!ViewCompat.m27908Y(textView)) {
                    textView.setTypeface(typeface, this.f3184j);
                } else {
                    final int i3 = this.f3184j;
                    textView.post(new Runnable() { // from class: androidx.appcompat.widget.AppCompatTextHelper.2
                        @Override // java.lang.Runnable
                        public void run() {
                            textView.setTypeface(typeface, i3);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: renamed from: o */
    void m1475o(boolean z2, int i3, int i4, int i5, int i6) {
        if (ViewUtils.f3606b) {
            return;
        }
        m1464c();
    }

    /* JADX INFO: renamed from: p */
    void m1476p() {
        m1463b();
    }

    /* JADX INFO: renamed from: q */
    void m1477q(Context context, int i3) {
        String strM1845o;
        ColorStateList colorStateListM1833c;
        ColorStateList colorStateListM1833c2;
        ColorStateList colorStateListM1833c3;
        TintTypedArray tintTypedArrayM1828t = TintTypedArray.m1828t(context, i3, R.styleable.f2008c3);
        if (tintTypedArrayM1828t.m1849s(R.styleable.f2065n3)) {
            m1479s(tintTypedArrayM1828t.m1831a(R.styleable.f2065n3, false));
        }
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 23) {
            if (tintTypedArrayM1828t.m1849s(R.styleable.f2030g3) && (colorStateListM1833c3 = tintTypedArrayM1828t.m1833c(R.styleable.f2030g3)) != null) {
                this.f3175a.setTextColor(colorStateListM1833c3);
            }
            if (tintTypedArrayM1828t.m1849s(R.styleable.f2040i3) && (colorStateListM1833c2 = tintTypedArrayM1828t.m1833c(R.styleable.f2040i3)) != null) {
                this.f3175a.setLinkTextColor(colorStateListM1833c2);
            }
            if (tintTypedArrayM1828t.m1849s(R.styleable.f2035h3) && (colorStateListM1833c = tintTypedArrayM1828t.m1833c(R.styleable.f2035h3)) != null) {
                this.f3175a.setHintTextColor(colorStateListM1833c);
            }
        }
        if (tintTypedArrayM1828t.m1849s(R.styleable.f2014d3) && tintTypedArrayM1828t.m1836f(R.styleable.f2014d3, -1) == 0) {
            this.f3175a.setTextSize(0, 0.0f);
        }
        m1457C(context, tintTypedArrayM1828t);
        if (i4 >= 26 && tintTypedArrayM1828t.m1849s(R.styleable.f2060m3) && (strM1845o = tintTypedArrayM1828t.m1845o(R.styleable.f2060m3)) != null) {
            Api26Impl.m1496d(this.f3175a, strM1845o);
        }
        tintTypedArrayM1828t.m1850w();
        Typeface typeface = this.f3186l;
        if (typeface != null) {
            this.f3175a.setTypeface(typeface, this.f3184j);
        }
    }

    /* JADX INFO: renamed from: r */
    void m1478r(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        EditorInfoCompat.m28555f(editorInfo, textView.getText());
    }

    /* JADX INFO: renamed from: s */
    void m1479s(boolean z2) {
        this.f3175a.setAllCaps(z2);
    }

    /* JADX INFO: renamed from: t */
    void m1480t(int i3, int i4, int i5, int i6) {
        this.f3183i.m1545p(i3, i4, i5, i6);
    }

    /* JADX INFO: renamed from: u */
    void m1481u(int[] iArr, int i3) {
        this.f3183i.m1546q(iArr, i3);
    }

    /* JADX INFO: renamed from: v */
    void m1482v(int i3) {
        this.f3183i.m1547r(i3);
    }

    /* JADX INFO: renamed from: w */
    void m1483w(ColorStateList colorStateList) {
        if (this.f3182h == null) {
            this.f3182h = new TintInfo();
        }
        TintInfo tintInfo = this.f3182h;
        tintInfo.f3493a = colorStateList;
        tintInfo.f3496d = colorStateList != null;
        m1461z();
    }

    /* JADX INFO: renamed from: x */
    void m1484x(PorterDuff.Mode mode) {
        if (this.f3182h == null) {
            this.f3182h = new TintInfo();
        }
        TintInfo tintInfo = this.f3182h;
        tintInfo.f3494b = mode;
        tintInfo.f3495c = mode != null;
        m1461z();
    }
}
