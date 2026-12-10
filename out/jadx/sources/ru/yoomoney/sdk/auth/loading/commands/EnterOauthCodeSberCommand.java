package ru.yoomoney.sdk.auth.loading.commands;

import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.login.method.LoginEnterOauthCodeResponse;
import ru.yoomoney.sdk.auth.qrAuth.QrAuthDeclineWorkerKt;
import ru.yoomoney.sdk.march.Command;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u0002H\u00010\u0003B9\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00028\u00000\f¢\u0006\u0002\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR&\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00028\u00000\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lru/yoomoney/sdk/auth/loading/commands/EnterOauthCodeSberCommand;", "ACTION", "", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/api/Result;", "Lru/yoomoney/sdk/auth/api/login/method/LoginEnterOauthCodeResponse;", QrAuthDeclineWorkerKt.KEY_PROCESS_ID, "", "uri", "Landroid/net/Uri;", "returnUrl", "transform", "Lkotlin/Function1;", "(Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getProcessId", "()Ljava/lang/String;", "getReturnUrl", "getTransform", "()Lkotlin/jvm/functions/Function1;", "getUri", "()Landroid/net/Uri;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class EnterOauthCodeSberCommand<ACTION> implements Command<Result<? extends LoginEnterOauthCodeResponse>, ACTION> {

    @NotNull
    private final String processId;

    @Nullable
    private final String returnUrl;

    @NotNull
    private final Function1<Result<? extends LoginEnterOauthCodeResponse>, ACTION> transform;

    @NotNull
    private final Uri uri;

    /* JADX WARN: Multi-variable type inference failed */
    public EnterOauthCodeSberCommand(@NotNull String processId, @NotNull Uri uri, @Nullable String str, @NotNull Function1<? super Result<? extends LoginEnterOauthCodeResponse>, ? extends ACTION> transform) {
        Intrinsics.m151744j(processId, "processId");
        Intrinsics.m151744j(uri, "uri");
        Intrinsics.m151744j(transform, "transform");
        this.processId = processId;
        this.uri = uri;
        this.returnUrl = str;
        this.transform = transform;
    }

    @NotNull
    public final String getProcessId() {
        return this.processId;
    }

    @Nullable
    public final String getReturnUrl() {
        return this.returnUrl;
    }

    @NotNull
    public Function1<Result<? extends LoginEnterOauthCodeResponse>, ACTION> getTransform() {
        return this.transform;
    }

    @NotNull
    public final Uri getUri() {
        return this.uri;
    }
}
