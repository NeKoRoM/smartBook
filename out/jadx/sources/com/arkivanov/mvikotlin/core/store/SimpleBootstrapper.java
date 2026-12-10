package com.arkivanov.mvikotlin.core.store;

import com.arkivanov.mvikotlin.core.utils.internal.AtomicExtKt;
import com.arkivanov.mvikotlin.core.utils.internal.AtomicJvm;
import com.arkivanov.mvikotlin.core.utils.internal.AtomicRef;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001b\u0012\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0004\"\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\tH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u000eR\u001c\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R(\u0010\n\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\u00128\bX\u0088\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lcom/arkivanov/mvikotlin/core/store/SimpleBootstrapper;", "", "Action", "Lcom/arkivanov/mvikotlin/core/store/Bootstrapper;", "", "actions", "<init>", "([Ljava/lang/Object;)V", "Lkotlin/Function1;", "", "actionConsumer", "a", "(Lkotlin/jvm/functions/Function1;)V", "dispose", "()V", "invoke", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "[Ljava/lang/Object;", "Lcom/arkivanov/mvikotlin/core/utils/internal/AtomicRef;", "c", "Lcom/arkivanov/mvikotlin/core/utils/internal/AtomicRef;", "mvikotlin_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SimpleBootstrapper<Action> implements Bootstrapper<Action> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Object[] actions;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final AtomicRef actionConsumer;

    public SimpleBootstrapper(Object... actions) {
        Intrinsics.m151744j(actions, "actions");
        this.actions = actions;
        this.actionConsumer = AtomicJvm.m55267a();
    }

    @Override // com.arkivanov.mvikotlin.core.store.Bootstrapper
    /* JADX INFO: renamed from: a */
    public void mo55237a(Function1 actionConsumer) {
        Intrinsics.m151744j(actionConsumer, "actionConsumer");
        AtomicExtKt.m55265a(this.actionConsumer, actionConsumer);
    }

    @Override // com.arkivanov.mvikotlin.core.store.Bootstrapper
    public void dispose() {
    }

    @Override // com.arkivanov.mvikotlin.core.store.Bootstrapper
    public void invoke() {
        Object[] objArr = this.actions;
        Function1 function1 = (Function1) AtomicExtKt.m55266b(this.actionConsumer);
        for (Object obj : objArr) {
            function1.invoke(obj);
        }
    }
}
