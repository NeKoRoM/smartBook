package com.google.android.material.motion;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.TypedValue;
import android.view.animation.AnimationUtils;
import androidx.core.graphics.PathParser;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.google.android.material.resources.MaterialAttributes;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: loaded from: classes13.dex */
public class MotionUtils {
    /* JADX INFO: renamed from: a */
    private static float m77118a(String[] strArr, int i3) {
        float f3 = Float.parseFloat(strArr[i3]);
        if (f3 >= 0.0f && f3 <= 1.0f) {
            return f3;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + f3);
    }

    /* JADX INFO: renamed from: b */
    private static String m77119b(String str, String str2) {
        return str.substring(str2.length() + 1, str.length() - 1);
    }

    /* JADX INFO: renamed from: c */
    private static TimeInterpolator m77120c(String str) {
        if (!m77122e(str, "cubic-bezier")) {
            if (m77122e(str, "path")) {
                return PathInterpolatorCompat.m28514b(PathParser.m27104e(m77119b(str, "path")));
            }
            throw new IllegalArgumentException("Invalid motion easing type: " + str);
        }
        String[] strArrSplit = m77119b(str, "cubic-bezier").split(StringUtils.COMMA);
        if (strArrSplit.length == 4) {
            return PathInterpolatorCompat.m28513a(m77118a(strArrSplit, 0), m77118a(strArrSplit, 1), m77118a(strArrSplit, 2), m77118a(strArrSplit, 3));
        }
        throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + strArrSplit.length);
    }

    /* JADX INFO: renamed from: d */
    private static boolean m77121d(String str) {
        return m77122e(str, "cubic-bezier") || m77122e(str, "path");
    }

    /* JADX INFO: renamed from: e */
    private static boolean m77122e(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append("(");
        return str.startsWith(sb.toString()) && str.endsWith(")");
    }

    /* JADX INFO: renamed from: f */
    public static int m77123f(Context context, int i3, int i4) {
        return MaterialAttributes.m77335c(context, i3, i4);
    }

    /* JADX INFO: renamed from: g */
    public static TimeInterpolator m77124g(Context context, int i3, TimeInterpolator timeInterpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i3, typedValue, true)) {
            return timeInterpolator;
        }
        if (typedValue.type != 3) {
            throw new IllegalArgumentException("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
        }
        String strValueOf = String.valueOf(typedValue.string);
        return m77121d(strValueOf) ? m77120c(strValueOf) : AnimationUtils.loadInterpolator(context, typedValue.resourceId);
    }
}
