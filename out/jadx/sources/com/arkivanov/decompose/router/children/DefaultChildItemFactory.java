package com.arkivanov.decompose.router.children;

import com.arkivanov.decompose.ComponentContextFactory;
import com.arkivanov.decompose.backhandler.ChildBackHandler;
import com.arkivanov.decompose.backhandler.ChildBackHandlerKt;
import com.arkivanov.decompose.lifecycle.MergedLifecycle;
import com.arkivanov.essenty.backhandler.BackHandler;
import com.arkivanov.essenty.instancekeeper.InstanceKeeperDispatcher;
import com.arkivanov.essenty.instancekeeper.InstanceKeeperDispatcherKt;
import com.arkivanov.essenty.lifecycle.Lifecycle;
import com.arkivanov.essenty.lifecycle.LifecycleRegistry;
import com.arkivanov.essenty.lifecycle.LifecycleRegistryKt;
import com.arkivanov.essenty.statekeeper.SerializableContainer;
import com.arkivanov.essenty.statekeeper.StateKeeperDispatcher;
import com.arkivanov.essenty.statekeeper.StateKeeperDispatcherKt;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u0001*\n\b\u0002\u0010\u0004 \u0001*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005BN\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012'\u0010\u0010\u001a#\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J8\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00172\u0006\u0010\u000f\u001a\u00028\u00012\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001aR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR5\u0010\u0010\u001a#\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\f8\bX\u0088\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, m150671d2 = {"Lcom/arkivanov/decompose/router/children/DefaultChildItemFactory;", "", "Ctx", "C", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/decompose/router/children/ChildItemFactory;", "Lcom/arkivanov/decompose/ComponentContextFactory;", "contextFactory", "Lcom/arkivanov/essenty/lifecycle/Lifecycle;", "lifecycle", "Lcom/arkivanov/essenty/backhandler/BackHandler;", "backHandler", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "configuration", "childFactory", "<init>", "(Lcom/arkivanov/decompose/ComponentContextFactory;Lcom/arkivanov/essenty/lifecycle/Lifecycle;Lcom/arkivanov/essenty/backhandler/BackHandler;Lkotlin/jvm/functions/Function2;)V", "Lcom/arkivanov/essenty/statekeeper/SerializableContainer;", "savedState", "Lcom/arkivanov/essenty/instancekeeper/InstanceKeeperDispatcher;", "instanceKeeperDispatcher", "Lcom/arkivanov/decompose/router/children/ChildItem$Created;", "a", "(Ljava/lang/Object;Lcom/arkivanov/essenty/statekeeper/SerializableContainer;Lcom/arkivanov/essenty/instancekeeper/InstanceKeeperDispatcher;)Lcom/arkivanov/decompose/router/children/ChildItem$Created;", "Lcom/arkivanov/decompose/ComponentContextFactory;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/arkivanov/essenty/lifecycle/Lifecycle;", "c", "Lcom/arkivanov/essenty/backhandler/BackHandler;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/jvm/functions/Function2;", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class DefaultChildItemFactory<Ctx, C, T> implements ChildItemFactory<C, T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ComponentContextFactory contextFactory;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Lifecycle lifecycle;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final BackHandler backHandler;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Function2 childFactory;

    public DefaultChildItemFactory(ComponentContextFactory contextFactory, Lifecycle lifecycle, BackHandler backHandler, Function2 childFactory) {
        Intrinsics.m151744j(contextFactory, "contextFactory");
        Intrinsics.m151744j(lifecycle, "lifecycle");
        Intrinsics.m151744j(backHandler, "backHandler");
        Intrinsics.m151744j(childFactory, "childFactory");
        this.contextFactory = contextFactory;
        this.lifecycle = lifecycle;
        this.backHandler = backHandler;
        this.childFactory = childFactory;
    }

    @Override // com.arkivanov.decompose.router.children.ChildItemFactory
    /* JADX INFO: renamed from: a */
    public ChildItem.Created mo54896a(Object configuration, SerializableContainer savedState, InstanceKeeperDispatcher instanceKeeperDispatcher) {
        Intrinsics.m151744j(configuration, "configuration");
        LifecycleRegistry lifecycleRegistryM55140a = LifecycleRegistryKt.m55140a();
        MergedLifecycle mergedLifecycle = new MergedLifecycle(this.lifecycle, lifecycleRegistryM55140a);
        StateKeeperDispatcher stateKeeperDispatcherM55187a = StateKeeperDispatcherKt.m55187a(savedState);
        if (instanceKeeperDispatcher == null) {
            instanceKeeperDispatcher = InstanceKeeperDispatcherKt.m55117a();
        }
        InstanceKeeperDispatcher instanceKeeperDispatcher2 = instanceKeeperDispatcher;
        ChildBackHandler childBackHandlerM54645d = ChildBackHandlerKt.m54645d(this.backHandler, false, 0, 3, null);
        return new ChildItem.Created(configuration, this.childFactory.invoke(configuration, this.contextFactory.mo54616a(mergedLifecycle, stateKeeperDispatcherM55187a, instanceKeeperDispatcher2, childBackHandlerM54645d)), lifecycleRegistryM55140a, stateKeeperDispatcherM55187a, instanceKeeperDispatcher2, childBackHandlerM54645d);
    }
}
