package ru.yoomoney.sdk.auth.phone.enter.commands;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.account.phoneChange.method.PhoneChangeSetPhoneResponse;
import ru.yoomoney.sdk.auth.api.model.CountryCallingCode;
import ru.yoomoney.sdk.auth.qrAuth.QrAuthDeclineWorkerKt;
import ru.yoomoney.sdk.march.Command;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u0002H\u00010\u0003B7\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00028\u00000\f¢\u0006\u0002\u0010\rR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R&\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00028\u00000\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/commands/PhoneChangeSetPhoneCommand;", "ACTION", "", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/api/Result;", "Lru/yoomoney/sdk/auth/api/account/phoneChange/method/PhoneChangeSetPhoneResponse;", QrAuthDeclineWorkerKt.KEY_PROCESS_ID, "", "selectedCountry", "Lru/yoomoney/sdk/auth/api/model/CountryCallingCode;", "phone", "transform", "Lkotlin/Function1;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/model/CountryCallingCode;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getPhone", "()Ljava/lang/String;", "getProcessId", "getSelectedCountry", "()Lru/yoomoney/sdk/auth/api/model/CountryCallingCode;", "getTransform", "()Lkotlin/jvm/functions/Function1;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PhoneChangeSetPhoneCommand<ACTION> implements Command<Result<? extends PhoneChangeSetPhoneResponse>, ACTION> {

    @NotNull
    private final String phone;

    @NotNull
    private final String processId;

    @NotNull
    private final CountryCallingCode selectedCountry;

    @NotNull
    private final Function1<Result<? extends PhoneChangeSetPhoneResponse>, ACTION> transform;

    /* JADX WARN: Multi-variable type inference failed */
    public PhoneChangeSetPhoneCommand(@NotNull String processId, @NotNull CountryCallingCode selectedCountry, @NotNull String phone, @NotNull Function1<? super Result<? extends PhoneChangeSetPhoneResponse>, ? extends ACTION> transform) {
        Intrinsics.m151744j(processId, "processId");
        Intrinsics.m151744j(selectedCountry, "selectedCountry");
        Intrinsics.m151744j(phone, "phone");
        Intrinsics.m151744j(transform, "transform");
        this.processId = processId;
        this.selectedCountry = selectedCountry;
        this.phone = phone;
        this.transform = transform;
    }

    @NotNull
    public final String getPhone() {
        return this.phone;
    }

    @NotNull
    public final String getProcessId() {
        return this.processId;
    }

    @NotNull
    public final CountryCallingCode getSelectedCountry() {
        return this.selectedCountry;
    }

    @NotNull
    public Function1<Result<? extends PhoneChangeSetPhoneResponse>, ACTION> getTransform() {
        return this.transform;
    }
}
