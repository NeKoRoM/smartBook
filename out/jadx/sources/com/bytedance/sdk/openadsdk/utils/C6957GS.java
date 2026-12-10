package com.bytedance.sdk.openadsdk.utils;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Picture;
import android.graphics.Point;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.GS */
/* JADX INFO: loaded from: classes4.dex */
public class C6957GS {
    private static int AlY = -1;
    private static float DSW = -1.0f;
    private static final Object NjR = new Object();

    /* JADX INFO: renamed from: Sg */
    private static int f67516Sg = -1;
    private static float YFl = -1.0f;
    private static Boolean qsH = null;

    /* JADX INFO: renamed from: tN */
    private static float f67517tN = -1.0f;

    /* JADX INFO: renamed from: vc */
    private static WindowManager f67518vc = null;

    /* JADX INFO: renamed from: wN */
    private static int f67519wN = -1;

    public static int AlY(Context context) {
        YFl(context);
        return f67519wN;
    }

    public static int AlY(Context context, float f3) {
        YFl(context, true);
        float fM60096wN = m60096wN(context);
        if (fM60096wN <= 0.0f) {
            fM60096wN = 1.0f;
        }
        return (int) ((f3 / fM60096wN) + 0.5f);
    }

    public static boolean AlY(Activity activity) {
        if (Build.VERSION.SDK_INT < 28) {
            return false;
        }
        try {
            WindowInsets rootWindowInsets = activity.getWindow().getDecorView().getRootWindowInsets();
            return (rootWindowInsets != null ? rootWindowInsets.getDisplayCutout() : null) != null;
        } catch (Exception e3) {
            com.bytedance.sdk.component.utils.YoT.YFl("UIUtils", e3.getMessage());
            return false;
        }
    }

    public static boolean AlY(View view) {
        return view != null && view.getVisibility() == 0;
    }

    public static int DSW(Context context) {
        YFl(context);
        return f67516Sg;
    }

