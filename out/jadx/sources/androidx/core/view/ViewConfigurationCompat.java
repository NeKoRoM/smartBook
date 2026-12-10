package androidx.core.view;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import android.util.TypedValue;
import android.view.InputDevice;
import android.view.ViewConfiguration;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.util.Supplier;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: loaded from: classes10.dex */
public final class ViewConfigurationCompat {

    /* JADX INFO: renamed from: a */
    private static Method f35997a;

    @RequiresApi
    static class Api26Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static float m28088a(ViewConfiguration viewConfiguration) {
            return viewConfiguration.getScaledHorizontalScrollFactor();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static float m28089b(ViewConfiguration viewConfiguration) {
            return viewConfiguration.getScaledVerticalScrollFactor();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @RequiresApi
    static class Api28Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static int m28090a(ViewConfiguration viewConfiguration) {
            return viewConfiguration.getScaledHoverSlop();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static boolean m28091b(ViewConfiguration viewConfiguration) {
            return viewConfiguration.shouldShowMenuShortcutsWhenKeyboardPresent();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @RequiresApi
    static class Api34Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static int m28092a(@NonNull ViewConfiguration viewConfiguration, int i3, int i4, int i5) {
            return viewConfiguration.getScaledMaximumFlingVelocity(i3, i4, i5);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static int m28093b(@NonNull ViewConfiguration viewConfiguration, int i3, int i4, int i5) {
            return viewConfiguration.getScaledMinimumFlingVelocity(i3, i4, i5);
        }
    }

    static {
        if (Build.VERSION.SDK_INT == 25) {
            try {
                f35997a = ViewConfiguration.class.getDeclaredMethod("getScaledScrollFactor", null);
            } catch (Exception unused) {
                Log.i("ViewConfigCompat", "Could not find method getScaledScrollFactor() on ViewConfiguration");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m28076a(Resources resources, int i3, Supplier supplier, int i4) {
        int dimensionPixelSize;
        if (i3 != -1) {
            return (i3 == 0 || (dimensionPixelSize = resources.getDimensionPixelSize(i3)) < 0) ? i4 : dimensionPixelSize;
        }
        return ((Integer) supplier.get()).intValue();
    }

    /* JADX INFO: renamed from: b */
    private static float m28077b(ViewConfiguration viewConfiguration, Context context) {
        Method method;
        if (Build.VERSION.SDK_INT >= 25 && (method = f35997a) != null) {
            try {
                return ((Integer) method.invoke(viewConfiguration, null)).intValue();
            } catch (Exception unused) {
                Log.i("ViewConfigCompat", "Could not find method getScaledScrollFactor() on ViewConfiguration");
            }
        }
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
            return typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: c */
    private static int m28078c(Resources resources, String str, String str2) {
        return resources.getIdentifier(str, str2, "android");
    }

    /* JADX INFO: renamed from: d */
    private static int m28079d(Resources resources, int i3, int i4) {
        if (i3 == 4194304 && i4 == 26) {
            return m28078c(resources, "config_viewMaxRotaryEncoderFlingVelocity", "dimen");
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    private static int m28080e(Resources resources, int i3, int i4) {
        if (i3 == 4194304 && i4 == 26) {
            return m28078c(resources, "config_viewMinRotaryEncoderFlingVelocity", "dimen");
        }
        return -1;
    }

    /* JADX INFO: renamed from: f */
    public static float m28081f(ViewConfiguration viewConfiguration, Context context) {
        return Build.VERSION.SDK_INT >= 26 ? Api26Impl.m28088a(viewConfiguration) : m28077b(viewConfiguration, context);
    }

    /* JADX INFO: renamed from: g */
    public static int m28082g(ViewConfiguration viewConfiguration) {
        return Build.VERSION.SDK_INT >= 28 ? Api28Impl.m28090a(viewConfiguration) : viewConfiguration.getScaledTouchSlop() / 2;
    }

    /* JADX INFO: renamed from: h */
    public static int m28083h(Context context, final ViewConfiguration viewConfiguration, int i3, int i4, int i5) {
        if (Build.VERSION.SDK_INT >= 34) {
            return Api34Impl.m28092a(viewConfiguration, i3, i4, i5);
        }
        if (!m28086k(i3, i4, i5)) {
            return Integer.MIN_VALUE;
        }
        Resources resources = context.getResources();
        int iM28079d = m28079d(resources, i5, i4);
        Objects.requireNonNull(viewConfiguration);
        return m28076a(resources, iM28079d, new Supplier() { // from class: androidx.core.view.z
            @Override // androidx.core.util.Supplier
            public final Object get() {
                return Integer.valueOf(viewConfiguration.getScaledMaximumFlingVelocity());
            }
        }, Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: i */
    public static int m28084i(Context context, final ViewConfiguration viewConfiguration, int i3, int i4, int i5) {
        if (Build.VERSION.SDK_INT >= 34) {
            return Api34Impl.m28093b(viewConfiguration, i3, i4, i5);
        }
        if (!m28086k(i3, i4, i5)) {
            return Integer.MAX_VALUE;
        }
        Resources resources = context.getResources();
        int iM28080e = m28080e(resources, i5, i4);
        Objects.requireNonNull(viewConfiguration);
        return m28076a(resources, iM28080e, new Supplier() { // from class: androidx.core.view.a0
            @Override // androidx.core.util.Supplier
            public final Object get() {
                return Integer.valueOf(viewConfiguration.getScaledMinimumFlingVelocity());
            }
        }, Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: j */
    public static float m28085j(ViewConfiguration viewConfiguration, Context context) {
        return Build.VERSION.SDK_INT >= 26 ? Api26Impl.m28089b(viewConfiguration) : m28077b(viewConfiguration, context);
    }

    /* JADX INFO: renamed from: k */
    private static boolean m28086k(int i3, int i4, int i5) {
        InputDevice device = InputDevice.getDevice(i3);
        return (device == null || device.getMotionRange(i4, i5) == null) ? false : true;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m28087l(ViewConfiguration viewConfiguration, Context context) {
        if (Build.VERSION.SDK_INT >= 28) {
            return Api28Impl.m28091b(viewConfiguration);
        }
        Resources resources = context.getResources();
        int iM28078c = m28078c(resources, "config_showMenuShortcutsWhenKeyboardPresent", "bool");
        return iM28078c != 0 && resources.getBoolean(iM28078c);
    }
}
