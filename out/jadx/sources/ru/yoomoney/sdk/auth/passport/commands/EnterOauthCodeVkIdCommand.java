package ru.yoomoney.sdk.auth.passport.commands;

import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.account.select.commands.C26180a;
import ru.yoomoney.sdk.auth.api.account.socialAccount.method.EnterOauthCodeResponse;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.OauthServiceProvider;
import ru.yoomoney.sdk.auth.qrAuth.QrAuthDeclineWorkerKt;
import ru.yoomoney.sdk.march.Command;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022 \u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0004\u0012\u0002H\u00010\u0003BY\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\t\u0012$\u0010\u000e\u001a \u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0004\u0012\u00028\u00000\u000f¢\u0006\u0002\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R2\u0010\u000e\u001a \u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0004\u0012\u00028\u00000\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\r\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012¨\u0006\u0019"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/commands/EnterOauthCodeVkIdCommand;", "ACTION", "", "Lru/yoomoney/sdk/march/Command;", "Lkotlin/Pair;", "Lru/yoomoney/sdk/auth/api/Result;", "Lru/yoomoney/sdk/auth/api/account/socialAccount/method/EnterOauthCodeResponse;", "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;", QrAuthDeclineWorkerKt.KEY_PROCESS_ID, "", "code", "state", "redirectUrl", CommonUrlParts.UUID, "transform", "Lkotlin/Function1;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getCode", "()Ljava/lang/String;", "getProcessId", "getRedirectUrl", "getState", "getTransform", "()Lkotlin/jvm/functions/Function1;", "getUuid", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class EnterOauthCodeVkIdCommand<ACTION> implements Command<Pair<? extends Result<? extends EnterOauthCodeResponse>, ? extends OauthServiceProvider>, ACTION> {

    @Nullable
    private final String code;

    @NotNull
    private final String processId;

    @Nullable
    private final String redirectUrl;

    @NotNull
    private final String state;

    @NotNull
    private final Function1<Pair<? extends Result<? extends EnterOauthCodeResponse>, ? extends OauthServiceProvider>, ACTION> transform;

    @Nullable
    private final String uuid;

    /* JADX WARN: Multi-variable type inference failed */
    public EnterOauthCodeVkIdCommand(@NotNull String str, @Nullable String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, @NotNull Function1<? super Pair<? extends Result<? extends EnterOauthCodeResponse>, ? extends OauthServiceProvider>, ? extends ACTION> function1) {
        C26180a.m166013a(str, QrAuthDeclineWorkerKt.KEY_PROCESS_ID, str3, "state", function1, "transform");
        this.processId = str;
        this.code = str2;
        this.state = str3;
        this.redirectUrl = str4;
        this.uuid = str5;
        this.transform = function1;
    }

    @Nullable
    public final String getCode() {
        return this.code;
    }

    @NotNull
    public final String getProcessId() {
        return this.processId;
    }

    @Nullable
    public final String getRedirectUrl() {
        return this.redirectUrl;
    }

    @NotNull
    public final String getState() {
        return this.state;
    }

    @NotNull
    public Function1<Pair<? extends Result<? extends EnterOauthCodeResponse>, ? extends OauthServiceProvider>, ACTION> getTransform() {
        return this.transform;
    }

    @Nullable
    public final String getUuid() {
        return this.uuid;
    }
}
