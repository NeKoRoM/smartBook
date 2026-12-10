package ru.yoomoney.sdk.auth.p464ui;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import androidx.core.content.ContextCompat;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.gui.widgetV2.list.ItemSwitchView;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0002J\b\u0010\u000e\u001a\u00020\rH\u0002R\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000b¨\u0006\u000f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/ui/ItemSecondarySwitchView;", "Lru/yoomoney/sdk/gui/widgetV2/list/ItemSwitchView;", "Lru/yoomoney/sdk/auth/ui/UiLIbItemSecondarySwitchView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "stateArray", "", "", "[[I", "initThumbColor", "", "initTrackColor", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ItemSecondarySwitchView extends ItemSwitchView {

    @NotNull
    private final int[][] stateArray;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public ItemSecondarySwitchView(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ItemSecondarySwitchView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, C26106R.attr.ym_ListItemSecondarySwitch_Style);
        Intrinsics.m151744j(context, "context");
        this.stateArray = new int[][]{new int[]{-16842910}, new int[]{R.attr.state_checked}, new int[0]};
        initThumbColor();
        initTrackColor();
    }

    public /* synthetic */ ItemSecondarySwitchView(Context context, AttributeSet attributeSet, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet);
    }

    private final void initThumbColor() {
        int color = ContextCompat.getColor(getContext(), C26106R.color.color_ghost);
        ColorScheme colorScheme = ColorScheme.INSTANCE;
        Context context = getContext();
        Intrinsics.m151743i(context, "context");
        setThumbTintList(new ColorStateList(this.stateArray, new int[]{color, colorScheme.getAccentColor(context), ContextCompat.getColor(getContext(), C26106R.color.color_type_inverse)}));
    }

    private final void initTrackColor() {
        int color = ContextCompat.getColor(getContext(), C26106R.color.color_type_ghost);
        ColorScheme colorScheme = ColorScheme.INSTANCE;
        Context context = getContext();
        Intrinsics.m151743i(context, "context");
        int ghostFadeColor = colorScheme.getGhostFadeColor(context);
        Context context2 = getContext();
        Intrinsics.m151743i(context2, "context");
        setTrackTintList(new ColorStateList(this.stateArray, new int[]{color, ghostFadeColor, colorScheme.getGhostFadeColor(context2)}));
    }
}