    public static void DSW(View view) {
        if (view == null) {
            return;
        }
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(view);
        }
    }

    /* JADX INFO: renamed from: EH */
    public static boolean m60076EH(Context context) {
        return context.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
    }

    /* JADX INFO: renamed from: GA */
    public static boolean m60077GA(Context context) {
        String str = Build.MODEL;
        return str.equals("IN2010") || str.equals("IN2020") || str.equals("KB2000") || str.startsWith("ONEPLUS");
    }

    public static int NjR(Context context) {
        return ((Integer) qsH(context).second).intValue();
    }

    /* JADX INFO: renamed from: Sg */
    public static int m60078Sg(Context context, float f3) {
        YFl(context);
        float fM60094vc = m60094vc(context);
        if (fM60094vc <= 0.0f) {
            fM60094vc = 1.0f;
        }
        return (int) ((f3 / fM60094vc) + 0.5f);
    }

    /* JADX INFO: renamed from: Sg */
    private static Bitmap m60079Sg(com.bytedance.sdk.component.NjR.AlY alY) {
        if (alY == null) {
            return null;
        }
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(alY.getWidth(), alY.getHeight(), Bitmap.Config.RGB_565);
            alY.draw(new Canvas(bitmapCreateBitmap));
            return bitmapCreateBitmap;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: Sg */
    private static ArrayList<Integer> m60080Sg(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int i3 = width * height;
            int[] iArr = new int[i3];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            ArrayList<Integer> arrayList = new ArrayList<>();
            for (int i4 = 0; i4 < i3; i4++) {
                int i5 = iArr[i4];
                arrayList.add(Integer.valueOf(Color.rgb((16711680 & i5) >> 16, (65280 & i5) >> 8, i5 & 255)));
            }
            return arrayList;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: Sg */
    public static void m60081Sg(Activity activity) {
        if (activity == null) {
            return;
        }
        try {
            activity.getWindow().getDecorView().setSystemUiVisibility(1792);
            activity.getWindow().clearFlags(1792);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: Sg */
    public static void m60082Sg(View view, final float f3) {
        if (view != null && f3 > 0.0f) {
            view.setOutlineProvider(new ViewOutlineProvider() { // from class: com.bytedance.sdk.openadsdk.utils.GS.5
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view2, Outline outline) {
                    if (outline == null) {
                        return;
                    }
                    outline.setRoundRect(0, 0, view2.getWidth(), view2.getHeight(), f3);
                }
            });
            view.setClipToOutline(true);
        }
    }

    /* JADX INFO: renamed from: Sg */
    private static boolean m60084Sg() {
        return YFl < 0.0f || f67516Sg < 0 || f67517tN < 0.0f || AlY < 0 || f67519wN < 0;
    }

    /* JADX INFO: renamed from: Sg */
    public static int[] m60085Sg(Context context) {
        if (context == null) {
            return null;
        }
        if (f67518vc == null) {
            f67518vc = (WindowManager) C6707lG.YFl().getSystemService("window");
        }
        int[] iArr = new int[2];
        WindowManager windowManager = f67518vc;
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            int i3 = displayMetrics.widthPixels;
            int i4 = displayMetrics.heightPixels;
            try {
                Point point = new Point();
                Display.class.getMethod("getRealSize", Point.class).invoke(defaultDisplay, point);
                i3 = point.x;
                i4 = point.y;
            } catch (Exception unused) {
            }
            iArr[0] = i3;
            iArr[1] = i4;
        }
        if (iArr[0] <= 0 || iArr[1] <= 0) {
            DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
            iArr[0] = displayMetrics2.widthPixels;
            iArr[1] = displayMetrics2.heightPixels;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: Sg */
    public static int[] m60086Sg(View view) {
        if (view == null) {
            return null;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return iArr;
    }

    public static float YFl() {
        float f3 = DSW;
        if (f3 > 0.0f) {
            return f3;
        }
        Resources resources = C6707lG.YFl().getResources();
        int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
        if (identifier <= 0) {
            return 0.0f;
        }
        float dimensionPixelSize = resources.getDimensionPixelSize(identifier);
        DSW = dimensionPixelSize;
        return dimensionPixelSize;
    }

    public static float YFl(Context context, float f3) {
        YFl(context);
        return f3 * m60094vc(context);
    }

    public static float YFl(Context context, float f3, boolean z2) {
        YFl(context);
        return (f3 * m60096wN(context)) + (z2 ? 0.5f : 0.0f);
    }

    public static int YFl(Bitmap bitmap) {
        try {
            ArrayList<Integer> arrayListM60080Sg = m60080Sg(bitmap);
            if (arrayListM60080Sg == null) {
                return -1;
            }
            HashMap map = new HashMap();
            for (Integer num : arrayListM60080Sg) {
                if (map.containsKey(num)) {
                    Integer numValueOf = Integer.valueOf(((Integer) map.get(num)).intValue() + 1);
                    map.remove(num);
                    map.put(num, numValueOf);
                } else {
                    map.put(num, 1);
                }
            }
            int iIntValue = 0;
            int i3 = 0;
            for (Map.Entry entry : map.entrySet()) {
                int iIntValue2 = ((Integer) entry.getValue()).intValue();
                if (i3 < iIntValue2) {
                    iIntValue = ((Integer) entry.getKey()).intValue();
                    i3 = iIntValue2;
                }
            }
            if (iIntValue == 0) {
                return -1;
            }
            return (int) ((i3 / ((bitmap.getWidth() * bitmap.getHeight()) * 1.0f)) * 100.0f);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static int YFl(String str, Activity activity) {
        if (!C6973bZ.m60165wN()) {
            return 0;
        }
        try {
            Class<?> clsLoadClass = activity.getClassLoader().loadClass("android.os.SystemProperties");
            return ((Integer) clsLoadClass.getMethod("getInt", String.class, Integer.TYPE).invoke(clsLoadClass, new String(str), 0)).intValue();
        } catch (ClassNotFoundException e3) {
            com.bytedance.sdk.component.utils.YoT.YFl("UIUtils", e3.getMessage());
            return 0;
        } catch (IllegalAccessException e4) {
            com.bytedance.sdk.component.utils.YoT.YFl("UIUtils", e4.getMessage());
            return 0;
        } catch (IllegalArgumentException e5) {
            com.bytedance.sdk.component.utils.YoT.YFl("UIUtils", e5.getMessage());
            return 0;
        } catch (NoSuchMethodException e6) {
            com.bytedance.sdk.component.utils.YoT.YFl("UIUtils", e6.getMessage());
            return 0;
        } catch (InvocationTargetException e7) {
            com.bytedance.sdk.component.utils.YoT.YFl("UIUtils", e7.getMessage());
            return 0;
        }
    }

    private static Bitmap YFl(WebView webView) {
        Bitmap bitmapCreateBitmap = null;
        try {
            Picture pictureCapturePicture = webView.capturePicture();
            bitmapCreateBitmap = Bitmap.createBitmap(pictureCapturePicture.getWidth(), pictureCapturePicture.getHeight(), Bitmap.Config.ARGB_8888);
            pictureCapturePicture.draw(new Canvas(bitmapCreateBitmap));
            return bitmapCreateBitmap;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("UIUtils", th.getMessage());
            return bitmapCreateBitmap;
        }
    }

    public static Bitmap YFl(com.bytedance.sdk.component.NjR.AlY alY) {
        if (Build.VERSION.SDK_INT < 24) {
            return null;
        }
        WebView webView = alY.getWebView();
        int layerType = webView.getLayerType();
        webView.setLayerType(1, null);
        Bitmap bitmapM60079Sg = m60079Sg(alY);
        if (bitmapM60079Sg == null) {
            bitmapM60079Sg = YFl(webView);
        }
        webView.setLayerType(layerType, null);
        if (bitmapM60079Sg == null) {
            return null;
        }
        return com.bytedance.sdk.component.utils.AlY.YFl(bitmapM60079Sg, bitmapM60079Sg.getWidth() / 6, bitmapM60079Sg.getHeight() / 6);
    }

    public static void YFl(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        try {
            activity.getWindow().getDecorView().setSystemUiVisibility(3846);
            activity.getWindow().addFlags(1792);
        } catch (Exception e3) {
            com.bytedance.sdk.component.utils.YoT.YFl("UIUtils", e3.getMessage());
        }
    }

    public static void YFl(Context context) {
        YFl(context, false);
    }

    public static void YFl(Context context, boolean z2) {
        Context contextYFl = context == null ? C6707lG.YFl() : context;
        if (contextYFl == null) {
            return;
        }
        f67518vc = (WindowManager) contextYFl.getSystemService("window");
        if (m60084Sg() || z2) {
            DisplayMetrics displayMetrics = contextYFl.getResources().getDisplayMetrics();
            YFl = displayMetrics.density;
            f67516Sg = displayMetrics.densityDpi;
            f67517tN = displayMetrics.scaledDensity;
            AlY = displayMetrics.widthPixels;
            f67519wN = displayMetrics.heightPixels;
        }
        if (context == null || context.getResources() == null || context.getResources().getConfiguration() == null) {
            return;
        }
        if (context.getResources().getConfiguration().orientation == 1) {
            int i3 = AlY;
            int i4 = f67519wN;
            if (i3 > i4) {
                AlY = i4;
                f67519wN = i3;
                return;
            }
            return;
        }
        int i5 = AlY;
        int i6 = f67519wN;
        if (i5 < i6) {
            AlY = i6;
            f67519wN = i5;
        }
    }

    public static void YFl(View view, float f3) {
        if (view == null) {
            return;
        }
        view.setAlpha(f3);
    }

    public static void YFl(View view, int i3) {
        if (view == null || view.getVisibility() == i3 || !YFl(i3)) {
            return;
        }
        view.setVisibility(i3);
    }

    public static void YFl(View view, int i3, int i4, int i5, int i6) {
        ViewGroup.LayoutParams layoutParams;
        if (view == null || (layoutParams = view.getLayoutParams()) == null || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        YFl(view, (ViewGroup.MarginLayoutParams) layoutParams, i3, i4, i5, i6);
    }

    public static void YFl(View view, View.OnClickListener onClickListener, String str) {
        if (view != null) {
            view.setOnClickListener(onClickListener);
            return;
        }
        com.bytedance.sdk.component.utils.YoT.YFl("OnclickListener ", str + " is null , can not set OnClickListener !!!");
    }

    public static void YFl(View view, View.OnTouchListener onTouchListener, String str) {
        if (view != null) {
            view.setOnTouchListener(onTouchListener);
            return;
        }
        com.bytedance.sdk.component.utils.YoT.YFl("OnTouchListener ", str + " is null , can not set OnTouchListener !!!");
    }

    private static void YFl(View view, ViewGroup.MarginLayoutParams marginLayoutParams, int i3, int i4, int i5, int i6) {
        if (view == null || marginLayoutParams == null) {
            return;
        }
        if (marginLayoutParams.leftMargin == i3 && marginLayoutParams.topMargin == i4 && marginLayoutParams.rightMargin == i5 && marginLayoutParams.bottomMargin == i6) {
            return;
        }
        if (i3 != -3) {
            marginLayoutParams.leftMargin = i3;
        }
        if (i4 != -3) {
            marginLayoutParams.topMargin = i4;
        }
        if (i5 != -3) {
            marginLayoutParams.rightMargin = i5;
        }
        if (i6 != -3) {
            marginLayoutParams.bottomMargin = i6;
        }
        view.setLayoutParams(marginLayoutParams);
    }

    public static void YFl(TextView textView, com.bytedance.sdk.openadsdk.core.widget.rkt rktVar, double d3, int i3) {
        if (d3 == -1.0d) {
            if (textView != null) {
                textView.setVisibility(8);
            }
            rktVar.setVisibility(8);
        } else {
            if (textView != null) {
                textView.setText(String.format(Locale.getDefault(), "%.1f", Double.valueOf(d3)));
            }
            YFl(rktVar, d3, i3);
        }
    }

    public static void YFl(TextView textView, com.bytedance.sdk.openadsdk.core.widget.rkt rktVar, com.bytedance.sdk.openadsdk.core.model.Wwa wwa) {
        YFl(textView, rktVar, wwa, 14);
    }

    public static void YFl(TextView textView, com.bytedance.sdk.openadsdk.core.widget.rkt rktVar, com.bytedance.sdk.openadsdk.core.model.Wwa wwa, int i3) {
        YFl(textView, rktVar, (wwa == null || wwa.mo59314in() == null) ? -1.0d : wwa.mo59314in().AlY(), i3);
    }

    public static void YFl(TextView textView, CharSequence charSequence) {
        if (textView == null || TextUtils.isEmpty(charSequence)) {
            return;
        }
        textView.setText(charSequence);
    }

    public static void YFl(final com.bytedance.sdk.openadsdk.core.model.Wwa wwa, final String str, final String str2, final Bitmap bitmap, final String str3, final long j3) {
        C6979mn.m60175Sg(new com.bytedance.sdk.component.qsH.qsH("startCheckPlayableStatusPercentage") { // from class: com.bytedance.sdk.openadsdk.utils.GS.3
            @Override // java.lang.Runnable
            public void run() {
                C6957GS.m60091tN(wwa, str, str2, bitmap, str3, j3);
            }
        }, 10);
    }

    public static void YFl(com.bytedance.sdk.openadsdk.core.widget.rkt rktVar, double d3, int i3) {
        if (d3 < 0.0d) {
            rktVar.setVisibility(8);
        } else {
            rktVar.setVisibility(0);
            rktVar.YFl(d3, i3);
        }
    }

    private static boolean YFl(int i3) {
        return i3 == 0 || i3 == 8 || i3 == 4;
    }

    @Nullable
    public static int[] YFl(View view) {
        if (view == null || view.getVisibility() != 0) {
            return null;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return iArr;
    }

    public static boolean YoT(Context context) {
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass("android.util.FtFeature");
            return ((Boolean) clsLoadClass.getMethod("isFeatureSupport", Integer.TYPE).invoke(clsLoadClass, 32)).booleanValue();
        } catch (ClassNotFoundException | NoSuchMethodException | Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: eT */
    public static boolean m60087eT(Context context) {
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            return ((Boolean) clsLoadClass.getMethod("hasNotchInScreen", null).invoke(clsLoadClass, null)).booleanValue();
        } catch (ClassNotFoundException | NoSuchMethodException | Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: nc */
    public static int m60088nc(Context context) {
        return ((Integer) qsH(context).first).intValue();
    }

    public static boolean pDU(Context context) {
        try {
            Resources resources = context.getResources();
            int identifier = resources.getIdentifier("config_mainBuiltInDisplayCutout", "string", "android");
            String string = identifier > 0 ? resources.getString(identifier) : null;
            return (string == null || TextUtils.isEmpty(string)) ? false : true;
        } catch (Exception unused) {
        }
    }

    public static Pair<Integer, Integer> qsH(Context context) {
        if (context == null) {
            context = C6707lG.YFl();
        }
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        return new Pair<>(Integer.valueOf(point.x), Integer.valueOf(point.y));
    }

    /* JADX INFO: renamed from: tN */
    public static int m60089tN(Context context) {
        YFl(context);
        return AlY;
    }

    /* JADX INFO: renamed from: tN */
    public static int m60090tN(Context context, float f3) {
        return Float.valueOf(YFl(context, f3, true)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tN */
    public static void m60091tN(final com.bytedance.sdk.openadsdk.core.model.Wwa wwa, String str, String str2, final Bitmap bitmap, final String str3, final long j3) {
        if (bitmap != null) {
            try {
                if (bitmap.getWidth() > 0 && bitmap.getHeight() > 0 && !bitmap.isRecycled()) {
                    C6247tN.YFl(System.currentTimeMillis(), wwa, str, str2, new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.utils.GS.4
                        @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
                        public JSONObject YFl() {
                            try {
                                int iYFl = C6957GS.YFl(bitmap);
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("url", str3);
                                long j4 = j3;
                                if (j4 != -1) {
                                    jSONObject.put("page_id", j4);
                                }
                                jSONObject.put("render_type", "h5");
                                jSONObject.put("render_type_2", 0);
                                jSONObject.put("is_blank", iYFl == 100 ? 1 : 0);
                                jSONObject.put("is_playable", C6711Ne.m59213Sg(wwa) ? 1 : 0);
                                jSONObject.put("usecache", com.bytedance.sdk.openadsdk.core.p161GA.p163tN.YFl.YFl().YFl(wwa) ? 1 : 0);
                                JSONObject jSONObject2 = new JSONObject();
                                try {
                                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                                    return jSONObject2;
                                } catch (JSONException unused) {
                                    return jSONObject2;
                                }
                            } catch (JSONException unused2) {
                                return null;
                            }
                        }
                    });
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.YoT.YFl("UIUtils", "(Developers can ignore this detection exception)checkWebViewIsTransparent->throwable ex>>>".concat(String.valueOf(th)));
            }
        }
    }

    /* JADX INFO: renamed from: tN */
    public static boolean m60092tN(Activity activity) {
        if (qsH == null) {
            synchronized (NjR) {
                try {
                    if (qsH == null) {
                        boolean z2 = true;
                        if (!AlY(activity) && YFl("ro.miui.notch", activity) != 1 && !m60087eT(activity) && !m60076EH(activity) && !YoT(activity) && !m60077GA(activity) && !pDU(activity)) {
                            z2 = false;
                        }
                        qsH = Boolean.valueOf(z2);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return qsH.booleanValue();
    }

    @Nullable
    /* JADX INFO: renamed from: tN */
    public static int[] m60093tN(View view) {
        if (view != null) {
            return new int[]{view.getWidth(), view.getHeight()};
        }
        return null;
    }

    /* JADX INFO: renamed from: vc */
    public static float m60094vc(Context context) {
        YFl(context);
        return f67517tN;
    }

    /* JADX INFO: renamed from: vc */
    public static void m60095vc(View view) {
        if (view == null) {
            return;
        }
        YFl(view, 0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.utils.GS.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationEnd(animator);
            }
        });
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.start();
    }

    /* JADX INFO: renamed from: wN */
    public static float m60096wN(Context context) {
        YFl(context, true);
        return YFl;
    }

    /* JADX INFO: renamed from: wN */
    public static void m60097wN(View view) {
        if (view == null) {
            return;
        }
        final WeakReference weakReference = new WeakReference(view);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.utils.GS.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                View view2 = (View) weakReference.get();
                if (view2 != null) {
                    C6957GS.YFl(view2, 8);
                    view2.setAlpha(1.0f);
                }
            }
        });
        objectAnimatorOfFloat.setDuration(800L);
        objectAnimatorOfFloat.start();
    }
}
