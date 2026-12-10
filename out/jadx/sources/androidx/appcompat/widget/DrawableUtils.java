package androidx.appcompat.widget;

import android.R;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.DrawableCompat;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes8.dex */
@RestrictTo
public class DrawableUtils {

    /* JADX INFO: renamed from: a */
    private static final int[] f3233a = {R.attr.state_checked};

    /* JADX INFO: renamed from: b */
    private static final int[] f3234b = new int[0];

    /* JADX INFO: renamed from: c */
    public static final Rect f3235c = new Rect();

    @RequiresApi
    static class Api18Impl {

        /* JADX INFO: renamed from: a */
        private static final boolean f3236a;

        /* JADX INFO: renamed from: b */
        private static final Method f3237b;

        /* JADX INFO: renamed from: c */
        private static final Field f3238c;

        /* JADX INFO: renamed from: d */
        private static final Field f3239d;

        /* JADX INFO: renamed from: e */
        private static final Field f3240e;

        /* JADX INFO: renamed from: f */
        private static final Field f3241f;

        /* JADX WARN: Code duplicated, block: B:26:0x0056  */
        /* JADX WARN: Code duplicated, block: B:27:0x0063  */
        static {
            Method method;
            Field field;
            Field field2;
            Field field3;
            Field field4;
            boolean z2;
            try {
                Class<?> cls = Class.forName("android.graphics.Insets");
                method = Drawable.class.getMethod("getOpticalInsets", null);
                try {
                    field = cls.getField(TtmlNode.LEFT);
                    try {
                        field2 = cls.getField("top");
                        try {
                            field3 = cls.getField(TtmlNode.RIGHT);
                            try {
                                field4 = cls.getField("bottom");
                                z2 = true;
                            } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused) {
                                field4 = null;
                                z2 = false;
                            }
                        } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused2) {
                            field3 = null;
                        }
                    } catch (ClassNotFoundException unused3) {
                        field2 = null;
                        field3 = field2;
                        field4 = null;
                        z2 = false;
                        if (z2) {
                            f3237b = method;
                            f3238c = field;
                            f3239d = field2;
                            f3240e = field3;
                            f3241f = field4;
                            f3236a = true;
                            return;
                        }
                        f3237b = null;
                        f3238c = null;
                        f3239d = null;
                        f3240e = null;
                        f3241f = null;
                        f3236a = false;
                    } catch (NoSuchFieldException unused4) {
                        field2 = null;
                        field3 = field2;
                        field4 = null;
                        z2 = false;
                        if (z2) {
                            f3237b = method;
                            f3238c = field;
                            f3239d = field2;
                            f3240e = field3;
                            f3241f = field4;
                            f3236a = true;
                            return;
                        }
                        f3237b = null;
                        f3238c = null;
                        f3239d = null;
                        f3240e = null;
                        f3241f = null;
                        f3236a = false;
                    } catch (NoSuchMethodException unused5) {
                        field2 = null;
                        field3 = field2;
                        field4 = null;
                        z2 = false;
                        if (z2) {
                            f3237b = method;
                            f3238c = field;
                            f3239d = field2;
                            f3240e = field3;
                            f3241f = field4;
                            f3236a = true;
                            return;
                        }
                        f3237b = null;
                        f3238c = null;
                        f3239d = null;
                        f3240e = null;
                        f3241f = null;
                        f3236a = false;
                    }
                } catch (ClassNotFoundException unused6) {
                    field = null;
                    field2 = field;
                    field3 = field2;
                    field4 = null;
                    z2 = false;
                    if (z2) {
                        f3237b = method;
                        f3238c = field;
                        f3239d = field2;
                        f3240e = field3;
                        f3241f = field4;
                        f3236a = true;
                        return;
                    }
                    f3237b = null;
                    f3238c = null;
                    f3239d = null;
                    f3240e = null;
                    f3241f = null;
                    f3236a = false;
                } catch (NoSuchFieldException unused7) {
                    field = null;
                    field2 = field;
                    field3 = field2;
                    field4 = null;
                    z2 = false;
                    if (z2) {
                        f3237b = method;
                        f3238c = field;
                        f3239d = field2;
                        f3240e = field3;
                        f3241f = field4;
                        f3236a = true;
                        return;
                    }
                    f3237b = null;
                    f3238c = null;
                    f3239d = null;
                    f3240e = null;
                    f3241f = null;
                    f3236a = false;
                } catch (NoSuchMethodException unused8) {
                    field = null;
                    field2 = field;
                    field3 = field2;
                    field4 = null;
                    z2 = false;
                    if (z2) {
                        f3237b = method;
                        f3238c = field;
                        f3239d = field2;
                        f3240e = field3;
                        f3241f = field4;
                        f3236a = true;
                        return;
                    }
                    f3237b = null;
                    f3238c = null;
                    f3239d = null;
                    f3240e = null;
                    f3241f = null;
                    f3236a = false;
                }
            } catch (ClassNotFoundException unused9) {
                method = null;
                field = null;
            } catch (NoSuchFieldException unused10) {
                method = null;
                field = null;
            } catch (NoSuchMethodException unused11) {
                method = null;
                field = null;
            }
            if (z2) {
                f3237b = method;
                f3238c = field;
                f3239d = field2;
                f3240e = field3;
                f3241f = field4;
                f3236a = true;
                return;
            }
            f3237b = null;
            f3238c = null;
            f3239d = null;
            f3240e = null;
            f3241f = null;
            f3236a = false;
        }

        /* JADX INFO: renamed from: a */
        static Rect m1588a(Drawable drawable) {
            if (Build.VERSION.SDK_INT < 29 && f3236a) {
                try {
                    Object objInvoke = f3237b.invoke(drawable, null);
                    if (objInvoke != null) {
                        return new Rect(f3238c.getInt(objInvoke), f3239d.getInt(objInvoke), f3240e.getInt(objInvoke), f3241f.getInt(objInvoke));
                    }
                } catch (IllegalAccessException | InvocationTargetException unused) {
                }
            }
            return DrawableUtils.f3235c;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @RequiresApi
    static class Api29Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Insets m1589a(Drawable drawable) {
            return drawable.getOpticalInsets();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m1583a(Drawable drawable) {
        return true;
    }

    /* JADX INFO: renamed from: b */
    static void m1584b(Drawable drawable) {
        String name = drawable.getClass().getName();
        int i3 = Build.VERSION.SDK_INT;
        if (i3 == 21 && "android.graphics.drawable.VectorDrawable".equals(name)) {
            m1585c(drawable);
        } else {
            if (i3 < 29 || i3 >= 31 || !"android.graphics.drawable.ColorStateListDrawable".equals(name)) {
                return;
            }
            m1585c(drawable);
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m1585c(Drawable drawable) {
        int[] state = drawable.getState();
        if (state == null || state.length == 0) {
            drawable.setState(f3233a);
        } else {
            drawable.setState(f3234b);
        }
        drawable.setState(state);
    }

    /* JADX INFO: renamed from: d */
    public static Rect m1586d(Drawable drawable) {
        if (Build.VERSION.SDK_INT < 29) {
            return Api18Impl.m1588a(DrawableCompat.m27198q(drawable));
        }
        Insets insetsM1589a = Api29Impl.m1589a(drawable);
        return new Rect(insetsM1589a.left, insetsM1589a.top, insetsM1589a.right, insetsM1589a.bottom);
    }

    /* JADX INFO: renamed from: e */
    public static PorterDuff.Mode m1587e(int i3, PorterDuff.Mode mode) {
        if (i3 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i3 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i3 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i3) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
