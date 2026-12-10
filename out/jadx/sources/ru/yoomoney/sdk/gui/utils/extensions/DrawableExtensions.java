package ru.yoomoney.sdk.gui.utils.extensions;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import androidx.core.graphics.drawable.DrawableCompat;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Landroid/graphics/drawable/Drawable;", "", "color", "a", "(Landroid/graphics/drawable/Drawable;I)Landroid/graphics/drawable/Drawable;", "Landroid/content/res/ColorStateList;", "colorStateList", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/graphics/drawable/Drawable;Landroid/content/res/ColorStateList;)Landroid/graphics/drawable/Drawable;", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
@JvmName
public final class DrawableExtensions {
    /* JADX INFO: renamed from: a */
    public static final Drawable m166259a(Drawable drawable, int i3) {
        Intrinsics.m151744j(drawable, "<this>");
        Drawable wrapped = DrawableCompat.m27199r(drawable.mutate());
        DrawableCompat.m27195n(wrapped, i3);
        Intrinsics.m151743i(wrapped, "wrapped");
        return wrapped;
    }

    /* JADX INFO: renamed from: b */
    public static final Drawable m166260b(Drawable drawable, ColorStateList colorStateList) {
        Intrinsics.m151744j(drawable, "<this>");
        Drawable wrapped = DrawableCompat.m27199r(drawable.mutate());
        DrawableCompat.m27196o(wrapped, colorStateList);
        Intrinsics.m151743i(wrapped, "wrapped");
        return wrapped;
    }
}
