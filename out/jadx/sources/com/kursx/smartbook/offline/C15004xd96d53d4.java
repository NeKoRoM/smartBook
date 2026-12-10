package com.kursx.smartbook.offline;

import com.kursx.smartbook.server.exception.ReversoStatusException;
import com.kursx.smartbook.shared.LoggerKt;
import io.reactivex.disposables.Disposable;
import kotlin.Metadata;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: renamed from: com.kursx.smartbook.offline.WordTranslationWorker$loadFromBook$lambda$13$$inlined$CoroutineExceptionHandler$1 */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t¸\u0006\u0000"}, m150671d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "handleException", "", "context", "Lkotlin/coroutines/CoroutineContext;", "exception", "", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class C15004xd96d53d4 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ WordTranslationWorker f111862b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15004xd96d53d4(CoroutineExceptionHandler.Companion companion, WordTranslationWorker wordTranslationWorker) {
        super(companion);
        this.f111862b = wordTranslationWorker;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(CoroutineContext context, Throwable exception) throws Throwable {
        if (!(exception instanceof ReversoStatusException) || ((ReversoStatusException) exception).getCode() != 429) {
            LoggerKt.m108356c(new Throwable("CoroutineExceptionHandler", exception), null, 2, null);
            return;
        }
        Disposable disposableM104481C = this.f111862b.getDisposable();
        if (disposableM104481C == null || !disposableM104481C.mo149435d()) {
            throw exception;
        }
    }
}
