package com.kursx.smartbook.statistics.usecase;

import com.kursx.smartbook.statistics.TopResponseDto;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001¨\u0006\u0006"}, m150671d2 = {"Lcom/kursx/smartbook/statistics/usecase/ReceiveTopData;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lkotlin/Result;", "Lcom/kursx/smartbook/statistics/TopResponseDto;", "", "statistics_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface ReceiveTopData extends Function1<Continuation<? super Result<? extends TopResponseDto>>, Object>, SuspendFunction {
}
