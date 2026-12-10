package com.arkivanov.decompose.router.stack;

import com.arkivanov.decompose.Child;
import com.arkivanov.decompose.GenericComponentContext;
import com.arkivanov.decompose.router.children.ChildrenFactoryKt;
import com.arkivanov.decompose.router.children.NavigationSource;
import com.arkivanov.decompose.value.Value;
import com.arkivanov.essenty.statekeeper.SerializableContainer;
import com.arkivanov.essenty.statekeeper.SerializableContainerKt;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a¼\u0001\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00170\u0016\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000\"\b\b\u0001\u0010\u0003*\u00020\u0002\"\b\b\u0002\u0010\u0004*\u00020\u0002*\u00028\u00002\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00060\u00052\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\b2\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000b0\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2'\u0010\u0015\u001a#\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0011¢\u0006\u0004\b\u0018\u0010\u0019\u001a°\u0001\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00170\u0016\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000\"\b\b\u0001\u0010\u0003*\u00020\u0002\"\b\b\u0002\u0010\u0004*\u00020\u0002*\u00028\u00002\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00060\u00052\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\b2\u0006\u0010\u001a\u001a\u00028\u00012\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2'\u0010\u0015\u001a#\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0011¢\u0006\u0004\b\u001b\u0010\u001c\u001aä\u0001\u0010!\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00170\u0016\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000\"\b\b\u0001\u0010\u0003*\u00020\u0002\"\b\b\u0002\u0010\u0004*\u00020\u0002*\u00028\u00002\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00060\u00052\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000b0\n2\u001a\u0010\u001f\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001d2\u001a\u0010 \u001a\u0016\u0012\u0004\u0012\u00020\u001e\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000b0\u001d2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2'\u0010\u0015\u001a#\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0011¢\u0006\u0004\b!\u0010\"¨\u0006#"}, m150671d2 = {"Lcom/arkivanov/decompose/GenericComponentContext;", "Ctx", "", "C", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/decompose/router/children/NavigationSource;", "Lcom/arkivanov/decompose/router/stack/StackNavigation$Event;", "source", "Lkotlinx/serialization/KSerializer;", "serializer", "Lkotlin/Function0;", "", "initialStack", "", C14170v8.h.f104159W, "", "handleBackButton", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "configuration", "childFactory", "Lcom/arkivanov/decompose/value/Value;", "Lcom/arkivanov/decompose/router/stack/ChildStack;", "c", "(Lcom/arkivanov/decompose/GenericComponentContext;Lcom/arkivanov/decompose/router/children/NavigationSource;Lkotlinx/serialization/KSerializer;Lkotlin/jvm/functions/Function0;Ljava/lang/String;ZLkotlin/jvm/functions/Function2;)Lcom/arkivanov/decompose/value/Value;", "initialConfiguration", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/arkivanov/decompose/GenericComponentContext;Lcom/arkivanov/decompose/router/children/NavigationSource;Lkotlinx/serialization/KSerializer;Ljava/lang/Object;Ljava/lang/String;ZLkotlin/jvm/functions/Function2;)Lcom/arkivanov/decompose/value/Value;", "Lkotlin/Function1;", "Lcom/arkivanov/essenty/statekeeper/SerializableContainer;", "saveStack", "restoreStack", "a", "(Lcom/arkivanov/decompose/GenericComponentContext;Lcom/arkivanov/decompose/router/children/NavigationSource;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/lang/String;ZLkotlin/jvm/functions/Function2;)Lcom/arkivanov/decompose/value/Value;", "decompose_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class ChildStackFactoryKt {
    /* JADX INFO: renamed from: a */
    public static final Value m55018a(GenericComponentContext genericComponentContext, NavigationSource source, final Function0 initialStack, final Function1 saveStack, final Function1 restoreStack, String key, final boolean z2, Function2 childFactory) {
        Intrinsics.m151744j(genericComponentContext, "<this>");
        Intrinsics.m151744j(source, "source");
        Intrinsics.m151744j(initialStack, "initialStack");
        Intrinsics.m151744j(saveStack, "saveStack");
        Intrinsics.m151744j(restoreStack, "restoreStack");
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(childFactory, "childFactory");
        return ChildrenFactoryKt.m54900a(genericComponentContext, source, key, new Function0<StackNavState<Object>>() { // from class: com.arkivanov.decompose.router.stack.ChildStackFactoryKt$childStack$4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final StackNavState invoke() {
                return new StackNavState((List) initialStack.invoke());
            }
        }, new Function1<StackNavState<Object>, SerializableContainer>() { // from class: com.arkivanov.decompose.router.stack.ChildStackFactoryKt$childStack$5
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SerializableContainer invoke(StackNavState it) {
                Intrinsics.m151744j(it, "it");
                return (SerializableContainer) saveStack.invoke(it.getConfigurations());
            }
        }, new Function1<SerializableContainer, StackNavState<Object>>() { // from class: com.arkivanov.decompose.router.stack.ChildStackFactoryKt$childStack$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final StackNavState invoke(SerializableContainer container) {
                Intrinsics.m151744j(container, "container");
                List list = (List) restoreStack.invoke(container);
                if (list == null) {
                    list = (List) initialStack.invoke();
                }
                return new StackNavState(list);
            }
        }, new Function2<StackNavState<Object>, StackNavigation.Event<Object>, StackNavState<Object>>() { // from class: com.arkivanov.decompose.router.stack.ChildStackFactoryKt$childStack$7
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final StackNavState invoke(StackNavState state, StackNavigation.Event event) {
                Intrinsics.m151744j(state, "state");
                Intrinsics.m151744j(event, "event");
                return new StackNavState((List) event.getTransformer().invoke(state.getConfigurations()));
            }
        }, new Function2<StackNavState<Object>, List<? extends Child<Object, Object>>, ChildStack<Object, Object>>() { // from class: com.arkivanov.decompose.router.stack.ChildStackFactoryKt$childStack$8
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ChildStack invoke(StackNavState stackNavState, List children) {
                Intrinsics.m151744j(stackNavState, "<anonymous parameter 0>");
                Intrinsics.m151744j(children, "children");
                return new ChildStack((Child.Created) CollectionsKt.m151093G0(children), CollectionsKt.m151134n0(children, 1));
            }
        }, (128 & 128) != 0 ? new Function2() { // from class: com.arkivanov.decompose.router.children.ChildrenFactoryKt$children$6
            /* JADX INFO: renamed from: b */
            public final void m54908b(NavState navState, NavState navState2) {
                Intrinsics.m151744j(navState, "<anonymous parameter 0>");
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m54908b((NavState) obj, (NavState) obj2);
                return Unit.f175455a;
            }
        } : null, (128 & 256) != 0 ? new Function3() { // from class: com.arkivanov.decompose.router.children.ChildrenFactoryKt$children$7
            /* JADX INFO: renamed from: b */
            public final void m54909b(Object obj, NavState navState, NavState navState2) {
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                Intrinsics.m151744j(navState, "<anonymous parameter 1>");
                Intrinsics.m151744j(navState2, "<anonymous parameter 2>");
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                m54909b(obj, (NavState) obj2, (NavState) obj3);
                return Unit.f175455a;
            }
        } : new Function3<StackNavigation.Event<Object>, StackNavState<Object>, StackNavState<Object>, Unit>() { // from class: com.arkivanov.decompose.router.stack.ChildStackFactoryKt$childStack$9
            /* JADX INFO: renamed from: b */
            public final void m55031b(StackNavigation.Event event, StackNavState newState, StackNavState oldState) {
                Intrinsics.m151744j(event, "event");
                Intrinsics.m151744j(newState, "newState");
                Intrinsics.m151744j(oldState, "oldState");
                event.getOnComplete().invoke(newState.getConfigurations(), oldState.getConfigurations());
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                m55031b((StackNavigation.Event) obj, (StackNavState) obj2, (StackNavState) obj3);
                return Unit.f175455a;
            }
        }, (128 & 512) != 0 ? new Function1() { // from class: com.arkivanov.decompose.router.children.ChildrenFactoryKt$children$8
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Void invoke(NavState it) {
                Intrinsics.m151744j(it, "it");
                return null;
            }
        } : new Function1<StackNavState<Object>, Function0<? extends StackNavState<Object>>>() { // from class: com.arkivanov.decompose.router.stack.ChildStackFactoryKt$childStack$10
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Function0 invoke(final StackNavState state) {
                Intrinsics.m151744j(state, "state");
                if (!z2 || state.getConfigurations().size() <= 1) {
                    return null;
                }
                return new Function0<StackNavState<Object>>() { // from class: com.arkivanov.decompose.router.stack.ChildStackFactoryKt$childStack$10.1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final StackNavState invoke() {
                        return new StackNavState(CollectionsKt.m151134n0(state.getConfigurations(), 1));
                    }
                };
            }
        }, childFactory);
    }

    /* JADX INFO: renamed from: b */
    public static final Value m55019b(GenericComponentContext genericComponentContext, NavigationSource source, KSerializer kSerializer, final Object initialConfiguration, String key, boolean z2, Function2 childFactory) {
        Intrinsics.m151744j(genericComponentContext, "<this>");
        Intrinsics.m151744j(source, "source");
        Intrinsics.m151744j(initialConfiguration, "initialConfiguration");
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(childFactory, "childFactory");
        return m55020c(genericComponentContext, source, kSerializer, new Function0<List<Object>>() { // from class: com.arkivanov.decompose.router.stack.ChildStackFactoryKt$childStack$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final List invoke() {
                return CollectionsKt.m151033e(initialConfiguration);
            }
        }, key, z2, childFactory);
    }

    /* JADX INFO: renamed from: c */
    public static final Value m55020c(GenericComponentContext genericComponentContext, NavigationSource source, final KSerializer kSerializer, Function0 initialStack, String key, boolean z2, Function2 childFactory) {
        Intrinsics.m151744j(genericComponentContext, "<this>");
        Intrinsics.m151744j(source, "source");
        Intrinsics.m151744j(initialStack, "initialStack");
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(childFactory, "childFactory");
        return m55018a(genericComponentContext, source, initialStack, new Function1<List<Object>, SerializableContainer>() { // from class: com.arkivanov.decompose.router.stack.ChildStackFactoryKt$childStack$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SerializableContainer invoke(List stack) {
                Intrinsics.m151744j(stack, "stack");
                KSerializer kSerializer2 = kSerializer;
                if (kSerializer2 != null) {
                    return SerializableContainerKt.m55185a(stack, BuiltinSerializersKt.m159903h(kSerializer2));
                }
                return null;
            }
        }, new Function1<SerializableContainer, List<Object>>() { // from class: com.arkivanov.decompose.router.stack.ChildStackFactoryKt$childStack$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(SerializableContainer container) {
                Intrinsics.m151744j(container, "container");
                KSerializer kSerializer2 = kSerializer;
                if (kSerializer2 != null) {
                    return (List) SerializableContainerKt.m55186b(container, BuiltinSerializersKt.m159903h(kSerializer2));
                }
                return null;
            }
        }, key, z2, childFactory);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Value m55021d(GenericComponentContext genericComponentContext, NavigationSource navigationSource, KSerializer kSerializer, Object obj, String str, boolean z2, Function2 function2, int i3, Object obj2) {
        if ((i3 & 8) != 0) {
            str = "DefaultChildStack";
        }
        return m55019b(genericComponentContext, navigationSource, kSerializer, obj, str, (i3 & 16) != 0 ? false : z2, function2);
    }
}
