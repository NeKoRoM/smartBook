package ru.yoomoney.sdk.auth.email.enter.impl;

import com.json.sdk.controller.InterfaceC14040f;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.email.enter.EmailEnter;
import ru.yoomoney.sdk.auth.email.enter.commands.CommandExecutor;
import ru.yoomoney.sdk.auth.email.enter.commands.EnrollmentSetEmailCommand;
import ru.yoomoney.sdk.auth.email.enter.commands.MigrationSetEmailCommand;
import ru.yoomoney.sdk.march.Command;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B9\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u0003\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070\u0003¢\u0006\u0002\u0010\bJ#\u0010\t\u001a\u00020\u00042\u0010\u0010\n\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00040\u000bH\u0096Bø\u0001\u0000¢\u0006\u0002\u0010\fR \u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, m150671d2 = {"Lru/yoomoney/sdk/auth/email/enter/impl/AuthEmailEnterCommandProcessor;", "Lru/yoomoney/sdk/auth/email/enter/EmailEnter$CommandProcessor;", "enrollmentCommandExecutor", "Lru/yoomoney/sdk/auth/email/enter/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/email/enter/EmailEnter$Action;", "Lru/yoomoney/sdk/auth/email/enter/commands/EnrollmentSetEmailCommand;", "migrationCommandExecutor", "Lru/yoomoney/sdk/auth/email/enter/commands/MigrationSetEmailCommand;", "(Lru/yoomoney/sdk/auth/email/enter/commands/CommandExecutor;Lru/yoomoney/sdk/auth/email/enter/commands/CommandExecutor;)V", "invoke", InterfaceC14040f.b.COMMAND, "Lru/yoomoney/sdk/march/Command;", "(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AuthEmailEnterCommandProcessor implements EmailEnter.CommandProcessor {

    @NotNull
    private final CommandExecutor<EmailEnter.Action, EnrollmentSetEmailCommand<EmailEnter.Action>> enrollmentCommandExecutor;

    @NotNull
    private final CommandExecutor<EmailEnter.Action, MigrationSetEmailCommand<EmailEnter.Action>> migrationCommandExecutor;

    public AuthEmailEnterCommandProcessor(@NotNull CommandExecutor<EmailEnter.Action, EnrollmentSetEmailCommand<EmailEnter.Action>> enrollmentCommandExecutor, @NotNull CommandExecutor<EmailEnter.Action, MigrationSetEmailCommand<EmailEnter.Action>> migrationCommandExecutor) {
        Intrinsics.m151744j(enrollmentCommandExecutor, "enrollmentCommandExecutor");
        Intrinsics.m151744j(migrationCommandExecutor, "migrationCommandExecutor");
        this.enrollmentCommandExecutor = enrollmentCommandExecutor;
        this.migrationCommandExecutor = migrationCommandExecutor;
    }

    @Override // ru.yoomoney.sdk.auth.email.enter.EmailEnter.CommandProcessor
    @Nullable
    public Object invoke(@NotNull Command<?, ? extends EmailEnter.Action> command, @NotNull Continuation<? super EmailEnter.Action> continuation) {
        CommandExecutor commandExecutor;
        if (command instanceof EnrollmentSetEmailCommand) {
            commandExecutor = this.enrollmentCommandExecutor;
        } else {
            if (!(command instanceof MigrationSetEmailCommand)) {
                throw new IllegalStateException(("can't execute command " + command).toString());
            }
            commandExecutor = this.migrationCommandExecutor;
        }
        return commandExecutor.execute(command, continuation);
    }
}
