package androidx.core.content.res;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.graphics.TypefaceCompat;
import androidx.core.util.ObjectsCompat;
import androidx.core.util.Preconditions;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes11.dex */
public final class ResourcesCompat {

    /* JADX INFO: renamed from: a */
    private static final ThreadLocal f35422a = new ThreadLocal();

    /* JADX INFO: renamed from: b */
    private static final WeakHashMap f35423b = new WeakHashMap(0);

    /* JADX INFO: renamed from: c */
    private static final Object f35424c = new Object();

    @RequiresApi
    static class Api21Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Drawable m27023a(Resources resources, int i3, Resources.Theme theme) {
            return resources.getDrawable(i3, theme);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static Drawable m27024b(Resources resources, int i3, int i4, Resources.Theme theme) {
            return resources.getDrawableForDensity(i3, i4, theme);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @RequiresApi
    static class Api23Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static int m27025a(Resources resources, int i3, Resources.Theme theme) {
            return resources.getColor(i3, theme);
        }

        @NonNull
        @DoNotInline
        /* JADX INFO: renamed from: b */
        static ColorStateList m27026b(@NonNull Resources resources, @ColorRes int i3, @Nullable Resources.Theme theme) {
            return resources.getColorStateList(i3, theme);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @RequiresApi
    static class Api29Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static float m27027a(@NonNull Resources resources, @DimenRes int i3) {
            return resources.getFloat(i3);
        }
    }

    private static class ColorStateListCacheEntry {

        /* JADX INFO: renamed from: a */
        final ColorStateList f35425a;

        /* JADX INFO: renamed from: b */
        final Configuration f35426b;

        /* JADX INFO: renamed from: c */
        final int f35427c;

        ColorStateListCacheEntry(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
            this.f35425a = colorStateList;
            this.f35426b = configuration;
            this.f35427c = theme == null ? 0 : theme.hashCode();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static final class ColorStateListCacheKey {

        /* JADX INFO: renamed from: a */
        final Resources f35428a;

        /* JADX INFO: renamed from: b */
        final Resources.Theme f35429b;

        ColorStateListCacheKey(Resources resources, Resources.Theme theme) {
            this.f35428a = resources;
            this.f35429b = theme;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || ColorStateListCacheKey.class != obj.getClass()) {
                return false;
            }
            ColorStateListCacheKey colorStateListCacheKey = (ColorStateListCacheKey) obj;
            return this.f35428a.equals(colorStateListCacheKey.f35428a) && ObjectsCompat.m27654a(this.f35429b, colorStateListCacheKey.f35429b);
        }

        public int hashCode() {
            return ObjectsCompat.m27655b(this.f35428a, this.f35429b);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static abstract class FontCallback {
        /* JADX INFO: renamed from: e */
        public static Handler m27030e(Handler handler) {
            return handler == null ? new Handler(Looper.getMainLooper()) : handler;
        }

        /* JADX INFO: renamed from: c */
        public final void m27033c(final int i3, Handler handler) {
            m27030e(handler).post(new Runnable() { // from class: androidx.core.content.res.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f35447b.m27031f(i3);
                }
            });
        }

        /* JADX INFO: renamed from: d */
        public final void m27034d(final Typeface typeface, Handler handler) {
            m27030e(handler).post(new Runnable() { // from class: androidx.core.content.res.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f35445b.m27032g(typeface);
                }
            });
        }

        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public abstract void m27031f(int i3);

        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public abstract void m27032g(Typeface typeface);
    }

    /* JADX INFO: loaded from: classes14.dex */
    public static final class ThemeCompat {

        /* JADX INFO: loaded from: classes10.dex */
        @RequiresApi
        static class Api23Impl {

            /* JADX INFO: renamed from: a */
            private static final Object f35430a = new Object();

            /* JADX INFO: renamed from: b */
            private static Method f35431b;

            /* JADX INFO: renamed from: c */
            private static boolean f35432c;

            /* JADX WARN: Code duplicated, block: B:31:0x0027 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX INFO: renamed from: a */
            static void m27036a(Resources.Theme theme) {
                Method method;
                synchronized (f35430a) {
                    if (f35432c) {
                        method = f35431b;
                        if (method != null) {
                            method.invoke(theme, null);
                        }
                    } else {
                        try {
                            Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", null);
                            f35431b = declaredMethod;
                            declaredMethod.setAccessible(true);
                        } catch (NoSuchMethodException e3) {
                            Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e3);
                        }
                        f35432c = true;
                        method = f35431b;
                        if (method != null) {
                            try {
                                method.invoke(theme, null);
                            } catch (IllegalAccessException | InvocationTargetException e4) {
                                Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e4);
                                f35431b = null;
                            }
                        }
                    }
                    throw th;
                }
            }
        }

        @RequiresApi
        static class Api29Impl {
            @DoNotInline
            /* JADX INFO: renamed from: a */
            static void m27037a(@NonNull Resources.Theme theme) {
                theme.rebase();
            }
        }

        /* JADX INFO: renamed from: a */
        public static void m27035a(Resources.Theme theme) {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 29) {
                Api29Impl.m27037a(theme);
            } else if (i3 >= 23) {
                Api23Impl.m27036a(theme);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m27008a(ColorStateListCacheKey colorStateListCacheKey, int i3, ColorStateList colorStateList, Resources.Theme theme) {
        synchronized (f35424c) {
            try {
                WeakHashMap weakHashMap = f35423b;
                SparseArray sparseArray = (SparseArray) weakHashMap.get(colorStateListCacheKey);
                if (sparseArray == null) {
                    sparseArray = new SparseArray();
                    weakHashMap.put(colorStateListCacheKey, sparseArray);
                }
                sparseArray.append(i3, new ColorStateListCacheEntry(colorStateList, colorStateListCacheKey.f35428a.getConfiguration(), theme));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003c, code lost:
    
        if (r2.f35427c == r5.hashCode()) goto L22;
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static ColorStateList m27009b(ColorStateListCacheKey colorStateListCacheKey, int i3) {
        ColorStateListCacheEntry colorStateListCacheEntry;
        synchronized (f35424c) {
            try {
                SparseArray sparseArray = (SparseArray) f35423b.get(colorStateListCacheKey);
                if (sparseArray != null && sparseArray.size() > 0 && (colorStateListCacheEntry = (ColorStateListCacheEntry) sparseArray.get(i3)) != null) {
                    if (colorStateListCacheEntry.f35426b.equals(colorStateListCacheKey.f35428a.getConfiguration())) {
                        Resources.Theme theme = colorStateListCacheKey.f35429b;
                        if (theme != null || colorStateListCacheEntry.f35427c != 0) {
                            if (theme != null) {
                            }
                        }
                        return colorStateListCacheEntry.f35425a;
                    }
                    sparseArray.remove(i3);
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static Typeface m27010c(Context context, int i3) {
        if (context.isRestricted()) {
            return null;
        }
        return m27021n(context, i3, new TypedValue(), 0, null, null, false, true);
    }

    /* JADX INFO: renamed from: d */
    public static int m27011d(Resources resources, int i3, Resources.Theme theme) {
        return Build.VERSION.SDK_INT >= 23 ? Api23Impl.m27025a(resources, i3, theme) : resources.getColor(i3);
    }

    /* JADX INFO: renamed from: e */
    public static ColorStateList m27012e(Resources resources, int i3, Resources.Theme theme) {
        ColorStateListCacheKey colorStateListCacheKey = new ColorStateListCacheKey(resources, theme);
        ColorStateList colorStateListM27009b = m27009b(colorStateListCacheKey, i3);
        if (colorStateListM27009b != null) {
            return colorStateListM27009b;
        }
        ColorStateList colorStateListM27019l = m27019l(resources, i3, theme);
        if (colorStateListM27019l == null) {
            return Build.VERSION.SDK_INT >= 23 ? Api23Impl.m27026b(resources, i3, theme) : resources.getColorStateList(i3);
        }
        m27008a(colorStateListCacheKey, i3, colorStateListM27019l, theme);
        return colorStateListM27019l;
    }

    /* JADX INFO: renamed from: f */
    public static Drawable m27013f(Resources resources, int i3, Resources.Theme theme) {
        return Api21Impl.m27023a(resources, i3, theme);
    }

    /* JADX INFO: renamed from: g */
    public static Drawable m27014g(Resources resources, int i3, int i4, Resources.Theme theme) {
        return Api21Impl.m27024b(resources, i3, i4, theme);
    }

    /* JADX INFO: renamed from: h */
    public static Typeface m27015h(Context context, int i3) {
        if (context.isRestricted()) {
            return null;
        }
        return m27021n(context, i3, new TypedValue(), 0, null, null, false, false);
    }

    /* JADX INFO: renamed from: i */
    public static Typeface m27016i(Context context, int i3, TypedValue typedValue, int i4, FontCallback fontCallback) {
        if (context.isRestricted()) {
            return null;
        }
        return m27021n(context, i3, typedValue, i4, fontCallback, null, true, false);
    }

    /* JADX INFO: renamed from: j */
    public static void m27017j(Context context, int i3, FontCallback fontCallback, Handler handler) {
        Preconditions.m27670h(fontCallback);
        if (context.isRestricted()) {
            fontCallback.m27033c(-4, handler);
        } else {
            m27021n(context, i3, new TypedValue(), 0, fontCallback, handler, false, false);
        }
    }

    /* JADX INFO: renamed from: k */
    private static TypedValue m27018k() {
        ThreadLocal threadLocal = f35422a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    /* JADX INFO: renamed from: l */
    private static ColorStateList m27019l(Resources resources, int i3, Resources.Theme theme) {
        if (m27020m(resources, i3)) {
            return null;
        }
        try {
            return ColorStateListInflaterCompat.m26961a(resources, resources.getXml(i3), theme);
        } catch (Exception e3) {
            Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: m */
    private static boolean m27020m(Resources resources, int i3) {
        TypedValue typedValueM27018k = m27018k();
        resources.getValue(i3, typedValueM27018k, true);
        int i4 = typedValueM27018k.type;
        return i4 >= 28 && i4 <= 31;
    }

    /* JADX INFO: renamed from: n */
    private static Typeface m27021n(Context context, int i3, TypedValue typedValue, int i4, FontCallback fontCallback, Handler handler, boolean z2, boolean z3) {
        Resources resources = context.getResources();
        resources.getValue(i3, typedValue, true);
        Typeface typefaceM27022o = m27022o(context, resources, typedValue, i3, i4, fontCallback, handler, z2, z3);
        if (typefaceM27022o != null || fontCallback != null || z3) {
            return typefaceM27022o;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i3) + " could not be retrieved.");
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: o */
    private static Typeface m27022o(Context context, Resources resources, TypedValue typedValue, int i3, int i4, FontCallback fontCallback, Handler handler, boolean z2, boolean z3) {
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i3) + "\" (" + Integer.toHexString(i3) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        int i5 = 0;
        if (!string.startsWith("res/")) {
            if (fontCallback != null) {
                fontCallback.m27033c(-3, handler);
            }
            return null;
        }
        Typeface typefaceM27127f = TypefaceCompat.m27127f(resources, i3, string, typedValue.assetCookie, i4);
        if (typefaceM27127f != null) {
            if (fontCallback != null) {
                fontCallback.m27034d(typefaceM27127f, handler);
            }
            return typefaceM27127f;
        }
        if (z3) {
            return null;
        }
        try {
            try {
                if (!string.toLowerCase().endsWith(".xml")) {
                    Typeface typefaceM27125d = TypefaceCompat.m27125d(context, resources, i3, string, typedValue.assetCookie, i4);
                    if (fontCallback != null) {
                        if (typefaceM27125d != null) {
                            fontCallback.m27034d(typefaceM27125d, handler);
                        } else {
                            fontCallback.m27033c(-3, handler);
                        }
                    }
                    return typefaceM27125d;
                }
                FontResourcesParserCompat.FamilyResourceEntry familyResourceEntryM26982b = FontResourcesParserCompat.m26982b(resources.getXml(i3), resources);
                if (familyResourceEntryM26982b != null) {
                    return TypefaceCompat.m27124c(context, familyResourceEntryM26982b, resources, i3, string, typedValue.assetCookie, i4, fontCallback, handler, z2);
                }
                Log.e("ResourcesCompat", "Failed to find font-family tag");
                if (fontCallback != null) {
                    fontCallback.m27033c(-3, handler);
                }
                return null;
            } catch (IOException e3) {
                e = e3;
                Log.e("ResourcesCompat", "Failed to read xml resource " + string, e);
                if (fontCallback != null) {
                    return null;
                }
                fontCallback.m27033c(i5, handler);
                return null;
            } catch (XmlPullParserException e4) {
                e = e4;
                Log.e("ResourcesCompat", "Failed to parse xml resource " + string, e);
                if (fontCallback != null) {
                    return null;
                }
                fontCallback.m27033c(i5, handler);
                return null;
            }
        } catch (IOException e5) {
            e = e5;
            i5 = -3;
        } catch (XmlPullParserException e6) {
            e = e6;
            i5 = -3;
        }
    }
}
