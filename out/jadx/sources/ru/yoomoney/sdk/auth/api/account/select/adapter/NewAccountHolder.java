package ru.yoomoney.sdk.auth.api.account.select.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewGroupKt;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.p464ui.ColorScheme;
import ru.yoomoney.sdk.auth.utils.PaddingItemDecoration;
import ru.yoomoney.sdk.gui.utils.extensions.DrawableExtensions;
import ru.yoomoney.sdk.gui.widgetV2.list.item_detail.ItemImageRoundDetailView;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/account/select/adapter/NewAccountHolder;", "Lru/yoomoney/sdk/auth/api/account/select/adapter/SelectAccountViewHolder;", "Lru/yoomoney/sdk/auth/api/account/select/adapter/NewAccountItem;", "Lru/yoomoney/sdk/auth/utils/PaddingItemDecoration$Separated;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lru/yoomoney/sdk/gui/widgetV2/list/item_detail/ItemImageRoundDetailView;", "(Lru/yoomoney/sdk/gui/widgetV2/list/item_detail/ItemImageRoundDetailView;)V", "bind", "", "item", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class NewAccountHolder extends SelectAccountViewHolder<NewAccountItem> implements PaddingItemDecoration.Separated {

    @NotNull
    private final ItemImageRoundDetailView view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewAccountHolder(@NotNull ItemImageRoundDetailView view) {
        super(view, null);
        Intrinsics.m151744j(view, "view");
        this.view = view;
    }

    @Override // ru.yoomoney.sdk.auth.api.account.select.adapter.SelectAccountViewHolder
    public void bind(@NotNull NewAccountItem item) {
        Drawable drawableM166260b;
        Intrinsics.m151744j(item, "item");
        Context context = this.view.getContext();
        Drawable drawableM875b = AppCompatResources.m875b(context, C26106R.drawable.ic_round_mask);
        View viewFindViewById = this.view.findViewById(C26106R.id.left_image_container);
        Intrinsics.m151743i(viewFindViewById, "view.findViewById<ViewGr….id.left_image_container)");
        View view = (View) SequencesKt.m157818u(ViewGroupKt.m28099b((ViewGroup) viewFindViewById));
        if (drawableM875b != null) {
            ColorScheme colorScheme = ColorScheme.INSTANCE;
            Intrinsics.m151743i(context, "context");
            drawableM166260b = DrawableExtensions.m166260b(drawableM875b, colorScheme.backgroundStateList(context));
        } else {
            drawableM166260b = null;
        }
        view.setBackground(drawableM166260b);
        Drawable drawableM875b2 = AppCompatResources.m875b(context, C26106R.drawable.auth_ic_socialnetworks_l);
        this.view.setLeftImage(drawableM875b2 != null ? DrawableExtensions.m166259a(drawableM875b2, ContextCompat.getColor(context, C26106R.color.color_type_inverse)) : null);
        this.view.setTitle(context.getText(C26106R.string.auth_select_account_create_new_account));
    }
}
