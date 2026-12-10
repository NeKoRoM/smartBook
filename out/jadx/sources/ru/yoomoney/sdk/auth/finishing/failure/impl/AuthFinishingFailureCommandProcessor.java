package ru.yoomoney.sdk.auth.finishing.failure.impl;

import com.json.sdk.controller.InterfaceC14040f;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.finishing.failure.AuthFinishingFailure;
import ru.yoomoney.sdk.march.Command;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J#\u0010\u0003\u001a\u00020\u00042\u0010\u0010\u0005\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00040\u0006H\u0096Bø\u0001\u0000¢\u0006\u0002\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/finishing/failure/impl/AuthFinishingFailureCommandProcessor;", "Lru/yoomoney/sdk/auth/finishing/failure/AuthFinishingFailure$CommandProcessor;", "()V", "invoke", "Lru/yoomoney/sdk/auth/finishing/failure/AuthFinishingFailure$Action;", InterfaceC14040f.b.COMMAND, "Lru/yoomoney/sdk/march/Command;", "(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AuthFinishingFailureCommandProcessor implements AuthFinishingFailure.CommandProcessor {
    @Override // ru.yoomoney.sdk.auth.finishing.failure.AuthFinishingFailure.CommandProcessor
    @Nullable
    public Object invoke(@NotNull Command<?, ? extends AuthFinishingFailure.Action> command, @NotNull Continuation<? super AuthFinishingFailure.Action> continuation) {
        throw new IllegalStateException(("can't execute command " + command).toString());
    }
}
