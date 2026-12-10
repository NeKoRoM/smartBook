package com.arkivanov.decompose.router.children;

import com.arkivanov.decompose.Child;
import com.arkivanov.decompose.router.children.NavState;
import com.arkivanov.essenty.instancekeeper.InstanceKeeper;
import com.arkivanov.essenty.lifecycle.Lifecycle;
import com.arkivanov.essenty.lifecycle.LifecycleRegistryExtKt;
import com.arkivanov.essenty.statekeeper.SerializableContainer;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u0001*\n\b\u0001\u0010\u0003 \u0001*\u00020\u0001*\u000e\b\u0002\u0010\u0005*\b\u0012\u0004\u0012\u00028\u00000\u00042\u00020\u0001:\u0001JBf\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012'\u0010\u000e\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\n0\t¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\n0\b\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000f\u0012\u0006\u0010\u0011\u001a\u00028\u0002\u0012\u0010\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u0012¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00028\u00022\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001d\u001a\u00020\u00182\u0012\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001b0\u0012H\b¢\u0006\u0004\b\u001d\u0010\u001eJa\u0010$\u001a \u0012\u001c\u0012\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010 \u0012\u0004\u0012\u00020#0\"0\u00122\u0012\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001b0\u00122\u001e\u0010!\u001a\u001a\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010 0\u001fH\b¢\u0006\u0004\b$\u0010%J7\u0010)\u001a\u00020\u00182\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000&2\u0018\u0010!\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010 0(H\b¢\u0006\u0004\b)\u0010*J5\u0010,\u001a\u00020\u00182$\u0010+\u001a \u0012\u001c\u0012\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010 \u0012\u0004\u0012\u00020#0\"0\u0012H\b¢\u0006\u0004\b,\u0010\u001eJ7\u00100\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010 2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010-2\u0006\u0010/\u001a\u00020#H\b¢\u0006\u0004\b0\u00101J\u001b\u00102\u001a\u00020\u0018*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030-H\u0002¢\u0006\u0004\b2\u00103J\u0015\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0012¢\u0006\u0004\b4\u00105J\u0015\u00106\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00028\u0002¢\u0006\u0004\b6\u00107R \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000f8\bX\u0088\u0004¢\u0006\u0006\n\u0004\b8\u00109R$\u0010\u0011\u001a\u00028\u00022\u0006\u0010:\u001a\u00028\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b2\u0010;\u001a\u0004\b<\u0010=R<\u0010A\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010 0>j\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010 `?8\bX\u0088\u0004¢\u0006\u0006\n\u0004\b)\u0010@R&\u0010G\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010B8\bX\u0088\u0004¢\u0006\f\n\u0004\bC\u0010D\u0012\u0004\bE\u0010FR#\u0010I\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010H0\u00128F¢\u0006\u0006\u001a\u0004\bC\u00105¨\u0006K"}, m150671d2 = {"Lcom/arkivanov/decompose/router/children/ChildrenNavigator;", "", "C", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/decompose/router/children/NavState;", "N", "Lcom/arkivanov/essenty/lifecycle/Lifecycle;", "lifecycle", "Lkotlin/Function1;", "Lkotlin/Function0;", "Lcom/arkivanov/essenty/instancekeeper/InstanceKeeper$Instance;", "Lkotlin/ParameterName;", "name", "factory", "retainedInstanceSupplier", "Lcom/arkivanov/decompose/router/children/ChildItemFactory;", "childItemFactory", "navState", "", "Lcom/arkivanov/essenty/statekeeper/SerializableContainer;", "savedChildState", "<init>", "(Lcom/arkivanov/essenty/lifecycle/Lifecycle;Lkotlin/jvm/functions/Function1;Lcom/arkivanov/decompose/router/children/ChildItemFactory;Lcom/arkivanov/decompose/router/children/NavState;Ljava/util/List;)V", "savedStates", "", "j", "(Lcom/arkivanov/decompose/router/children/NavState;Ljava/util/List;)V", "Lcom/arkivanov/decompose/router/children/ChildNavState;", "newStates", "l", "(Ljava/util/List;)V", "", "Lcom/arkivanov/decompose/router/children/ChildItem;", "oldItems", "Lkotlin/Pair;", "Lcom/arkivanov/decompose/router/children/ChildNavState$Status;", "g", "(Ljava/util/List;Ljava/util/Map;)Ljava/util/List;", "", "newConfigurations", "", "c", "(Ljava/util/Set;Ljava/util/Collection;)V", "newItems", "i", "Lcom/arkivanov/decompose/router/children/ChildItem$Created;", "item", "status", "h", "(Lcom/arkivanov/decompose/router/children/ChildItem$Created;Lcom/arkivanov/decompose/router/children/ChildNavState$Status;)Lcom/arkivanov/decompose/router/children/ChildItem;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/arkivanov/decompose/router/children/ChildItem$Created;)V", CampaignEx.JSON_KEY_AD_K, "()Ljava/util/List;", "f", "(Lcom/arkivanov/decompose/router/children/NavState;)V", "a", "Lcom/arkivanov/decompose/router/children/ChildItemFactory;", "<set-?>", "Lcom/arkivanov/decompose/router/children/NavState;", "e", "()Lcom/arkivanov/decompose/router/children/NavState;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "items", "Lcom/arkivanov/decompose/router/children/ChildrenNavigator$RetainedInstance;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/arkivanov/decompose/router/children/ChildrenNavigator$RetainedInstance;", "getRetainedInstance$annotations", "()V", "retainedInstance", "Lcom/arkivanov/decompose/Child;", "children", "RetainedInstance", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ChildrenNavigator<C, T, N extends NavState<? extends C>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ChildItemFactory childItemFactory;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private NavState navState;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ArrayList items;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final RetainedInstance retainedInstance;

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000*\b\b\u0003\u0010\u0002*\u00020\u0001*\b\b\u0004\u0010\u0003*\u00020\u00012\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\u0006R)\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00040\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000f"}, m150671d2 = {"Lcom/arkivanov/decompose/router/children/ChildrenNavigator$RetainedInstance;", "", "C", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/essenty/instancekeeper/InstanceKeeper$Instance;", "<init>", "()V", "", "onDestroy", "", "Lcom/arkivanov/decompose/router/children/ChildItem$Created;", "a", "Ljava/util/List;", "()Ljava/util/List;", "items", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    @SourceDebugExtension
    static final class RetainedInstance<C, T> implements InstanceKeeper.Instance {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final List items = new ArrayList();

        /* JADX INFO: renamed from: a, reason: from getter */
        public final List getItems() {
            return this.items;
        }

        @Override // com.arkivanov.essenty.instancekeeper.InstanceKeeper.Instance
        public void onDestroy() {
            Iterator<T> it = this.items.iterator();
            while (it.hasNext()) {
                ((ChildItem.Created) it.next()).getInstanceKeeperDispatcher().destroy();
            }
            this.items.clear();
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f61552a;

        static {
            int[] iArr = new int[ChildNavState.Status.values().length];
            try {
                iArr[ChildNavState.Status.DESTROYED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChildNavState.Status.CREATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ChildNavState.Status.STARTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ChildNavState.Status.RESUMED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f61552a = iArr;
        }
    }

    public ChildrenNavigator(Lifecycle lifecycle, Function1 retainedInstanceSupplier, ChildItemFactory childItemFactory, NavState navState, List list) {
        Intrinsics.m151744j(lifecycle, "lifecycle");
        Intrinsics.m151744j(retainedInstanceSupplier, "retainedInstanceSupplier");
        Intrinsics.m151744j(childItemFactory, "childItemFactory");
        Intrinsics.m151744j(navState, "navState");
        this.childItemFactory = childItemFactory;
        this.navState = navState;
        this.items = new ArrayList();
        Object objInvoke = retainedInstanceSupplier.invoke(new Function0<InstanceKeeper.Instance>() { // from class: com.arkivanov.decompose.router.children.ChildrenNavigator$retainedInstance$1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final InstanceKeeper.Instance invoke() {
                return new ChildrenNavigator.RetainedInstance();
            }
        });
        Intrinsics.m151742h(objInvoke, "null cannot be cast to non-null type com.arkivanov.decompose.router.children.ChildrenNavigator.RetainedInstance<C of com.arkivanov.decompose.router.children.ChildrenNavigator, T of com.arkivanov.decompose.router.children.ChildrenNavigator>");
        RetainedInstance retainedInstance = (RetainedInstance) objInvoke;
        this.retainedInstance = retainedInstance;
        if (list == null) {
            retainedInstance.onDestroy();
            m54923l(navState.getChildren());
        } else {
            m54922j(navState, list);
        }
        if (lifecycle.get_state() != Lifecycle.State.DESTROYED) {
            lifecycle.mo54882b(new Lifecycle.Callbacks() { // from class: com.arkivanov.decompose.router.children.ChildrenNavigator$special$$inlined$doOnDestroy$1
                @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
                public void onCreate() {
                    Lifecycle.Callbacks.DefaultImpls.m55124a(this);
                }

                @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
                public void onDestroy() {
                    for (ChildItem childItem : CollectionsKt.m151079X(this.f61554a.items)) {
                        if (childItem instanceof ChildItem.Created) {
                            ChildItem.Created created = (ChildItem.Created) childItem;
                            created.getBackHandler().stop();
                            LifecycleRegistryExtKt.m55134b(created.getLifecycleRegistry());
                        } else {
                            boolean z2 = childItem instanceof ChildItem.Destroyed;
                        }
                    }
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
            return;
        }
        for (ChildItem childItem : CollectionsKt.m151079X(this.items)) {
            if (childItem instanceof ChildItem.Created) {
                ChildItem.Created created = (ChildItem.Created) childItem;
                created.getBackHandler().stop();
                LifecycleRegistryExtKt.m55134b(created.getLifecycleRegistry());
            } else {
                boolean z2 = childItem instanceof ChildItem.Destroyed;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m54917b(ChildItem.Created created) {
        created.getBackHandler().stop();
        LifecycleRegistryExtKt.m55134b(created.getLifecycleRegistry());
        created.getInstanceKeeperDispatcher().destroy();
    }

    /* JADX INFO: renamed from: c */
    private final void m54918c(Set newConfigurations, Collection oldItems) {
        Iterator it = oldItems.iterator();
        while (it.hasNext()) {
            ChildItem childItem = (ChildItem) it.next();
            ChildItem.Created created = childItem instanceof ChildItem.Created ? (ChildItem.Created) childItem : null;
            if (created != null && !newConfigurations.contains(childItem.getConfiguration())) {
                m54917b(created);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    private final List m54919g(List newStates, Map oldItems) {
        Pair pairM150704a;
        Pair pair;
        ArrayList arrayList = new ArrayList(newStates.size());
        Iterator<T> it = newStates.iterator();
        while (it.hasNext()) {
            ChildNavState childNavState = (ChildNavState) it.next();
            ChildItem childItem = (ChildItem) oldItems.get(childNavState.getConfiguration());
            if (childItem instanceof ChildItem.Created) {
                pairM150704a = TuplesKt.m150704a(childItem, childNavState.getStatus());
            } else {
                int i3 = 2;
                if (childItem instanceof ChildItem.Destroyed) {
                    int i4 = WhenMappings.f61552a[childNavState.getStatus().ordinal()];
                    if (i4 == 1) {
                        pairM150704a = TuplesKt.m150704a(childItem, childNavState.getStatus());
                    } else {
                        if (i4 != 2 && i4 != 3 && i4 != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        ChildItem.Created createdM54897a = ChildItemFactory.DefaultImpls.m54897a(this.childItemFactory, childNavState.getConfiguration(), ((ChildItem.Destroyed) childItem).getSavedState(), null, 4, null);
                        LifecycleRegistryExtKt.m55133a(createdM54897a.getLifecycleRegistry());
                        pair = new Pair(createdM54897a, childNavState.getStatus());
                        pairM150704a = pair;
                    }
                } else {
                    if (childItem != null) {
                        throw new NoWhenBranchMatchedException();
                    }
                    int i5 = WhenMappings.f61552a[childNavState.getStatus().ordinal()];
                    if (i5 == 1) {
                        pairM150704a = TuplesKt.m150704a(new ChildItem.Destroyed(childNavState.getConfiguration(), null, i3, 0 == true ? 1 : 0), childNavState.getStatus());
                    } else {
                        if (i5 != 2 && i5 != 3 && i5 != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        ChildItem.Created createdM54897a2 = ChildItemFactory.DefaultImpls.m54897a(this.childItemFactory, childNavState.getConfiguration(), null, null, 6, null);
                        LifecycleRegistryExtKt.m55133a(createdM54897a2.getLifecycleRegistry());
                        pair = new Pair(createdM54897a2, childNavState.getStatus());
                        pairM150704a = pair;
                    }
                }
            }
            arrayList.add(pairM150704a);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    private final ChildItem m54920h(ChildItem.Created item, ChildNavState.Status status) {
        int i3 = WhenMappings.f61552a[status.ordinal()];
        if (i3 == 1) {
            SerializableContainer serializableContainerMo55156e = item.getStateKeeperDispatcher().mo55156e();
            m54917b(item);
            return new ChildItem.Destroyed(item.getConfiguration(), serializableContainerMo55156e);
        }
        if (i3 == 2) {
            this.retainedInstance.getItems().add(item);
            if (item.getLifecycleRegistry().get_state() == Lifecycle.State.CREATED) {
                return item;
            }
            item.getBackHandler().stop();
            LifecycleRegistryExtKt.m55138f(item.getLifecycleRegistry());
            return item;
        }
        if (i3 != 3) {
            if (i3 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            this.retainedInstance.getItems().add(item);
            if (item.getLifecycleRegistry().get_state() == Lifecycle.State.RESUMED) {
                return item;
            }
            item.getBackHandler().start();
            LifecycleRegistryExtKt.m55136d(item.getLifecycleRegistry());
            return item;
        }
        this.retainedInstance.getItems().add(item);
        Lifecycle.State state = item.getLifecycleRegistry().get_state();
        Lifecycle.State state2 = Lifecycle.State.STARTED;
        if (state.compareTo(state2) < 0) {
            item.getBackHandler().start();
            LifecycleRegistryExtKt.m55137e(item.getLifecycleRegistry());
            return item;
        }
        if (item.getLifecycleRegistry().get_state().compareTo(state2) <= 0) {
            return item;
        }
        LifecycleRegistryExtKt.m55135c(item.getLifecycleRegistry());
        return item;
    }

    /* JADX INFO: renamed from: i */
    private final void m54921i(List newItems) {
        this.items.clear();
        this.retainedInstance.getItems().clear();
        Iterator<T> it = newItems.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            ChildItem childItemM54920h = (ChildItem) pair.getFirst();
            ChildNavState.Status status = (ChildNavState.Status) pair.getSecond();
            ArrayList arrayList = this.items;
            if (childItemM54920h instanceof ChildItem.Created) {
                childItemM54920h = m54920h((ChildItem.Created) childItemM54920h, status);
            } else if (!(childItemM54920h instanceof ChildItem.Destroyed)) {
                throw new NoWhenBranchMatchedException();
            }
            arrayList.add(childItemM54920h);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v14, types: [com.arkivanov.decompose.router.children.ChildItem$Created, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v15, types: [com.arkivanov.decompose.router.children.ChildItem$Created, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v16, types: [com.arkivanov.decompose.router.children.ChildItem$Created, java.lang.Object] */
    /* JADX INFO: renamed from: j */
    private final void m54922j(NavState navState, List savedStates) {
        ?? destroyed;
        List items = this.retainedInstance.getItems();
        HashMap map = new HashMap();
        for (T t2 : items) {
            map.put(((ChildItem.Created) t2).getConfiguration(), t2);
        }
        this.retainedInstance.getItems().clear();
        for (Pair pair : CollectionsKt.m151157y1(navState.getChildren(), savedStates)) {
            ChildNavState childNavState = (ChildNavState) pair.getFirst();
            SerializableContainer serializableContainer = (SerializableContainer) pair.getSecond();
            ArrayList arrayList = this.items;
            int i3 = WhenMappings.f61552a[childNavState.getStatus().ordinal()];
            if (i3 == 1) {
                destroyed = new ChildItem.Destroyed(childNavState.getConfiguration(), serializableContainer);
            } else if (i3 == 2) {
                ChildItemFactory childItemFactory = this.childItemFactory;
                Object configuration = childNavState.getConfiguration();
                ChildItem.Created created = (ChildItem.Created) map.remove(childNavState.getConfiguration());
                destroyed = childItemFactory.mo54896a(configuration, serializableContainer, created != null ? created.getInstanceKeeperDispatcher() : null);
                this.retainedInstance.getItems().add(destroyed);
                LifecycleRegistryExtKt.m55133a(destroyed.getLifecycleRegistry());
            } else if (i3 == 3) {
                ChildItemFactory childItemFactory2 = this.childItemFactory;
                Object configuration2 = childNavState.getConfiguration();
                ChildItem.Created created2 = (ChildItem.Created) map.remove(childNavState.getConfiguration());
                destroyed = childItemFactory2.mo54896a(configuration2, serializableContainer, created2 != null ? created2.getInstanceKeeperDispatcher() : null);
                this.retainedInstance.getItems().add(destroyed);
                destroyed.getBackHandler().start();
                LifecycleRegistryExtKt.m55137e(destroyed.getLifecycleRegistry());
            } else {
                if (i3 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                ChildItemFactory childItemFactory3 = this.childItemFactory;
                Object configuration3 = childNavState.getConfiguration();
                ChildItem.Created created3 = (ChildItem.Created) map.remove(childNavState.getConfiguration());
                destroyed = childItemFactory3.mo54896a(configuration3, serializableContainer, created3 != null ? created3.getInstanceKeeperDispatcher() : null);
                this.retainedInstance.getItems().add(destroyed);
                destroyed.getBackHandler().start();
                LifecycleRegistryExtKt.m55136d(destroyed.getLifecycleRegistry());
            }
            arrayList.add(destroyed);
        }
        Collection collectionValues = map.values();
        Intrinsics.m151743i(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((ChildItem.Created) it.next()).getInstanceKeeperDispatcher().destroy();
        }
    }

    /* JADX INFO: renamed from: l */
    private final void m54923l(List newStates) {
        HashSet hashSet = new HashSet();
        Iterator<T> it = newStates.iterator();
        while (it.hasNext()) {
            hashSet.add(((ChildNavState) it.next()).getConfiguration());
        }
        if (hashSet.size() == newStates.size()) {
            ArrayList arrayList = this.items;
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(arrayList, 10)), 16));
            for (T t2 : arrayList) {
                linkedHashMap.put(((ChildItem) t2).getConfiguration(), t2);
            }
            List listM54919g = m54919g(newStates, linkedHashMap);
            m54918c(hashSet, linkedHashMap.values());
            m54921i(listM54919g);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Configurations must be unique: ");
        List list = newStates;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((ChildNavState) it2.next()).getConfiguration());
        }
        sb.append(arrayList2);
        sb.append('.');
        throw new IllegalStateException(sb.toString().toString());
    }

    /* JADX INFO: renamed from: d */
    public final List m54924d() {
        ArrayList<ChildItem> arrayList = this.items;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
        for (ChildItem childItem : arrayList) {
            Object objMo54889b = childItem.getCom.ironsource.f5.o java.lang.String();
            arrayList2.add(objMo54889b != null ? new Child.Created(childItem.getConfiguration(), objMo54889b) : new Child.Destroyed(childItem.getConfiguration()));
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final NavState getNavState() {
        return this.navState;
    }

    /* JADX INFO: renamed from: f */
    public final void m54926f(NavState navState) {
        Intrinsics.m151744j(navState, "navState");
        m54923l(navState.getChildren());
        this.navState = navState;
    }

    /* JADX INFO: renamed from: k */
    public final List m54927k() {
        SerializableContainer serializableContainerM54895d;
        ArrayList<ChildItem> arrayList = this.items;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
        for (ChildItem childItem : arrayList) {
            if (childItem instanceof ChildItem.Created) {
                serializableContainerM54895d = ((ChildItem.Created) childItem).getStateKeeperDispatcher().mo55156e();
            } else {
                if (!(childItem instanceof ChildItem.Destroyed)) {
                    throw new NoWhenBranchMatchedException();
                }
                serializableContainerM54895d = ((ChildItem.Destroyed) childItem).getSavedState();
            }
            arrayList2.add(serializableContainerM54895d);
        }
        return arrayList2;
    }
}
