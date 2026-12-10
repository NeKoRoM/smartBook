package ru.yoomoney.sdk.gui.utils.extensions;

import android.content.Context;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0019\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\t\u001a\u00020\b*\u00020\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\f\u001a\u00020\u0001*\u00020\u00002\b\b\u0001\u0010\u000b\u001a\u00020\u0001¢\u0006\u0004\b\f\u0010\u0004\u001a\u0011\u0010\r\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"Landroid/content/Context;", "", "dp", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;I)I", "", "a", "(Landroid/content/Context;F)F", "Landroid/util/DisplayMetrics;", "c", "(Landroid/content/Context;)Landroid/util/DisplayMetrics;", "attributeId", "e", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/content/Context;)I", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
@JvmName
public final class GuiContextExtensions {
    /* JADX INFO: renamed from: a */
    public static final float m166261a(Context context, float f3) {
        Intrinsics.m151744j(context, "<this>");
        return DisplayMetricsExtensionsKt.m166257a(m166263c(context), f3);
    }

    /* JADX INFO: renamed from: b */
    public static final int m166262b(Context context, int i3) {
        Intrinsics.m151744j(context, "<this>");
        return DisplayMetricsExtensionsKt.m166258b(m166263c(context), i3);
    }

    /* JADX INFO: renamed from: c */
    public static final DisplayMetrics m166263c(Context context) {
        Intrinsics.m151744j(context, "<this>");
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        Intrinsics.m151743i(displayMetrics, "resources.displayMetrics");
        return displayMetrics;
    }

    /* JADX INFO: renamed from: d */
    public static final int m166264d(Context context) {
        Intrinsics.m151744j(context, "<this>");
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public static final int m166265e(Context context, int i3) {
        Intrinsics.m151744j(context, "<this>");
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i3, typedValue, true);
        return typedValue.data;
    }
}
