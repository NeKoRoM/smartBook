package ru.yoomoney.sdk.auth.passport.adapter;

import android.view.View;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.OauthServiceProvider;
import ru.yoomoney.sdk.auth.passport.adapter.item.SocialAccountListItem;
import ru.yoomoney.sdk.auth.utils.PaddingItemDecoration;
import ru.yoomoney.sdk.gui.widgetV2.list.item_tag.ItemImageTagView;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0002\u0010\nJ\u000e\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rR \u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/adapter/SocialAccountListViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lru/yoomoney/sdk/auth/utils/PaddingItemDecoration$Separated;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lru/yoomoney/sdk/gui/widgetV2/list/item_tag/ItemImageTagView;", "onItemClick", "Lkotlin/Function2;", "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;", "", "", "(Lru/yoomoney/sdk/gui/widgetV2/list/item_tag/ItemImageTagView;Lkotlin/jvm/functions/Function2;)V", "bind", "item", "Lru/yoomoney/sdk/auth/passport/adapter/item/SocialAccountListItem;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class SocialAccountListViewHolder extends RecyclerView.ViewHolder implements PaddingItemDecoration.Separated {

    @NotNull
    private final Function2<OauthServiceProvider, Boolean, Unit> onItemClick;

    @NotNull
    private final ItemImageTagView view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SocialAccountListViewHolder(@NotNull ItemImageTagView view, @NotNull Function2<? super OauthServiceProvider, ? super Boolean, Unit> onItemClick) {
        super(view);
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(onItemClick, "onItemClick");
        this.view = view;
        this.onItemClick = onItemClick;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bind$lambda-1$lambda-0, reason: not valid java name */
    public static final void m168805bind$lambda1$lambda0(SocialAccountListViewHolder this$0, SocialAccountListItem item, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(item, "$item");
        this$0.onItemClick.invoke(item.getOauthService(), Boolean.valueOf(item.getOauthServiceLinked()));
    }

    public final void bind(@NotNull final SocialAccountListItem item) {
        Intrinsics.m151744j(item, "item");
        ItemImageTagView itemImageTagView = this.view;
        itemImageTagView.setLeftImage(AppCompatResources.m875b(itemImageTagView.getContext(), item.getIcon()));
        itemImageTagView.setTitle(itemImageTagView.getResources().getString(item.getTitle()));
        itemImageTagView.setTag((CharSequence) itemImageTagView.getResources().getString(item.getTag()));
        itemImageTagView.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.passport.adapter.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SocialAccountListViewHolder.m168805bind$lambda1$lambda0(this.f189119b, item, view);
            }
        });
    }
}
