package com.yandex.div.core.view2;

import android.view.View;
import com.android.billingclient.api.BillingClient;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.Disposable;
import com.yandex.div.internal.core.ExpressionSubscriber;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.Div;
import com.yandex.div2.DivSightAction;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001,B_\u0012*\u0010\t\u001a&\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0002\u0012*\u0010\n\u001a&\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\r\u001a\u00020\b*\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J=\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00062\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001b\u001a\u00020\b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u001a¢\u0006\u0004\b\u001b\u0010\u001cR8\u0010\t\u001a&\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR8\u0010\n\u001a&\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR&\u0010$\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R0\u0010)\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020&0%j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020&`'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010(R \u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010#¨\u0006-"}, m150671d2 = {"Lcom/yandex/div/core/view2/SightActionIsEnabledObserver;", "", "Lkotlin/Function5;", "Lcom/yandex/div/core/view2/Div2View;", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "Landroid/view/View;", "Lcom/yandex/div2/Div;", "Lcom/yandex/div2/DivSightAction;", "", "onEnable", "onDisable", "<init>", "(Lkotlin/jvm/functions/Function5;Lkotlin/jvm/functions/Function5;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/view/View;)V", "action", "f", "(Lcom/yandex/div2/DivSightAction;)V", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "div2View", "resolver", TtmlNode.TAG_DIV, "", "actions", "h", "(Landroid/view/View;Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div2/Div;Ljava/util/List;)V", "", "g", "(Ljava/lang/Iterable;)V", "a", "Lkotlin/jvm/functions/Function5;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/WeakHashMap;", "", "c", "Ljava/util/WeakHashMap;", "boundedActions", "Ljava/util/HashMap;", "Lcom/yandex/div/core/view2/SightActionIsEnabledObserver$Subscription;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", BillingClient.FeatureType.SUBSCRIPTIONS, "e", "hasSubscription", "Subscription", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class SightActionIsEnabledObserver {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Function5 onEnable;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function5 onDisable;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final WeakHashMap boundedActions;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final HashMap subscriptions;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final WeakHashMap hasSubscription;

    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u000b\u001a\u0004\b\f\u0010\rR%\u0010\u0005\u001a\u0010\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u00040\u00040\u000e8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"Lcom/yandex/div/core/view2/SightActionIsEnabledObserver$Subscription;", "", "Lcom/yandex/div/core/Disposable;", "disposable", "Landroid/view/View;", "owner", "<init>", "(Lcom/yandex/div/core/Disposable;Landroid/view/View;)V", "", "a", "()V", "Lcom/yandex/div/core/Disposable;", "getDisposable", "()Lcom/yandex/div/core/Disposable;", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/ref/WeakReference;", "()Ljava/lang/ref/WeakReference;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private static final class Subscription {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Disposable disposable;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final WeakReference owner;

        public Subscription(Disposable disposable, View owner) {
            Intrinsics.m151744j(disposable, "disposable");
            Intrinsics.m151744j(owner, "owner");
            this.disposable = disposable;
            this.owner = new WeakReference(owner);
        }

        /* JADX INFO: renamed from: a */
        public final void m121204a() {
            this.disposable.close();
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final WeakReference getOwner() {
            return this.owner;
        }
    }

    public SightActionIsEnabledObserver(Function5 onEnable, Function5 onDisable) {
        Intrinsics.m151744j(onEnable, "onEnable");
        Intrinsics.m151744j(onDisable, "onDisable");
        this.onEnable = onEnable;
        this.onDisable = onDisable;
        this.boundedActions = new WeakHashMap();
        this.subscriptions = new HashMap();
        this.hasSubscription = new WeakHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    private final void m121199d(final View view) {
        if (this.hasSubscription.containsKey(view) || !(view instanceof ExpressionSubscriber)) {
            return;
        }
        ((ExpressionSubscriber) view).mo120776c(new Disposable() { // from class: com.yandex.div.core.view2.w
            @Override // com.yandex.div.core.Disposable, java.lang.AutoCloseable, java.io.Closeable
            public final void close() {
                SightActionIsEnabledObserver.m121200e(this.f134202b, view);
            }
        });
        this.hasSubscription.put(view, Unit.f175455a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m121200e(SightActionIsEnabledObserver this$0, View this_addSubscriptionIfNeeded) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(this_addSubscriptionIfNeeded, "$this_addSubscriptionIfNeeded");
        Set setE = (Set) this$0.boundedActions.remove(this_addSubscriptionIfNeeded);
        if (setE == null) {
            setE = SetsKt.m151242e();
        }
        this$0.m121202g(setE);
    }

    /* JADX INFO: renamed from: f */
    private final void m121201f(DivSightAction action) {
        Set set;
        Subscription subscription = (Subscription) this.subscriptions.remove(action);
        if (subscription == null) {
            return;
        }
        subscription.m121204a();
        View view = (View) subscription.getOwner().get();
        if (view == null || (set = (Set) this.boundedActions.get(view)) == null) {
            return;
        }
        set.remove(action);
    }

    /* JADX INFO: renamed from: g */
    public final void m121202g(Iterable actions) {
        Intrinsics.m151744j(actions, "actions");
        Iterator it = actions.iterator();
        while (it.hasNext()) {
            m121201f((DivSightAction) it.next());
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m121203h(final View view, final Div2View div2View, final ExpressionResolver resolver, final Div div, List actions) {
        Subscription subscription;
        this = this;
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(div2View, "div2View");
        Intrinsics.m151744j(resolver, "resolver");
        Intrinsics.m151744j(div, "div");
        Intrinsics.m151744j(actions, "actions");
        m121199d(view);
        WeakHashMap weakHashMap = this.boundedActions;
        Set<DivSightAction> setE = (Set) weakHashMap.get(view);
        if (setE == null) {
            setE = SetsKt.m151242e();
        }
        Set setA0 = CollectionsKt.m151087A0(actions, setE);
        Set setS1 = CollectionsKt.m151145s1(setA0);
        for (DivSightAction divSightAction : setE) {
            if (!setA0.contains(divSightAction) && (subscription = (Subscription) this.subscriptions.remove(divSightAction)) != null) {
                subscription.m121204a();
            }
        }
        Iterator it = actions.iterator();
        while (it.hasNext()) {
            final DivSightAction divSightAction2 = (DivSightAction) it.next();
            if (!setA0.contains(divSightAction2)) {
                setS1.add(divSightAction2);
                this.m121201f(divSightAction2);
                this.subscriptions.put(divSightAction2, new Subscription(divSightAction2.getIsEnabled().mo124186f(resolver, new Function1<Boolean, Unit>() { // from class: com.yandex.div.core.view2.SightActionIsEnabledObserver$observe$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m121206b(boolean z2) {
                        if (z2) {
                            this.f132712g.onEnable.mo15299w(div2View, resolver, view, div, divSightAction2);
                        } else {
                            this.f132712g.onDisable.mo15299w(div2View, resolver, view, div, divSightAction2);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m121206b(((Boolean) obj).booleanValue());
                        return Unit.f175455a;
                    }
                }), view));
                setA0 = setA0;
            }
        }
        weakHashMap.put(view, setS1);
    }
}
