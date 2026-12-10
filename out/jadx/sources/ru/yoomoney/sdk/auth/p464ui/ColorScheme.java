package ru.yoomoney.sdk.auth.p464ui;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import androidx.annotation.ColorInt;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.gui.utils.extensions.GuiContextExtensions;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0015\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0017\u0010\u000f\u001a\u00020\u00102\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0002\u0010\u0015J\u000e\u0010\u0016\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0004\n\u0002\u0010\u0005R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0004\n\u0002\u0010\u0005R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0004\n\u0002\u0010\u0005¨\u0006\u0017"}, m150671d2 = {"Lru/yoomoney/sdk/auth/ui/ColorScheme;", "", "()V", "accentColor", "", "Ljava/lang/Integer;", "fadeTintColor", "ghostTintColor", "backgroundStateList", "Landroid/content/res/ColorStateList;", "context", "Landroid/content/Context;", "getAccentColor", "getFadeTintColor", "getGhostFadeColor", "setAccentColor", "", "(Ljava/lang/Integer;)V", "stateArray", "", "", "()[[I", "typeColorStateList", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ColorScheme {

    @NotNull
    public static final ColorScheme INSTANCE = new ColorScheme();

    @ColorInt
    @Nullable
    private static Integer accentColor;

    @ColorInt
    @Nullable
    private static Integer fadeTintColor;

    @ColorInt
    @Nullable
    private static Integer ghostTintColor;

    private ColorScheme() {
    }

    private final int[][] stateArray() {
        return new int[][]{new int[]{-16842910}, new int[]{R.attr.state_enabled}};
    }

    @NotNull
    public final ColorStateList backgroundStateList(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        int color = ContextCompat.getColor(context, C26106R.color.color_ghost);
        Integer num = accentColor;
        return new ColorStateList(stateArray(), new int[]{color, num != null ? num.intValue() : GuiContextExtensions.m166265e(context, C26106R.attr.colorTint)});
    }

    @ColorInt
    public final int getAccentColor(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        Integer num = accentColor;
        return num != null ? num.intValue() : GuiContextExtensions.m166265e(context, C26106R.attr.colorTint);
    }

    @ColorInt
    public final int getFadeTintColor(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        Integer num = fadeTintColor;
        return num != null ? num.intValue() : GuiContextExtensions.m166265e(context, C26106R.attr.colorFadeTint);
    }

    @ColorInt
    public final int getGhostFadeColor(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        Integer num = ghostTintColor;
        return num != null ? num.intValue() : GuiContextExtensions.m166265e(context, C26106R.attr.colorGhostTint);
    }

    public final void setAccentColor(@ColorInt @Nullable Integer accentColor2) {
        accentColor = accentColor2;
        fadeTintColor = accentColor2 != null ? Integer.valueOf(ColorUtilsKt.adjustSaturationAndBrightness(accentColor2.intValue(), 0.5f, 0.9f)) : null;
        ghostTintColor = accentColor2 != null ? Integer.valueOf(ColorUtils.m27088o(accentColor2.intValue(), 33)) : null;
    }

    @NotNull
    public final ColorStateList typeColorStateList(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        int color = ContextCompat.getColor(context, C26106R.color.color_type_ghost);
        Integer num = accentColor;
        return new ColorStateList(stateArray(), new int[]{color, num != null ? num.intValue() : GuiContextExtensions.m166265e(context, C26106R.attr.colorLink)});
    }
}
