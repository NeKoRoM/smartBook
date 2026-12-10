package ru.yoomoney.sdk.gui.utils.extensions;

import android.util.DisplayMetrics;
import android.util.TypedValue;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Landroid/util/DisplayMetrics;", "", "dp", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/util/DisplayMetrics;I)I", "", "a", "(Landroid/util/DisplayMetrics;F)F", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class DisplayMetricsExtensionsKt {
    /* JADX INFO: renamed from: a */
    public static final float m166257a(DisplayMetrics displayMetrics, float f3) {
        Intrinsics.m151744j(displayMetrics, "<this>");
        return TypedValue.applyDimension(1, f3, displayMetrics);
    }

    /* JADX INFO: renamed from: b */
    public static final int m166258b(DisplayMetrics displayMetrics, int i3) {
        Intrinsics.m151744j(displayMetrics, "<this>");
        return Math.round(m166257a(displayMetrics, i3));
    }
}
