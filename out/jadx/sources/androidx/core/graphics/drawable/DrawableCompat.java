package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import java.io.IOException;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes14.dex */
public final class DrawableCompat {

    /* JADX INFO: renamed from: a */
    private static Method f35536a;

    /* JADX INFO: renamed from: b */
    private static boolean f35537b;

    /* JADX INFO: renamed from: c */
    private static Method f35538c;

    /* JADX INFO: renamed from: d */
    private static boolean f35539d;

    /* JADX INFO: loaded from: classes10.dex */
    @RequiresApi
    static class Api21Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m27200a(Drawable drawable, Resources.Theme theme) {
            drawable.applyTheme(theme);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static boolean m27201b(Drawable drawable) {
            return drawable.canApplyTheme();
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static ColorFilter m27202c(Drawable drawable) {
            return drawable.getColorFilter();
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static void m27203d(Drawable drawable, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
        }

        @DoNotInline
        /* JADX INFO: renamed from: e */
        static void m27204e(Drawable drawable, float f3, float f4) {
            drawable.setHotspot(f3, f4);
        }

        @DoNotInline
        /* JADX INFO: renamed from: f */
        static void m27205f(Drawable drawable, int i3, int i4, int i5, int i6) {
            drawable.setHotspotBounds(i3, i4, i5, i6);
        }

        @DoNotInline
        /* JADX INFO: renamed from: g */
        static void m27206g(Drawable drawable, int i3) {
            drawable.setTint(i3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: h */
        static void m27207h(Drawable drawable, ColorStateList colorStateList) {
            drawable.setTintList(colorStateList);
        }

        @DoNotInline
        /* JADX INFO: renamed from: i */
        static void m27208i(Drawable drawable, PorterDuff.Mode mode) {
            drawable.setTintMode(mode);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @RequiresApi
    static class Api23Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static int m27209a(Drawable drawable) {
            return drawable.getLayoutDirection();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static boolean m27210b(Drawable drawable, int i3) {
            return drawable.setLayoutDirection(i3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m27182a(Drawable drawable, Resources.Theme theme) {
        Api21Impl.m27200a(drawable, theme);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m27183b(Drawable drawable) {
        return Api21Impl.m27201b(drawable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static void m27184c(Drawable drawable) {
        DrawableContainer.DrawableContainerState drawableContainerState;
        if (Build.VERSION.SDK_INT >= 23) {
            drawable.clearColorFilter();
            return;
        }
        drawable.clearColorFilter();
        if (drawable instanceof InsetDrawable) {
            m27184c(((InsetDrawable) drawable).getDrawable());
            return;
        }
        if (drawable instanceof WrappedDrawable) {
            m27184c(((WrappedDrawable) drawable).mo27259b());
            return;
        }
        if (!(drawable instanceof DrawableContainer) || (drawableContainerState = (DrawableContainer.DrawableContainerState) ((DrawableContainer) drawable).getConstantState()) == null) {
            return;
        }
        int childCount = drawableContainerState.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            Drawable child = drawableContainerState.getChild(i3);
            if (child != null) {
                m27184c(child);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m27185d(Drawable drawable) {
        return drawable.getAlpha();
    }

    /* JADX INFO: renamed from: e */
    public static ColorFilter m27186e(Drawable drawable) {
        return Api21Impl.m27202c(drawable);
    }

    /* JADX INFO: renamed from: f */
    public static int m27187f(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 23) {
            return Api23Impl.m27209a(drawable);
        }
        if (!f35539d) {
            try {
                Method declaredMethod = Drawable.class.getDeclaredMethod("getLayoutDirection", null);
                f35538c = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException e3) {
                Log.i("DrawableCompat", "Failed to retrieve getLayoutDirection() method", e3);
            }
            f35539d = true;
        }
        Method method = f35538c;
        if (method == null) {
            return 0;
        }
        try {
            return ((Integer) method.invoke(drawable, null)).intValue();
        } catch (Exception e4) {
            Log.i("DrawableCompat", "Failed to invoke getLayoutDirection() via reflection", e4);
            f35538c = null;
            return 0;
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m27188g(Drawable drawable, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Api21Impl.m27203d(drawable, resources, xmlPullParser, attributeSet, theme);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m27189h(Drawable drawable) {
        return drawable.isAutoMirrored();
    }

    /* JADX INFO: renamed from: i */
    public static void m27190i(Drawable drawable) {
        drawable.jumpToCurrentState();
    }

    /* JADX INFO: renamed from: j */
    public static void m27191j(Drawable drawable, boolean z2) {
        drawable.setAutoMirrored(z2);
    }

    /* JADX INFO: renamed from: k */
    public static void m27192k(Drawable drawable, float f3, float f4) {
        Api21Impl.m27204e(drawable, f3, f4);
    }

    /* JADX INFO: renamed from: l */
    public static void m27193l(Drawable drawable, int i3, int i4, int i5, int i6) {
        Api21Impl.m27205f(drawable, i3, i4, i5, i6);
    }

    /* JADX INFO: renamed from: m */
    public static boolean m27194m(Drawable drawable, int i3) {
        if (Build.VERSION.SDK_INT >= 23) {
            return Api23Impl.m27210b(drawable, i3);
        }
        if (!f35537b) {
            try {
                Method declaredMethod = Drawable.class.getDeclaredMethod("setLayoutDirection", Integer.TYPE);
                f35536a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException e3) {
                Log.i("DrawableCompat", "Failed to retrieve setLayoutDirection(int) method", e3);
            }
            f35537b = true;
        }
        Method method = f35536a;
        if (method != null) {
            try {
                method.invoke(drawable, Integer.valueOf(i3));
                return true;
            } catch (Exception e4) {
                Log.i("DrawableCompat", "Failed to invoke setLayoutDirection(int) via reflection", e4);
                f35536a = null;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    public static void m27195n(Drawable drawable, int i3) {
        Api21Impl.m27206g(drawable, i3);
    }

    /* JADX INFO: renamed from: o */
    public static void m27196o(Drawable drawable, ColorStateList colorStateList) {
        Api21Impl.m27207h(drawable, colorStateList);
    }

    /* JADX INFO: renamed from: p */
    public static void m27197p(Drawable drawable, PorterDuff.Mode mode) {
        Api21Impl.m27208i(drawable, mode);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: q */
    public static Drawable m27198q(Drawable drawable) {
        return drawable instanceof WrappedDrawable ? ((WrappedDrawable) drawable).mo27259b() : drawable;
    }

    /* JADX INFO: renamed from: r */
    public static Drawable m27199r(Drawable drawable) {
        return (Build.VERSION.SDK_INT < 23 && !(drawable instanceof TintAwareDrawable)) ? new WrappedDrawableApi21(drawable) : drawable;
    }
}
