package ru.yoomoney.sdk.auth.password.enter.commands;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoveryResponse;
import ru.yoomoney.sdk.march.Command;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u0002H\u00010\u0003B\u001f\u0012\u0018\u0010\u0006\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0002\u0010\bR&\u0010\u0006\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00028\u00000\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/password/enter/commands/PasswordRecoveryCommand;", "ACTION", "", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/api/Result;", "Lru/yoomoney/sdk/auth/api/passwordRecovery/method/PasswordRecoveryResponse;", "transform", "Lkotlin/Function1;", "(Lkotlin/jvm/functions/Function1;)V", "getTransform", "()Lkotlin/jvm/functions/Function1;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PasswordRecoveryCommand<ACTION> implements Command<Result<? extends PasswordRecoveryResponse>, ACTION> {

    @NotNull
    private final Function1<Result<? extends PasswordRecoveryResponse>, ACTION> transform;

    /* JADX WARN: Multi-variable type inference failed */
    public PasswordRecoveryCommand(@NotNull Function1<? super Result<? extends PasswordRecoveryResponse>, ? extends ACTION> transform) {
        Intrinsics.m151744j(transform, "transform");
        this.transform = transform;
    }

    @NotNull
    public Function1<Result<? extends PasswordRecoveryResponse>, ACTION> getTransform() {
        return this.transform;
    }
}
