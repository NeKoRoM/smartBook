package com.p346my.target;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.StateSet;
import android.util.TypedValue;
import android.view.Display;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C14170v8;

/* JADX INFO: renamed from: com.my.target.ka */
/* JADX INFO: loaded from: classes.dex */
public class C17881ka {

    /* JADX INFO: renamed from: a */
    public final Context f128410a;

    /* JADX INFO: renamed from: com.my.target.ka$a */
    /* JADX INFO: loaded from: classes11.dex */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final DisplayMetrics f128411a;

        /* JADX INFO: renamed from: b */
        public static final float f128412b;

        /* JADX INFO: renamed from: c */
        public static final int f128413c;

        static {
            DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
            f128411a = displayMetrics;
            f128412b = displayMetrics.density;
            f128413c = displayMetrics.densityDpi;
        }
    }

    /* JADX INFO: renamed from: com.my.target.ka$b */
    /* JADX INFO: loaded from: classes5.dex */
    public static class b extends View.AccessibilityDelegate {

        /* JADX INFO: renamed from: a */
        public final String f128414a;

        public b(String str) {
            this.f128414a = str;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.setViewIdResourceName(this.f128414a);
        }
    }

    public C17881ka(Context context) {
        this.f128410a = context;
    }

    /* JADX INFO: renamed from: a */
    public static float m117153a() {
        return a.f128412b;
    }

    /* JADX INFO: renamed from: a */
    public static int m117154a(int i3) {
        float[] fArr = new float[3];
        Color.colorToHSV(i3, fArr);
        fArr[2] = fArr[2] * 0.7f;
        return Color.HSVToColor(fArr);
    }

    /* JADX INFO: renamed from: a */
    public static int m117155a(int i3, int i4, int i5) {
        if (i5 <= i3) {
            return i3;
        }
        return i5 > i4 ? i4 : i5;
    }

    /* JADX INFO: renamed from: a */
    public static int m117156a(int i3, Context context) {
        return (int) TypedValue.applyDimension(1, i3, context.getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: a */
    public static int m117157a(Activity activity) {
        int rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
        int i3 = activity.getResources().getConfiguration().orientation;
        if (1 == i3) {
            return (rotation == 1 || rotation == 2) ? 9 : 1;
        }
        if (2 == i3) {
            return (rotation == 2 || rotation == 3) ? 8 : 0;
        }
        AbstractC17864ja.m117087a("UiUtils: Unknown screen orientation. Defaulting to portrait");
        return 9;
    }

    /* JADX INFO: renamed from: a */
    public static int m117158a(int... iArr) {
        int iMax = 0;
        for (int i3 : iArr) {
            iMax = Math.max(i3, iMax);
        }
        return iMax;
    }

    /* JADX INFO: renamed from: a */
    public static DisplayMetrics m117159a(Context context) {
        Display display;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        DisplayManager displayManager = (DisplayManager) context.getSystemService(C14170v8.h.f104168d);
        if (displayManager == null || (display = displayManager.getDisplay(0)) == null) {
            return displayMetrics;
        }
        display.getRealMetrics(displayMetrics);
        return displayMetrics;
    }

    /* JADX INFO: renamed from: a */
    public static void m117160a(int i3, int i4, int i5, int i6, View... viewArr) {
        int i7 = i5 - i3;
        for (View view : viewArr) {
            if (view.getVisibility() != 8) {
                m117176c(view, ((i7 - view.getMeasuredHeight()) / 2) + i3, i4);
                if (view.getMeasuredWidth() > 0) {
                    i4 += view.getMeasuredWidth() + i6;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m117161a(View view, int i3, int i4) {
        ColorDrawable colorDrawable = new ColorDrawable(i3);
        ColorDrawable colorDrawable2 = new ColorDrawable(i4);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, colorDrawable2);
        int[] iArr = StateSet.WILD_CARD;
        stateListDrawable.addState(iArr, colorDrawable);
        view.setBackground(new RippleDrawable(new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, iArr}, new int[]{m117154a(i4), m117154a(i3)}), stateListDrawable, null));
    }

    /* JADX INFO: renamed from: a */
    public static void m117162a(View view, int i3, int i4, int i5) {
        if (view == null || view.getVisibility() == 8) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec(i3, i5), View.MeasureSpec.makeMeasureSpec(i4, i5));
    }

    /* JADX INFO: renamed from: a */
    public static void m117163a(View view, int i3, int i4, int i5, int i6) {
        if (view == null || view.getVisibility() == 8) {
            return;
        }
        int measuredWidth = i3 + (((i5 - i3) - view.getMeasuredWidth()) / 2);
        int measuredHeight = i4 + (((i6 - i4) - view.getMeasuredHeight()) / 2);
        view.layout(measuredWidth, measuredHeight, view.getMeasuredWidth() + measuredWidth, view.getMeasuredHeight() + measuredHeight);
    }

    /* JADX INFO: renamed from: a */
    public static void m117164a(View view, int i3, int i4, int i5, int i6, int i7) {
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{i3, i3});
        float f3 = i7;
        gradientDrawable.setCornerRadius(f3);
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{i4, i4});
        gradientDrawable2.setCornerRadius(f3);
        if (i5 != 0) {
            gradientDrawable.setStroke(i6, i5);
            gradientDrawable2.setStroke(i6, i5);
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, gradientDrawable2);
        int[] iArr = StateSet.WILD_CARD;
        stateListDrawable.addState(iArr, gradientDrawable);
        view.setBackground(new RippleDrawable(new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, iArr}, new int[]{m117154a(i4), m117154a(i3)}), stateListDrawable, null));
    }

    /* JADX INFO: renamed from: a */
    public static void m117165a(View view, String str) {
        view.setContentDescription(str);
        m117172b(view, str);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m117166a(Activity activity, View view) {
        while (view.isHardwareAccelerated() && (view.getLayerType() & 1) == 0) {
            if (!(view.getParent() instanceof View)) {
                Window window = activity.getWindow();
                return (window == null || (window.getAttributes().flags & 16777216) == 0) ? false : true;
            }
            view = (View) view.getParent();
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m117167a(View view) {
        Window window;
        for (View view2 = view; view2.isHardwareAccelerated() && (view2.getLayerType() & 1) == 0; view2 = (View) view2.getParent()) {
            if (!(view2.getParent() instanceof View)) {
                Context context = view.getContext();
                return ((context instanceof Activity) && (window = ((Activity) context).getWindow()) != null && (window.getAttributes().flags & 16777216) == 0) ? false : true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static int m117168b() {
        return a.f128413c;
    }

    /* JADX INFO: renamed from: b */
    public static Point m117169b(Context context) {
        Point point = new Point();
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            return point;
        }
        if (Build.VERSION.SDK_INT < 30) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            if (defaultDisplay == null) {
                return point;
            }
            defaultDisplay.getSize(point);
            return point;
        }
        WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
        Insets insetsIgnoringVisibility = currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars() | WindowInsets.Type.displayCutout());
        int i3 = insetsIgnoringVisibility.right + insetsIgnoringVisibility.left;
        int i4 = insetsIgnoringVisibility.top + insetsIgnoringVisibility.bottom;
        Rect bounds = currentWindowMetrics.getBounds();
        point.y = bounds.height() - i4;
        point.x = bounds.width() - i3;
        return point;
    }

    /* JADX INFO: renamed from: b */
    public static void m117170b(View view, int i3, int i4) {
        if (view.getVisibility() == 8) {
            return;
        }
        view.layout(i4 - view.getMeasuredWidth(), i3, i4, view.getMeasuredHeight() + i3);
    }

    /* JADX INFO: renamed from: b */
    public static void m117171b(View view, int i3, int i4, int i5) {
        m117164a(view, i3, i4, 0, 0, i5);
    }

    /* JADX INFO: renamed from: b */
    public static void m117172b(View view, String str) {
        view.setAccessibilityDelegate(new b(str));
    }

    /* JADX INFO: renamed from: c */
    public static int m117173c() {
        return View.generateViewId();
    }

    /* JADX INFO: renamed from: c */
    public static int m117174c(int i3) {
        return Math.round(i3 / (m117168b() / 160.0f));
    }

    /* JADX INFO: renamed from: c */
    public static int m117175c(Context context) {
        Configuration configuration;
        Resources resources = context.getResources();
        if (resources == null || (configuration = resources.getConfiguration()) == null) {
            return 0;
        }
        return configuration.orientation;
    }

    /* JADX INFO: renamed from: c */
    public static void m117176c(View view, int i3, int i4) {
        if (view == null || view.getVisibility() == 8) {
            return;
        }
        view.layout(i4, i3, view.getMeasuredWidth() + i4, view.getMeasuredHeight() + i3);
    }

    /* JADX INFO: renamed from: d */
    public static String m117177d(Context context) {
        int iM117175c = m117175c(context);
        if (iM117175c == 2) {
            return C14170v8.h.f104129C;
        }
        if (iM117175c == 1) {
            return C14170v8.h.f104131D;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static void m117178d(View view, int i3, int i4) {
        if (view.getVisibility() == 8) {
            return;
        }
        view.layout(i4 - view.getMeasuredWidth(), i3 - view.getMeasuredHeight(), i4, i3);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m117179d() {
        try {
            Class.forName(RecyclerView.class.getName());
            return true;
        } catch (Throwable unused) {
            AbstractC17864ja.m117087a("UiUtils: RecyclerView doesn't exist, add RecyclerView dependency to show cards");
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    public static C17881ka m117180e(Context context) {
        return new C17881ka(context);
    }

    /* JADX INFO: renamed from: e */
    public static void m117181e(View view, int i3, int i4) {
        if (view == null || view.getVisibility() == 8) {
            return;
        }
        view.layout(i4, i3 - view.getMeasuredHeight(), view.getMeasuredWidth() + i4, i3);
    }

    /* JADX INFO: renamed from: a */
    public int m117182a(float f3) {
        return (int) TypedValue.applyDimension(1, f3, this.f128410a.getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: b */
    public int m117183b(int i3) {
        return m117182a(i3);
    }

    /* JADX INFO: renamed from: d */
    public int m117184d(int i3) {
        return (int) TypedValue.applyDimension(2, i3, this.f128410a.getResources().getDisplayMetrics());
    }
}
