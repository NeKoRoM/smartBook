package ru.yoomoney.sdk.auth.email.confirm.impl;

import com.json.sdk.controller.InterfaceC14040f;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.email.confirm.EmailConfirm;
import ru.yoomoney.sdk.auth.email.confirm.commands.ChangeEmailConfirmEmailCommand;
import ru.yoomoney.sdk.auth.email.confirm.commands.ChangeEmailConfirmEmailForgotCommand;
import ru.yoomoney.sdk.auth.email.confirm.commands.ChangeEmailConfirmEmailResendCommand;
import ru.yoomoney.sdk.auth.email.confirm.commands.ChangePasswordConfirmEmailCommand;
import ru.yoomoney.sdk.auth.email.confirm.commands.ChangePasswordConfirmEmailForgotCommand;
import ru.yoomoney.sdk.auth.email.confirm.commands.ChangePasswordConfirmEmailResendCommand;
import ru.yoomoney.sdk.auth.email.confirm.commands.CommandExecutor;
import ru.yoomoney.sdk.auth.email.confirm.commands.PasswordRecoveryConfirmEmailCommand;
import ru.yoomoney.sdk.auth.email.confirm.commands.PasswordRecoveryConfirmEmailResendCommand;
import ru.yoomoney.sdk.march.Command;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001BÕ\u0001\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u0003\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070\u0003\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\t0\u0003\u0012\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b0\u0003\u0012\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\r0\u0003\u0012\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000f0\u0003\u0012\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00110\u0003\u0012\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00130\u0003¢\u0006\u0002\u0010\u0014J#\u0010\u0015\u001a\u00020\u00042\u0010\u0010\u0016\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00040\u0017H\u0096Bø\u0001\u0000¢\u0006\u0002\u0010\u0018R \u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\t0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000f0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\r0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00110\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00130\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0019"}, m150671d2 = {"Lru/yoomoney/sdk/auth/email/confirm/impl/AccountEmailConfirmCommandProcessor;", "Lru/yoomoney/sdk/auth/email/confirm/EmailConfirm$CommandProcessor;", "changeEmailConfirmCommandExecutor", "Lru/yoomoney/sdk/auth/email/confirm/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/email/confirm/EmailConfirm$Action;", "Lru/yoomoney/sdk/auth/email/confirm/commands/ChangeEmailConfirmEmailCommand;", "changeEmailConfirmResendCommandExecutor", "Lru/yoomoney/sdk/auth/email/confirm/commands/ChangeEmailConfirmEmailResendCommand;", "changeEmailConfirmForgotCommandExecutor", "Lru/yoomoney/sdk/auth/email/confirm/commands/ChangeEmailConfirmEmailForgotCommand;", "changePasswordConfirmCommandExecutor", "Lru/yoomoney/sdk/auth/email/confirm/commands/ChangePasswordConfirmEmailCommand;", "changePasswordConfirmResendCommandExecutor", "Lru/yoomoney/sdk/auth/email/confirm/commands/ChangePasswordConfirmEmailResendCommand;", "changePasswordConfirmForgotCommandExecutor", "Lru/yoomoney/sdk/auth/email/confirm/commands/ChangePasswordConfirmEmailForgotCommand;", "passwordRecoveryConfirmEmailCommandExecutor", "Lru/yoomoney/sdk/auth/email/confirm/commands/PasswordRecoveryConfirmEmailCommand;", "passwordRecoveryConfirmEmailResendCommandExecutor", "Lru/yoomoney/sdk/auth/email/confirm/commands/PasswordRecoveryConfirmEmailResendCommand;", "(Lru/yoomoney/sdk/auth/email/confirm/commands/CommandExecutor;Lru/yoomoney/sdk/auth/email/confirm/commands/CommandExecutor;Lru/yoomoney/sdk/auth/email/confirm/commands/CommandExecutor;Lru/yoomoney/sdk/auth/email/confirm/commands/CommandExecutor;Lru/yoomoney/sdk/auth/email/confirm/commands/CommandExecutor;Lru/yoomoney/sdk/auth/email/confirm/commands/CommandExecutor;Lru/yoomoney/sdk/auth/email/confirm/commands/CommandExecutor;Lru/yoomoney/sdk/auth/email/confirm/commands/CommandExecutor;)V", "invoke", InterfaceC14040f.b.COMMAND, "Lru/yoomoney/sdk/march/Command;", "(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AccountEmailConfirmCommandProcessor implements EmailConfirm.CommandProcessor {

    @NotNull
    private final CommandExecutor<EmailConfirm.Action, ChangeEmailConfirmEmailCommand<EmailConfirm.Action>> changeEmailConfirmCommandExecutor;

    @NotNull
    private final CommandExecutor<EmailConfirm.Action, ChangeEmailConfirmEmailForgotCommand<EmailConfirm.Action>> changeEmailConfirmForgotCommandExecutor;

    @NotNull
    private final CommandExecutor<EmailConfirm.Action, ChangeEmailConfirmEmailResendCommand<EmailConfirm.Action>> changeEmailConfirmResendCommandExecutor;

    @NotNull
    private final CommandExecutor<EmailConfirm.Action, ChangePasswordConfirmEmailCommand<EmailConfirm.Action>> changePasswordConfirmCommandExecutor;

    @NotNull
    private final CommandExecutor<EmailConfirm.Action, ChangePasswordConfirmEmailForgotCommand<EmailConfirm.Action>> changePasswordConfirmForgotCommandExecutor;

    @NotNull
    private final CommandExecutor<EmailConfirm.Action, ChangePasswordConfirmEmailResendCommand<EmailConfirm.Action>> changePasswordConfirmResendCommandExecutor;

    @NotNull
    private final CommandExecutor<EmailConfirm.Action, PasswordRecoveryConfirmEmailCommand<EmailConfirm.Action>> passwordRecoveryConfirmEmailCommandExecutor;

    @NotNull
    private final CommandExecutor<EmailConfirm.Action, PasswordRecoveryConfirmEmailResendCommand<EmailConfirm.Action>> passwordRecoveryConfirmEmailResendCommandExecutor;

    public AccountEmailConfirmCommandProcessor(@NotNull CommandExecutor<EmailConfirm.Action, ChangeEmailConfirmEmailCommand<EmailConfirm.Action>> changeEmailConfirmCommandExecutor, @NotNull CommandExecutor<EmailConfirm.Action, ChangeEmailConfirmEmailResendCommand<EmailConfirm.Action>> changeEmailConfirmResendCommandExecutor, @NotNull CommandExecutor<EmailConfirm.Action, ChangeEmailConfirmEmailForgotCommand<EmailConfirm.Action>> changeEmailConfirmForgotCommandExecutor, @NotNull CommandExecutor<EmailConfirm.Action, ChangePasswordConfirmEmailCommand<EmailConfirm.Action>> changePasswordConfirmCommandExecutor, @NotNull CommandExecutor<EmailConfirm.Action, ChangePasswordConfirmEmailResendCommand<EmailConfirm.Action>> changePasswordConfirmResendCommandExecutor, @NotNull CommandExecutor<EmailConfirm.Action, ChangePasswordConfirmEmailForgotCommand<EmailConfirm.Action>> changePasswordConfirmForgotCommandExecutor, @NotNull CommandExecutor<EmailConfirm.Action, PasswordRecoveryConfirmEmailCommand<EmailConfirm.Action>> passwordRecoveryConfirmEmailCommandExecutor, @NotNull CommandExecutor<EmailConfirm.Action, PasswordRecoveryConfirmEmailResendCommand<EmailConfirm.Action>> passwordRecoveryConfirmEmailResendCommandExecutor) {
        Intrinsics.m151744j(changeEmailConfirmCommandExecutor, "changeEmailConfirmCommandExecutor");
        Intrinsics.m151744j(changeEmailConfirmResendCommandExecutor, "changeEmailConfirmResendCommandExecutor");
        Intrinsics.m151744j(changeEmailConfirmForgotCommandExecutor, "changeEmailConfirmForgotCommandExecutor");
        Intrinsics.m151744j(changePasswordConfirmCommandExecutor, "changePasswordConfirmCommandExecutor");
        Intrinsics.m151744j(changePasswordConfirmResendCommandExecutor, "changePasswordConfirmResendCommandExecutor");
        Intrinsics.m151744j(changePasswordConfirmForgotCommandExecutor, "changePasswordConfirmForgotCommandExecutor");
        Intrinsics.m151744j(passwordRecoveryConfirmEmailCommandExecutor, "passwordRecoveryConfirmEmailCommandExecutor");
        Intrinsics.m151744j(passwordRecoveryConfirmEmailResendCommandExecutor, "passwordRecoveryConfirmEmailResendCommandExecutor");
        this.changeEmailConfirmCommandExecutor = changeEmailConfirmCommandExecutor;
        this.changeEmailConfirmResendCommandExecutor = changeEmailConfirmResendCommandExecutor;
        this.changeEmailConfirmForgotCommandExecutor = changeEmailConfirmForgotCommandExecutor;
        this.changePasswordConfirmCommandExecutor = changePasswordConfirmCommandExecutor;
        this.changePasswordConfirmResendCommandExecutor = changePasswordConfirmResendCommandExecutor;
        this.changePasswordConfirmForgotCommandExecutor = changePasswordConfirmForgotCommandExecutor;
        this.passwordRecoveryConfirmEmailCommandExecutor = passwordRecoveryConfirmEmailCommandExecutor;
        this.passwordRecoveryConfirmEmailResendCommandExecutor = passwordRecoveryConfirmEmailResendCommandExecutor;
    }

    @Override // ru.yoomoney.sdk.auth.email.confirm.EmailConfirm.CommandProcessor
    @Nullable
    public Object invoke(@NotNull Command<?, ? extends EmailConfirm.Action> command, @NotNull Continuation<? super EmailConfirm.Action> continuation) {
        CommandExecutor commandExecutor;
        if (command instanceof ChangeEmailConfirmEmailCommand) {
            commandExecutor = this.changeEmailConfirmCommandExecutor;
        } else if (command instanceof ChangeEmailConfirmEmailResendCommand) {
            commandExecutor = this.changeEmailConfirmResendCommandExecutor;
        } else if (command instanceof ChangeEmailConfirmEmailForgotCommand) {
            commandExecutor = this.changeEmailConfirmForgotCommandExecutor;
        } else if (command instanceof ChangePasswordConfirmEmailCommand) {
            commandExecutor = this.changePasswordConfirmCommandExecutor;
        } else if (command instanceof ChangePasswordConfirmEmailResendCommand) {
            commandExecutor = this.changePasswordConfirmResendCommandExecutor;
        } else if (command instanceof ChangePasswordConfirmEmailForgotCommand) {
            commandExecutor = this.changePasswordConfirmForgotCommandExecutor;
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
