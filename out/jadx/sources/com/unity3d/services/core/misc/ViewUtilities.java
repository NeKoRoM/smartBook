package com.unity3d.services.core.misc;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.unity3d.services.core.log.DeviceLog;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes6.dex */
public class ViewUtilities {
    public static float dpFromPx(Context context, float f3) {
        return f3 / context.getResources().getDisplayMetrics().density;
    }

    public static float pxFromDp(Context context, float f3) {
        return f3 * context.getResources().getDisplayMetrics().density;
    }

    public static void removeViewFromParent(View view) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        if (view == null || view.getParent() == null) {
            return;
        }
        try {
            ((ViewGroup) view.getParent()).removeView(view);
        } catch (Exception e3) {
            DeviceLog.exception("Error while removing view from it's parent", e3);
        }
    }

    public static void setBackground(View view, Drawable drawable) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        try {
            View.class.getMethod("setBackground", Drawable.class).invoke(view, drawable);
        } catch (Exception e3) {
            DeviceLog.exception("Couldn't runsetBackground", e3);
        }
    }
}
