package ru.yoomoney.sdk.kassa.payments.p472ui;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.gui.utils.extensions.GuiContextExtensions;
import ru.yoomoney.sdk.kassa.payments.R;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001a\f\u0010\u0006\u001a\u00020\u0007*\u00020\u0002H\u0000\u001a\f\u0010\b\u001a\u00020\u0007*\u00020\u0002H\u0000\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0005¨\u0006\t"}, m150671d2 = {"isTablet", "", "Landroid/content/Context;", "(Landroid/content/Context;)Z", "Landroidx/fragment/app/Fragment;", "(Landroidx/fragment/app/Fragment;)Z", "getScreenHeight", "", "getScreenWidth", "library_metricaRealRelease"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ContextExtensionsKt {
    public static final int getScreenHeight(@NotNull Context context) {
        Intrinsics.m151744j(context, "<this>");
        return GuiContextExtensions.m166263c(context).heightPixels - GuiContextExtensions.m166264d(context);
    }

    public static final int getScreenWidth(@NotNull Context context) {
        Intrinsics.m151744j(context, "<this>");
        return GuiContextExtensions.m166263c(context).widthPixels;
    }

    public static final boolean isTablet(@NotNull Context context) {
        Intrinsics.m151744j(context, "<this>");
        return context.getResources().getBoolean(R.bool.f191128a);
    }

    public static final boolean isTablet(@NotNull Fragment fragment) {
        Intrinsics.m151744j(fragment, "<this>");
        FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
        Intrinsics.m151743i(fragmentActivityRequireActivity, "requireActivity()");
        return isTablet(fragmentActivityRequireActivity);
    }
}
