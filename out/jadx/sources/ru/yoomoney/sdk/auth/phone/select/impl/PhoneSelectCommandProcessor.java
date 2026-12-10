package ru.yoomoney.sdk.auth.phone.select.impl;

import com.json.sdk.controller.InterfaceC14040f;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.phone.select.PhoneSelect;
import ru.yoomoney.sdk.auth.phone.select.commands.CommandExecutor;
import ru.yoomoney.sdk.auth.phone.select.commands.SetPhoneCommand;
import ru.yoomoney.sdk.march.Command;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u0003¢\u0006\u0002\u0010\u0006J#\u0010\u0007\u001a\u00020\u00042\u0010\u0010\b\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00040\tH\u0096Bø\u0001\u0000¢\u0006\u0002\u0010\nR \u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/select/impl/PhoneSelectCommandProcessor;", "Lru/yoomoney/sdk/auth/phone/select/PhoneSelect$CommandProcessor;", "setPhoneCommandExecutor", "Lru/yoomoney/sdk/auth/phone/select/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/phone/select/PhoneSelect$Action;", "Lru/yoomoney/sdk/auth/phone/select/commands/SetPhoneCommand;", "(Lru/yoomoney/sdk/auth/phone/select/commands/CommandExecutor;)V", "invoke", InterfaceC14040f.b.COMMAND, "Lru/yoomoney/sdk/march/Command;", "(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PhoneSelectCommandProcessor implements PhoneSelect.CommandProcessor {

    @NotNull
    private final CommandExecutor<PhoneSelect.Action, SetPhoneCommand<PhoneSelect.Action>> setPhoneCommandExecutor;

    public PhoneSelectCommandProcessor(@NotNull CommandExecutor<PhoneSelect.Action, SetPhoneCommand<PhoneSelect.Action>> setPhoneCommandExecutor) {
        Intrinsics.m151744j(setPhoneCommandExecutor, "setPhoneCommandExecutor");
        this.setPhoneCommandExecutor = setPhoneCommandExecutor;
    }

    @Override // ru.yoomoney.sdk.auth.phone.select.PhoneSelect.CommandProcessor
    @Nullable
    public Object invoke(@NotNull Command<?, ? extends PhoneSelect.Action> command, @NotNull Continuation<? super PhoneSelect.Action> continuation) {
        if (command instanceof SetPhoneCommand) {
            return this.setPhoneCommandExecutor.execute(command, continuation);
        }
        throw new IllegalStateException(("can't execute command " + command).toString());
    }
}
