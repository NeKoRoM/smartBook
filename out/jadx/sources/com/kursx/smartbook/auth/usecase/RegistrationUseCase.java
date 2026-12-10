package com.kursx.smartbook.auth.usecase;

import com.kursx.smartbook.shared.dto.UserResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002$\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001¨\u0006\u0006"}, m150671d2 = {"Lcom/kursx/smartbook/auth/usecase/RegistrationUseCase;", "Lkotlin/Function3;", "", "Lkotlin/coroutines/Continuation;", "Lcom/kursx/smartbook/shared/dto/UserResponse;", "", "auth_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface RegistrationUseCase extends Function3<String, String, Continuation<? super UserResponse>, Object>, SuspendFunction {
}
