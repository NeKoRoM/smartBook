package com.arkivanov.mvikotlin.extensions.coroutines;

import com.arkivanov.mvikotlin.core.store.Executor;
import com.arkivanov.mvikotlin.core.utils.internal.AtomicExtKt;
import com.arkivanov.mvikotlin.core.utils.internal.AtomicJvm;
import com.arkivanov.mvikotlin.core.utils.internal.AtomicRef;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\n\b\u0000\u0010\u0002 \u0000*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u0001*\b\b\u0002\u0010\u0004*\u00020\u0001*\b\b\u0003\u0010\u0005*\u00020\u0001*\b\b\u0004\u0010\u0006*\u00020\u00012 \u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00040\u00072\u001a\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00040\b2\u00020\tB\u0089\u0001\u0012\u0006\u0010\n\u001a\u00020\t\u0012;\u0010\u000f\u001a7\u00123\u00121\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00040\b\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000e0\u000b\u0012;\u0010\u0010\u001a7\u00123\u00121\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00040\b\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000e0\u000b¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0016\u001a\u00020\u00152\u001e\u0010\u0014\u001a\u001a\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00040\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001c\u0010\u001aJ\u000f\u0010\u001d\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001fRI\u0010\u000f\u001a7\u00123\u00121\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00040\b\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000e0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010 RI\u0010\u0010\u001a7\u00123\u00121\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00040\b\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000e0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R4\u0010\u0014\u001a\"\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0004\u0018\u00010\u00130\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010(\u001a\u00020%8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006)"}, m150671d2 = {"Lcom/arkivanov/mvikotlin/extensions/coroutines/ExecutorImpl;", "", "Intent", "Action", "State", "Message", "Label", "Lcom/arkivanov/mvikotlin/core/store/Executor;", "Lcom/arkivanov/mvikotlin/extensions/coroutines/CoroutineExecutorScope;", "Lkotlinx/coroutines/CoroutineScope;", "scope", "", "Lkotlin/Function2;", "", "Lkotlin/ExtensionFunctionType;", "intentHandlers", "actionHandlers", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Ljava/util/List;Ljava/util/List;)V", "Lcom/arkivanov/mvikotlin/core/store/Executor$Callbacks;", "callbacks", "", "a", "(Lcom/arkivanov/mvikotlin/core/store/Executor$Callbacks;)V", "action", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;)V", "intent", "c", "dispose", "()V", "Lkotlinx/coroutines/CoroutineScope;", "Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/arkivanov/mvikotlin/core/utils/internal/AtomicRef;", "f", "Lcom/arkivanov/mvikotlin/core/utils/internal/AtomicRef;", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "mvikotlin-extensions-coroutines_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
final class ExecutorImpl<Intent, Action, State, Message, Label> implements Executor<Intent, Action, State, Message, Label>, CoroutineExecutorScope<State, Message, Action, Label>, CoroutineScope {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CoroutineScope scope;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final List intentHandlers;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final List actionHandlers;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final AtomicRef callbacks;

    public ExecutorImpl(CoroutineScope scope, List intentHandlers, List actionHandlers) {
        Intrinsics.m151744j(scope, "scope");
        Intrinsics.m151744j(intentHandlers, "intentHandlers");
        Intrinsics.m151744j(actionHandlers, "actionHandlers");
        this.scope = scope;
        this.intentHandlers = intentHandlers;
        this.actionHandlers = actionHandlers;
        this.callbacks = AtomicJvm.m55267a();
    }

    @Override // com.arkivanov.mvikotlin.core.store.Executor
    /* JADX INFO: renamed from: a */
    public void mo55238a(Executor.Callbacks callbacks) {
        Intrinsics.m151744j(callbacks, "callbacks");
        AtomicExtKt.m55265a(this.callbacks, callbacks);
    }

    @Override // com.arkivanov.mvikotlin.core.store.Executor
    /* JADX INFO: renamed from: b */
    public void mo55239b(Object action) {
        Intrinsics.m151744j(action, "action");
        Iterator it = this.actionHandlers.iterator();
        while (it.hasNext() && !((Boolean) ((Function2) it.next()).invoke(this, action)).booleanValue()) {
        }
    }

    @Override // com.arkivanov.mvikotlin.core.store.Executor
    /* JADX INFO: renamed from: c */
    public void mo55240c(Object intent) {
        Intrinsics.m151744j(intent, "intent");
        Iterator it = this.intentHandlers.iterator();
        while (it.hasNext() && !((Boolean) ((Function2) it.next()).invoke(this, intent)).booleanValue()) {
        }
    }

    @Override // com.arkivanov.mvikotlin.core.store.Executor
    public void dispose() {
        CoroutineScopeKt.m158412f(this.scope, null, 1, null);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.scope.getCoroutineContext();
    }
}
