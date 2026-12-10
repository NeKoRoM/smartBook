package androidx.window.sidecar;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u001b\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u001c\u0010\u0019J\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010!¨\u0006#"}, m150671d2 = {"Landroidx/window/layout/WindowMetricsCalculatorCompat;", "Landroidx/window/layout/WindowMetricsCalculator;", "<init>", "()V", "Landroid/app/Activity;", "activity", "Landroid/graphics/Rect;", "bounds", "", "i", "(Landroid/app/Activity;Landroid/graphics/Rect;)V", "Landroid/content/Context;", "context", "", "g", "(Landroid/content/Context;)I", "Landroid/view/Display;", C14170v8.h.f104168d, "Landroid/view/DisplayCutout;", "f", "(Landroid/view/Display;)Landroid/view/DisplayCutout;", "Landroidx/window/layout/WindowMetrics;", "a", "(Landroid/app/Activity;)Landroidx/window/layout/WindowMetrics;", "e", "(Landroid/app/Activity;)Landroid/graphics/Rect;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/graphics/Point;", "h", "(Landroid/view/Display;)Landroid/graphics/Point;", "", "Ljava/lang/String;", "TAG", "window_release"}, m150672k = 1, m150673mv = {1, 6, 0}, m150675xi = 48)
public final class WindowMetricsCalculatorCompat implements WindowMetricsCalculator {

    /* JADX INFO: renamed from: a */
    public static final WindowMetricsCalculatorCompat f48629a = new WindowMetricsCalculatorCompat();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final String TAG;

    static {
        String simpleName = WindowMetricsCalculatorCompat.class.getSimpleName();
        Intrinsics.m151743i(simpleName, "WindowMetricsCalculatorC…at::class.java.simpleName");
        TAG = simpleName;
    }

    private WindowMetricsCalculatorCompat() {
    }

