package com.kursx.smartbook.auth.usecase;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002$\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0001¨\u0006\u0007"}, m150671d2 = {"Lcom/kursx/smartbook/auth/usecase/SendEmailConfirmationUseCase;", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "Lkotlin/Result;", "", "", "auth_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface SendEmailConfirmationUseCase extends Function2<String, Continuation<? super Result<? extends Unit>>, Object>, SuspendFunction {
}
