package ru.yoomoney.sdk.auth.password.enter.commands;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeEnterPasswordResponse;
import ru.yoomoney.sdk.auth.api.account.select.commands.C26180a;
import ru.yoomoney.sdk.auth.qrAuth.QrAuthDeclineWorkerKt;
import ru.yoomoney.sdk.march.Command;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u0002H\u00010\u0003B/\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0018\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0002\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR&\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00028\u00000\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/password/enter/commands/ChangePasswordEnterPasswordCommand;", "ACTION", "", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/api/Result;", "Lru/yoomoney/sdk/auth/api/account/passwordChange/method/PasswordChangeEnterPasswordResponse;", "password", "", QrAuthDeclineWorkerKt.KEY_PROCESS_ID, "transform", "Lkotlin/Function1;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getPassword", "()Ljava/lang/String;", "getProcessId", "getTransform", "()Lkotlin/jvm/functions/Function1;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ChangePasswordEnterPasswordCommand<ACTION> implements Command<Result<? extends PasswordChangeEnterPasswordResponse>, ACTION> {

    @NotNull
    private final String password;

    @NotNull
    private final String processId;

    @NotNull
    private final Function1<Result<? extends PasswordChangeEnterPasswordResponse>, ACTION> transform;

    /* JADX WARN: Multi-variable type inference failed */
    public ChangePasswordEnterPasswordCommand(@NotNull String str, @NotNull String str2, @NotNull Function1<? super Result<? extends PasswordChangeEnterPasswordResponse>, ? extends ACTION> function1) {
        C26180a.m166013a(str, "password", str2, QrAuthDeclineWorkerKt.KEY_PROCESS_ID, function1, "transform");
        this.password = str;
        this.processId = str2;
        this.transform = function1;
    }

    @NotNull
    public final String getPassword() {
        return this.password;
    }

    @NotNull
    public final String getProcessId() {
        return this.processId;
    }

    @NotNull
    public Function1<Result<? extends PasswordChangeEnterPasswordResponse>, ACTION> getTransform() {
        return this.transform;
    }
}