    /* JADX INFO: renamed from: f */
    private final DisplayCutout m41791f(Display display) {
        try {
            Constructor<?> constructor = Class.forName("android.view.DisplayInfo").getConstructor(null);
            constructor.setAccessible(true);
            Object objNewInstance = constructor.newInstance(null);
            Method declaredMethod = display.getClass().getDeclaredMethod("getDisplayInfo", objNewInstance.getClass());
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(display, objNewInstance);
            Field declaredField = objNewInstance.getClass().getDeclaredField("displayCutout");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(objNewInstance);
            if (AbstractC3597m.m41811a(obj)) {
                return AbstractC3598n.m41812a(obj);
            }
            return null;
        } catch (ClassNotFoundException e3) {
            Log.w(TAG, e3);
            return null;
        } catch (IllegalAccessException e4) {
            Log.w(TAG, e4);
            return null;
        } catch (InstantiationException e5) {
            Log.w(TAG, e5);
            return null;
        } catch (NoSuchFieldException e6) {
            Log.w(TAG, e6);
            return null;
        } catch (NoSuchMethodException e7) {
            Log.w(TAG, e7);
            return null;
        } catch (InvocationTargetException e8) {
            Log.w(TAG, e8);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    private final int m41792g(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* JADX INFO: renamed from: i */
    private final void m41793i(Activity activity, Rect bounds) {
        activity.getWindowManager().getDefaultDisplay().getRectSize(bounds);
    }

    /* JADX INFO: renamed from: a */
    public WindowMetrics m41794a(Activity activity) {
        Rect rectM41796c;
        Intrinsics.m151744j(activity, "activity");
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 30) {
            rectM41796c = ActivityCompatHelperApi30.f48533a.m41687a(activity);
        } else if (i3 >= 29) {
            rectM41796c = m41798e(activity);
        } else if (i3 >= 28) {
            rectM41796c = m41797d(activity);
        } else {
            rectM41796c = i3 >= 24 ? m41796c(activity) : m41795b(activity);
        }
        return new WindowMetrics(rectM41796c);
    }

    /* JADX INFO: renamed from: b */
    public final Rect m41795b(Activity activity) {
        int i3;
        Intrinsics.m151744j(activity, "activity");
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        Intrinsics.m151743i(defaultDisplay, "defaultDisplay");
        Point pointM41799h = m41799h(defaultDisplay);
        Rect rect = new Rect();
        int i4 = pointM41799h.x;
        if (i4 == 0 || (i3 = pointM41799h.y) == 0) {
            defaultDisplay.getRectSize(rect);
        } else {
            rect.right = i4;
            rect.bottom = i3;
        }
        return rect;
    }

    /* JADX INFO: renamed from: c */
    public final Rect m41796c(Activity activity) {
        Intrinsics.m151744j(activity, "activity");
        Rect rect = new Rect();
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        defaultDisplay.getRectSize(rect);
        if (!ActivityCompatHelperApi24.f48532a.m41686a(activity)) {
            Intrinsics.m151743i(defaultDisplay, "defaultDisplay");
            Point pointM41799h = m41799h(defaultDisplay);
            int iM41792g = m41792g(activity);
            int i3 = rect.bottom;
            if (i3 + iM41792g == pointM41799h.y) {
                rect.bottom = i3 + iM41792g;
            } else {
                int i4 = rect.right;
                if (i4 + iM41792g == pointM41799h.x) {
                    rect.right = i4 + iM41792g;
                }
            }
        }
        return rect;
    }

    /* JADX INFO: renamed from: d */
    public final Rect m41797d(Activity activity) {
        DisplayCutout displayCutoutM41791f;
        Intrinsics.m151744j(activity, "activity");
        Rect rect = new Rect();
        Configuration configuration = activity.getResources().getConfiguration();
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            if (ActivityCompatHelperApi24.f48532a.m41686a(activity)) {
                Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
                if (objInvoke == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.graphics.Rect");
                }
                rect.set((Rect) objInvoke);
            } else {
                Object objInvoke2 = obj.getClass().getDeclaredMethod("getAppBounds", null).invoke(obj, null);
                if (objInvoke2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.graphics.Rect");
                }
                rect.set((Rect) objInvoke2);
            }
        } catch (IllegalAccessException e3) {
            Log.w(TAG, e3);
            m41793i(activity, rect);
        } catch (NoSuchFieldException e4) {
            Log.w(TAG, e4);
            m41793i(activity, rect);
        } catch (NoSuchMethodException e5) {
            Log.w(TAG, e5);
            m41793i(activity, rect);
        } catch (InvocationTargetException e6) {
            Log.w(TAG, e6);
            m41793i(activity, rect);
        }
        Display currentDisplay = activity.getWindowManager().getDefaultDisplay();
        Point point = new Point();
        DisplayCompatHelperApi17 displayCompatHelperApi17 = DisplayCompatHelperApi17.f48534a;
        Intrinsics.m151743i(currentDisplay, "currentDisplay");
        displayCompatHelperApi17.m41688a(currentDisplay, point);
        ActivityCompatHelperApi24 activityCompatHelperApi24 = ActivityCompatHelperApi24.f48532a;
        if (!activityCompatHelperApi24.m41686a(activity)) {
            int iM41792g = m41792g(activity);
            int i3 = rect.bottom;
            if (i3 + iM41792g == point.y) {
                rect.bottom = i3 + iM41792g;
            } else {
                int i4 = rect.right;
                if (i4 + iM41792g == point.x) {
                    rect.right = i4 + iM41792g;
                } else if (rect.left == iM41792g) {
                    rect.left = 0;
                }
            }
        }
        if ((rect.width() < point.x || rect.height() < point.y) && !activityCompatHelperApi24.m41686a(activity) && (displayCutoutM41791f = m41791f(currentDisplay)) != null) {
            int i5 = rect.left;
            DisplayCompatHelperApi28 displayCompatHelperApi28 = DisplayCompatHelperApi28.f48535a;
            if (i5 == displayCompatHelperApi28.m41690b(displayCutoutM41791f)) {
                rect.left = 0;
            }
            if (point.x - rect.right == displayCompatHelperApi28.m41691c(displayCutoutM41791f)) {
                rect.right += displayCompatHelperApi28.m41691c(displayCutoutM41791f);
            }
            if (rect.top == displayCompatHelperApi28.m41692d(displayCutoutM41791f)) {
                rect.top = 0;
            }
            if (point.y - rect.bottom == displayCompatHelperApi28.m41689a(displayCutoutM41791f)) {
                rect.bottom += displayCompatHelperApi28.m41689a(displayCutoutM41791f);
            }
        }
        return rect;
    }

    /* JADX INFO: renamed from: e */
    public final Rect m41798e(Activity activity) {
        Intrinsics.m151744j(activity, "activity");
        Configuration configuration = activity.getResources().getConfiguration();
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
            if (objInvoke != null) {
                return new Rect((Rect) objInvoke);
            }
            throw new NullPointerException("null cannot be cast to non-null type android.graphics.Rect");
        } catch (IllegalAccessException e3) {
            Log.w(TAG, e3);
            return m41797d(activity);
        } catch (NoSuchFieldException e4) {
            Log.w(TAG, e4);
            return m41797d(activity);
        } catch (NoSuchMethodException e5) {
            Log.w(TAG, e5);
            return m41797d(activity);
        } catch (InvocationTargetException e6) {
            Log.w(TAG, e6);
            return m41797d(activity);
        }
    }

    /* JADX INFO: renamed from: h */
    public final Point m41799h(Display display) {
        Intrinsics.m151744j(display, "display");
        Point point = new Point();
        DisplayCompatHelperApi17.f48534a.m41688a(display, point);
        return point;
    }
}
