package ru.yoomoney.sdk.auth.loading.commands;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.march.Command;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002H\u00010\u0003B\u0019\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\u0010\u0007R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Lru/yoomoney/sdk/auth/loading/commands/EnrollmentCommand;", "ACTION", "", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/loading/commands/EnrollmentCommandResult;", "transform", "Lkotlin/Function1;", "(Lkotlin/jvm/functions/Function1;)V", "getTransform", "()Lkotlin/jvm/functions/Function1;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class EnrollmentCommand<ACTION> implements Command<EnrollmentCommandResult, ACTION> {

    @NotNull
    private final Function1<EnrollmentCommandResult, ACTION> transform;

    /* JADX WARN: Multi-variable type inference failed */
    public EnrollmentCommand(@NotNull Function1<? super EnrollmentCommandResult, ? extends ACTION> transform) {
        Intrinsics.m151744j(transform, "transform");
        this.transform = transform;
    }

    @NotNull
    public Function1<EnrollmentCommandResult, ACTION> getTransform() {
        return this.transform;
    }
}
