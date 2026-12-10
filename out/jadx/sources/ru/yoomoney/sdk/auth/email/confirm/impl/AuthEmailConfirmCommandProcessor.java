package ru.yoomoney.sdk.auth.email.confirm.impl;

import com.json.sdk.controller.InterfaceC14040f;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.email.confirm.EmailConfirm;
import ru.yoomoney.sdk.auth.email.confirm.commands.CommandExecutor;
import ru.yoomoney.sdk.auth.email.confirm.commands.EnrollmentConfirmEmailCommand;
import ru.yoomoney.sdk.auth.email.confirm.commands.EnrollmentConfirmEmailResendCommand;
import ru.yoomoney.sdk.auth.email.confirm.commands.LoginConfirmEmailCommand;
import ru.yoomoney.sdk.auth.email.confirm.commands.LoginConfirmEmailResendCommand;
import ru.yoomoney.sdk.auth.email.confirm.commands.MigrationConfirmEmailCommand;
import ru.yoomoney.sdk.auth.email.confirm.commands.MigrationConfirmEmailResendCommand;
import ru.yoomoney.sdk.auth.email.confirm.commands.PasswordRecoveryConfirmEmailCommand;
import ru.yoomoney.sdk.auth.email.confirm.commands.PasswordRecoveryConfirmEmailResendCommand;
import ru.yoomoney.sdk.march.Command;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001BÕ\u0001\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u0003\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070\u0003\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\t0\u0003\u0012\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b0\u0003\u0012\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\r0\u0003\u0012\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000f0\u0003\u0012\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00110\u0003\u0012\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00130\u0003¢\u0006\u0002\u0010\u0014J#\u0010\u0015\u001a\u00020\u00042\u0010\u0010\u0016\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00040\u0017H\u0096Bø\u0001\u0000¢\u0006\u0002\u0010\u0018R \u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\t0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\r0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000f0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00110\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00130\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0019"}, m150671d2 = {"Lru/yoomoney/sdk/auth/email/confirm/impl/AuthEmailConfirmCommandProcessor;", "Lru/yoomoney/sdk/auth/email/confirm/EmailConfirm$CommandProcessor;", "loginConfirmEmailCommandExecutor", "Lru/yoomoney/sdk/auth/email/confirm/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/email/confirm/EmailConfirm$Action;", "Lru/yoomoney/sdk/auth/email/confirm/commands/LoginConfirmEmailCommand;", "loginConfirmEmailResendCommandExecutor", "Lru/yoomoney/sdk/auth/email/confirm/commands/LoginConfirmEmailResendCommand;", "enrollmentConfirmEmailCommandExecutor", "Lru/yoomoney/sdk/auth/email/confirm/commands/EnrollmentConfirmEmailCommand;", "enrollmentConfirmEmailResendCommandExecutor", "Lru/yoomoney/sdk/auth/email/confirm/commands/EnrollmentConfirmEmailResendCommand;", "migrationConfirmEmailCommandExecutor", "Lru/yoomoney/sdk/auth/email/confirm/commands/MigrationConfirmEmailCommand;", "migrationConfirmEmailResendCommandExecutor", "Lru/yoomoney/sdk/auth/email/confirm/commands/MigrationConfirmEmailResendCommand;", "passwordRecoveryConfirmEmailCommandExecutor", "Lru/yoomoney/sdk/auth/email/confirm/commands/PasswordRecoveryConfirmEmailCommand;", "passwordRecoveryConfirmEmailResendCommandExecutor", "Lru/yoomoney/sdk/auth/email/confirm/commands/PasswordRecoveryConfirmEmailResendCommand;", "(Lru/yoomoney/sdk/auth/email/confirm/commands/CommandExecutor;Lru/yoomoney/sdk/auth/email/confirm/commands/CommandExecutor;Lru/yoomoney/sdk/auth/email/confirm/commands/CommandExecutor;Lru/yoomoney/sdk/auth/email/confirm/commands/CommandExecutor;Lru/yoomoney/sdk/auth/email/confirm/commands/CommandExecutor;Lru/yoomoney/sdk/auth/email/confirm/commands/CommandExecutor;Lru/yoomoney/sdk/auth/email/confirm/commands/CommandExecutor;Lru/yoomoney/sdk/auth/email/confirm/commands/CommandExecutor;)V", "invoke", InterfaceC14040f.b.COMMAND, "Lru/yoomoney/sdk/march/Command;", "(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AuthEmailConfirmCommandProcessor implements EmailConfirm.CommandProcessor {

    @NotNull
    private final CommandExecutor<EmailConfirm.Action, EnrollmentConfirmEmailCommand<EmailConfirm.Action>> enrollmentConfirmEmailCommandExecutor;

    @NotNull
    private final CommandExecutor<EmailConfirm.Action, EnrollmentConfirmEmailResendCommand<EmailConfirm.Action>> enrollmentConfirmEmailResendCommandExecutor;

    @NotNull
    private final CommandExecutor<EmailConfirm.Action, LoginConfirmEmailCommand<EmailConfirm.Action>> loginConfirmEmailCommandExecutor;

    @NotNull
    private final CommandExecutor<EmailConfirm.Action, LoginConfirmEmailResendCommand<EmailConfirm.Action>> loginConfirmEmailResendCommandExecutor;

    @NotNull
    private final CommandExecutor<EmailConfirm.Action, MigrationConfirmEmailCommand<EmailConfirm.Action>> migrationConfirmEmailCommandExecutor;

    @NotNull
    private final CommandExecutor<EmailConfirm.Action, MigrationConfirmEmailResendCommand<EmailConfirm.Action>> migrationConfirmEmailResendCommandExecutor;

    @NotNull
    private final CommandExecutor<EmailConfirm.Action, PasswordRecoveryConfirmEmailCommand<EmailConfirm.Action>> passwordRecoveryConfirmEmailCommandExecutor;

    @NotNull
    private final CommandExecutor<EmailConfirm.Action, PasswordRecoveryConfirmEmailResendCommand<EmailConfirm.Action>> passwordRecoveryConfirmEmailResendCommandExecutor;

    public AuthEmailConfirmCommandProcessor(@NotNull CommandExecutor<EmailConfirm.Action, LoginConfirmEmailCommand<EmailConfirm.Action>> loginConfirmEmailCommandExecutor, @NotNull CommandExecutor<EmailConfirm.Action, LoginConfirmEmailResendCommand<EmailConfirm.Action>> loginConfirmEmailResendCommandExecutor, @NotNull CommandExecutor<EmailConfirm.Action, EnrollmentConfirmEmailCommand<EmailConfirm.Action>> enrollmentConfirmEmailCommandExecutor, @NotNull CommandExecutor<EmailConfirm.Action, EnrollmentConfirmEmailResendCommand<EmailConfirm.Action>> enrollmentConfirmEmailResendCommandExecutor, @NotNull CommandExecutor<EmailConfirm.Action, MigrationConfirmEmailCommand<EmailConfirm.Action>> migrationConfirmEmailCommandExecutor, @NotNull CommandExecutor<EmailConfirm.Action, MigrationConfirmEmailResendCommand<EmailConfirm.Action>> migrationConfirmEmailResendCommandExecutor, @NotNull CommandExecutor<EmailConfirm.Action, PasswordRecoveryConfirmEmailCommand<EmailConfirm.Action>> passwordRecoveryConfirmEmailCommandExecutor, @NotNull CommandExecutor<EmailConfirm.Action, PasswordRecoveryConfirmEmailResendCommand<EmailConfirm.Action>> passwordRecoveryConfirmEmailResendCommandExecutor) {
        Intrinsics.m151744j(loginConfirmEmailCommandExecutor, "loginConfirmEmailCommandExecutor");
        Intrinsics.m151744j(loginConfirmEmailResendCommandExecutor, "loginConfirmEmailResendCommandExecutor");
        Intrinsics.m151744j(enrollmentConfirmEmailCommandExecutor, "enrollmentConfirmEmailCommandExecutor");
        Intrinsics.m151744j(enrollmentConfirmEmailResendCommandExecutor, "enrollmentConfirmEmailResendCommandExecutor");
        Intrinsics.m151744j(migrationConfirmEmailCommandExecutor, "migrationConfirmEmailCommandExecutor");
        Intrinsics.m151744j(migrationConfirmEmailResendCommandExecutor, "migrationConfirmEmailResendCommandExecutor");
        Intrinsics.m151744j(passwordRecoveryConfirmEmailCommandExecutor, "passwordRecoveryConfirmEmailCommandExecutor");
        Intrinsics.m151744j(passwordRecoveryConfirmEmailResendCommandExecutor, "passwordRecoveryConfirmEmailResendCommandExecutor");
        this.loginConfirmEmailCommandExecutor = loginConfirmEmailCommandExecutor;
        this.loginConfirmEmailResendCommandExecutor = loginConfirmEmailResendCommandExecutor;
        this.enrollmentConfirmEmailCommandExecutor = enrollmentConfirmEmailCommandExecutor;
        this.enrollmentConfirmEmailResendCommandExecutor = enrollmentConfirmEmailResendCommandExecutor;
        this.migrationConfirmEmailCommandExecutor = migrationConfirmEmailCommandExecutor;
        this.migrationConfirmEmailResendCommandExecutor = migrationConfirmEmailResendCommandExecutor;
        this.passwordRecoveryConfirmEmailCommandExecutor = passwordRecoveryConfirmEmailCommandExecutor;
        this.passwordRecoveryConfirmEmailResendCommandExecutor = passwordRecoveryConfirmEmailResendCommandExecutor;
    }

    @Override // ru.yoomoney.sdk.auth.email.confirm.EmailConfirm.CommandProcessor
    @Nullable
    public Object invoke(@NotNull Command<?, ? extends EmailConfirm.Action> command, @NotNull Continuation<? super EmailConfirm.Action> continuation) {
        CommandExecutor commandExecutor;
        if (command instanceof LoginConfirmEmailCommand) {
            commandExecutor = this.loginConfirmEmailCommandExecutor;
        } else if (command instanceof LoginConfirmEmailResendCommand) {
            commandExecutor = this.loginConfirmEmailResendCommandExecutor;
        } else if (command instanceof EnrollmentConfirmEmailCommand) {
            commandExecutor = this.enrollmentConfirmEmailCommandExecutor;
        } else if (command instanceof EnrollmentConfirmEmailResendCommand) {
            commandExecutor = this.enrollmentConfirmEmailResendCommandExecutor;
        } else if (command instanceof MigrationConfirmEmailCommand) {
            commandExecutor = this.migrationConfirmEmailCommandExecutor;
        } else if (command instanceof MigrationConfirmEmailResendCommand) {
            commandExecutor = this.migrationConfirmEmailResendCommandExecutor;
        } else if (command instanceof PasswordRecoveryConfirmEmailCommand) {
            commandExecutor = this.passwordRecoveryConfirmEmailCommandExecutor;
        } else {
            if (!(command instanceof PasswordRecoveryConfirmEmailResendCommand)) {
                throw new IllegalStateException(("can't execute command " + command).toString());
            }
            commandExecutor = this.passwordRecoveryConfirmEmailResendCommandExecutor;
        }
        return commandExecutor.execute(command, continuation);
    }
}
