package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.ColorUtils;

/* JADX INFO: loaded from: classes11.dex */
@RestrictTo
public final class AppCompatDrawableManager {

    /* JADX INFO: renamed from: b */
    private static final PorterDuff.Mode f3095b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c */
    private static AppCompatDrawableManager f3096c;

    /* JADX INFO: renamed from: a */
    private ResourceManagerInternal f3097a;

    /* JADX INFO: renamed from: b */
    public static synchronized AppCompatDrawableManager m1357b() {
        try {
            if (f3096c == null) {
                m1359h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f3096c;
    }

    /* JADX INFO: renamed from: e */
    public static synchronized PorterDuffColorFilter m1358e(int i3, PorterDuff.Mode mode) {
        return ResourceManagerInternal.m1684l(i3, mode);
    }

    /* JADX INFO: renamed from: h */
    public static synchronized void m1359h() {
        if (f3096c == null) {
            AppCompatDrawableManager appCompatDrawableManager = new AppCompatDrawableManager();
            f3096c = appCompatDrawableManager;
            appCompatDrawableManager.f3097a = ResourceManagerInternal.m1682h();
            f3096c.f3097a.m1697u(new ResourceManagerInternal.ResourceManagerHooks() { // from class: androidx.appcompat.widget.AppCompatDrawableManager.1

                /* JADX INFO: renamed from: a */
                private final int[] f3098a = {R.drawable.f1741R, R.drawable.f1739P, R.drawable.f1743a};

                /* JADX INFO: renamed from: b */
                private final int[] f3099b = {R.drawable.f1757o, R.drawable.f1725B, R.drawable.f1762t, R.drawable.f1758p, R.drawable.f1759q, R.drawable.f1761s, R.drawable.f1760r};

                /* JADX INFO: renamed from: c */
                private final int[] f3100c = {R.drawable.f1738O, R.drawable.f1740Q, R.drawable.f1753k, R.drawable.f1734K, R.drawable.f1735L, R.drawable.f1736M, R.drawable.f1737N};

                /* JADX INFO: renamed from: d */
                private final int[] f3101d = {R.drawable.f1765w, R.drawable.f1751i, R.drawable.f1764v};

                /* JADX INFO: renamed from: e */
                private final int[] f3102e = {R.drawable.f1733J, R.drawable.f1742S};

                /* JADX INFO: renamed from: f */
                private final int[] f3103f = {R.drawable.f1745c, R.drawable.f1749g, R.drawable.f1746d, R.drawable.f1750h};

                /* JADX INFO: renamed from: f */
                private boolean m1365f(int[] iArr, int i3) {
                    for (int i4 : iArr) {
                        if (i4 == i3) {
                            return true;
                        }
                    }
                    return false;
                }

                /* JADX INFO: renamed from: g */
                private ColorStateList m1366g(Context context) {
                    return m1367h(context, 0);
                }

                /* JADX INFO: renamed from: h */
                private ColorStateList m1367h(Context context, int i3) {
                    int iM1821c = ThemeUtils.m1821c(context, R.attr.f1697x);
                    return new ColorStateList(new int[][]{ThemeUtils.f3480b, ThemeUtils.f3483e, ThemeUtils.f3481c, ThemeUtils.f3487i}, new int[]{ThemeUtils.m1820b(context, R.attr.f1695v), ColorUtils.m27083j(iM1821c, i3), ColorUtils.m27083j(iM1821c, i3), i3});
                }

                /* JADX INFO: renamed from: i */
                private ColorStateList m1368i(Context context) {
                    return m1367h(context, ThemeUtils.m1821c(context, R.attr.f1694u));
                }

                /* JADX INFO: renamed from: j */
                private ColorStateList m1369j(Context context) {
                    return m1367h(context, ThemeUtils.m1821c(context, R.attr.f1695v));
                }

                /* JADX INFO: renamed from: k */
                private ColorStateList m1370k(Context context) {
                    int[][] iArr = new int[3][];
                    int[] iArr2 = new int[3];
                    ColorStateList colorStateListM1823e = ThemeUtils.m1823e(context, R.attr.f1655A);
                    if (colorStateListM1823e == null || !colorStateListM1823e.isStateful()) {
                        iArr[0] = ThemeUtils.f3480b;
                        iArr2[0] = ThemeUtils.m1820b(context, R.attr.f1655A);
                        iArr[1] = ThemeUtils.f3484f;
                        iArr2[1] = ThemeUtils.m1821c(context, R.attr.f1696w);
                        iArr[2] = ThemeUtils.f3487i;
                        iArr2[2] = ThemeUtils.m1821c(context, R.attr.f1655A);
                    } else {
                        int[] iArr3 = ThemeUtils.f3480b;
                        iArr[0] = iArr3;
                        iArr2[0] = colorStateListM1823e.getColorForState(iArr3, 0);
                        iArr[1] = ThemeUtils.f3484f;
                        iArr2[1] = ThemeUtils.m1821c(context, R.attr.f1696w);
                        iArr[2] = ThemeUtils.f3487i;
                        iArr2[2] = colorStateListM1823e.getDefaultColor();
                    }
                    return new ColorStateList(iArr, iArr2);
                }

                /* JADX INFO: renamed from: l */
                private LayerDrawable m1371l(ResourceManagerInternal resourceManagerInternal, Context context, int i3) {
                    BitmapDrawable bitmapDrawable;
                    BitmapDrawable bitmapDrawable2;
                    BitmapDrawable bitmapDrawable3;
                    int dimensionPixelSize = context.getResources().getDimensionPixelSize(i3);
                    Drawable drawableM1691j = resourceManagerInternal.m1691j(context, R.drawable.f1729F);
                    Drawable drawableM1691j2 = resourceManagerInternal.m1691j(context, R.drawable.f1730G);
                    if ((drawableM1691j instanceof BitmapDrawable) && drawableM1691j.getIntrinsicWidth() == dimensionPixelSize && drawableM1691j.getIntrinsicHeight() == dimensionPixelSize) {
                        bitmapDrawable = (BitmapDrawable) drawableM1691j;
                        bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
                    } else {
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(bitmapCreateBitmap);
                        drawableM1691j.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                        drawableM1691j.draw(canvas);
                        bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                        bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
                    }
                    bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
                    if ((drawableM1691j2 instanceof BitmapDrawable) && drawableM1691j2.getIntrinsicWidth() == dimensionPixelSize && drawableM1691j2.getIntrinsicHeight() == dimensionPixelSize) {
                        bitmapDrawable3 = (BitmapDrawable) drawableM1691j2;
                    } else {
                        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                        Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                        drawableM1691j2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                        drawableM1691j2.draw(canvas2);
                        bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
                    }
                    LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
                    layerDrawable.setId(0, android.R.id.background);
                    layerDrawable.setId(1, android.R.id.secondaryProgress);
                    layerDrawable.setId(2, android.R.id.progress);
                    return layerDrawable;
                }

                /* JADX INFO: renamed from: m */
                private void m1372m(Drawable drawable, int i3, PorterDuff.Mode mode) {
                    if (DrawableUtils.m1583a(drawable)) {
                        drawable = drawable.mutate();
                    }
                    if (mode == null) {
                        mode = AppCompatDrawableManager.f3095b;
                    }
                    drawable.setColorFilter(AppCompatDrawableManager.m1358e(i3, mode));
                }

                @Override // androidx.appcompat.widget.ResourceManagerInternal.ResourceManagerHooks
                /* JADX INFO: renamed from: a */
                public Drawable mo1373a(ResourceManagerInternal resourceManagerInternal, Context context, int i3) {
                    if (i3 == R.drawable.f1752j) {
                        return new LayerDrawable(new Drawable[]{resourceManagerInternal.m1691j(context, R.drawable.f1751i), resourceManagerInternal.m1691j(context, R.drawable.f1753k)});
                    }
                    if (i3 == R.drawable.f1767y) {
                        return m1371l(resourceManagerInternal, context, R.dimen.f1717i);
                    }
                    if (i3 == R.drawable.f1766x) {
                        return m1371l(resourceManagerInternal, context, R.dimen.f1718j);
                    }
                    if (i3 == R.drawable.f1768z) {
                        return m1371l(resourceManagerInternal, context, R.dimen.f1719k);
                    }
                    return null;
                }

                @Override // androidx.appcompat.widget.ResourceManagerInternal.ResourceManagerHooks
                /* JADX INFO: renamed from: b */
                public ColorStateList mo1374b(Context context, int i3) {
                    if (i3 == R.drawable.f1755m) {
                        return AppCompatResources.m874a(context, R.color.f1705e);
                    }
                    if (i3 == R.drawable.f1732I) {
                        return AppCompatResources.m874a(context, R.color.f1708h);
                    }
                    if (i3 == R.drawable.f1731H) {
                        return m1370k(context);
                    }
                    if (i3 == R.drawable.f1748f) {
                        return m1369j(context);
                    }
                    if (i3 == R.drawable.f1744b) {
                        return m1366g(context);
                    }
                    if (i3 == R.drawable.f1747e) {
                        return m1368i(context);
                    }
                    if (i3 == R.drawable.f1727D || i3 == R.drawable.f1728E) {
                        return AppCompatResources.m874a(context, R.color.f1707g);
                    }
                    if (m1365f(this.f3099b, i3)) {
                        return ThemeUtils.m1823e(context, R.attr.f1698y);
                    }
                    if (m1365f(this.f3102e, i3)) {
                        return AppCompatResources.m874a(context, R.color.f1704d);
                    }
                    if (m1365f(this.f3103f, i3)) {
                        return AppCompatResources.m874a(context, R.color.f1703c);
                    }
                    if (i3 == R.drawable.f1724A) {
                        return AppCompatResources.m874a(context, R.color.f1706f);
                    }
                    return null;
                }

                @Override // androidx.appcompat.widget.ResourceManagerInternal.ResourceManagerHooks
                /* JADX INFO: renamed from: c */
                public PorterDuff.Mode mo1375c(int i3) {
                    if (i3 == R.drawable.f1731H) {
                        return PorterDuff.Mode.MULTIPLY;
                    }
                    return null;
                }

                @Override // androidx.appcompat.widget.ResourceManagerInternal.ResourceManagerHooks
                /* JADX INFO: renamed from: d */
                public boolean mo1376d(Context context, int i3, Drawable drawable) {
                    if (i3 == R.drawable.f1726C) {
                        LayerDrawable layerDrawable = (LayerDrawable) drawable;
                        m1372m(layerDrawable.findDrawableByLayerId(android.R.id.background), ThemeUtils.m1821c(context, R.attr.f1698y), AppCompatDrawableManager.f3095b);
                        m1372m(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), ThemeUtils.m1821c(context, R.attr.f1698y), AppCompatDrawableManager.f3095b);
                        m1372m(layerDrawable.findDrawableByLayerId(android.R.id.progress), ThemeUtils.m1821c(context, R.attr.f1696w), AppCompatDrawableManager.f3095b);
                        return true;
                    }
                    if (i3 != R.drawable.f1767y && i3 != R.drawable.f1766x && i3 != R.drawable.f1768z) {
                        return false;
                    }
                    LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                    m1372m(layerDrawable2.findDrawableByLayerId(android.R.id.background), ThemeUtils.m1820b(context, R.attr.f1698y), AppCompatDrawableManager.f3095b);
                    m1372m(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), ThemeUtils.m1821c(context, R.attr.f1696w), AppCompatDrawableManager.f3095b);
                    m1372m(layerDrawable2.findDrawableByLayerId(android.R.id.progress), ThemeUtils.m1821c(context, R.attr.f1696w), AppCompatDrawableManager.f3095b);
                    return true;
                }

                /* JADX WARN: Code duplicated, block: B:22:0x0052  */
                /* JADX WARN: Code duplicated, block: B:24:0x0058  */
                /* JADX WARN: Code duplicated, block: B:27:0x0069  */
                /* JADX WARN: Code duplicated, block: B:29:0x006d A[RETURN] */
                @Override // androidx.appcompat.widget.ResourceManagerInternal.ResourceManagerHooks
                /* JADX INFO: renamed from: e */
                public boolean mo1377e(Context context, int i3, Drawable drawable) {
                    PorterDuff.Mode mode;
                    int i4;
                    int iRound;
                    boolean z2;
                    PorterDuff.Mode mode2 = AppCompatDrawableManager.f3095b;
                    if (!m1365f(this.f3098a, i3)) {
                        if (m1365f(this.f3100c, i3)) {
                            i4 = R.attr.f1696w;
                        } else {
                            if (m1365f(this.f3101d, i3)) {
                                mode2 = PorterDuff.Mode.MULTIPLY;
                            } else if (i3 == R.drawable.f1763u) {
                                mode = mode2;
                                z2 = true;
                                iRound = Math.round(40.8f);
                                i4 = android.R.attr.colorForeground;
                            } else if (i3 != R.drawable.f1754l) {
                                mode = mode2;
                                i4 = 0;
                                iRound = -1;
                                z2 = false;
                            }
                            mode = mode2;
                            i4 = android.R.attr.colorBackground;
                            iRound = -1;
                            z2 = true;
                        }
                        if (z2) {
                            return false;
                        }
                        if (DrawableUtils.m1583a(drawable)) {
                            drawable = drawable.mutate();
                        }
                        drawable.setColorFilter(AppCompatDrawableManager.m1358e(ThemeUtils.m1821c(context, i4), mode));
                        if (iRound != -1) {
                            drawable.setAlpha(iRound);
                        }
                        return true;
                    }
                    i4 = R.attr.f1698y;
                    mode = mode2;
                    iRound = -1;
                    z2 = true;
                    if (z2) {
                        return false;
                    }
                    if (DrawableUtils.m1583a(drawable)) {
                        drawable = drawable.mutate();
                    }
                    drawable.setColorFilter(AppCompatDrawableManager.m1358e(ThemeUtils.m1821c(context, i4), mode));
                    if (iRound != -1) {
                        drawable.setAlpha(iRound);
                    }
                    return true;
                }
            });
        }
    }

    /* JADX INFO: renamed from: i */
    static void m1360i(Drawable drawable, TintInfo tintInfo, int[] iArr) {
        ResourceManagerInternal.m1690w(drawable, tintInfo, iArr);
    }

    /* JADX INFO: renamed from: c */
    public synchronized Drawable m1361c(Context context, int i3) {
        return this.f3097a.m1691j(context, i3);
    }

    /* JADX INFO: renamed from: d */
    synchronized Drawable m1362d(Context context, int i3, boolean z2) {
        return this.f3097a.m1692k(context, i3, z2);
    }

    /* JADX INFO: renamed from: f */
    synchronized ColorStateList m1363f(Context context, int i3) {
        return this.f3097a.m1693m(context, i3);
    }

    /* JADX INFO: renamed from: g */
    public synchronized void m1364g(Context context) {
        this.f3097a.m1695s(context);
    }
}
