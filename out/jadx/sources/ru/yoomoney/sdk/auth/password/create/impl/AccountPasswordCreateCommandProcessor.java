package ru.yoomoney.sdk.auth.password.create.impl;

import com.json.sdk.controller.InterfaceC14040f;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.password.create.PasswordCreate;
import ru.yoomoney.sdk.auth.password.create.commands.CommandExecutor;
import ru.yoomoney.sdk.auth.password.create.commands.PasswordChangeSetPasswordCommand;
import ru.yoomoney.sdk.auth.password.create.commands.PasswordRecoverySetPasswordCommand;
import ru.yoomoney.sdk.march.Command;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B9\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u0003\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070\u0003¢\u0006\u0002\u0010\bJ#\u0010\t\u001a\u00020\u00042\u0010\u0010\n\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00040\u000bH\u0096Bø\u0001\u0000¢\u0006\u0002\u0010\fR \u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, m150671d2 = {"Lru/yoomoney/sdk/auth/password/create/impl/AccountPasswordCreateCommandProcessor;", "Lru/yoomoney/sdk/auth/password/create/PasswordCreate$CommandProcessor;", "setPasswordCommandExecutor", "Lru/yoomoney/sdk/auth/password/create/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/password/create/PasswordCreate$Action;", "Lru/yoomoney/sdk/auth/password/create/commands/PasswordChangeSetPasswordCommand;", "recoveryPasswordCommandExecutor", "Lru/yoomoney/sdk/auth/password/create/commands/PasswordRecoverySetPasswordCommand;", "(Lru/yoomoney/sdk/auth/password/create/commands/CommandExecutor;Lru/yoomoney/sdk/auth/password/create/commands/CommandExecutor;)V", "invoke", InterfaceC14040f.b.COMMAND, "Lru/yoomoney/sdk/march/Command;", "(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AccountPasswordCreateCommandProcessor implements PasswordCreate.CommandProcessor {

    @NotNull
    private final CommandExecutor<PasswordCreate.Action, PasswordRecoverySetPasswordCommand<PasswordCreate.Action>> recoveryPasswordCommandExecutor;

    @NotNull
    private final CommandExecutor<PasswordCreate.Action, PasswordChangeSetPasswordCommand<PasswordCreate.Action>> setPasswordCommandExecutor;

    public AccountPasswordCreateCommandProcessor(@NotNull CommandExecutor<PasswordCreate.Action, PasswordChangeSetPasswordCommand<PasswordCreate.Action>> setPasswordCommandExecutor, @NotNull CommandExecutor<PasswordCreate.Action, PasswordRecoverySetPasswordCommand<PasswordCreate.Action>> recoveryPasswordCommandExecutor) {
        Intrinsics.m151744j(setPasswordCommandExecutor, "setPasswordCommandExecutor");
        Intrinsics.m151744j(recoveryPasswordCommandExecutor, "recoveryPasswordCommandExecutor");
        this.setPasswordCommandExecutor = setPasswordCommandExecutor;
        this.recoveryPasswordCommandExecutor = recoveryPasswordCommandExecutor;
    }

    @Override // ru.yoomoney.sdk.auth.password.create.PasswordCreate.CommandProcessor
    @Nullable
    public Object invoke(@NotNull Command<?, ? extends PasswordCreate.Action> command, @NotNull Continuation<? super PasswordCreate.Action> continuation) {
        CommandExecutor commandExecutor;
        if (command instanceof PasswordChangeSetPasswordCommand) {
            commandExecutor = this.setPasswordCommandExecutor;
        } else {
            if (!(command instanceof PasswordRecoverySetPasswordCommand)) {
                throw new IllegalStateException(("can't execute command " + command).toString());
            }
            commandExecutor = this.recoveryPasswordCommandExecutor;
        }
        return commandExecutor.execute(command, continuation);
    }
}
