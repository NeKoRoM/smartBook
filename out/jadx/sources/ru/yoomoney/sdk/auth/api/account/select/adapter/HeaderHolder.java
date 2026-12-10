package ru.yoomoney.sdk.auth.api.account.select.adapter;

import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.gui.widget.headline.HeadlinePrimaryLargeView;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/account/select/adapter/HeaderHolder;", "Lru/yoomoney/sdk/auth/api/account/select/adapter/SelectAccountViewHolder;", "Lru/yoomoney/sdk/auth/api/account/select/adapter/HeaderItem;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lru/yoomoney/sdk/gui/widget/headline/HeadlinePrimaryLargeView;", "(Lru/yoomoney/sdk/gui/widget/headline/HeadlinePrimaryLargeView;)V", "bind", "", "item", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class HeaderHolder extends SelectAccountViewHolder<HeaderItem> {

    @NotNull
    private final HeadlinePrimaryLargeView view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderHolder(@NotNull HeadlinePrimaryLargeView view) {
        super(view, null);
        Intrinsics.m151744j(view, "view");
        this.view = view;
    }

    @Override // ru.yoomoney.sdk.auth.api.account.select.adapter.SelectAccountViewHolder
    public void bind(@NotNull HeaderItem item) {
        Intrinsics.m151744j(item, "item");
        this.view.setText(item.getTitle());
    }
}
