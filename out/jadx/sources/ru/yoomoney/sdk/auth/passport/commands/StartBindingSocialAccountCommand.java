package ru.yoomoney.sdk.auth.passport.commands;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.account.socialAccount.method.ConnectSocialAccountResponse;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.OauthServiceProvider;
import ru.yoomoney.sdk.march.Command;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022 \u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0004\u0012\u0002H\u00010\u0003B3\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012$\u0010\t\u001a \u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0002\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR2\u0010\t\u001a \u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0004\u0012\u00028\u00000\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/commands/StartBindingSocialAccountCommand;", "ACTION", "", "Lru/yoomoney/sdk/march/Command;", "Lkotlin/Pair;", "Lru/yoomoney/sdk/auth/api/Result;", "Lru/yoomoney/sdk/auth/api/account/socialAccount/method/ConnectSocialAccountResponse;", "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;", "serviceProvider", "transform", "Lkotlin/Function1;", "(Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;Lkotlin/jvm/functions/Function1;)V", "getServiceProvider", "()Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;", "getTransform", "()Lkotlin/jvm/functions/Function1;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class StartBindingSocialAccountCommand<ACTION> implements Command<Pair<? extends Result<? extends ConnectSocialAccountResponse>, ? extends OauthServiceProvider>, ACTION> {

    @NotNull
    private final OauthServiceProvider serviceProvider;

    @NotNull
    private final Function1<Pair<? extends Result<? extends ConnectSocialAccountResponse>, ? extends OauthServiceProvider>, ACTION> transform;

    /* JADX WARN: Multi-variable type inference failed */
    public StartBindingSocialAccountCommand(@NotNull OauthServiceProvider serviceProvider, @NotNull Function1<? super Pair<? extends Result<? extends ConnectSocialAccountResponse>, ? extends OauthServiceProvider>, ? extends ACTION> transform) {
        Intrinsics.m151744j(serviceProvider, "serviceProvider");
        Intrinsics.m151744j(transform, "transform");
        this.serviceProvider = serviceProvider;
        this.transform = transform;
    }

    @NotNull
    public final OauthServiceProvider getServiceProvider() {
        return this.serviceProvider;
    }

    @NotNull
    public Function1<Pair<? extends Result<? extends ConnectSocialAccountResponse>, ? extends OauthServiceProvider>, ACTION> getTransform() {
        return this.transform;
    }
}
