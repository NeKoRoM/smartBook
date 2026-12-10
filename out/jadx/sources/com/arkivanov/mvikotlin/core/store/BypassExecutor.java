package com.arkivanov.mvikotlin.core.store;

import com.arkivanov.mvikotlin.core.utils.internal.AtomicExtKt;
import com.arkivanov.mvikotlin.core.utils.internal.AtomicJvm;
import com.arkivanov.mvikotlin.core.utils.internal.AtomicRef;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\n\b\u0001\u0010\u0003 \u0000*\u00020\u00012 \u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u000b\u001a\u00020\n2\u001e\u0010\t\u001a\u001a\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0007R4\u0010\t\u001a\"\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b0\u00148\bX\u0088\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m150671d2 = {"Lcom/arkivanov/mvikotlin/core/store/BypassExecutor;", "", "Intent", "State", "Lcom/arkivanov/mvikotlin/core/store/Executor;", "", "<init>", "()V", "Lcom/arkivanov/mvikotlin/core/store/Executor$Callbacks;", "callbacks", "", "a", "(Lcom/arkivanov/mvikotlin/core/store/Executor$Callbacks;)V", "intent", "c", "(Ljava/lang/Object;)V", "action", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/Void;)V", "dispose", "Lcom/arkivanov/mvikotlin/core/utils/internal/AtomicRef;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/arkivanov/mvikotlin/core/utils/internal/AtomicRef;", "mvikotlin_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
final class BypassExecutor<Intent, State> implements Executor {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final AtomicRef callbacks = AtomicJvm.m55267a();

    @Override // com.arkivanov.mvikotlin.core.store.Executor
    /* JADX INFO: renamed from: a */
    public void mo55238a(Executor.Callbacks callbacks) {
        Intrinsics.m151744j(callbacks, "callbacks");
        AtomicExtKt.m55265a(this.callbacks, callbacks);
    }

    @Override // com.arkivanov.mvikotlin.core.store.Executor
    /* JADX INFO: renamed from: c */
    public void mo55240c(Object intent) {
        Intrinsics.m151744j(intent, "intent");
        ((Executor.Callbacks) AtomicExtKt.m55266b(this.callbacks)).mo55242a(intent);
    }

    @Override // com.arkivanov.mvikotlin.core.store.Executor
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void mo55239b(Void action) {
        Intrinsics.m151744j(action, "action");
    }

    @Override // com.arkivanov.mvikotlin.core.store.Executor
    public void dispose() {
    }
}
