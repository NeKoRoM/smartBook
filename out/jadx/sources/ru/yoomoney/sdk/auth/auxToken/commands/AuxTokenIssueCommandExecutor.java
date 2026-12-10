package ru.yoomoney.sdk.auth.auxToken.commands;

import com.json.sdk.controller.InterfaceC14040f;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.auxAuthorization.AuxAuthorizationRepository;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/auxToken/commands/AuxTokenIssueCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/auxToken/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/auxToken/commands/AuxTokenIssueCommand;", "auxAuthorizationRepository", "Lru/yoomoney/sdk/auth/api/auxAuthorization/AuxAuthorizationRepository;", "(Lru/yoomoney/sdk/auth/api/auxAuthorization/AuxAuthorizationRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/auxToken/commands/AuxTokenIssueCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AuxTokenIssueCommandExecutor<ACTION> implements CommandExecutor<ACTION, AuxTokenIssueCommand<ACTION>> {

    @NotNull
    private final AuxAuthorizationRepository auxAuthorizationRepository;

    public AuxTokenIssueCommandExecutor(@NotNull AuxAuthorizationRepository auxAuthorizationRepository) {
        Intrinsics.m151744j(auxAuthorizationRepository, "auxAuthorizationRepository");
        this.auxAuthorizationRepository = auxAuthorizationRepository;
    }

    @Override // ru.yoomoney.sdk.auth.auxToken.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull AuxTokenIssueCommand<ACTION> auxTokenIssueCommand, @NotNull Continuation<? super ACTION> continuation) {
        return auxTokenIssueCommand.getTransform().invoke(this.auxAuthorizationRepository.auxAuthorization(auxTokenIssueCommand.getToken(), auxTokenIssueCommand.getScopes(), auxTokenIssueCommand.getAuthCenterClientId()));
    }
}
