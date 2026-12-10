package com.kursx.smartbook.server.usecase;

import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.server.text.TextTranslationResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function4;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002,\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0001¨\u0006\b"}, m150671d2 = {"Lcom/kursx/smartbook/server/usecase/OfflineTranslationResponseUseCase;", "Lkotlin/Function4;", "", "Lcom/kursx/smartbook/entities/Direction;", "Lcom/kursx/smartbook/entities/Translator;", "Lkotlin/coroutines/Continuation;", "Lcom/kursx/smartbook/server/text/TextTranslationResponse;", "", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface OfflineTranslationResponseUseCase extends Function4<String, Direction, Translator, Continuation<? super TextTranslationResponse>, Object>, SuspendFunction {
}
