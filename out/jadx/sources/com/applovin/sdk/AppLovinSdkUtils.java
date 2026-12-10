package com.applovin.sdk;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.TypedValue;
import android.widget.ImageView;
import androidx.annotation.Dimension;
import androidx.annotation.Nullable;
import com.applovin.impl.AbstractC5325yp;
import com.applovin.impl.AbstractC5340z3;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.ImageViewUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class AppLovinSdkUtils {

    /* JADX INFO: renamed from: a */
    private static final Handler f61089a = new Handler(Looper.getMainLooper());

    /* JADX INFO: loaded from: classes10.dex */
    public static final class Size {
        public static final Size ZERO = new Size(0, 0);

        /* JADX INFO: renamed from: a */
        private int f61090a;

        /* JADX INFO: renamed from: b */
        private int f61091b;

        public Size(int i3, int i4) {
            this.f61090a = i3;
            this.f61091b = i4;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Size)) {
                return false;
            }
            Size size = (Size) obj;
            return this.f61090a == size.getWidth() && this.f61091b == size.getHeight();
        }

        public int getHeight() {
            return this.f61091b;
        }

        public int getWidth() {
            return this.f61090a;
        }

        public int hashCode() {
            int i3 = this.f61091b;
            int i4 = this.f61090a;
            return i3 ^ ((i4 >>> 16) | (i4 << 16));
        }

        public String toString() {
            return this.f61090a + "x" + this.f61091b;
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m54603a(String str, String str2) {
        return StringUtils.startsWithAtLeastOnePrefix(str, CollectionUtils.explode(str2));
    }

    @Dimension
    public static int dpToPx(Context context, @Dimension int i3) {
        return (int) TypedValue.applyDimension(1, i3, context.getResources().getDisplayMetrics());
    }

    public static int getOrientation(Context context) {
        Resources resources;
        Configuration configuration;
        if (context == null || (resources = context.getResources()) == null || (configuration = resources.getConfiguration()) == null) {
            return 0;
        }
        return configuration.orientation;
    }

    public static boolean isEmulator() {
        return m54603a(Build.DEVICE, "goldfish,vbox") || m54603a(Build.HARDWARE, "ranchu,generic,vbox") || m54603a(Build.MANUFACTURER, "Genymotion") || m54603a(Build.MODEL, "Android SDK built for x86");
    }

    public static boolean isFireOS(Context context) {
        return "amazon".equalsIgnoreCase(Build.MANUFACTURER) || isFireTv(context);
    }

    public static boolean isFireTv(Context context) {
        return context.getPackageManager().hasSystemFeature("amazon.hardware.fire_tv");
    }

    public static boolean isInclusiveVersion(String str, @Nullable String str2, @Nullable String str3) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        int iM54275f = AbstractC5325yp.m54275f(str);
        if (str2 == null || iM54275f >= AbstractC5325yp.m54275f(str2)) {
            return str3 == null || iM54275f <= AbstractC5325yp.m54275f(str3);
        }
        return false;
    }

    public static boolean isSdkVersionGreaterThanOrEqualTo(String str) {
        return AppLovinSdk.VERSION_CODE >= AbstractC5325yp.m54275f(str);
    }

    public static boolean isTablet(Context context) {
        Point pointM54346b = AbstractC5340z3.m54346b(context);
        return Math.min(pointM54346b.x, pointM54346b.y) >= dpToPx(context, 600);
    }

    public static boolean isTv(Context context) {
        if (isFireTv(context)) {
            return true;
        }
        PackageManager packageManager = context.getPackageManager();
        return AbstractC5340z3.m54352f() ? packageManager.hasSystemFeature("android.software.leanback") : packageManager.hasSystemFeature("android.hardware.type.television");
    }

    public static boolean isValidString(String str) {
        return !TextUtils.isEmpty(str);
    }

    @Dimension
    public static int pxToDp(Context context, @Dimension int i3) {
        return (int) Math.ceil(i3 / context.getResources().getDisplayMetrics().density);
    }

    public static void runOnUiThread(Runnable runnable) {
        runOnUiThread(false, runnable);
    }

    public static void runOnUiThread(boolean z2, Runnable runnable) {
        if (z2 || !AbstractC5325yp.m54279h()) {
            f61089a.post(runnable);
        } else {
            runnable.run();
        }
    }

    public static void runOnUiThreadDelayed(Runnable runnable, long j3) {
        runOnUiThreadDelayed(runnable, j3, f61089a);
    }

    public static void runOnUiThreadDelayed(Runnable runnable, long j3, Handler handler) {
        if (j3 > 0) {
            handler.postDelayed(runnable, j3);
        } else if (AbstractC5325yp.m54279h()) {
            runnable.run();
        } else {
            handler.post(runnable);
        }
    }

    public static void setImageUrl(String str, ImageView imageView, AppLovinSdk appLovinSdk) {
        ImageViewUtils.setImageUri(imageView, Uri.parse(str), appLovinSdk.m54599a());
    }

    public static Map<String, String> toMap(JSONObject jSONObject) throws JSONException {
        return JsonUtils.toStringMap(jSONObject);
    }
}
