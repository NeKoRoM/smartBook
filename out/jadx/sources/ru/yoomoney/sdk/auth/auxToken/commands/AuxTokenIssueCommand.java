package ru.yoomoney.sdk.auth.auxToken.commands;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.auxAuthorization.model.AuxToken;
import ru.yoomoney.sdk.auth.api.auxAuthorization.model.AuxTokenScope;
import ru.yoomoney.sdk.march.Command;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u0002H\u00010\u0003BA\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\u0018\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00028\u00000\r¢\u0006\u0002\u0010\u000eR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R&\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00028\u00000\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m150671d2 = {"Lru/yoomoney/sdk/auth/auxToken/commands/AuxTokenIssueCommand;", "ACTION", "", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/api/Result;", "Lru/yoomoney/sdk/auth/api/auxAuthorization/model/AuxToken;", "token", "", "scopes", "", "Lru/yoomoney/sdk/auth/api/auxAuthorization/model/AuxTokenScope;", "authCenterClientId", "transform", "Lkotlin/Function1;", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getAuthCenterClientId", "()Ljava/lang/String;", "getScopes", "()Ljava/util/List;", "getToken", "getTransform", "()Lkotlin/jvm/functions/Function1;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AuxTokenIssueCommand<ACTION> implements Command<Result<? extends AuxToken>, ACTION> {

    @Nullable
    private final String authCenterClientId;

    @NotNull
    private final List<AuxTokenScope> scopes;

    @NotNull
    private final String token;

    @NotNull
    private final Function1<Result<AuxToken>, ACTION> transform;

    /* JADX WARN: Multi-variable type inference failed */
    public AuxTokenIssueCommand(@NotNull String token, @NotNull List<? extends AuxTokenScope> scopes, @Nullable String str, @NotNull Function1<? super Result<AuxToken>, ? extends ACTION> transform) {
        Intrinsics.m151744j(token, "token");
        Intrinsics.m151744j(scopes, "scopes");
        Intrinsics.m151744j(transform, "transform");
        this.token = token;
        this.scopes = scopes;
        this.authCenterClientId = str;
        this.transform = transform;
    }

    public /* synthetic */ AuxTokenIssueCommand(String str, List list, String str2, Function1 function1, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, (i3 & 4) != 0 ? null : str2, function1);
    }

    @Nullable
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
    public Function1<Result<AuxToken>, ACTION> getTransform() {
        return this.transform;
    }
}
