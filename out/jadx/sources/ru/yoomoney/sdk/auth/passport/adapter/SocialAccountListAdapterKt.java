package ru.yoomoney.sdk.auth.passport.adapter;

import androidx.recyclerview.widget.DiffUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.passport.adapter.item.SocialAccountListItem;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002¨\u0006\u0003"}, m150671d2 = {"diffCallback", "ru/yoomoney/sdk/auth/passport/adapter/SocialAccountListAdapterKt$diffCallback$1", "Lru/yoomoney/sdk/auth/passport/adapter/SocialAccountListAdapterKt$diffCallback$1;", "auth_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class SocialAccountListAdapterKt {

    @NotNull
    private static final SocialAccountListAdapterKt$diffCallback$1 diffCallback = new DiffUtil.ItemCallback<SocialAccountListItem>() { // from class: ru.yoomoney.sdk.auth.passport.adapter.SocialAccountListAdapterKt$diffCallback$1
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(@NotNull SocialAccountListItem oldItem, @NotNull SocialAccountListItem newItem) {
            Intrinsics.m151744j(oldItem, "oldItem");
            Intrinsics.m151744j(newItem, "newItem");
            return Intrinsics.m151739e(oldItem, newItem);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(@NotNull SocialAccountListItem oldItem, @NotNull SocialAccountListItem newItem) {
            Intrinsics.m151744j(oldItem, "oldItem");
            Intrinsics.m151744j(newItem, "newItem");
            return oldItem.getOauthService() == newItem.getOauthService() && oldItem.getTitle() == newItem.getTitle();
        }
    };
}
