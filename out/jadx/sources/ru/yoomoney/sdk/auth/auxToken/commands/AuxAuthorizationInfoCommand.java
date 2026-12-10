package ru.yoomoney.sdk.auth.auxToken.commands;

import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.account.model.UserAccount;
import ru.yoomoney.sdk.auth.api.auxAuthorization.model.AuxTokenScope;
import ru.yoomoney.sdk.auth.api.model.ApplicationInfo;
import ru.yoomoney.sdk.march.Command;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022 \u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u0004\u0012\u0004\u0012\u0002H\u00010\u0003BI\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\r\u001a\u00020\t\u0012$\u0010\u000e\u001a \u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u0004\u0012\u0004\u0012\u00028\u00000\u000f¢\u0006\u0002\u0010\u0010R\u0011\u0010\r\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R2\u0010\u000e\u001a \u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u0004\u0012\u0004\u0012\u00028\u00000\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m150671d2 = {"Lru/yoomoney/sdk/auth/auxToken/commands/AuxAuthorizationInfoCommand;", "ACTION", "", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/api/Result;", "Lkotlin/Pair;", "Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "Lru/yoomoney/sdk/auth/api/model/ApplicationInfo;", "token", "", "scopes", "", "Lru/yoomoney/sdk/auth/api/auxAuthorization/model/AuxTokenScope;", "authCenterClientId", "transform", "Lkotlin/Function1;", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getAuthCenterClientId", "()Ljava/lang/String;", "getScopes", "()Ljava/util/List;", "getToken", "getTransform", "()Lkotlin/jvm/functions/Function1;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AuxAuthorizationInfoCommand<ACTION> implements Command<Result<? extends Pair<? extends UserAccount, ? extends ApplicationInfo>>, ACTION> {

    @NotNull
    private final String authCenterClientId;

    @NotNull
    private final List<AuxTokenScope> scopes;

    @NotNull
    private final String token;

    @NotNull
    private final Function1<Result<Pair<UserAccount, ApplicationInfo>>, ACTION> transform;

    /* JADX WARN: Multi-variable type inference failed */
    public AuxAuthorizationInfoCommand(@NotNull String token, @NotNull List<? extends AuxTokenScope> scopes, @NotNull String authCenterClientId, @NotNull Function1<? super Result<Pair<UserAccount, ApplicationInfo>>, ? extends ACTION> transform) {
        Intrinsics.m151744j(token, "token");
        Intrinsics.m151744j(scopes, "scopes");
        Intrinsics.m151744j(authCenterClientId, "authCenterClientId");
        Intrinsics.m151744j(transform, "transform");
        this.token = token;
        this.scopes = scopes;
        this.authCenterClientId = authCenterClientId;
        this.transform = transform;
    }

    @NotNull
    public final String getAuthCenterClientId() {
        return this.authCenterClientId;
    }

    @NotNull
    public final List<AuxTokenScope> getScopes() {
        return this.scopes;
    }

    @NotNull
    public final String getToken() {
        return this.token;
    }

    @NotNull
    public Function1<Result<Pair<UserAccount, ApplicationInfo>>, ACTION> getTransform() {
        return this.transform;
    }
}
