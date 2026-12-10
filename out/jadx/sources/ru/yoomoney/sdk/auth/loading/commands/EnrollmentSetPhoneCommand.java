package ru.yoomoney.sdk.auth.loading.commands;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.PhoneIdentifier;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentSetPhoneResponse;
import ru.yoomoney.sdk.auth.qrAuth.QrAuthDeclineWorkerKt;
import ru.yoomoney.sdk.march.Command;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u0002H\u00010\u0003B/\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0018\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00028\u00000\u000b¢\u0006\u0002\u0010\fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R&\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00028\u00000\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"Lru/yoomoney/sdk/auth/loading/commands/EnrollmentSetPhoneCommand;", "ACTION", "", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/api/Result;", "Lru/yoomoney/sdk/auth/api/enrollment/method/EnrollmentSetPhoneResponse;", QrAuthDeclineWorkerKt.KEY_PROCESS_ID, "", "phoneIdentifier", "Lru/yoomoney/sdk/auth/PhoneIdentifier;", "transform", "Lkotlin/Function1;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/PhoneIdentifier;Lkotlin/jvm/functions/Function1;)V", "getPhoneIdentifier", "()Lru/yoomoney/sdk/auth/PhoneIdentifier;", "getProcessId", "()Ljava/lang/String;", "getTransform", "()Lkotlin/jvm/functions/Function1;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class EnrollmentSetPhoneCommand<ACTION> implements Command<Result<? extends EnrollmentSetPhoneResponse>, ACTION> {

    @NotNull
    private final PhoneIdentifier phoneIdentifier;

    @NotNull
    private final String processId;

    @NotNull
    private final Function1<Result<? extends EnrollmentSetPhoneResponse>, ACTION> transform;

    /* JADX WARN: Multi-variable type inference failed */
    public EnrollmentSetPhoneCommand(@NotNull String processId, @NotNull PhoneIdentifier phoneIdentifier, @NotNull Function1<? super Result<? extends EnrollmentSetPhoneResponse>, ? extends ACTION> transform) {
        Intrinsics.m151744j(processId, "processId");
        Intrinsics.m151744j(phoneIdentifier, "phoneIdentifier");
        Intrinsics.m151744j(transform, "transform");
        this.processId = processId;
        this.phoneIdentifier = phoneIdentifier;
        this.transform = transform;
    }

    @NotNull
    public final PhoneIdentifier getPhoneIdentifier() {
        return this.phoneIdentifier;
    }

    @NotNull
    public final String getProcessId() {
        return this.processId;
    }

    @NotNull
    public Function1<Result<? extends EnrollmentSetPhoneResponse>, ACTION> getTransform() {
        return this.transform;
    }
}
