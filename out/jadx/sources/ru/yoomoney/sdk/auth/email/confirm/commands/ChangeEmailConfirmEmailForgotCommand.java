package ru.yoomoney.sdk.auth.email.confirm.commands;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeConfirmEmailForgotResponse;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeConfirmEmailForgotSuccessResponse;
import ru.yoomoney.sdk.auth.qrAuth.QrAuthDeclineWorkerKt;
import ru.yoomoney.sdk.march.Command;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u0002H\u00010\u0003B'\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0018\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0004\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0002\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR&\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0004\u0012\u0004\u0012\u00028\u00000\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lru/yoomoney/sdk/auth/email/confirm/commands/ChangeEmailConfirmEmailForgotCommand;", "ACTION", "", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/api/Result;", "Lru/yoomoney/sdk/auth/api/account/emailChange/method/EmailChangeConfirmEmailForgotSuccessResponse;", QrAuthDeclineWorkerKt.KEY_PROCESS_ID, "", "transform", "Lkotlin/Function1;", "Lru/yoomoney/sdk/auth/api/account/emailChange/method/EmailChangeConfirmEmailForgotResponse;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getProcessId", "()Ljava/lang/String;", "getTransform", "()Lkotlin/jvm/functions/Function1;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ChangeEmailConfirmEmailForgotCommand<ACTION> implements Command<Result<? extends EmailChangeConfirmEmailForgotSuccessResponse>, ACTION> {

    @NotNull
    private final String processId;

    @NotNull
    private final Function1<Result<? extends EmailChangeConfirmEmailForgotResponse>, ACTION> transform;

    /* JADX WARN: Multi-variable type inference failed */
    public ChangeEmailConfirmEmailForgotCommand(@NotNull String processId, @NotNull Function1<? super Result<? extends EmailChangeConfirmEmailForgotResponse>, ? extends ACTION> transform) {
        Intrinsics.m151744j(processId, "processId");
        Intrinsics.m151744j(transform, "transform");
        this.processId = processId;
        this.transform = transform;
    }

    @NotNull
    public final String getProcessId() {
        return this.processId;
    }

    @NotNull
    public Function1<Result<? extends EmailChangeConfirmEmailForgotResponse>, ACTION> getTransform() {
        return this.transform;
    }
}
