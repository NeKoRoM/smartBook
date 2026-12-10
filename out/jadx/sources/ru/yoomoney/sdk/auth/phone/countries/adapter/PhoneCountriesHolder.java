package ru.yoomoney.sdk.auth.phone.countries.adapter;

import android.content.Context;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.p464ui.ColorScheme;
import ru.yoomoney.sdk.auth.utils.PaddingItemDecoration;
import ru.yoomoney.sdk.gui.widgetV2.list.item_icon.ItemIconView;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/countries/adapter/PhoneCountriesHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lru/yoomoney/sdk/auth/utils/PaddingItemDecoration$Separated;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lru/yoomoney/sdk/gui/widgetV2/list/item_icon/ItemIconView;", "(Lru/yoomoney/sdk/gui/widgetV2/list/item_icon/ItemIconView;)V", "bind", "", "title", "", "isSelected", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PhoneCountriesHolder extends RecyclerView.ViewHolder implements PaddingItemDecoration.Separated {

    @NotNull
    private final ItemIconView view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhoneCountriesHolder(@NotNull ItemIconView view) {
        super(view);
        Intrinsics.m151744j(view, "view");
        this.view = view;
    }

    public final void bind(@NotNull String title, boolean isSelected) {
        Intrinsics.m151744j(title, "title");
        this.view.setTitle(title);
        ItemIconView itemIconView = this.view;
        itemIconView.setIcon(isSelected ? AppCompatResources.m875b(itemIconView.getContext(), C26106R.drawable.ic_apply_m) : null);
        ItemIconView itemIconView2 = this.view;
        ColorScheme colorScheme = ColorScheme.INSTANCE;
        Context context = itemIconView2.getContext();
        Intrinsics.m151743i(context, "view.context");
        itemIconView2.setRightIconTint(colorScheme.typeColorStateList(context));
    }
}
