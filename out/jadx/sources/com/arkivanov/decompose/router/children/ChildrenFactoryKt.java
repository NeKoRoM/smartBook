package com.arkivanov.decompose.router.children;

import androidx.core.app.NotificationCompat;
import com.arkivanov.decompose.Cancellation;
import com.arkivanov.decompose.GenericComponentContext;
import com.arkivanov.decompose.Relay;
import com.arkivanov.decompose.backhandler.ChildBackHandlerKt;
import com.arkivanov.decompose.value.Value;
import com.arkivanov.essenty.backhandler.BackCallback;
import com.arkivanov.essenty.backhandler.BackCallbackKt;
import com.arkivanov.essenty.backhandler.BackHandler;
import com.arkivanov.essenty.instancekeeper.InstanceKeeper;
import com.arkivanov.essenty.lifecycle.Lifecycle;
import com.arkivanov.essenty.statekeeper.SerializableContainer;
import com.arkivanov.essenty.statekeeper.StateKeeper;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a¿\u0004\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00050(\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000\"\b\b\u0001\u0010\u0003*\u00020\u0002\"\b\b\u0002\u0010\u0004*\u00020\u0002\"\b\b\u0003\u0010\u0005*\u00020\u0002\"\u000e\b\u0004\u0010\u0007*\b\u0012\u0004\u0012\u00028\u00010\u0006\"\b\b\u0005\u0010\b*\u00020\u0002*\u00028\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00030\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00040\r2#\u0010\u0014\u001a\u001f\u0012\u0013\u0012\u00118\u0004¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000f2#\u0010\u0016\u001a\u001f\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0015\u0012\u0006\u0012\u0004\u0018\u00018\u00040\u000f26\u0010\u0019\u001a2\u0012\u0013\u0012\u00118\u0004¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00118\u0003¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00028\u00040\u00172H\u0010\u001d\u001aD\u0012\u0013\u0012\u00118\u0004¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012%\u0012#\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u001b0\u001a¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00028\u00050\u00172:\b\u0002\u0010!\u001a4\u0012\u0013\u0012\u00118\u0004¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u001e\u0012\u0015\u0012\u0013\u0018\u00018\u0004¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020 0\u00172M\b\u0002\u0010#\u001aG\u0012\u0013\u0012\u00118\u0003¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00118\u0004¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u001e\u0012\u0013\u0012\u00118\u0004¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020 0\"2+\b\u0002\u0010$\u001a%\u0012\u0013\u0012\u00118\u0004¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0004\u0018\u00010\r0\u000f26\u0010'\u001a2\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(%\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(&\u0012\u0004\u0012\u00028\u00020\u0017¢\u0006\u0004\b)\u0010*\u001añ\u0001\u0010,\u001a\u0014\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030+\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000\"\b\b\u0001\u0010\u0003*\u00020\u0002\"\b\b\u0002\u0010\u0004*\u00020\u0002\"\u000e\b\u0003\u0010\u0007*\b\u0012\u0004\u0012\u00028\u00010\u0006*\u00028\u00002\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00030\r2#\u0010\u0014\u001a\u001f\u0012\u0013\u0012\u00118\u0003¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000f2#\u0010\u0016\u001a\u001f\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0015\u0012\u0006\u0012\u0004\u0018\u00018\u00030\u000f26\u0010'\u001a2\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(%\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(&\u0012\u0004\u0012\u00028\u00020\u0017H\u0002¢\u0006\u0004\b,\u0010-¨\u0006."}, m150671d2 = {"Lcom/arkivanov/decompose/GenericComponentContext;", "Ctx", "", "C", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "E", "Lcom/arkivanov/decompose/router/children/NavState;", "N", "S", "Lcom/arkivanov/decompose/router/children/NavigationSource;", "source", "", C14170v8.h.f104159W, "Lkotlin/Function0;", "initialState", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "state", "Lcom/arkivanov/essenty/statekeeper/SerializableContainer;", "saveState", "container", "restoreState", "Lkotlin/Function2;", NotificationCompat.CATEGORY_EVENT, "navTransformer", "", "Lcom/arkivanov/decompose/Child;", "children", "stateMapper", "newState", "oldState", "", "onStateChanged", "Lkotlin/Function3;", "onEventComplete", "backTransformer", "configuration", "componentContext", "childFactory", "Lcom/arkivanov/decompose/value/Value;", "a", "(Lcom/arkivanov/decompose/GenericComponentContext;Lcom/arkivanov/decompose/router/children/NavigationSource;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)Lcom/arkivanov/decompose/value/Value;", "Lcom/arkivanov/decompose/router/children/ChildrenNavigator;", "c", "(Lcom/arkivanov/decompose/GenericComponentContext;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)Lcom/arkivanov/decompose/router/children/ChildrenNavigator;", "decompose_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ChildrenFactoryKt {
    /* JADX INFO: renamed from: a */
    public static final Value m54900a(GenericComponentContext genericComponentContext, NavigationSource source, String key, Function0 initialState, Function1 saveState, Function1 restoreState, Function2 navTransformer, Function2 stateMapper, final Function2 onStateChanged, Function3 onEventComplete, Function1 backTransformer, Function2 childFactory) {
        Intrinsics.m151744j(genericComponentContext, "<this>");
        Intrinsics.m151744j(source, "source");
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(initialState, "initialState");
        Intrinsics.m151744j(saveState, "saveState");
        Intrinsics.m151744j(restoreState, "restoreState");
        Intrinsics.m151744j(navTransformer, "navTransformer");
        Intrinsics.m151744j(stateMapper, "stateMapper");
        Intrinsics.m151744j(onStateChanged, "onStateChanged");
        Intrinsics.m151744j(onEventComplete, "onEventComplete");
        Intrinsics.m151744j(backTransformer, "backTransformer");
        Intrinsics.m151744j(childFactory, "childFactory");
        BackHandler backHandlerM54643b = ChildBackHandlerKt.m54643b(genericComponentContext.getBackHandler(), null, 0, 3, null);
        final Relay relay = new Relay();
        final Cancellation cancellationMo54938b = source.mo54938b(new Function1<Object, Unit>() { // from class: com.arkivanov.decompose.router.children.ChildrenFactoryKt$children$cancellation$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m54912b(Object it) {
                Intrinsics.m151744j(it, "it");
                relay.m54631b(new NavEvent.Event(it));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m54912b(obj);
                return Unit.f175455a;
            }
        });
        final BackCallback backCallbackM55092a = BackCallbackKt.m55092a((31 & 1) != 0, (31 & 2) != 0 ? 0 : 0, (31 & 4) != 0 ? null : null, (31 & 8) != 0 ? null : null, (31 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.arkivanov.decompose.router.children.ChildrenFactoryKt$children$backCallback$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168332invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168332invoke() {
                relay.m54631b(NavEvent.Back.f61569a);
            }
        });
        relay.m54632d(new ChildrenFactoryKt$children$9(new EventProcessor()));
        Holder holder = new Holder(m54902c(genericComponentContext, key, initialState, saveState, restoreState, childFactory), stateMapper, navTransformer, new Function3<NavState<Object>, NavState<Object>, Boolean, Unit>() { // from class: com.arkivanov.decompose.router.children.ChildrenFactoryKt$children$holder$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            /* JADX INFO: renamed from: b */
            public final void m54913b(NavState newState, NavState navState, boolean z2) {
                Intrinsics.m151744j(newState, "newState");
                backCallbackM55092a.m55091j(z2);
                onStateChanged.invoke(newState, navState);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                m54913b((NavState) obj, (NavState) obj2, ((Boolean) obj3).booleanValue());
                return Unit.f175455a;
            }
        }, onEventComplete, backTransformer);
        relay.m54631b(new NavEvent.Init(holder));
        backHandlerM54643b.mo54649b(backCallbackM55092a);
        Lifecycle lifecycle = genericComponentContext.getLifecycle();
        if (lifecycle.get_state() == Lifecycle.State.DESTROYED) {
            cancellationMo54938b.cancel();
        } else {
            lifecycle.mo54882b(new Lifecycle.Callbacks() { // from class: com.arkivanov.decompose.router.children.ChildrenFactoryKt$children$$inlined$doOnDestroy$1
                @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
                public void onCreate() {
                    Lifecycle.Callbacks.DefaultImpls.m55124a(this);
                }

                @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
                public void onDestroy() {
                    cancellationMo54938b.cancel();
                }

                @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
                public void onPause() {
                    Lifecycle.Callbacks.DefaultImpls.m55126c(this);
                }

                @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
                public void onResume() {
                    Lifecycle.Callbacks.DefaultImpls.m55127d(this);
                }

                @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
                public void onStart() {
                    Lifecycle.Callbacks.DefaultImpls.m55128e(this);
                }

                @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
                public void onStop() {
                    Lifecycle.Callbacks.DefaultImpls.m55129f(this);
                }
            });
        }
        return holder.getState();
    }

    /* JADX INFO: renamed from: c */
    private static final ChildrenNavigator m54902c(final GenericComponentContext genericComponentContext, final String str, Function0 function0, final Function1 function1, Function1 function2, Function2 function3) {
        List listM54941b;
        SerializableContainer serializableContainerM54942c;
        StateKeeper stateKeeper = genericComponentContext.getStateKeeper();
        SavedState.Companion companion = SavedState.INSTANCE;
        SavedState savedState = (SavedState) stateKeeper.mo55152a(str, companion.serializer());
        NavState navState = (savedState == null || (serializableContainerM54942c = savedState.getNavState()) == null) ? null : (NavState) function2.invoke(serializableContainerM54942c);
        final ChildrenNavigator childrenNavigator = new ChildrenNavigator(genericComponentContext.getLifecycle(), new Function1<Function0<? extends InstanceKeeper.Instance>, InstanceKeeper.Instance>() { // from class: com.arkivanov.decompose.router.children.ChildrenFactoryKt$childrenNavigator$navigator$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final InstanceKeeper.Instance invoke(Function0 factory) {
                Intrinsics.m151744j(factory, "factory");
                InstanceKeeper instanceKeeper = genericComponentContext.getInstanceKeeper();
                String str2 = str;
                InstanceKeeper.Instance instance = instanceKeeper.get(str2);
                if (instance != null) {
                    return instance;
                }
                InstanceKeeper.Instance instance2 = (InstanceKeeper.Instance) factory.invoke();
                instanceKeeper.mo55115a(str2, instance2);
                return instance2;
            }
        }, new DefaultChildItemFactory(genericComponentContext.getComponentContextFactory(), genericComponentContext.getLifecycle(), ChildBackHandlerKt.m54643b(genericComponentContext.getBackHandler(), null, 1, 1, null), function3), navState == null ? (NavState) function0.invoke() : navState, (savedState == null || (listM54941b = savedState.getChildState()) == null || navState == null) ? null : listM54941b);
        genericComponentContext.getStateKeeper().mo55154c(str, companion.serializer(), new Function0<SavedState>() { // from class: com.arkivanov.decompose.router.children.ChildrenFactoryKt$childrenNavigator$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SavedState invoke() {
                SerializableContainer serializableContainer = (SerializableContainer) function1.invoke(childrenNavigator.getNavState());
                if (serializableContainer != null) {
                    return new SavedState(serializableContainer, childrenNavigator.m54927k());
                }
                return null;
            }
        });
        return childrenNavigator;
    }
}
