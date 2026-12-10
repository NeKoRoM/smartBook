package ru.yoomoney.sdk.auth.finishing.success.commands;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.YooMoneyAuth;
import ru.yoomoney.sdk.auth.api.ProcessType;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.BindSocialAccountResult;
import ru.yoomoney.sdk.auth.finishing.success.domain.AccountCommandResult;
import ru.yoomoney.sdk.march.Command;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002H\u00010\u0003B3\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\f¢\u0006\u0002\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m150671d2 = {"Lru/yoomoney/sdk/auth/finishing/success/commands/AccountCommand;", "ACTION", "", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/finishing/success/domain/AccountCommandResult;", "processType", "Lru/yoomoney/sdk/auth/api/ProcessType;", YooMoneyAuth.KEY_ACCESS_TOKEN, "", "bindSocialAccountResult", "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/BindSocialAccountResult;", "transform", "Lkotlin/Function1;", "(Lru/yoomoney/sdk/auth/api/ProcessType;Ljava/lang/String;Lru/yoomoney/sdk/auth/api/account/socialAccount/model/BindSocialAccountResult;Lkotlin/jvm/functions/Function1;)V", "getAccessToken", "()Ljava/lang/String;", "getBindSocialAccountResult", "()Lru/yoomoney/sdk/auth/api/account/socialAccount/model/BindSocialAccountResult;", "getProcessType", "()Lru/yoomoney/sdk/auth/api/ProcessType;", "getTransform", "()Lkotlin/jvm/functions/Function1;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AccountCommand<ACTION> implements Command<AccountCommandResult, ACTION> {

    @NotNull
    private final String accessToken;

    @Nullable
    private final BindSocialAccountResult bindSocialAccountResult;

    @NotNull
    private final ProcessType processType;

    @NotNull
    private final Function1<AccountCommandResult, ACTION> transform;

    /* JADX WARN: Multi-variable type inference failed */
    public AccountCommand(@NotNull ProcessType processType, @NotNull String accessToken, @Nullable BindSocialAccountResult bindSocialAccountResult, @NotNull Function1<? super AccountCommandResult, ? extends ACTION> transform) {
        Intrinsics.m151744j(processType, "processType");
        Intrinsics.m151744j(accessToken, "accessToken");
        Intrinsics.m151744j(transform, "transform");
        this.processType = processType;
        this.accessToken = accessToken;
        this.bindSocialAccountResult = bindSocialAccountResult;
        this.transform = transform;
    }

    @NotNull
    public final String getAccessToken() {
        return this.accessToken;
    }

    @Nullable
    public final BindSocialAccountResult getBindSocialAccountResult() {
        return this.bindSocialAccountResult;
    }

    @NotNull
    public final ProcessType getProcessType() {
        return this.processType;
    }

    @NotNull
    public Function1<AccountCommandResult, ACTION> getTransform() {
        return this.transform;
    }
}
