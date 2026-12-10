package com.arkivanov.decompose.router.children;

import androidx.core.app.NotificationCompat;
import com.arkivanov.decompose.router.children.NavState;
import com.arkivanov.decompose.value.MutableValue;
import com.arkivanov.decompose.value.MutableValueBuilderKt;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u0001*\n\b\u0002\u0010\u0004 \u0000*\u00020\u0001*\u000e\b\u0003\u0010\u0006*\b\u0012\u0004\u0012\u00028\u00000\u0005*\b\b\u0004\u0010\u0007*\u00020\u00012\u00020\u0001Bê\u0002\u0012\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00030\b\u0012H\u0010\u0011\u001aD\u0012\u0013\u0012\u00118\u0003¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012%\u0012#\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000f0\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00028\u00040\n\u00126\u0010\u0013\u001a2\u0012\u0013\u0012\u00118\u0003¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00118\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00028\u00030\n\u0012M\u0010\u001a\u001aI\u0012\u0013\u0012\u00118\u0003¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0015\u0012\u0015\u0012\u0013\u0018\u00018\u0003¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00190\u0014\u0012K\u0010\u001b\u001aG\u0012\u0013\u0012\u00118\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00118\u0003¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00118\u0003¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00190\u0014\u0012)\u0010\u001e\u001a%\u0012\u0013\u0012\u00118\u0003¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0003\u0018\u00010\u001d0\u001c¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00028\u00032\u0006\u0010\u0016\u001a\u00028\u0003H\u0002¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00028\u0002¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0019¢\u0006\u0004\b%\u0010&R&\u0010\t\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00030\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010'RV\u0010\u0011\u001aD\u0012\u0013\u0012\u00118\u0003¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012%\u0012#\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000f0\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00028\u00040\n8\bX\u0088\u0004¢\u0006\u0006\n\u0004\b(\u0010)RD\u0010\u0013\u001a2\u0012\u0013\u0012\u00118\u0003¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00118\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00028\u00030\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010)R[\u0010\u001a\u001aI\u0012\u0013\u0012\u00118\u0003¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0015\u0012\u0015\u0012\u0013\u0018\u00018\u0003¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00190\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010*RY\u0010\u001b\u001aG\u0012\u0013\u0012\u00118\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00118\u0003¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00118\u0003¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00190\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010*R7\u0010\u001e\u001a%\u0012\u0013\u0012\u00118\u0003¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0003\u0018\u00010\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00040.8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b(\u00101R\u001e\u00104\u001a\n\u0012\u0004\u0012\u00028\u0003\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103¨\u00065"}, m150671d2 = {"Lcom/arkivanov/decompose/router/children/Holder;", "", "C", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "E", "Lcom/arkivanov/decompose/router/children/NavState;", "N", "S", "Lcom/arkivanov/decompose/router/children/ChildrenNavigator;", "navigator", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "state", "", "Lcom/arkivanov/decompose/Child;", "children", "stateMapper", NotificationCompat.CATEGORY_EVENT, "navTransformer", "Lkotlin/Function3;", "newState", "oldState", "", "isBackEnabled", "", "onStateChanged", "onEventComplete", "Lkotlin/Function1;", "Lkotlin/Function0;", "backTransformer", "<init>", "(Lcom/arkivanov/decompose/router/children/ChildrenNavigator;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/arkivanov/decompose/router/children/NavState;Lcom/arkivanov/decompose/router/children/NavState;)V", "c", "(Ljava/lang/Object;)V", "a", "()V", "Lcom/arkivanov/decompose/router/children/ChildrenNavigator;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function3;", "e", "f", "Lkotlin/jvm/functions/Function1;", "Lcom/arkivanov/decompose/value/MutableValue;", "g", "Lcom/arkivanov/decompose/value/MutableValue;", "()Lcom/arkivanov/decompose/value/MutableValue;", "h", "Lkotlin/jvm/functions/Function0;", "bt", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
final class Holder<C, T, E, N extends NavState<? extends C>, S> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ChildrenNavigator navigator;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function2 stateMapper;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Function2 navTransformer;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Function3 onStateChanged;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Function3 onEventComplete;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Function1 backTransformer;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final MutableValue state;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private Function0 bt;

    public Holder(ChildrenNavigator navigator, Function2 stateMapper, Function2 navTransformer, Function3 onStateChanged, Function3 onEventComplete, Function1 backTransformer) {
        Intrinsics.m151744j(navigator, "navigator");
        Intrinsics.m151744j(stateMapper, "stateMapper");
        Intrinsics.m151744j(navTransformer, "navTransformer");
        Intrinsics.m151744j(onStateChanged, "onStateChanged");
        Intrinsics.m151744j(onEventComplete, "onEventComplete");
        Intrinsics.m151744j(backTransformer, "backTransformer");
        this.navigator = navigator;
        this.stateMapper = stateMapper;
        this.navTransformer = navTransformer;
        this.onStateChanged = onStateChanged;
        this.onEventComplete = onEventComplete;
        this.backTransformer = backTransformer;
        this.state = MutableValueBuilderKt.m55064a(stateMapper.invoke(navigator.getNavState(), navigator.m54924d()));
        this.bt = (Function0) backTransformer.invoke(navigator.getNavState());
        onStateChanged.invoke(navigator.getNavState(), null, Boolean.valueOf(this.bt != null));
    }

    /* JADX INFO: renamed from: d */
    private final void m54931d(NavState newState, NavState oldState) {
        this.bt = (Function0) this.backTransformer.invoke(newState);
        this.state.mo55063c(this.stateMapper.invoke(newState, this.navigator.m54924d()));
        this.onStateChanged.invoke(newState, oldState, Boolean.valueOf(this.bt != null));
    }

    /* JADX INFO: renamed from: a */
    public final void m54932a() {
        NavState navState;
        Function0 function0 = this.bt;
        if (function0 == null || (navState = (NavState) function0.invoke()) == null) {
            return;
        }
        NavState navState2 = this.navigator.getNavState();
        this.navigator.m54926f(navState);
        m54931d(this.navigator.getNavState(), navState2);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final MutableValue getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: c */
    public final void m54934c(Object event) {
        Intrinsics.m151744j(event, "event");
        NavState navState = this.navigator.getNavState();
        ChildrenNavigator childrenNavigator = this.navigator;
        childrenNavigator.m54926f((NavState) this.navTransformer.invoke(childrenNavigator.getNavState(), event));
        NavState navState2 = this.navigator.getNavState();
        m54931d(navState2, navState);
        this.onEventComplete.invoke(event, navState2, navState);
    }
}
