package com.arkivanov.mvikotlin.extensions.coroutines;

import com.arkivanov.mvikotlin.core.store.Bootstrapper;
import com.arkivanov.mvikotlin.core.utils.internal.AtomicExtKt;
import com.arkivanov.mvikotlin.core.utils.internal.AtomicRef;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\"\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00000\u00042\u00020\u0005J#\u0010\t\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR(\u0010\b\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m150671d2 = {"Lcom/arkivanov/mvikotlin/extensions/coroutines/AbstractBootstrapper;", "", "Action", "Lcom/arkivanov/mvikotlin/core/store/Bootstrapper;", "Lcom/arkivanov/mvikotlin/extensions/coroutines/CoroutineBootstrapperScope;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/Function1;", "", "actionConsumer", "a", "(Lkotlin/jvm/functions/Function1;)V", "dispose", "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lcom/arkivanov/mvikotlin/core/utils/internal/AtomicRef;", "c", "Lcom/arkivanov/mvikotlin/core/utils/internal/AtomicRef;", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "mvikotlin-extensions-coroutines_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
abstract class AbstractBootstrapper<Action> implements Bootstrapper<Action>, CoroutineBootstrapperScope<Action>, CoroutineScope {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CoroutineScope scope;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final AtomicRef actionConsumer;

    @Override // com.arkivanov.mvikotlin.core.store.Bootstrapper
    /* JADX INFO: renamed from: a */
    public void mo55237a(Function1 actionConsumer) {
        Intrinsics.m151744j(actionConsumer, "actionConsumer");
        AtomicExtKt.m55265a(this.actionConsumer, actionConsumer);
    }

    @Override // com.arkivanov.mvikotlin.core.store.Bootstrapper
    public void dispose() {
        CoroutineScopeKt.m158412f(this.scope, null, 1, null);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.scope.getCoroutineContext();
    }
}
