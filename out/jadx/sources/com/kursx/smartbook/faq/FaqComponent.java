package com.kursx.smartbook.faq;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import com.arkivanov.decompose.ComponentContext;
import com.arkivanov.decompose.ComponentContextFactory;
import com.arkivanov.essenty.backhandler.BackHandler;
import com.arkivanov.essenty.instancekeeper.InstanceKeeper;
import com.arkivanov.essenty.lifecycle.Lifecycle;
import com.arkivanov.essenty.statekeeper.StateKeeper;
import com.arkivanov.mvikotlin.core.instancekeeper.InstanceKeeperExtKt;
import com.arkivanov.mvikotlin.core.store.StoreFactory;
import com.arkivanov.mvikotlin.extensions.coroutines.StoreExtKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001;B+\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R#\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0006¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 R\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020%0$8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u0014\u0010-\u001a\u00020*8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u00100\u001a\u00020.8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0012\u0010/R\u0014\u00103\u001a\u0002018\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u00102R\u0014\u00106\u001a\u0002048\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0018\u00105R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0001078\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b8\u00109¨\u0006<"}, m150671d2 = {"Lcom/kursx/smartbook/faq/FaqComponent;", "Lcom/arkivanov/decompose/ComponentContext;", "componentContext", "Lcom/arkivanov/mvikotlin/core/store/StoreFactory;", "storeFactory", "Lkotlin/Function1;", "Lcom/kursx/smartbook/faq/FaqComponent$Output;", "", "output", "<init>", "(Lcom/arkivanov/decompose/ComponentContext;Lcom/arkivanov/mvikotlin/core/store/StoreFactory;Lkotlin/jvm/functions/Function1;)V", "Lcom/kursx/smartbook/faq/FaqStore$Intent;", NotificationCompat.CATEGORY_EVENT, "h", "(Lcom/kursx/smartbook/faq/FaqStore$Intent;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function1;", "Lcom/kursx/smartbook/faq/FaqStoreFactory;", "c", "Lcom/kursx/smartbook/faq/FaqStoreFactory;", "getFactory", "()Lcom/kursx/smartbook/faq/FaqStoreFactory;", "factory", "Lcom/kursx/smartbook/faq/FaqStore;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/faq/FaqStore;", "store", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/kursx/smartbook/faq/FaqStore$State;", "e", "Lkotlinx/coroutines/flow/StateFlow;", "g", "()Lkotlinx/coroutines/flow/StateFlow;", "getState$annotations", "()V", "state", "Lkotlinx/coroutines/flow/Flow;", "Lcom/kursx/smartbook/faq/FaqStore$Effect;", "f", "Lkotlinx/coroutines/flow/Flow;", "()Lkotlinx/coroutines/flow/Flow;", "labels", "Lcom/arkivanov/essenty/lifecycle/Lifecycle;", "getLifecycle", "()Lcom/arkivanov/essenty/lifecycle/Lifecycle;", "lifecycle", "Lcom/arkivanov/essenty/statekeeper/StateKeeper;", "()Lcom/arkivanov/essenty/statekeeper/StateKeeper;", "stateKeeper", "Lcom/arkivanov/essenty/instancekeeper/InstanceKeeper;", "()Lcom/arkivanov/essenty/instancekeeper/InstanceKeeper;", "instanceKeeper", "Lcom/arkivanov/essenty/backhandler/BackHandler;", "()Lcom/arkivanov/essenty/backhandler/BackHandler;", "backHandler", "Lcom/arkivanov/decompose/ComponentContextFactory;", "a", "()Lcom/arkivanov/decompose/ComponentContextFactory;", "componentContextFactory", "Output", "faq_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FaqComponent implements ComponentContext {

    /* JADX INFO: renamed from: a */
    private final /* synthetic */ ComponentContext f109420a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function1 output;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final FaqStoreFactory factory;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final FaqStore store;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final StateFlow state;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Flow labels;

    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b7\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m150671d2 = {"Lcom/kursx/smartbook/faq/FaqComponent$Output;", "", "faq_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static abstract class Output {
    }

    public FaqComponent(ComponentContext componentContext, StoreFactory storeFactory, Function1 output) {
        Intrinsics.m151744j(componentContext, "componentContext");
        Intrinsics.m151744j(storeFactory, "storeFactory");
        Intrinsics.m151744j(output, "output");
        this.f109420a = componentContext;
        this.output = output;
        this.factory = new FaqStoreFactory(storeFactory);
        FaqStore faqStore = (FaqStore) InstanceKeeperExtKt.m55210a(getInstanceKeeper(), Reflection.m151767b(FaqStore.class), new Function0() { // from class: com.kursx.smartbook.faq.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FaqComponent.m102821i(this.f109494b);
            }
        });
        this.store = faqStore;
        this.state = StoreExtKt.m55295b(faqStore);
        this.labels = StoreExtKt.m55294a(faqStore);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final FaqStore m102821i(FaqComponent faqComponent) {
        return faqComponent.factory.m102852d();
    }

    @Override // com.arkivanov.decompose.ComponentContextFactoryOwner
    /* JADX INFO: renamed from: a */
    public ComponentContextFactory getComponentContextFactory() {
        return this.f109420a.getComponentContextFactory();
    }

    @Override // com.arkivanov.essenty.instancekeeper.InstanceKeeperOwner
    /* JADX INFO: renamed from: b */
    public InstanceKeeper getInstanceKeeper() {
        return this.f109420a.getInstanceKeeper();
    }

    @Override // com.arkivanov.essenty.statekeeper.StateKeeperOwner
    /* JADX INFO: renamed from: c */
    public StateKeeper getStateKeeper() {
        return this.f109420a.getStateKeeper();
    }

    @Override // com.arkivanov.essenty.backhandler.BackHandlerOwner
    /* JADX INFO: renamed from: d */
    public BackHandler getBackHandler() {
        return this.f109420a.getBackHandler();
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Flow getLabels() {
        return this.labels;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final StateFlow getState() {
        return this.state;
    }

    @Override // com.arkivanov.essenty.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return this.f109420a.getLifecycle();
    }

    /* JADX INFO: renamed from: h */
    public final void m102824h(FaqStore.Intent event) {
        Intrinsics.m151744j(event, "event");
        this.store.accept(event);
    }
}
