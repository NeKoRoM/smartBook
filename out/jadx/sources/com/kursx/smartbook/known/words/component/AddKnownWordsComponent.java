package com.kursx.smartbook.known.words.component;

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
import com.kursx.smartbook.known.words.add.AddKnownWordsStore;
import com.kursx.smartbook.known.words.add.AddKnownWordsStoreFactory;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001=B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0012R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR#\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0006¢\u0006\u0012\n\u0004\b\u001f\u0010 \u0012\u0004\b#\u0010$\u001a\u0004\b!\u0010\"R\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020'0&8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*R\u0014\u0010/\u001a\u00020,8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0014\u00102\u001a\u0002008\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0016\u00101R\u0014\u00105\u001a\u0002038\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0013\u00104R\u0014\u00108\u001a\u0002068\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001a\u00107R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u0001098\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006>"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/component/AddKnownWordsComponent;", "Lcom/arkivanov/decompose/ComponentContext;", "", "language", "componentContext", "Lcom/arkivanov/mvikotlin/core/store/StoreFactory;", "storeFactory", "Lkotlin/Function1;", "Lcom/kursx/smartbook/known/words/component/AddKnownWordsComponent$Output;", "", "output", "<init>", "(Ljava/lang/String;Lcom/arkivanov/decompose/ComponentContext;Lcom/arkivanov/mvikotlin/core/store/StoreFactory;Lkotlin/jvm/functions/Function1;)V", "Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$Intent;", NotificationCompat.CATEGORY_EVENT, "h", "(Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$Intent;)V", "i", "(Lcom/kursx/smartbook/known/words/component/AddKnownWordsComponent$Output;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function1;", "Lcom/kursx/smartbook/known/words/add/AddKnownWordsStoreFactory;", "c", "Lcom/kursx/smartbook/known/words/add/AddKnownWordsStoreFactory;", "factory", "Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore;", "store", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$State;", "e", "Lkotlinx/coroutines/flow/StateFlow;", "g", "()Lkotlinx/coroutines/flow/StateFlow;", "getState$annotations", "()V", "state", "Lkotlinx/coroutines/flow/Flow;", "Lcom/kursx/smartbook/known/words/add/AddKnownWordsStore$Label;", "f", "Lkotlinx/coroutines/flow/Flow;", "()Lkotlinx/coroutines/flow/Flow;", "labels", "Lcom/arkivanov/essenty/lifecycle/Lifecycle;", "getLifecycle", "()Lcom/arkivanov/essenty/lifecycle/Lifecycle;", "lifecycle", "Lcom/arkivanov/essenty/statekeeper/StateKeeper;", "()Lcom/arkivanov/essenty/statekeeper/StateKeeper;", "stateKeeper", "Lcom/arkivanov/essenty/instancekeeper/InstanceKeeper;", "()Lcom/arkivanov/essenty/instancekeeper/InstanceKeeper;", "instanceKeeper", "Lcom/arkivanov/essenty/backhandler/BackHandler;", "()Lcom/arkivanov/essenty/backhandler/BackHandler;", "backHandler", "Lcom/arkivanov/decompose/ComponentContextFactory;", "a", "()Lcom/arkivanov/decompose/ComponentContextFactory;", "componentContextFactory", "Output", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AddKnownWordsComponent implements ComponentContext {

    /* JADX INFO: renamed from: a */
    private final /* synthetic */ ComponentContext f110761a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function1 output;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final AddKnownWordsStoreFactory factory;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final AddKnownWordsStore store;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final StateFlow state;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Flow labels;

    /* JADX INFO: loaded from: classes13.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/component/AddKnownWordsComponent$Output;", "", "<init>", "()V", "NavigateBack", "RefreshWords", "Lcom/kursx/smartbook/known/words/component/AddKnownWordsComponent$Output$NavigateBack;", "Lcom/kursx/smartbook/known/words/component/AddKnownWordsComponent$Output$RefreshWords;", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static abstract class Output {

        /* JADX INFO: loaded from: classes4.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/component/AddKnownWordsComponent$Output$NavigateBack;", "Lcom/kursx/smartbook/known/words/component/AddKnownWordsComponent$Output;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final /* data */ class NavigateBack extends Output {

            /* JADX INFO: renamed from: a */
            public static final NavigateBack f110767a = new NavigateBack();

            private NavigateBack() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof NavigateBack);
            }

            public int hashCode() {
                return 281590840;
            }

            public String toString() {
                return "NavigateBack";
            }
        }

        /* JADX INFO: loaded from: classes14.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/component/AddKnownWordsComponent$Output$RefreshWords;", "Lcom/kursx/smartbook/known/words/component/AddKnownWordsComponent$Output;", "", "language", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class RefreshWords extends Output {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final String language;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RefreshWords(String language) {
                super(null);
                Intrinsics.m151744j(language, "language");
                this.language = language;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getLanguage() {
                return this.language;
            }
        }

        private Output() {
        }

        public /* synthetic */ Output(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public AddKnownWordsComponent(final String language, ComponentContext componentContext, StoreFactory storeFactory, Function1 output) {
        Intrinsics.m151744j(language, "language");
        Intrinsics.m151744j(componentContext, "componentContext");
        Intrinsics.m151744j(storeFactory, "storeFactory");
        Intrinsics.m151744j(output, "output");
        this.f110761a = componentContext;
        this.output = output;
        this.factory = new AddKnownWordsStoreFactory(storeFactory);
        AddKnownWordsStore addKnownWordsStore = (AddKnownWordsStore) InstanceKeeperExtKt.m55210a(getInstanceKeeper(), Reflection.m151767b(AddKnownWordsStore.class), new Function0() { // from class: com.kursx.smartbook.known.words.component.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AddKnownWordsComponent.m103770j(this.f110796b, language);
            }
        });
        this.store = addKnownWordsStore;
        this.state = StoreExtKt.m55295b(addKnownWordsStore);
        this.labels = StoreExtKt.m55294a(addKnownWordsStore);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final AddKnownWordsStore m103770j(AddKnownWordsComponent addKnownWordsComponent, String str) {
        return addKnownWordsComponent.factory.m103763e(str);
    }

    @Override // com.arkivanov.decompose.ComponentContextFactoryOwner
    /* JADX INFO: renamed from: a */
    public ComponentContextFactory getComponentContextFactory() {
        return this.f110761a.getComponentContextFactory();
    }

    @Override // com.arkivanov.essenty.instancekeeper.InstanceKeeperOwner
    /* JADX INFO: renamed from: b */
    public InstanceKeeper getInstanceKeeper() {
        return this.f110761a.getInstanceKeeper();
    }

    @Override // com.arkivanov.essenty.statekeeper.StateKeeperOwner
    /* JADX INFO: renamed from: c */
    public StateKeeper getStateKeeper() {
        return this.f110761a.getStateKeeper();
    }

    @Override // com.arkivanov.essenty.backhandler.BackHandlerOwner
    /* JADX INFO: renamed from: d */
    public BackHandler getBackHandler() {
        return this.f110761a.getBackHandler();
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
        return this.f110761a.getLifecycle();
    }

    /* JADX INFO: renamed from: h */
    public final void m103773h(AddKnownWordsStore.Intent event) {
        Intrinsics.m151744j(event, "event");
        this.store.accept(event);
    }

    /* JADX INFO: renamed from: i */
    public final void m103774i(Output output) {
        Intrinsics.m151744j(output, "output");
        this.output.invoke(output);
    }
}
