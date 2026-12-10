package ru.yoomoney.sdk.auth.api.account.select.adapter;

import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.model.Account;
import ru.yoomoney.sdk.auth.utils.PaddingItemDecoration;
import ru.yoomoney.sdk.auth.view.ItemImageRoundIconServicesView;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/account/select/adapter/AccountHolder;", "Lru/yoomoney/sdk/auth/api/account/select/adapter/SelectAccountViewHolder;", "Lru/yoomoney/sdk/auth/api/account/select/adapter/AccountItem;", "Lru/yoomoney/sdk/auth/utils/PaddingItemDecoration$Separated;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lru/yoomoney/sdk/auth/view/ItemImageRoundIconServicesView;", "(Lru/yoomoney/sdk/auth/view/ItemImageRoundIconServicesView;)V", "bind", "", "item", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AccountHolder extends SelectAccountViewHolder<AccountItem> implements PaddingItemDecoration.Separated {

    @NotNull
    private final ItemImageRoundIconServicesView view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountHolder(@NotNull ItemImageRoundIconServicesView view) {
        super(view, null);
        Intrinsics.m151744j(view, "view");
        this.view = view;
    }

    @Override // ru.yoomoney.sdk.auth.api.account.select.adapter.SelectAccountViewHolder
    public void bind(@NotNull AccountItem item) {
        Intrinsics.m151744j(item, "item");
        Account account = item.getAccount();
        this.view.setTitle(account.getTitle());
        ItemImageRoundIconServicesView itemImageRoundIconServicesView = this.view;
        String logoUrl = account.getLogoUrl();
        if (logoUrl == null) {
            logoUrl = "";
        }
        itemImageRoundIconServicesView.setLeftImageUrl(logoUrl);
        this.view.setServices(account.getServices());
    }
}
