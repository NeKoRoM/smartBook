package ru.yoomoney.sdk.auth.phone.confirm.commands;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.account.select.commands.C26180a;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoveryConfirmPhoneResponse;
import ru.yoomoney.sdk.auth.qrAuth.QrAuthDeclineWorkerKt;
import ru.yoomoney.sdk.march.Command;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u0002H\u00010\u0003B/\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0018\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0002\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR&\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00028\u00000\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/confirm/commands/PasswordRecoveryConfirmPhoneCommand;", "ACTION", "", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/api/Result;", "Lru/yoomoney/sdk/auth/api/passwordRecovery/method/PasswordRecoveryConfirmPhoneResponse;", "code", "", QrAuthDeclineWorkerKt.KEY_PROCESS_ID, "transform", "Lkotlin/Function1;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getCode", "()Ljava/lang/String;", "getProcessId", "getTransform", "()Lkotlin/jvm/functions/Function1;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PasswordRecoveryConfirmPhoneCommand<ACTION> implements Command<Result<? extends PasswordRecoveryConfirmPhoneResponse>, ACTION> {

    @NotNull
    private final String code;

    @NotNull
    private final String processId;

    @NotNull
    private final Function1<Result<? extends PasswordRecoveryConfirmPhoneResponse>, ACTION> transform;

    /* JADX WARN: Multi-variable type inference failed */
    public PasswordRecoveryConfirmPhoneCommand(@NotNull String str, @NotNull String str2, @NotNull Function1<? super Result<? extends PasswordRecoveryConfirmPhoneResponse>, ? extends ACTION> function1) {
        C26180a.m166013a(str, "code", str2, QrAuthDeclineWorkerKt.KEY_PROCESS_ID, function1, "transform");
        this.code = str;
        this.processId = str2;
        this.transform = function1;
    }

    @NotNull
    public final String getCode() {
        return this.code;
    }

    @NotNull
    public final String getProcessId() {
        return this.processId;
    }

    @NotNull
    public Function1<Result<? extends PasswordRecoveryConfirmPhoneResponse>, ACTION> getTransform() {
        return this.transform;
    }
}
