package com.arkivanov.mvikotlin.extensions.coroutines;

import com.arkivanov.mvikotlin.core.store.Bootstrapper;
import com.arkivanov.mvikotlin.core.utils.internal.AtomicExtKt;
import com.arkivanov.mvikotlin.core.utils.internal.AtomicRef;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003J!\u0010\u0007\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nR(\u0010\u0006\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00040\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u0013\u001a\u00020\u000e8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m150671d2 = {"Lcom/arkivanov/mvikotlin/extensions/coroutines/CoroutineBootstrapper;", "", "Action", "Lcom/arkivanov/mvikotlin/core/store/Bootstrapper;", "Lkotlin/Function1;", "", "actionConsumer", "a", "(Lkotlin/jvm/functions/Function1;)V", "dispose", "()V", "Lcom/arkivanov/mvikotlin/core/utils/internal/AtomicRef;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/arkivanov/mvikotlin/core/utils/internal/AtomicRef;", "Lkotlinx/coroutines/CoroutineScope;", "c", "Lkotlinx/coroutines/CoroutineScope;", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "scope", "mvikotlin-extensions-coroutines_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public abstract class CoroutineBootstrapper<Action> implements Bootstrapper<Action> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final AtomicRef actionConsumer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final CoroutineScope scope;

    @Override // com.arkivanov.mvikotlin.core.store.Bootstrapper
    /* JADX INFO: renamed from: a */
    public final void mo55237a(Function1 actionConsumer) {
        Intrinsics.m151744j(actionConsumer, "actionConsumer");
        AtomicExtKt.m55265a(this.actionConsumer, actionConsumer);
    }

    @Override // com.arkivanov.mvikotlin.core.store.Bootstrapper
    public void dispose() {
        CoroutineScopeKt.m158412f(this.scope, null, 1, null);
    }
}
