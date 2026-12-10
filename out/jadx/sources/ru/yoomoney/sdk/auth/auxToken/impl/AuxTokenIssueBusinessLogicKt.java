package ru.yoomoney.sdk.auth.auxToken.impl;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.account.model.UserAccount;
import ru.yoomoney.sdk.auth.api.auxAuthorization.model.AuxToken;
import ru.yoomoney.sdk.auth.api.model.ApplicationInfo;
import ru.yoomoney.sdk.auth.auxToken.AuxTokenIssueContract;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\"\u0010\u0000\u001a\u00020\u00012\u0018\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003H\u0000\u001a\u0016\u0010\u0007\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\b0\u0003H\u0000¨\u0006\t"}, m150671d2 = {"transformAuxAuthorizationInfo", "Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$Action;", "result", "Lru/yoomoney/sdk/auth/api/Result;", "Lkotlin/Pair;", "Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "Lru/yoomoney/sdk/auth/api/model/ApplicationInfo;", "transformAuxTokenIssue", "Lru/yoomoney/sdk/auth/api/auxAuthorization/model/AuxToken;", "auth_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AuxTokenIssueBusinessLogicKt {
    @NotNull
    public static final AuxTokenIssueContract.Action transformAuxAuthorizationInfo(@NotNull Result<Pair<UserAccount, ApplicationInfo>> result) {
        Intrinsics.m151744j(result, "result");
        if (result instanceof Result.Success) {
            Result.Success success = (Result.Success) result;
            return new AuxTokenIssueContract.Action.LoadAuxAuthorizationInfoSuccess((UserAccount) ((Pair) success.getValue()).m150681e(), (ApplicationInfo) ((Pair) success.getValue()).m150682f());
        }
        if (result instanceof Result.Fail) {
            return new AuxTokenIssueContract.Action.LoadAuxAuthorizationInfoFailed(((Result.Fail) result).getValue());
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final AuxTokenIssueContract.Action transformAuxTokenIssue(@NotNull Result<AuxToken> result) {
        Intrinsics.m151744j(result, "result");
        if (result instanceof Result.Success) {
            return new AuxTokenIssueContract.Action.AuxTokenIssued((AuxToken) ((Result.Success) result).getValue());
        }
        if (result instanceof Result.Fail) {
            return new AuxTokenIssueContract.Action.AuxTokenIssueFailed(((Result.Fail) result).getValue());
        }
        throw new NoWhenBranchMatchedException();
    }
}
