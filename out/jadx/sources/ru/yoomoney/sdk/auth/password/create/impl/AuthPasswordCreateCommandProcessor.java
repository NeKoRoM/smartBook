package ru.yoomoney.sdk.auth.password.create.impl;

import com.json.sdk.controller.InterfaceC14040f;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.password.create.PasswordCreate;
import ru.yoomoney.sdk.auth.password.create.commands.CommandExecutor;
import ru.yoomoney.sdk.auth.password.create.commands.EnrollmentSetPasswordCommand;
import ru.yoomoney.sdk.auth.password.create.commands.MigrationSetPasswordCommand;
import ru.yoomoney.sdk.auth.password.create.commands.PasswordRecoverySetPasswordCommand;
import ru.yoomoney.sdk.march.Command;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001BS\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u0003\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070\u0003\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\t0\u0003¢\u0006\u0002\u0010\nJ#\u0010\u000b\u001a\u00020\u00042\u0010\u0010\f\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00040\rH\u0096Bø\u0001\u0000¢\u0006\u0002\u0010\u000eR \u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\t0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/password/create/impl/AuthPasswordCreateCommandProcessor;", "Lru/yoomoney/sdk/auth/password/create/PasswordCreate$CommandProcessor;", "enrollmentSetPasswordCommandExecutor", "Lru/yoomoney/sdk/auth/password/create/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/password/create/PasswordCreate$Action;", "Lru/yoomoney/sdk/auth/password/create/commands/EnrollmentSetPasswordCommand;", "migrationSetPasswordCommandExecutor", "Lru/yoomoney/sdk/auth/password/create/commands/MigrationSetPasswordCommand;", "passwordRecoverySetPasswordCommandExecutor", "Lru/yoomoney/sdk/auth/password/create/commands/PasswordRecoverySetPasswordCommand;", "(Lru/yoomoney/sdk/auth/password/create/commands/CommandExecutor;Lru/yoomoney/sdk/auth/password/create/commands/CommandExecutor;Lru/yoomoney/sdk/auth/password/create/commands/CommandExecutor;)V", "invoke", InterfaceC14040f.b.COMMAND, "Lru/yoomoney/sdk/march/Command;", "(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AuthPasswordCreateCommandProcessor implements PasswordCreate.CommandProcessor {

    @NotNull
    private final CommandExecutor<PasswordCreate.Action, EnrollmentSetPasswordCommand<PasswordCreate.Action>> enrollmentSetPasswordCommandExecutor;

    @NotNull
    private final CommandExecutor<PasswordCreate.Action, MigrationSetPasswordCommand<PasswordCreate.Action>> migrationSetPasswordCommandExecutor;

    @NotNull
    private final CommandExecutor<PasswordCreate.Action, PasswordRecoverySetPasswordCommand<PasswordCreate.Action>> passwordRecoverySetPasswordCommandExecutor;

    public AuthPasswordCreateCommandProcessor(@NotNull CommandExecutor<PasswordCreate.Action, EnrollmentSetPasswordCommand<PasswordCreate.Action>> enrollmentSetPasswordCommandExecutor, @NotNull CommandExecutor<PasswordCreate.Action, MigrationSetPasswordCommand<PasswordCreate.Action>> migrationSetPasswordCommandExecutor, @NotNull CommandExecutor<PasswordCreate.Action, PasswordRecoverySetPasswordCommand<PasswordCreate.Action>> passwordRecoverySetPasswordCommandExecutor) {
        Intrinsics.m151744j(enrollmentSetPasswordCommandExecutor, "enrollmentSetPasswordCommandExecutor");
        Intrinsics.m151744j(migrationSetPasswordCommandExecutor, "migrationSetPasswordCommandExecutor");
        Intrinsics.m151744j(passwordRecoverySetPasswordCommandExecutor, "passwordRecoverySetPasswordCommandExecutor");
        this.enrollmentSetPasswordCommandExecutor = enrollmentSetPasswordCommandExecutor;
        this.migrationSetPasswordCommandExecutor = migrationSetPasswordCommandExecutor;
        this.passwordRecoverySetPasswordCommandExecutor = passwordRecoverySetPasswordCommandExecutor;
    }

    @Override // ru.yoomoney.sdk.auth.password.create.PasswordCreate.CommandProcessor
    @Nullable
    public Object invoke(@NotNull Command<?, ? extends PasswordCreate.Action> command, @NotNull Continuation<? super PasswordCreate.Action> continuation) {
        CommandExecutor commandExecutor;
        if (command instanceof EnrollmentSetPasswordCommand) {
            commandExecutor = this.enrollmentSetPasswordCommandExecutor;
        } else if (command instanceof MigrationSetPasswordCommand) {
            commandExecutor = this.migrationSetPasswordCommandExecutor;
        } else {
            if (!(command instanceof PasswordRecoverySetPasswordCommand)) {
                throw new IllegalStateException(("can't execute command " + command).toString());
            }
            commandExecutor = this.passwordRecoverySetPasswordCommandExecutor;
        }
        return commandExecutor.execute(command, continuation);
    }
}
