package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import androidx.annotation.RestrictTo;
import androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat;
import androidx.appcompat.resources.Compatibility;
import androidx.appcompat.resources.R;
import androidx.collection.LongSparseArray;
import androidx.collection.LruCache;
import androidx.collection.SimpleArrayMap;
import androidx.collection.SparseArrayCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes11.dex */
@RestrictTo
public final class ResourceManagerInternal {

    /* JADX INFO: renamed from: i */
    private static ResourceManagerInternal f3334i;

    /* JADX INFO: renamed from: a */
    private WeakHashMap f3336a;

    /* JADX INFO: renamed from: b */
    private SimpleArrayMap f3337b;

    /* JADX INFO: renamed from: c */
    private SparseArrayCompat f3338c;

    /* JADX INFO: renamed from: d */
    private final WeakHashMap f3339d = new WeakHashMap(0);

    /* JADX INFO: renamed from: e */
    private TypedValue f3340e;

    /* JADX INFO: renamed from: f */
    private boolean f3341f;

    /* JADX INFO: renamed from: g */
    private ResourceManagerHooks f3342g;

    /* JADX INFO: renamed from: h */
    private static final PorterDuff.Mode f3333h = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: j */
    private static final ColorFilterLruCache f3335j = new ColorFilterLruCache(6);

    /* JADX INFO: loaded from: classes2.dex */
    static class AsldcInflateDelegate implements InflateDelegate {
        AsldcInflateDelegate() {
        }

        @Override // androidx.appcompat.widget.ResourceManagerInternal.InflateDelegate
        /* JADX INFO: renamed from: a */
        public Drawable mo1699a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return AnimatedStateListDrawableCompat.m876m(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e3) {
                Log.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", e3);
                return null;
            }
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static class AvdcInflateDelegate implements InflateDelegate {
        AvdcInflateDelegate() {
        }

        @Override // androidx.appcompat.widget.ResourceManagerInternal.InflateDelegate
        /* JADX INFO: renamed from: a */
        public Drawable mo1699a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return AnimatedVectorDrawableCompat.m41138b(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e3) {
                Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", e3);
                return null;
            }
        }
    }

    private static class ColorFilterLruCache extends LruCache<Integer, PorterDuffColorFilter> {
        public ColorFilterLruCache(int i3) {
            super(i3);
        }

        /* JADX INFO: renamed from: b */
        private static int m1700b(int i3, PorterDuff.Mode mode) {
            return ((i3 + 31) * 31) + mode.hashCode();
        }

        /* JADX INFO: renamed from: c */
        PorterDuffColorFilter m1701c(int i3, PorterDuff.Mode mode) {
            return get(Integer.valueOf(m1700b(i3, mode)));
        }

