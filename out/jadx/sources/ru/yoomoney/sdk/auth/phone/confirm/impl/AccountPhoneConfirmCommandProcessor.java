package ru.yoomoney.sdk.auth.phone.confirm.impl;

import com.json.sdk.controller.InterfaceC14040f;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.phone.confirm.PhoneConfirm;
import ru.yoomoney.sdk.auth.phone.confirm.commands.ChangeEmailConfirmPhoneCommand;
import ru.yoomoney.sdk.auth.phone.confirm.commands.ChangeEmailConfirmPhoneForgotCommand;
import ru.yoomoney.sdk.auth.phone.confirm.commands.ChangeEmailConfirmPhoneResendCommand;
import ru.yoomoney.sdk.auth.phone.confirm.commands.ChangePasswordConfirmPhoneCommand;
import ru.yoomoney.sdk.auth.phone.confirm.commands.ChangePasswordConfirmPhoneForgotCommand;
import ru.yoomoney.sdk.auth.phone.confirm.commands.ChangePasswordConfirmPhoneResendCommand;
import ru.yoomoney.sdk.auth.phone.confirm.commands.ChangePhoneConfirmPhoneCommand;
import ru.yoomoney.sdk.auth.phone.confirm.commands.ChangePhoneConfirmPhoneForgotCommand;
import ru.yoomoney.sdk.auth.phone.confirm.commands.ChangePhoneConfirmPhoneResendCommand;
import ru.yoomoney.sdk.auth.phone.confirm.commands.CommandExecutor;
import ru.yoomoney.sdk.auth.phone.confirm.commands.PasswordRecoveryConfirmPhoneCommand;
import ru.yoomoney.sdk.auth.phone.confirm.commands.PasswordRecoveryConfirmPhoneResendCommand;
import ru.yoomoney.sdk.march.Command;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B£\u0002\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u0003\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070\u0003\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\t0\u0003\u0012\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b0\u0003\u0012\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\r0\u0003\u0012\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000f0\u0003\u0012\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00110\u0003\u0012\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00130\u0003\u0012\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00150\u0003\u0012\u0018\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00170\u0003\u0012\u0018\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00190\u0003¢\u0006\u0002\u0010\u001aJ#\u0010\u001b\u001a\u00020\u00042\u0010\u0010\u001c\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00040\u001dH\u0096Bø\u0001\u0000¢\u0006\u0002\u0010\u001eR \u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\t0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00110\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00150\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00130\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000f0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\r0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00170\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00190\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/confirm/impl/AccountPhoneConfirmCommandProcessor;", "Lru/yoomoney/sdk/auth/phone/confirm/PhoneConfirm$CommandProcessor;", "changeEmailConfirmPhoneCommandExecutor", "Lru/yoomoney/sdk/auth/phone/confirm/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/phone/confirm/PhoneConfirm$Action;", "Lru/yoomoney/sdk/auth/phone/confirm/commands/ChangeEmailConfirmPhoneCommand;", "changeEmailConfirmPhoneResendCommandExecutor", "Lru/yoomoney/sdk/auth/phone/confirm/commands/ChangeEmailConfirmPhoneResendCommand;", "changeEmailConfirmForgotCommandExecutor", "Lru/yoomoney/sdk/auth/phone/confirm/commands/ChangeEmailConfirmPhoneForgotCommand;", "changePhoneConfirmPhoneCommandExecutor", "Lru/yoomoney/sdk/auth/phone/confirm/commands/ChangePhoneConfirmPhoneCommand;", "changePhoneConfirmPhoneResendCommandExecutor", "Lru/yoomoney/sdk/auth/phone/confirm/commands/ChangePhoneConfirmPhoneResendCommand;", "changePhoneConfirmForgotCommandExecutor", "Lru/yoomoney/sdk/auth/phone/confirm/commands/ChangePhoneConfirmPhoneForgotCommand;", "changePasswordConfirmPhoneCommandExecutor", "Lru/yoomoney/sdk/auth/phone/confirm/commands/ChangePasswordConfirmPhoneCommand;", "changePasswordConfirmPhoneResendCommandExecutor", "Lru/yoomoney/sdk/auth/phone/confirm/commands/ChangePasswordConfirmPhoneResendCommand;", "changePasswordConfirmPhoneForgotCommandExecutor", "Lru/yoomoney/sdk/auth/phone/confirm/commands/ChangePasswordConfirmPhoneForgotCommand;", "passwordRecoveryPhoneCommandExecutor", "Lru/yoomoney/sdk/auth/phone/confirm/commands/PasswordRecoveryConfirmPhoneCommand;", "passwordRecoveryPhoneResendCommandExecutor", "Lru/yoomoney/sdk/auth/phone/confirm/commands/PasswordRecoveryConfirmPhoneResendCommand;", "(Lru/yoomoney/sdk/auth/phone/confirm/commands/CommandExecutor;Lru/yoomoney/sdk/auth/phone/confirm/commands/CommandExecutor;Lru/yoomoney/sdk/auth/phone/confirm/commands/CommandExecutor;Lru/yoomoney/sdk/auth/phone/confirm/commands/CommandExecutor;Lru/yoomoney/sdk/auth/phone/confirm/commands/CommandExecutor;Lru/yoomoney/sdk/auth/phone/confirm/commands/CommandExecutor;Lru/yoomoney/sdk/auth/phone/confirm/commands/CommandExecutor;Lru/yoomoney/sdk/auth/phone/confirm/commands/CommandExecutor;Lru/yoomoney/sdk/auth/phone/confirm/commands/CommandExecutor;Lru/yoomoney/sdk/auth/phone/confirm/commands/CommandExecutor;Lru/yoomoney/sdk/auth/phone/confirm/commands/CommandExecutor;)V", "invoke", InterfaceC14040f.b.COMMAND, "Lru/yoomoney/sdk/march/Command;", "(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AccountPhoneConfirmCommandProcessor implements PhoneConfirm.CommandProcessor {

    @NotNull
    private final CommandExecutor<PhoneConfirm.Action, ChangeEmailConfirmPhoneForgotCommand<PhoneConfirm.Action>> changeEmailConfirmForgotCommandExecutor;

    @NotNull
    private final CommandExecutor<PhoneConfirm.Action, ChangeEmailConfirmPhoneCommand<PhoneConfirm.Action>> changeEmailConfirmPhoneCommandExecutor;

    @NotNull
    private final CommandExecutor<PhoneConfirm.Action, ChangeEmailConfirmPhoneResendCommand<PhoneConfirm.Action>> changeEmailConfirmPhoneResendCommandExecutor;

    @NotNull
    private final CommandExecutor<PhoneConfirm.Action, ChangePasswordConfirmPhoneCommand<PhoneConfirm.Action>> changePasswordConfirmPhoneCommandExecutor;

    @NotNull
    private final CommandExecutor<PhoneConfirm.Action, ChangePasswordConfirmPhoneForgotCommand<PhoneConfirm.Action>> changePasswordConfirmPhoneForgotCommandExecutor;

    @NotNull
    private final CommandExecutor<PhoneConfirm.Action, ChangePasswordConfirmPhoneResendCommand<PhoneConfirm.Action>> changePasswordConfirmPhoneResendCommandExecutor;

    @NotNull
    private final CommandExecutor<PhoneConfirm.Action, ChangePhoneConfirmPhoneForgotCommand<PhoneConfirm.Action>> changePhoneConfirmForgotCommandExecutor;

    @NotNull
    private final CommandExecutor<PhoneConfirm.Action, ChangePhoneConfirmPhoneCommand<PhoneConfirm.Action>> changePhoneConfirmPhoneCommandExecutor;

    @NotNull
    private final CommandExecutor<PhoneConfirm.Action, ChangePhoneConfirmPhoneResendCommand<PhoneConfirm.Action>> changePhoneConfirmPhoneResendCommandExecutor;

    @NotNull
    private final CommandExecutor<PhoneConfirm.Action, PasswordRecoveryConfirmPhoneCommand<PhoneConfirm.Action>> passwordRecoveryPhoneCommandExecutor;

    @NotNull
    private final CommandExecutor<PhoneConfirm.Action, PasswordRecoveryConfirmPhoneResendCommand<PhoneConfirm.Action>> passwordRecoveryPhoneResendCommandExecutor;

    public AccountPhoneConfirmCommandProcessor(@NotNull CommandExecutor<PhoneConfirm.Action, ChangeEmailConfirmPhoneCommand<PhoneConfirm.Action>> changeEmailConfirmPhoneCommandExecutor, @NotNull CommandExecutor<PhoneConfirm.Action, ChangeEmailConfirmPhoneResendCommand<PhoneConfirm.Action>> changeEmailConfirmPhoneResendCommandExecutor, @NotNull CommandExecutor<PhoneConfirm.Action, ChangeEmailConfirmPhoneForgotCommand<PhoneConfirm.Action>> changeEmailConfirmForgotCommandExecutor, @NotNull CommandExecutor<PhoneConfirm.Action, ChangePhoneConfirmPhoneCommand<PhoneConfirm.Action>> changePhoneConfirmPhoneCommandExecutor, @NotNull CommandExecutor<PhoneConfirm.Action, ChangePhoneConfirmPhoneResendCommand<PhoneConfirm.Action>> changePhoneConfirmPhoneResendCommandExecutor, @NotNull CommandExecutor<PhoneConfirm.Action, ChangePhoneConfirmPhoneForgotCommand<PhoneConfirm.Action>> changePhoneConfirmForgotCommandExecutor, @NotNull CommandExecutor<PhoneConfirm.Action, ChangePasswordConfirmPhoneCommand<PhoneConfirm.Action>> changePasswordConfirmPhoneCommandExecutor, @NotNull CommandExecutor<PhoneConfirm.Action, ChangePasswordConfirmPhoneResendCommand<PhoneConfirm.Action>> changePasswordConfirmPhoneResendCommandExecutor, @NotNull CommandExecutor<PhoneConfirm.Action, ChangePasswordConfirmPhoneForgotCommand<PhoneConfirm.Action>> changePasswordConfirmPhoneForgotCommandExecutor, @NotNull CommandExecutor<PhoneConfirm.Action, PasswordRecoveryConfirmPhoneCommand<PhoneConfirm.Action>> passwordRecoveryPhoneCommandExecutor, @NotNull CommandExecutor<PhoneConfirm.Action, PasswordRecoveryConfirmPhoneResendCommand<PhoneConfirm.Action>> passwordRecoveryPhoneResendCommandExecutor) {
        Intrinsics.m151744j(changeEmailConfirmPhoneCommandExecutor, "changeEmailConfirmPhoneCommandExecutor");
        Intrinsics.m151744j(changeEmailConfirmPhoneResendCommandExecutor, "changeEmailConfirmPhoneResendCommandExecutor");
        Intrinsics.m151744j(changeEmailConfirmForgotCommandExecutor, "changeEmailConfirmForgotCommandExecutor");
        Intrinsics.m151744j(changePhoneConfirmPhoneCommandExecutor, "changePhoneConfirmPhoneCommandExecutor");
        Intrinsics.m151744j(changePhoneConfirmPhoneResendCommandExecutor, "changePhoneConfirmPhoneResendCommandExecutor");
        Intrinsics.m151744j(changePhoneConfirmForgotCommandExecutor, "changePhoneConfirmForgotCommandExecutor");
        Intrinsics.m151744j(changePasswordConfirmPhoneCommandExecutor, "changePasswordConfirmPhoneCommandExecutor");
        Intrinsics.m151744j(changePasswordConfirmPhoneResendCommandExecutor, "changePasswordConfirmPhoneResendCommandExecutor");
        Intrinsics.m151744j(changePasswordConfirmPhoneForgotCommandExecutor, "changePasswordConfirmPhoneForgotCommandExecutor");
        Intrinsics.m151744j(passwordRecoveryPhoneCommandExecutor, "passwordRecoveryPhoneCommandExecutor");
        Intrinsics.m151744j(passwordRecoveryPhoneResendCommandExecutor, "passwordRecoveryPhoneResendCommandExecutor");
        this.changeEmailConfirmPhoneCommandExecutor = changeEmailConfirmPhoneCommandExecutor;
        this.changeEmailConfirmPhoneResendCommandExecutor = changeEmailConfirmPhoneResendCommandExecutor;
        this.changeEmailConfirmForgotCommandExecutor = changeEmailConfirmForgotCommandExecutor;
        this.changePhoneConfirmPhoneCommandExecutor = changePhoneConfirmPhoneCommandExecutor;
        this.changePhoneConfirmPhoneResendCommandExecutor = changePhoneConfirmPhoneResendCommandExecutor;
        this.changePhoneConfirmForgotCommandExecutor = changePhoneConfirmForgotCommandExecutor;
        this.changePasswordConfirmPhoneCommandExecutor = changePasswordConfirmPhoneCommandExecutor;
        this.changePasswordConfirmPhoneResendCommandExecutor = changePasswordConfirmPhoneResendCommandExecutor;
        this.changePasswordConfirmPhoneForgotCommandExecutor = changePasswordConfirmPhoneForgotCommandExecutor;
        this.passwordRecoveryPhoneCommandExecutor = passwordRecoveryPhoneCommandExecutor;
        this.passwordRecoveryPhoneResendCommandExecutor = passwordRecoveryPhoneResendCommandExecutor;
    }

    @Override // ru.yoomoney.sdk.auth.phone.confirm.PhoneConfirm.CommandProcessor
    @Nullable
    public Object invoke(@NotNull Command<?, ? extends PhoneConfirm.Action> command, @NotNull Continuation<? super PhoneConfirm.Action> continuation) {
        CommandExecutor commandExecutor;
        if (command instanceof ChangeEmailConfirmPhoneCommand) {
            commandExecutor = this.changeEmailConfirmPhoneCommandExecutor;
        } else if (command instanceof ChangeEmailConfirmPhoneResendCommand) {
            commandExecutor = this.changeEmailConfirmPhoneResendCommandExecutor;
        } else if (command instanceof ChangeEmailConfirmPhoneForgotCommand) {
            commandExecutor = this.changeEmailConfirmForgotCommandExecutor;
        } else if (command instanceof ChangePhoneConfirmPhoneCommand) {
            commandExecutor = this.changePhoneConfirmPhoneCommandExecutor;
        } else if (command instanceof ChangePhoneConfirmPhoneResendCommand) {
            commandExecutor = this.changePhoneConfirmPhoneResendCommandExecutor;
        } else if (command instanceof ChangePhoneConfirmPhoneForgotCommand) {
            commandExecutor = this.changePhoneConfirmForgotCommandExecutor;
        } else if (command instanceof ChangePasswordConfirmPhoneCommand) {
            commandExecutor = this.changePasswordConfirmPhoneCommandExecutor;
        } else if (command instanceof ChangePasswordConfirmPhoneResendCommand) {
            commandExecutor = this.changePasswordConfirmPhoneResendCommandExecutor;
        } else if (command instanceof ChangePasswordConfirmPhoneForgotCommand) {
            commandExecutor = this.changePasswordConfirmPhoneForgotCommandExecutor;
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
