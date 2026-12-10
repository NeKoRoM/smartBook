package ru.yoomoney.sdk.auth.phone.enter.impl;

import com.json.sdk.controller.InterfaceC14040f;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.phone.enter.PhoneEnter;
import ru.yoomoney.sdk.auth.phone.enter.commands.CommandExecutor;
import ru.yoomoney.sdk.auth.phone.enter.commands.EnrollmentSetPhoneCommand;
import ru.yoomoney.sdk.auth.phone.enter.commands.MigrationSetPhoneCommand;
import ru.yoomoney.sdk.auth.phone.enter.commands.PasswordRecoverySetPhoneCommand;
import ru.yoomoney.sdk.march.Command;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001BS\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u0003\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070\u0003\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\t0\u0003¢\u0006\u0002\u0010\nJ#\u0010\u000b\u001a\u00020\u00042\u0010\u0010\f\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00040\rH\u0096Bø\u0001\u0000¢\u0006\u0002\u0010\u000eR \u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\t0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/impl/AuthPhoneEnterCommandProcessor;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$CommandProcessor;", "enrollmentCommandExecutor", "Lru/yoomoney/sdk/auth/phone/enter/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action;", "Lru/yoomoney/sdk/auth/phone/enter/commands/EnrollmentSetPhoneCommand;", "migrationCommandExecutor", "Lru/yoomoney/sdk/auth/phone/enter/commands/MigrationSetPhoneCommand;", "passwordRecoveryCommandExecutor", "Lru/yoomoney/sdk/auth/phone/enter/commands/PasswordRecoverySetPhoneCommand;", "(Lru/yoomoney/sdk/auth/phone/enter/commands/CommandExecutor;Lru/yoomoney/sdk/auth/phone/enter/commands/CommandExecutor;Lru/yoomoney/sdk/auth/phone/enter/commands/CommandExecutor;)V", "invoke", InterfaceC14040f.b.COMMAND, "Lru/yoomoney/sdk/march/Command;", "(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AuthPhoneEnterCommandProcessor implements PhoneEnter.CommandProcessor {

    @NotNull
    private final CommandExecutor<PhoneEnter.Action, EnrollmentSetPhoneCommand<PhoneEnter.Action>> enrollmentCommandExecutor;

    @NotNull
    private final CommandExecutor<PhoneEnter.Action, MigrationSetPhoneCommand<PhoneEnter.Action>> migrationCommandExecutor;

    @NotNull
    private final CommandExecutor<PhoneEnter.Action, PasswordRecoverySetPhoneCommand<PhoneEnter.Action>> passwordRecoveryCommandExecutor;

    public AuthPhoneEnterCommandProcessor(@NotNull CommandExecutor<PhoneEnter.Action, EnrollmentSetPhoneCommand<PhoneEnter.Action>> enrollmentCommandExecutor, @NotNull CommandExecutor<PhoneEnter.Action, MigrationSetPhoneCommand<PhoneEnter.Action>> migrationCommandExecutor, @NotNull CommandExecutor<PhoneEnter.Action, PasswordRecoverySetPhoneCommand<PhoneEnter.Action>> passwordRecoveryCommandExecutor) {
        Intrinsics.m151744j(enrollmentCommandExecutor, "enrollmentCommandExecutor");
        Intrinsics.m151744j(migrationCommandExecutor, "migrationCommandExecutor");
        Intrinsics.m151744j(passwordRecoveryCommandExecutor, "passwordRecoveryCommandExecutor");
        this.enrollmentCommandExecutor = enrollmentCommandExecutor;
        this.migrationCommandExecutor = migrationCommandExecutor;
        this.passwordRecoveryCommandExecutor = passwordRecoveryCommandExecutor;
    }

    @Override // ru.yoomoney.sdk.auth.phone.enter.PhoneEnter.CommandProcessor
    @Nullable
    public Object invoke(@NotNull Command<?, ? extends PhoneEnter.Action> command, @NotNull Continuation<? super PhoneEnter.Action> continuation) {
        CommandExecutor commandExecutor;
        if (command instanceof EnrollmentSetPhoneCommand) {
            commandExecutor = this.enrollmentCommandExecutor;
        } else if (command instanceof MigrationSetPhoneCommand) {
            commandExecutor = this.migrationCommandExecutor;
        } else {
            if (!(command instanceof PasswordRecoverySetPhoneCommand)) {
                throw new IllegalStateException(("can't execute command " + command).toString());
            }
            commandExecutor = this.passwordRecoveryCommandExecutor;
        }
        return commandExecutor.execute(command, continuation);
    }
}
