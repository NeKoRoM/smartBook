package com.bytedance.adsdk.ugeno.DSW;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes10.dex */
public class qsH {

    /* JADX INFO: renamed from: Sg */
    private static final Object f63447Sg = new Object();
    public static Handler YFl = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: tN */
    private static TypedValue f63448tN;

    /* JADX INFO: renamed from: Sg */
    public static int m56481Sg(Context context, float f3) {
        float f4 = context.getResources().getDisplayMetrics().density;
        if (f4 <= 0.0f) {
            f4 = 1.0f;
        }
        return (int) ((f3 / f4) + 0.5f);
    }

    public static float YFl(Context context, float f3) {
        return (f3 * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    public static float YFl(Context context, String str) {
        float f3;
        float f4 = context.getResources().getDisplayMetrics().density;
        try {
            f3 = Float.parseFloat(str);
        } catch (NumberFormatException unused) {
            f3 = 0.0f;
        }
        return (f3 * f4) + 0.5f;
    }

    public static Bitmap YFl(Context context, Bitmap bitmap, int i3) {
        try {
            if (Build.VERSION.SDK_INT < 26) {
                return null;
            }
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, Math.round(bitmap.getWidth() * 0.2f), Math.round(bitmap.getHeight() * 0.2f), false);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateScaledBitmap);
            RenderScript renderScriptCreate = RenderScript.create(context);
            if (renderScriptCreate == null) {
                return null;
            }
            ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
            Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateScaledBitmap);
            Allocation allocationCreateFromBitmap2 = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateBitmap);
            scriptIntrinsicBlurCreate.setRadius(i3);
            scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
            scriptIntrinsicBlurCreate.forEach(allocationCreateFromBitmap2);
            allocationCreateFromBitmap2.copyTo(bitmapCreateBitmap);
            return bitmapCreateBitmap;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Drawable YFl(Context context, int i3) {
        return context.getDrawable(i3);
    }

    public static void YFl(Runnable runnable) {
        if (YFl()) {
            runnable.run();
        } else {
            YFl.post(runnable);
        }
    }

    public static boolean YFl() {
        return Looper.getMainLooper() == Looper.myLooper();
    }
}
