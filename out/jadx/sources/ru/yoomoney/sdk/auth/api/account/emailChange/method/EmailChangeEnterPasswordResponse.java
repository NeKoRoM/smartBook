package ru.yoomoney.sdk.auth.api.account.emailChange.method;

import com.google.gson.annotations.JsonAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ru.yoomoney.sdk.auth.api.account.emailChange.deserializer.EnterPasswordResponseDeserializer;

/* JADX INFO: loaded from: classes7.dex */
@JsonAdapter(EnterPasswordResponseDeserializer.class)
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0003\u0004¨\u0006\u0005"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/account/emailChange/method/EmailChangeEnterPasswordResponse;", "", "()V", "Lru/yoomoney/sdk/auth/api/account/emailChange/method/EmailChangeEnterPasswordErrorResponse;", "Lru/yoomoney/sdk/auth/api/account/emailChange/method/EmailChangeEnterPasswordSuccessResponse;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public abstract class EmailChangeEnterPasswordResponse {
    private EmailChangeEnterPasswordResponse() {
    }

    public /* synthetic */ EmailChangeEnterPasswordResponse(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
