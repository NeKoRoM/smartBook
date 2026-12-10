package com.arkivanov.decompose;

import com.arkivanov.decompose.instancekeeper.InstanceKeeperExtKt;
import com.arkivanov.essenty.backhandler.BackDispatcherKt;
import com.arkivanov.essenty.backhandler.BackHandler;
import com.arkivanov.essenty.instancekeeper.InstanceKeeper;
import com.arkivanov.essenty.instancekeeper.InstanceKeeperDispatcherKt;
import com.arkivanov.essenty.lifecycle.Lifecycle;
import com.arkivanov.essenty.statekeeper.StateKeeper;
import com.arkivanov.essenty.statekeeper.StateKeeperDispatcherKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u0010\u0010\u0015R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\f\u0010\u001c¨\u0006\u001e"}, m150671d2 = {"Lcom/arkivanov/decompose/DefaultComponentContext;", "Lcom/arkivanov/decompose/ComponentContext;", "Lcom/arkivanov/essenty/lifecycle/Lifecycle;", "lifecycle", "Lcom/arkivanov/essenty/statekeeper/StateKeeper;", "stateKeeper", "Lcom/arkivanov/essenty/instancekeeper/InstanceKeeper;", "instanceKeeper", "Lcom/arkivanov/essenty/backhandler/BackHandler;", "backHandler", "<init>", "(Lcom/arkivanov/essenty/lifecycle/Lifecycle;Lcom/arkivanov/essenty/statekeeper/StateKeeper;Lcom/arkivanov/essenty/instancekeeper/InstanceKeeper;Lcom/arkivanov/essenty/backhandler/BackHandler;)V", "a", "Lcom/arkivanov/essenty/lifecycle/Lifecycle;", "getLifecycle", "()Lcom/arkivanov/essenty/lifecycle/Lifecycle;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/arkivanov/essenty/statekeeper/StateKeeper;", "c", "()Lcom/arkivanov/essenty/statekeeper/StateKeeper;", "Lcom/arkivanov/essenty/instancekeeper/InstanceKeeper;", "()Lcom/arkivanov/essenty/instancekeeper/InstanceKeeper;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/arkivanov/essenty/backhandler/BackHandler;", "()Lcom/arkivanov/essenty/backhandler/BackHandler;", "Lcom/arkivanov/decompose/ComponentContextFactory;", "e", "Lcom/arkivanov/decompose/ComponentContextFactory;", "()Lcom/arkivanov/decompose/ComponentContextFactory;", "componentContextFactory", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class DefaultComponentContext implements ComponentContext {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Lifecycle lifecycle;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final StateKeeper stateKeeper;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final InstanceKeeper instanceKeeper;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final BackHandler backHandler;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final ComponentContextFactory componentContextFactory;

    public DefaultComponentContext(Lifecycle lifecycle, StateKeeper stateKeeper, InstanceKeeper instanceKeeper, BackHandler backHandler) {
        Intrinsics.m151744j(lifecycle, "lifecycle");
        this.lifecycle = lifecycle;
        this.stateKeeper = stateKeeper == null ? StateKeeperDispatcherKt.m55188b(null, 1, null) : stateKeeper;
        this.instanceKeeper = instanceKeeper == null ? InstanceKeeperExtKt.m54874a(InstanceKeeperDispatcherKt.m55117a(), getLifecycle()) : instanceKeeper;
        this.backHandler = backHandler == null ? BackDispatcherKt.m55099a() : backHandler;
        this.componentContextFactory = DefaultComponentContext$componentContextFactory$1.f61127a;
    }

    @Override // com.arkivanov.decompose.ComponentContextFactoryOwner
    /* JADX INFO: renamed from: a, reason: from getter */
    public ComponentContextFactory getComponentContextFactory() {
        return this.componentContextFactory;
    }

    @Override // com.arkivanov.essenty.instancekeeper.InstanceKeeperOwner
    /* JADX INFO: renamed from: b, reason: from getter */
    public InstanceKeeper getInstanceKeeper() {
        return this.instanceKeeper;
    }

    @Override // com.arkivanov.essenty.statekeeper.StateKeeperOwner
    /* JADX INFO: renamed from: c, reason: from getter */
    public StateKeeper getStateKeeper() {
        return this.stateKeeper;
    }

    @Override // com.arkivanov.essenty.backhandler.BackHandlerOwner
    /* JADX INFO: renamed from: d, reason: from getter */
    public BackHandler getBackHandler() {
        return this.backHandler;
    }

    @Override // com.arkivanov.essenty.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return this.lifecycle;
    }
}
