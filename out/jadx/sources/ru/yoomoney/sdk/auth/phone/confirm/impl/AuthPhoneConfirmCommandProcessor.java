package ru.yoomoney.sdk.auth.phone.confirm.impl;

import com.json.sdk.controller.InterfaceC14040f;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.phone.confirm.PhoneConfirm;
import ru.yoomoney.sdk.auth.phone.confirm.commands.CommandExecutor;
import ru.yoomoney.sdk.auth.phone.confirm.commands.EnrollmentConfirmPhoneCommand;
import ru.yoomoney.sdk.auth.phone.confirm.commands.EnrollmentConfirmPhoneResendCommand;
import ru.yoomoney.sdk.auth.phone.confirm.commands.LoginConfirmPhoneCommand;
import ru.yoomoney.sdk.auth.phone.confirm.commands.LoginConfirmPhoneResendCommand;
import ru.yoomoney.sdk.auth.phone.confirm.commands.MigrationConfirmPhoneCommand;
import ru.yoomoney.sdk.auth.phone.confirm.commands.MigrationConfirmPhoneResendCommand;
import ru.yoomoney.sdk.auth.phone.confirm.commands.PasswordRecoveryConfirmPhoneCommand;
import ru.yoomoney.sdk.auth.phone.confirm.commands.PasswordRecoveryConfirmPhoneResendCommand;
import ru.yoomoney.sdk.march.Command;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001BÕ\u0001\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u0003\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070\u0003\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\t0\u0003\u0012\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b0\u0003\u0012\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\r0\u0003\u0012\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000f0\u0003\u0012\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00110\u0003\u0012\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00130\u0003¢\u0006\u0002\u0010\u0014J#\u0010\u0015\u001a\u00020\u00042\u0010\u0010\u0016\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00040\u0017H\u0096Bø\u0001\u0000¢\u0006\u0002\u0010\u0018R \u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\t0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\r0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000f0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00110\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00130\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0019"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/confirm/impl/AuthPhoneConfirmCommandProcessor;", "Lru/yoomoney/sdk/auth/phone/confirm/PhoneConfirm$CommandProcessor;", "loginConfirmPhoneCommandExecutor", "Lru/yoomoney/sdk/auth/phone/confirm/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/phone/confirm/PhoneConfirm$Action;", "Lru/yoomoney/sdk/auth/phone/confirm/commands/LoginConfirmPhoneCommand;", "loginConfirmPhoneResendCommandExecutor", "Lru/yoomoney/sdk/auth/phone/confirm/commands/LoginConfirmPhoneResendCommand;", "enrollmentConfirmPhoneCommandExecutor", "Lru/yoomoney/sdk/auth/phone/confirm/commands/EnrollmentConfirmPhoneCommand;", "enrollmentConfirmPhoneResendCommandExecutor", "Lru/yoomoney/sdk/auth/phone/confirm/commands/EnrollmentConfirmPhoneResendCommand;", "migrationConfirmPhoneCommandExecutor", "Lru/yoomoney/sdk/auth/phone/confirm/commands/MigrationConfirmPhoneCommand;", "migrationConfirmPhoneResendCommandExecutor", "Lru/yoomoney/sdk/auth/phone/confirm/commands/MigrationConfirmPhoneResendCommand;", "passwordRecoveryPhoneCommandExecutor", "Lru/yoomoney/sdk/auth/phone/confirm/commands/PasswordRecoveryConfirmPhoneCommand;", "passwordRecoveryPhoneResendCommandExecutor", "Lru/yoomoney/sdk/auth/phone/confirm/commands/PasswordRecoveryConfirmPhoneResendCommand;", "(Lru/yoomoney/sdk/auth/phone/confirm/commands/CommandExecutor;Lru/yoomoney/sdk/auth/phone/confirm/commands/CommandExecutor;Lru/yoomoney/sdk/auth/phone/confirm/commands/CommandExecutor;Lru/yoomoney/sdk/auth/phone/confirm/commands/CommandExecutor;Lru/yoomoney/sdk/auth/phone/confirm/commands/CommandExecutor;Lru/yoomoney/sdk/auth/phone/confirm/commands/CommandExecutor;Lru/yoomoney/sdk/auth/phone/confirm/commands/CommandExecutor;Lru/yoomoney/sdk/auth/phone/confirm/commands/CommandExecutor;)V", "invoke", InterfaceC14040f.b.COMMAND, "Lru/yoomoney/sdk/march/Command;", "(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AuthPhoneConfirmCommandProcessor implements PhoneConfirm.CommandProcessor {

    @NotNull
    private final CommandExecutor<PhoneConfirm.Action, EnrollmentConfirmPhoneCommand<PhoneConfirm.Action>> enrollmentConfirmPhoneCommandExecutor;

    @NotNull
    private final CommandExecutor<PhoneConfirm.Action, EnrollmentConfirmPhoneResendCommand<PhoneConfirm.Action>> enrollmentConfirmPhoneResendCommandExecutor;

    @NotNull
    private final CommandExecutor<PhoneConfirm.Action, LoginConfirmPhoneCommand<PhoneConfirm.Action>> loginConfirmPhoneCommandExecutor;

    @NotNull
    private final CommandExecutor<PhoneConfirm.Action, LoginConfirmPhoneResendCommand<PhoneConfirm.Action>> loginConfirmPhoneResendCommandExecutor;

    @NotNull
    private final CommandExecutor<PhoneConfirm.Action, MigrationConfirmPhoneCommand<PhoneConfirm.Action>> migrationConfirmPhoneCommandExecutor;

    @NotNull
    private final CommandExecutor<PhoneConfirm.Action, MigrationConfirmPhoneResendCommand<PhoneConfirm.Action>> migrationConfirmPhoneResendCommandExecutor;

    @NotNull
    private final CommandExecutor<PhoneConfirm.Action, PasswordRecoveryConfirmPhoneCommand<PhoneConfirm.Action>> passwordRecoveryPhoneCommandExecutor;

    @NotNull
    private final CommandExecutor<PhoneConfirm.Action, PasswordRecoveryConfirmPhoneResendCommand<PhoneConfirm.Action>> passwordRecoveryPhoneResendCommandExecutor;

    public AuthPhoneConfirmCommandProcessor(@NotNull CommandExecutor<PhoneConfirm.Action, LoginConfirmPhoneCommand<PhoneConfirm.Action>> loginConfirmPhoneCommandExecutor, @NotNull CommandExecutor<PhoneConfirm.Action, LoginConfirmPhoneResendCommand<PhoneConfirm.Action>> loginConfirmPhoneResendCommandExecutor, @NotNull CommandExecutor<PhoneConfirm.Action, EnrollmentConfirmPhoneCommand<PhoneConfirm.Action>> enrollmentConfirmPhoneCommandExecutor, @NotNull CommandExecutor<PhoneConfirm.Action, EnrollmentConfirmPhoneResendCommand<PhoneConfirm.Action>> enrollmentConfirmPhoneResendCommandExecutor, @NotNull CommandExecutor<PhoneConfirm.Action, MigrationConfirmPhoneCommand<PhoneConfirm.Action>> migrationConfirmPhoneCommandExecutor, @NotNull CommandExecutor<PhoneConfirm.Action, MigrationConfirmPhoneResendCommand<PhoneConfirm.Action>> migrationConfirmPhoneResendCommandExecutor, @NotNull CommandExecutor<PhoneConfirm.Action, PasswordRecoveryConfirmPhoneCommand<PhoneConfirm.Action>> passwordRecoveryPhoneCommandExecutor, @NotNull CommandExecutor<PhoneConfirm.Action, PasswordRecoveryConfirmPhoneResendCommand<PhoneConfirm.Action>> passwordRecoveryPhoneResendCommandExecutor) {
        Intrinsics.m151744j(loginConfirmPhoneCommandExecutor, "loginConfirmPhoneCommandExecutor");
        Intrinsics.m151744j(loginConfirmPhoneResendCommandExecutor, "loginConfirmPhoneResendCommandExecutor");
        Intrinsics.m151744j(enrollmentConfirmPhoneCommandExecutor, "enrollmentConfirmPhoneCommandExecutor");
        Intrinsics.m151744j(enrollmentConfirmPhoneResendCommandExecutor, "enrollmentConfirmPhoneResendCommandExecutor");
        Intrinsics.m151744j(migrationConfirmPhoneCommandExecutor, "migrationConfirmPhoneCommandExecutor");
        Intrinsics.m151744j(migrationConfirmPhoneResendCommandExecutor, "migrationConfirmPhoneResendCommandExecutor");
        Intrinsics.m151744j(passwordRecoveryPhoneCommandExecutor, "passwordRecoveryPhoneCommandExecutor");
        Intrinsics.m151744j(passwordRecoveryPhoneResendCommandExecutor, "passwordRecoveryPhoneResendCommandExecutor");
        this.loginConfirmPhoneCommandExecutor = loginConfirmPhoneCommandExecutor;
        this.loginConfirmPhoneResendCommandExecutor = loginConfirmPhoneResendCommandExecutor;
        this.enrollmentConfirmPhoneCommandExecutor = enrollmentConfirmPhoneCommandExecutor;
        this.enrollmentConfirmPhoneResendCommandExecutor = enrollmentConfirmPhoneResendCommandExecutor;
        this.migrationConfirmPhoneCommandExecutor = migrationConfirmPhoneCommandExecutor;
        this.migrationConfirmPhoneResendCommandExecutor = migrationConfirmPhoneResendCommandExecutor;
        this.passwordRecoveryPhoneCommandExecutor = passwordRecoveryPhoneCommandExecutor;
        this.passwordRecoveryPhoneResendCommandExecutor = passwordRecoveryPhoneResendCommandExecutor;
    }

    @Override // ru.yoomoney.sdk.auth.phone.confirm.PhoneConfirm.CommandProcessor
    @Nullable
    public Object invoke(@NotNull Command<?, ? extends PhoneConfirm.Action> command, @NotNull Continuation<? super PhoneConfirm.Action> continuation) {
        CommandExecutor commandExecutor;
        if (command instanceof LoginConfirmPhoneCommand) {
            commandExecutor = this.loginConfirmPhoneCommandExecutor;
        } else if (command instanceof LoginConfirmPhoneResendCommand) {
            commandExecutor = this.loginConfirmPhoneResendCommandExecutor;
        } else if (command instanceof EnrollmentConfirmPhoneCommand) {
            commandExecutor = this.enrollmentConfirmPhoneCommandExecutor;
        } else if (command instanceof EnrollmentConfirmPhoneResendCommand) {
            commandExecutor = this.enrollmentConfirmPhoneResendCommandExecutor;
        } else if (command instanceof MigrationConfirmPhoneCommand) {
            commandExecutor = this.migrationConfirmPhoneCommandExecutor;
        } else if (command instanceof MigrationConfirmPhoneResendCommand) {
            commandExecutor = this.migrationConfirmPhoneResendCommandExecutor;
        } else if (command instanceof PasswordRecoveryConfirmPhoneCommand) {
            commandExecutor = this.passwordRecoveryPhoneCommandExecutor;
        } else {
            if (!(command instanceof PasswordRecoveryConfirmPhoneResendCommand)) {
                throw new IllegalStateException(("can't execute command " + command).toString());
            }
            commandExecutor = this.passwordRecoveryPhoneResendCommandExecutor;
        }
        return commandExecutor.execute(command, continuation);
    }
}
