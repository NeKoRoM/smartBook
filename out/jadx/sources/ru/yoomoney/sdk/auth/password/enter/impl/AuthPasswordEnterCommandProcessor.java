package ru.yoomoney.sdk.auth.password.enter.impl;

import com.json.sdk.controller.InterfaceC14040f;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.password.enter.PasswordEnter;
import ru.yoomoney.sdk.auth.password.enter.commands.CommandExecutor;
import ru.yoomoney.sdk.auth.password.enter.commands.LoginEnterPasswordCommand;
import ru.yoomoney.sdk.auth.password.enter.commands.PasswordRecoveryCommand;
import ru.yoomoney.sdk.march.Command;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B9\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u0003\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070\u0003¢\u0006\u0002\u0010\bJ#\u0010\t\u001a\u00020\u00042\u0010\u0010\n\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00040\u000bH\u0096Bø\u0001\u0000¢\u0006\u0002\u0010\fR \u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, m150671d2 = {"Lru/yoomoney/sdk/auth/password/enter/impl/AuthPasswordEnterCommandProcessor;", "Lru/yoomoney/sdk/auth/password/enter/PasswordEnter$CommandProcessor;", "enterPasswordCommandExecutor", "Lru/yoomoney/sdk/auth/password/enter/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/password/enter/PasswordEnter$Action;", "Lru/yoomoney/sdk/auth/password/enter/commands/LoginEnterPasswordCommand;", "passwordRecoveryCommandExecutor", "Lru/yoomoney/sdk/auth/password/enter/commands/PasswordRecoveryCommand;", "(Lru/yoomoney/sdk/auth/password/enter/commands/CommandExecutor;Lru/yoomoney/sdk/auth/password/enter/commands/CommandExecutor;)V", "invoke", InterfaceC14040f.b.COMMAND, "Lru/yoomoney/sdk/march/Command;", "(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AuthPasswordEnterCommandProcessor implements PasswordEnter.CommandProcessor {

    @NotNull
    private final CommandExecutor<PasswordEnter.Action, LoginEnterPasswordCommand<PasswordEnter.Action>> enterPasswordCommandExecutor;

    @NotNull
    private final CommandExecutor<PasswordEnter.Action, PasswordRecoveryCommand<PasswordEnter.Action>> passwordRecoveryCommandExecutor;

    public AuthPasswordEnterCommandProcessor(@NotNull CommandExecutor<PasswordEnter.Action, LoginEnterPasswordCommand<PasswordEnter.Action>> enterPasswordCommandExecutor, @NotNull CommandExecutor<PasswordEnter.Action, PasswordRecoveryCommand<PasswordEnter.Action>> passwordRecoveryCommandExecutor) {
        Intrinsics.m151744j(enterPasswordCommandExecutor, "enterPasswordCommandExecutor");
        Intrinsics.m151744j(passwordRecoveryCommandExecutor, "passwordRecoveryCommandExecutor");
        this.enterPasswordCommandExecutor = enterPasswordCommandExecutor;
        this.passwordRecoveryCommandExecutor = passwordRecoveryCommandExecutor;
    }

    @Override // ru.yoomoney.sdk.auth.password.enter.PasswordEnter.CommandProcessor
    @Nullable
    public Object invoke(@NotNull Command<?, ? extends PasswordEnter.Action> command, @NotNull Continuation<? super PasswordEnter.Action> continuation) {
        CommandExecutor commandExecutor;
        if (command instanceof LoginEnterPasswordCommand) {
            commandExecutor = this.enterPasswordCommandExecutor;
        } else {
            if (!(command instanceof PasswordRecoveryCommand)) {
                throw new IllegalStateException(("can't execute command " + command).toString());
            }
            commandExecutor = this.passwordRecoveryCommandExecutor;
        }
        return commandExecutor.execute(command, continuation);
    }
}
