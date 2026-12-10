package com.arkivanov.mvikotlin.extensions.coroutines;

import com.arkivanov.mvikotlin.core.store.Executor;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u009e\u0001\u0010\u000e\u001a \u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00040\r\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000\"\b\b\u0002\u0010\u0003*\u00020\u0000\"\b\b\u0003\u0010\u0004*\u00020\u0000\"\b\b\u0004\u0010\u0005*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000625\u0010\f\u001a1\u0012\"\u0012 \u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00040\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"", "Intent", "Action", "State", "Message", "Label", "Lkotlin/coroutines/CoroutineContext;", "mainContext", "Lkotlin/Function1;", "Lcom/arkivanov/mvikotlin/extensions/coroutines/ExecutorBuilder;", "", "Lkotlin/ExtensionFunctionType;", "block", "Lcom/arkivanov/mvikotlin/core/store/Executor;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function1;)Lcom/arkivanov/mvikotlin/core/store/Executor;", "mvikotlin-extensions-coroutines_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class CoroutineExecutorDslKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final Executor m55288b(CoroutineContext coroutineContext, Function1 function1) {
        ExecutorBuilder executorBuilder = new ExecutorBuilder();
        function1.invoke(executorBuilder);
        return new ExecutorImpl(CoroutineScopeKt.m158407a(coroutineContext), executorBuilder.getIntentHandlers(), executorBuilder.getActionHandlers());
    }
}
