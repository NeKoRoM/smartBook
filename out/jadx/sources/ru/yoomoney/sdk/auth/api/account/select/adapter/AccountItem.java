package ru.yoomoney.sdk.auth.api.account.select.adapter;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.model.Account;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/account/select/adapter/AccountItem;", "Lru/yoomoney/sdk/auth/api/account/select/adapter/SelectAccountItem;", "account", "Lru/yoomoney/sdk/auth/api/model/Account;", "(Lru/yoomoney/sdk/auth/api/model/Account;)V", "getAccount", "()Lru/yoomoney/sdk/auth/api/model/Account;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class AccountItem extends SelectAccountItem {

    @NotNull
    private final Account account;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountItem(@NotNull Account account) {
        super(null);
        Intrinsics.m151744j(account, "account");
        this.account = account;
    }

    public static /* synthetic */ AccountItem copy$default(AccountItem accountItem, Account account, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            account = accountItem.account;
        }
        return accountItem.copy(account);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Account getAccount() {
        return this.account;
    }

    @NotNull
    public final AccountItem copy(@NotNull Account account) {
        Intrinsics.m151744j(account, "account");
        return new AccountItem(account);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AccountItem) && Intrinsics.m151739e(this.account, ((AccountItem) other).account);
    }

    @NotNull
    public final Account getAccount() {
        return this.account;
    }

    public int hashCode() {
        return this.account.hashCode();
    }

    @NotNull
    public String toString() {
        return "AccountItem(account=" + this.account + ")";
    }
}
