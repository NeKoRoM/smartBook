package com.arkivanov.mvikotlin.extensions.coroutines;

import com.arkivanov.mvikotlin.core.store.Executor;
import com.arkivanov.mvikotlin.core.utils.internal.AtomicExtKt;
import com.arkivanov.mvikotlin.core.utils.internal.AtomicJvm;
import com.arkivanov.mvikotlin.core.utils.internal.AtomicRef;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000*\n\b\u0000\u0010\u0002 \u0000*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u0001*\b\b\u0002\u0010\u0004*\u00020\u0001*\b\b\u0003\u0010\u0005*\u00020\u0001*\b\b\u0004\u0010\u0006*\u00020\u00012 \u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00040\u0007B\u0011\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u000f\u001a\u00020\u000e2\u001e\u0010\r\u001a\u001a\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00040\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00028\u0002H\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00028\u0003H\u0004¢\u0006\u0004\b\u001b\u0010\u0015J\u0017\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00028\u0004H\u0004¢\u0006\u0004\b\u001d\u0010\u0015R4\u0010\r\u001a\"\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0004\u0018\u00010\f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001fR\u001a\u0010$\u001a\u00020 8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0014\u0010!\u001a\u0004\b\"\u0010#¨\u0006%"}, m150671d2 = {"Lcom/arkivanov/mvikotlin/extensions/coroutines/CoroutineExecutor;", "", "Intent", "Action", "State", "Message", "Label", "Lcom/arkivanov/mvikotlin/core/store/Executor;", "Lkotlin/coroutines/CoroutineContext;", "mainContext", "<init>", "(Lkotlin/coroutines/CoroutineContext;)V", "Lcom/arkivanov/mvikotlin/core/store/Executor$Callbacks;", "callbacks", "", "a", "(Lcom/arkivanov/mvikotlin/core/store/Executor$Callbacks;)V", "g", "()Ljava/lang/Object;", "intent", "c", "(Ljava/lang/Object;)V", "action", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "dispose", "()V", PglCryptUtils.KEY_MESSAGE, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "label", "f", "Lcom/arkivanov/mvikotlin/core/utils/internal/AtomicRef;", "Lcom/arkivanov/mvikotlin/core/utils/internal/AtomicRef;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/CoroutineScope;", "e", "()Lkotlinx/coroutines/CoroutineScope;", "scope", "mvikotlin-extensions-coroutines_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public class CoroutineExecutor<Intent, Action, State, Message, Label> implements Executor<Intent, Action, State, Message, Label> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final AtomicRef callbacks;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final CoroutineScope scope;

    public CoroutineExecutor(CoroutineContext mainContext) {
        Intrinsics.m151744j(mainContext, "mainContext");
        this.callbacks = AtomicJvm.m55267a();
        this.scope = CoroutineScopeKt.m158407a(mainContext);
    }

    @Override // com.arkivanov.mvikotlin.core.store.Executor
    /* JADX INFO: renamed from: a */
    public final void mo55238a(Executor.Callbacks callbacks) {
        Intrinsics.m151744j(callbacks, "callbacks");
        AtomicExtKt.m55265a(this.callbacks, callbacks);
    }

    @Override // com.arkivanov.mvikotlin.core.store.Executor
    /* JADX INFO: renamed from: b */
    public void mo55239b(Object action) {
        Intrinsics.m151744j(action, "action");
    }

    @Override // com.arkivanov.mvikotlin.core.store.Executor
    /* JADX INFO: renamed from: c */
    public void mo55240c(Object intent) {
        Intrinsics.m151744j(intent, "intent");
    }

    /* JADX INFO: renamed from: d */
    protected final void m55283d(Object message) {
        Intrinsics.m151744j(message, "message");
        ((Executor.Callbacks) AtomicExtKt.m55266b(this.callbacks)).mo55242a(message);
    }

    @Override // com.arkivanov.mvikotlin.core.store.Executor
    public void dispose() {
        CoroutineScopeKt.m158412f(this.scope, null, 1, null);
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    protected final CoroutineScope getScope() {
        return this.scope;
    }

    /* JADX INFO: renamed from: f */
    protected final void m55285f(Object label) {
        Intrinsics.m151744j(label, "label");
        ((Executor.Callbacks) AtomicExtKt.m55266b(this.callbacks)).mo55243b(label);
    }

    /* JADX INFO: renamed from: g */
    protected final Object m55286g() {
        return ((Executor.Callbacks) AtomicExtKt.m55266b(this.callbacks)).getState();
    }
}