        /* JADX INFO: renamed from: d */
        PorterDuffColorFilter m1702d(int i3, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return put(Integer.valueOf(m1700b(i3, mode)), porterDuffColorFilter);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static class DrawableDelegate implements InflateDelegate {
        DrawableDelegate() {
        }

        @Override // androidx.appcompat.widget.ResourceManagerInternal.InflateDelegate
        /* JADX INFO: renamed from: a */
        public Drawable mo1699a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            String classAttribute = attributeSet.getClassAttribute();
            if (classAttribute != null) {
                try {
                    Drawable drawable = (Drawable) DrawableDelegate.class.getClassLoader().loadClass(classAttribute).asSubclass(Drawable.class).getDeclaredConstructor(null).newInstance(null);
                    Compatibility.Api21Impl.m956c(drawable, context.getResources(), xmlPullParser, attributeSet, theme);
                    return drawable;
                } catch (Exception e3) {
                    Log.e("DrawableDelegate", "Exception while inflating <drawable>", e3);
                }
            }
            return null;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private interface InflateDelegate {
        /* JADX INFO: renamed from: a */
        Drawable mo1699a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    @RestrictTo
    public interface ResourceManagerHooks {
        /* JADX INFO: renamed from: a */
        Drawable mo1373a(ResourceManagerInternal resourceManagerInternal, Context context, int i3);

        /* JADX INFO: renamed from: b */
        ColorStateList mo1374b(Context context, int i3);

        /* JADX INFO: renamed from: c */
        PorterDuff.Mode mo1375c(int i3);

        /* JADX INFO: renamed from: d */
        boolean mo1376d(Context context, int i3, Drawable drawable);

        /* JADX INFO: renamed from: e */
        boolean mo1377e(Context context, int i3, Drawable drawable);
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static class VdcInflateDelegate implements InflateDelegate {
        VdcInflateDelegate() {
        }

        @Override // androidx.appcompat.widget.ResourceManagerInternal.InflateDelegate
        /* JADX INFO: renamed from: a */
        public Drawable mo1699a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return VectorDrawableCompat.m41171c(context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e3) {
                Log.e("VdcInflateDelegate", "Exception while inflating <vector>", e3);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m1675a(String str, InflateDelegate inflateDelegate) {
        if (this.f3337b == null) {
            this.f3337b = new SimpleArrayMap();
        }
        this.f3337b.put(str, inflateDelegate);
    }

    /* JADX INFO: renamed from: b */
    private synchronized boolean m1676b(Context context, long j3, Drawable drawable) {
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState == null) {
                return false;
            }
            LongSparseArray longSparseArray = (LongSparseArray) this.f3339d.get(context);
            if (longSparseArray == null) {
                longSparseArray = new LongSparseArray();
                this.f3339d.put(context, longSparseArray);
            }
            longSparseArray.m2336m(j3, new WeakReference(constantState));
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    private void m1677c(Context context, int i3, ColorStateList colorStateList) {
        if (this.f3336a == null) {
            this.f3336a = new WeakHashMap();
        }
        SparseArrayCompat sparseArrayCompat = (SparseArrayCompat) this.f3336a.get(context);
        if (sparseArrayCompat == null) {
            sparseArrayCompat = new SparseArrayCompat();
            this.f3336a.put(context, sparseArrayCompat);
        }
        sparseArrayCompat.m2634a(i3, colorStateList);
    }

    /* JADX INFO: renamed from: d */
    private void m1678d(Context context) {
        if (this.f3341f) {
            return;
        }
        this.f3341f = true;
        Drawable drawableM1691j = m1691j(context, R.drawable.f2560a);
        if (drawableM1691j == null || !m1687q(drawableM1691j)) {
            this.f3341f = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
    }

    /* JADX INFO: renamed from: e */
    private static long m1679e(TypedValue typedValue) {
        return (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
    }

    /* JADX INFO: renamed from: f */
    private Drawable m1680f(Context context, int i3) {
        if (this.f3340e == null) {
            this.f3340e = new TypedValue();
        }
        TypedValue typedValue = this.f3340e;
        context.getResources().getValue(i3, typedValue, true);
        long jM1679e = m1679e(typedValue);
        Drawable drawableM1683i = m1683i(context, jM1679e);
        if (drawableM1683i != null) {
            return drawableM1683i;
        }
        ResourceManagerHooks resourceManagerHooks = this.f3342g;
        Drawable drawableMo1373a = resourceManagerHooks == null ? null : resourceManagerHooks.mo1373a(this, context, i3);
        if (drawableMo1373a != null) {
            drawableMo1373a.setChangingConfigurations(typedValue.changingConfigurations);
            m1676b(context, jM1679e, drawableMo1373a);
        }
        return drawableMo1373a;
    }

    /* JADX INFO: renamed from: g */
    private static PorterDuffColorFilter m1681g(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return m1684l(colorStateList.getColorForState(iArr, 0), mode);
    }

    /* JADX INFO: renamed from: h */
    public static synchronized ResourceManagerInternal m1682h() {
        try {
            if (f3334i == null) {
                ResourceManagerInternal resourceManagerInternal = new ResourceManagerInternal();
                f3334i = resourceManagerInternal;
                m1686p(resourceManagerInternal);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f3334i;
    }

    /* JADX INFO: renamed from: i */
    private synchronized Drawable m1683i(Context context, long j3) {
        LongSparseArray longSparseArray = (LongSparseArray) this.f3339d.get(context);
        if (longSparseArray == null) {
            return null;
        }
        WeakReference weakReference = (WeakReference) longSparseArray.m2331e(j3);
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            longSparseArray.m2337n(j3);
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static synchronized PorterDuffColorFilter m1684l(int i3, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterM1701c;
        ColorFilterLruCache colorFilterLruCache = f3335j;
        porterDuffColorFilterM1701c = colorFilterLruCache.m1701c(i3, mode);
        if (porterDuffColorFilterM1701c == null) {
            porterDuffColorFilterM1701c = new PorterDuffColorFilter(i3, mode);
            colorFilterLruCache.m1702d(i3, mode, porterDuffColorFilterM1701c);
        }
        return porterDuffColorFilterM1701c;
    }

    /* JADX INFO: renamed from: n */
    private ColorStateList m1685n(Context context, int i3) {
        SparseArrayCompat sparseArrayCompat;
        WeakHashMap weakHashMap = this.f3336a;
        if (weakHashMap == null || (sparseArrayCompat = (SparseArrayCompat) weakHashMap.get(context)) == null) {
            return null;
        }
        return (ColorStateList) sparseArrayCompat.m2638e(i3);
    }

    /* JADX INFO: renamed from: p */
    private static void m1686p(ResourceManagerInternal resourceManagerInternal) {
        if (Build.VERSION.SDK_INT < 24) {
            resourceManagerInternal.m1675a("vector", new VdcInflateDelegate());
            resourceManagerInternal.m1675a("animated-vector", new AvdcInflateDelegate());
            resourceManagerInternal.m1675a("animated-selector", new AsldcInflateDelegate());
            resourceManagerInternal.m1675a("drawable", new DrawableDelegate());
        }
    }

    /* JADX INFO: renamed from: q */
    private static boolean m1687q(Drawable drawable) {
        return (drawable instanceof VectorDrawableCompat) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }

    /* JADX INFO: renamed from: r */
    private Drawable m1688r(Context context, int i3) {
        int next;
        SimpleArrayMap simpleArrayMap = this.f3337b;
        if (simpleArrayMap == null || simpleArrayMap.isEmpty()) {
            return null;
        }
        SparseArrayCompat sparseArrayCompat = this.f3338c;
        if (sparseArrayCompat != null) {
            String str = (String) sparseArrayCompat.m2638e(i3);
            if ("appcompat_skip_skip".equals(str) || (str != null && this.f3337b.get(str) == null)) {
                return null;
            }
        } else {
            this.f3338c = new SparseArrayCompat();
        }
        if (this.f3340e == null) {
            this.f3340e = new TypedValue();
        }
        TypedValue typedValue = this.f3340e;
        Resources resources = context.getResources();
        resources.getValue(i3, typedValue, true);
        long jM1679e = m1679e(typedValue);
        Drawable drawableM1683i = m1683i(context, jM1679e);
        if (drawableM1683i != null) {
            return drawableM1683i;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i3);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xml.getName();
                this.f3338c.m2634a(i3, name);
                InflateDelegate inflateDelegate = (InflateDelegate) this.f3337b.get(name);
                if (inflateDelegate != null) {
                    drawableM1683i = inflateDelegate.mo1699a(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                if (drawableM1683i != null) {
                    drawableM1683i.setChangingConfigurations(typedValue.changingConfigurations);
                    m1676b(context, jM1679e, drawableM1683i);
                }
            } catch (Exception e3) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e3);
            }
        }
        if (drawableM1683i == null) {
            this.f3338c.m2634a(i3, "appcompat_skip_skip");
        }
        return drawableM1683i;
    }

    /* JADX INFO: renamed from: v */
    private Drawable m1689v(Context context, int i3, boolean z2, Drawable drawable) {
        ColorStateList colorStateListM1693m = m1693m(context, i3);
        if (colorStateListM1693m == null) {
            ResourceManagerHooks resourceManagerHooks = this.f3342g;
            if ((resourceManagerHooks == null || !resourceManagerHooks.mo1376d(context, i3, drawable)) && !m1698x(context, i3, drawable) && z2) {
                return null;
            }
            return drawable;
        }
        if (DrawableUtils.m1583a(drawable)) {
            drawable = drawable.mutate();
        }
        Drawable drawableM27199r = DrawableCompat.m27199r(drawable);
        DrawableCompat.m27196o(drawableM27199r, colorStateListM1693m);
        PorterDuff.Mode modeM1694o = m1694o(i3);
        if (modeM1694o == null) {
            return drawableM27199r;
        }
        DrawableCompat.m27197p(drawableM27199r, modeM1694o);
        return drawableM27199r;
    }

    /* JADX INFO: renamed from: w */
    static void m1690w(Drawable drawable, TintInfo tintInfo, int[] iArr) {
        int[] state = drawable.getState();
        if (DrawableUtils.m1583a(drawable) && drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z2 = tintInfo.f3496d;
        if (z2 || tintInfo.f3495c) {
            drawable.setColorFilter(m1681g(z2 ? tintInfo.f3493a : null, tintInfo.f3495c ? tintInfo.f3494b : f3333h, iArr));
        } else {
            drawable.clearColorFilter();
        }
        if (Build.VERSION.SDK_INT <= 23) {
            drawable.invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: j */
    public synchronized Drawable m1691j(Context context, int i3) {
        return m1692k(context, i3, false);
    }

    /* JADX INFO: renamed from: k */
    synchronized Drawable m1692k(Context context, int i3, boolean z2) {
        Drawable drawableM1688r;
        try {
            m1678d(context);
            drawableM1688r = m1688r(context, i3);
            if (drawableM1688r == null) {
                drawableM1688r = m1680f(context, i3);
            }
            if (drawableM1688r == null) {
                drawableM1688r = ContextCompat.getDrawable(context, i3);
            }
            if (drawableM1688r != null) {
                drawableM1688r = m1689v(context, i3, z2, drawableM1688r);
            }
            if (drawableM1688r != null) {
                DrawableUtils.m1584b(drawableM1688r);
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableM1688r;
    }

    /* JADX INFO: renamed from: m */
    synchronized ColorStateList m1693m(Context context, int i3) {
        ColorStateList colorStateListM1685n;
        colorStateListM1685n = m1685n(context, i3);
        if (colorStateListM1685n == null) {
            ResourceManagerHooks resourceManagerHooks = this.f3342g;
            colorStateListM1685n = resourceManagerHooks == null ? null : resourceManagerHooks.mo1374b(context, i3);
            if (colorStateListM1685n != null) {
                m1677c(context, i3, colorStateListM1685n);
            }
        }
        return colorStateListM1685n;
    }

    /* JADX INFO: renamed from: o */
    PorterDuff.Mode m1694o(int i3) {
        ResourceManagerHooks resourceManagerHooks = this.f3342g;
        if (resourceManagerHooks == null) {
            return null;
        }
        return resourceManagerHooks.mo1375c(i3);
    }

    /* JADX INFO: renamed from: s */
    public synchronized void m1695s(Context context) {
        LongSparseArray longSparseArray = (LongSparseArray) this.f3339d.get(context);
        if (longSparseArray != null) {
            longSparseArray.m2328b();
        }
    }

    /* JADX INFO: renamed from: t */
    synchronized Drawable m1696t(Context context, VectorEnabledTintResources vectorEnabledTintResources, int i3) {
        try {
            Drawable drawableM1688r = m1688r(context, i3);
            if (drawableM1688r == null) {
                drawableM1688r = vectorEnabledTintResources.m1703a(i3);
            }
            if (drawableM1688r == null) {
                return null;
            }
            return m1689v(context, i3, false, drawableM1688r);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: u */
    public synchronized void m1697u(ResourceManagerHooks resourceManagerHooks) {
        this.f3342g = resourceManagerHooks;
    }

    /* JADX INFO: renamed from: x */
    boolean m1698x(Context context, int i3, Drawable drawable) {
        ResourceManagerHooks resourceManagerHooks = this.f3342g;
        return resourceManagerHooks != null && resourceManagerHooks.mo1377e(context, i3, drawable);
    }
}
