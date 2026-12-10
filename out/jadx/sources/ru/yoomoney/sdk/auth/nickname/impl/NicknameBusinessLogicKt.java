package ru.yoomoney.sdk.auth.nickname.impl;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.account.model.UserAccount;
import ru.yoomoney.sdk.auth.nickname.Nickname;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¨\u0006\u0005"}, m150671d2 = {"setNicknameTransform", "Lru/yoomoney/sdk/auth/nickname/Nickname$Action;", "result", "Lru/yoomoney/sdk/auth/api/Result;", "Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "auth_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class NicknameBusinessLogicKt {
    @NotNull
    public static final Nickname.Action setNicknameTransform(@NotNull Result<UserAccount> result) {
        Intrinsics.m151744j(result, "result");
        if (result instanceof Result.Success) {
            return new Nickname.Action.SetNicknameSuccess((UserAccount) ((Result.Success) result).getValue());
        }
        if (result instanceof Result.Fail) {
            return new Nickname.Action.SetNicknameFail(((Result.Fail) result).getValue());
        }
        throw new NoWhenBranchMatchedException();
    }
}
