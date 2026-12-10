package com.google.android.material.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Xml;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.DrawableCompat;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes12.dex */
@RestrictTo
public final class DrawableUtils {

    @RequiresApi
    private static class OutlineCompatL {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m76561a(@NonNull Outline outline, @NonNull Path path) {
            outline.setConvexPath(path);
        }
    }

    @RequiresApi
    private static class OutlineCompatR {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m76562a(@NonNull Outline outline, @NonNull Path path) {
            outline.setPath(path);
        }
    }

    /* JADX INFO: renamed from: a */
    public static Drawable m76546a(Drawable drawable, Drawable drawable2) {
        return m76547b(drawable, drawable2, -1, -1);
    }

    /* JADX INFO: renamed from: b */
    public static Drawable m76547b(Drawable drawable, Drawable drawable2, int i3, int i4) {
        if (drawable == null) {
            return drawable2;
        }
        if (drawable2 == null) {
            return drawable;
        }
        boolean z2 = (i3 == -1 || i4 == -1) ? false : true;
        if (i3 == -1) {
            i3 = m76554i(drawable, drawable2);
        }
        if (i4 == -1) {
            i4 = m76553h(drawable, drawable2);
        }
        if (i3 > drawable.getIntrinsicWidth() || i4 > drawable.getIntrinsicHeight()) {
            float f3 = i3 / i4;
            if (f3 >= drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight()) {
                int intrinsicWidth = drawable.getIntrinsicWidth();
                i4 = (int) (intrinsicWidth / f3);
                i3 = intrinsicWidth;
            } else {
                i4 = drawable.getIntrinsicHeight();
                i3 = (int) (f3 * i4);
            }
        }
        if (Build.VERSION.SDK_INT >= 23) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawable, drawable2});
            layerDrawable.setLayerSize(1, i3, i4);
            layerDrawable.setLayerGravity(1, 17);
            return layerDrawable;
        }
        if (z2) {
            drawable2 = new ScaledDrawableWrapper(drawable2, i3, i4);
        }
        LayerDrawable layerDrawable2 = new LayerDrawable(new Drawable[]{drawable, drawable2});
        int iMax = Math.max((drawable.getIntrinsicWidth() - i3) / 2, 0);
        int iMax2 = Math.max((drawable.getIntrinsicHeight() - i4) / 2, 0);
        layerDrawable2.setLayerInset(1, iMax, iMax2, iMax, iMax2);
        return layerDrawable2;
    }

    /* JADX INFO: renamed from: c */
    public static Drawable m76548c(Drawable drawable, ColorStateList colorStateList, PorterDuff.Mode mode) {
        return m76550e(drawable, colorStateList, mode, false);
    }

    /* JADX INFO: renamed from: d */
    public static Drawable m76549d(Drawable drawable, ColorStateList colorStateList, PorterDuff.Mode mode) {
        return m76550e(drawable, colorStateList, mode, Build.VERSION.SDK_INT < 23);
    }

    /* JADX INFO: renamed from: e */
    private static Drawable m76550e(Drawable drawable, ColorStateList colorStateList, PorterDuff.Mode mode, boolean z2) {
        if (drawable == null) {
            return null;
        }
        if (colorStateList != null) {
            drawable = DrawableCompat.m27199r(drawable).mutate();
            if (mode != null) {
                DrawableCompat.m27197p(drawable, mode);
            }
        } else if (z2) {
            drawable.mutate();
        }
        return drawable;
    }

    /* JADX INFO: renamed from: f */
    public static int[] m76551f(int[] iArr) {
        for (int i3 = 0; i3 < iArr.length; i3++) {
            int i4 = iArr[i3];
            if (i4 == 16842912) {
                return iArr;
            }
            if (i4 == 0) {
                int[] iArr2 = (int[]) iArr.clone();
                iArr2[i3] = 16842912;
                return iArr2;
            }
        }
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length + 1);
        iArrCopyOf[iArr.length] = 16842912;
        return iArrCopyOf;
    }

    /* JADX INFO: renamed from: g */
    public static ColorStateList m76552g(Drawable drawable) {
        if (drawable instanceof ColorDrawable) {
            return ColorStateList.valueOf(((ColorDrawable) drawable).getColor());
        }
        if (Build.VERSION.SDK_INT < 29 || !AbstractC10660c.m76565a(drawable)) {
            return null;
        }
        return AbstractC10661d.m76566a(drawable).getColorStateList();
    }

    /* JADX INFO: renamed from: h */
    private static int m76553h(Drawable drawable, Drawable drawable2) {
        int intrinsicHeight = drawable2.getIntrinsicHeight();
        return intrinsicHeight != -1 ? intrinsicHeight : drawable.getIntrinsicHeight();
    }

    /* JADX INFO: renamed from: i */
    private static int m76554i(Drawable drawable, Drawable drawable2) {
        int intrinsicWidth = drawable2.getIntrinsicWidth();
        return intrinsicWidth != -1 ? intrinsicWidth : drawable.getIntrinsicWidth();
    }

    /* JADX INFO: renamed from: j */
    public static int[] m76555j(int[] iArr) {
        int[] iArr2 = new int[iArr.length];
        int i3 = 0;
        for (int i4 : iArr) {
            if (i4 != 16842912) {
                iArr2[i3] = i4;
                i3++;
            }
        }
        return iArr2;
    }

    /* JADX INFO: renamed from: k */
    public static AttributeSet m76556k(Context context, int i3, CharSequence charSequence) {
        int next;
        try {
            XmlResourceParser xml = context.getResources().getXml(i3);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next != 2) {
                throw new XmlPullParserException("No start tag found");
            }
            if (TextUtils.equals(xml.getName(), charSequence)) {
                return Xml.asAttributeSet(xml);
            }
            throw new XmlPullParserException("Must have a <" + ((Object) charSequence) + "> start tag");
        } catch (IOException e3) {
            e = e3;
            Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load badge resource ID #0x" + Integer.toHexString(i3));
            notFoundException.initCause(e);
            throw notFoundException;
        } catch (XmlPullParserException e4) {
            e = e4;
            Resources.NotFoundException notFoundException2 = new Resources.NotFoundException("Can't load badge resource ID #0x" + Integer.toHexString(i3));
            notFoundException2.initCause(e);
            throw notFoundException2;
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m76557l(Outline outline, Path path) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 30) {
            OutlineCompatR.m76562a(outline, path);
            return;
        }
        if (i3 >= 29) {
            try {
                OutlineCompatL.m76561a(outline, path);
            } catch (IllegalArgumentException unused) {
            }
        } else if (path.isConvex()) {
            OutlineCompatL.m76561a(outline, path);
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m76558m(RippleDrawable rippleDrawable, int i3) {
        if (Build.VERSION.SDK_INT >= 23) {
            rippleDrawable.setRadius(i3);
            return;
        }
        try {
            RippleDrawable.class.getDeclaredMethod("setMaxRadius", Integer.TYPE).invoke(rippleDrawable, Integer.valueOf(i3));
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e3) {
            throw new IllegalStateException("Couldn't set RippleDrawable radius", e3);
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m76559n(Drawable drawable, int i3) {
        boolean z2 = i3 != 0;
        if (Build.VERSION.SDK_INT == 21) {
            if (z2) {
                drawable.setColorFilter(i3, PorterDuff.Mode.SRC_IN);
                return;
            } else {
                drawable.setColorFilter(null);
                return;
            }
        }
        if (z2) {
            DrawableCompat.m27195n(drawable, i3);
        } else {
            DrawableCompat.m27196o(drawable, null);
        }
    }

    /* JADX INFO: renamed from: o */
    public static PorterDuffColorFilter m76560o(Drawable drawable, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(drawable.getState(), 0), mode);
    }
}
