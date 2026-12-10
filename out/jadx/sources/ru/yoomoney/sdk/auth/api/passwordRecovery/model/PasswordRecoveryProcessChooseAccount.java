package ru.yoomoney.sdk.auth.api.passwordRecovery.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.threeten.p424bp.OffsetDateTime;
import ru.yoomoney.sdk.auth.api.model.Account;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J7\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00078\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00058\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0002\u001a\u00020\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/passwordRecovery/model/PasswordRecoveryProcessChooseAccount;", "Lru/yoomoney/sdk/auth/api/passwordRecovery/model/PasswordRecoveryProcess;", "id", "", "expireAt", "Lorg/threeten/bp/OffsetDateTime;", "addToBackStack", "", "accounts", "", "Lru/yoomoney/sdk/auth/api/model/Account;", "(Ljava/lang/String;Lorg/threeten/bp/OffsetDateTime;ZLjava/util/List;)V", "getAccounts", "()Ljava/util/List;", "getAddToBackStack", "()Z", "getExpireAt", "()Lorg/threeten/bp/OffsetDateTime;", "getId", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class PasswordRecoveryProcessChooseAccount extends PasswordRecoveryProcess {

    @SerializedName("accounts")
    @NotNull
    private final List<Account> accounts;

    @SerializedName("addToBackStack")
    private final boolean addToBackStack;

    @SerializedName("expireAt")
    @NotNull
    private final OffsetDateTime expireAt;

    @SerializedName("id")
    @NotNull
    private final String id;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PasswordRecoveryProcessChooseAccount(@NotNull String id, @NotNull OffsetDateTime expireAt, boolean z2, @NotNull List<Account> accounts) {
        super(null);
        Intrinsics.m151744j(id, "id");
        Intrinsics.m151744j(expireAt, "expireAt");
        Intrinsics.m151744j(accounts, "accounts");
        this.id = id;
        this.expireAt = expireAt;
        this.addToBackStack = z2;
        this.accounts = accounts;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PasswordRecoveryProcessChooseAccount copy$default(PasswordRecoveryProcessChooseAccount passwordRecoveryProcessChooseAccount, String str, OffsetDateTime offsetDateTime, boolean z2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = passwordRecoveryProcessChooseAccount.getId();
        }
        if ((i3 & 2) != 0) {
            offsetDateTime = passwordRecoveryProcessChooseAccount.getExpireAt();
        }
        if ((i3 & 4) != 0) {
            z2 = passwordRecoveryProcessChooseAccount.getAddToBackStack();
        }
        if ((i3 & 8) != 0) {
            list = passwordRecoveryProcessChooseAccount.accounts;
        }
        return passwordRecoveryProcessChooseAccount.copy(str, offsetDateTime, z2, list);
    }

    @NotNull
    public final String component1() {
        return getId();
    }

    @NotNull
    public final OffsetDateTime component2() {
        return getExpireAt();
    }

    public final boolean component3() {
        return getAddToBackStack();
    }

    @NotNull
    public final List<Account> component4() {
        return this.accounts;
    }

    @NotNull
    public final PasswordRecoveryProcessChooseAccount copy(@NotNull String id, @NotNull OffsetDateTime expireAt, boolean addToBackStack, @NotNull List<Account> accounts) {
        Intrinsics.m151744j(id, "id");
        Intrinsics.m151744j(expireAt, "expireAt");
        Intrinsics.m151744j(accounts, "accounts");
        return new PasswordRecoveryProcessChooseAccount(id, expireAt, addToBackStack, accounts);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PasswordRecoveryProcessChooseAccount)) {
            return false;
        }
        PasswordRecoveryProcessChooseAccount passwordRecoveryProcessChooseAccount = (PasswordRecoveryProcessChooseAccount) other;
        return Intrinsics.m151739e(getId(), passwordRecoveryProcessChooseAccount.getId()) && Intrinsics.m151739e(getExpireAt(), passwordRecoveryProcessChooseAccount.getExpireAt()) && getAddToBackStack() == passwordRecoveryProcessChooseAccount.getAddToBackStack() && Intrinsics.m151739e(this.accounts, passwordRecoveryProcessChooseAccount.accounts);
    }

    @NotNull
    public final List<Account> getAccounts() {
        return this.accounts;
    }

    @Override // ru.yoomoney.sdk.auth.api.Process
    public boolean getAddToBackStack() {
        return this.addToBackStack;
    }

    @Override // ru.yoomoney.sdk.auth.api.Process
    @NotNull
    public OffsetDateTime getExpireAt() {
        return this.expireAt;
    }

    @Override // ru.yoomoney.sdk.auth.api.Process
    @NotNull
    public String getId() {
        return this.id;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    public int hashCode() {
        int iHashCode = (getExpireAt().hashCode() + (getId().hashCode() * 31)) * 31;
        boolean addToBackStack = getAddToBackStack();
        ?? r2 = addToBackStack;
        if (addToBackStack) {
            r2 = 1;
        }
        return this.accounts.hashCode() + ((iHashCode + r2) * 31);
    }

    @NotNull
    public String toString() {
        return "PasswordRecoveryProcessChooseAccount(id=" + getId() + ", expireAt=" + getExpireAt() + ", addToBackStack=" + getAddToBackStack() + ", accounts=" + this.accounts + ")";
    }
}
