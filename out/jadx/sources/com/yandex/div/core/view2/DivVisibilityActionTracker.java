package com.yandex.div.core.view2;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.os.HandlerCompat;
import androidx.core.view.ViewGroupKt;
import com.json.C13832nb;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.dagger.DivScope;
import com.yandex.div.core.util.SynchronizedWeakHashMap;
import com.yandex.div.core.util.ViewsKt;
import com.yandex.div.core.view2.divs.BaseDivViewExtensionsKt;
import com.yandex.div.core.view2.divs.DivSightExtensionsKt;
import com.yandex.div.internal.Assert;
import com.yandex.div.internal.KAssert;
import com.yandex.div.internal.KLog;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div.logging.Severity;
import com.yandex.div2.Div;
import com.yandex.div2.DivData;
import com.yandex.div2.DivDisappearAction;
import com.yandex.div2.DivSightAction;
import com.yandex.div2.DivVisibilityAction;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0011\u0018\u0000 92\u00020\u0001:\u0001`B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JE\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u001a\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u000f0\u000eH\u0012¢\u0006\u0004\b\u0012\u0010\u0013J=\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0012¢\u0006\u0004\b\u001b\u0010\u001cJ9\u0010 \u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u001eH\u0012¢\u0006\u0004\b \u0010!J=\u0010%\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010$\u001a\u00020#H\u0012¢\u0006\u0004\b%\u0010&J)\u0010)\u001a\u00020\u00112\u0006\u0010(\u001a\u00020'2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001d\u001a\u00020\u0019H\u0012¢\u0006\u0004\b)\u0010*J'\u0010+\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001eH\u0012¢\u0006\u0004\b+\u0010,J\u001b\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0-H\u0016¢\u0006\u0004\b.\u0010/J\u001d\u00101\u001a\u00020\u00112\f\u00100\u001a\b\u0012\u0004\u0012\u00020\n0\u0018H\u0017¢\u0006\u0004\b1\u00102JA\u00103\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0017¢\u0006\u0004\b3\u0010\u001cJ'\u00104\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b4\u00105J)\u00108\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\u0006\u00106\u001a\u00020\n2\b\u00107\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b8\u00105J)\u00109\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\u0006\u00106\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b9\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010A\u001a\u00020>8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010E\u001a\u00020B8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010I\u001a\u00020F8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\bG\u0010HR \u0010M\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0J8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\bK\u0010LR \u0010O\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0J8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\bN\u0010LR \u0010Q\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000f0J8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\bP\u0010LR \u0010U\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0R8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\bS\u0010TR&\u0010Y\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020W0V0J8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\bX\u0010LR\u0016\u0010\\\u001a\u00020\u000f8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010_\u001a\u00020]8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b)\u0010^¨\u0006a"}, m150671d2 = {"Lcom/yandex/div/core/view2/DivVisibilityActionTracker;", "", "Lcom/yandex/div/core/view2/ViewVisibilityCalculator;", "viewVisibilityCalculator", "Lcom/yandex/div/core/view2/DivVisibilityActionDispatcher;", "visibilityActionDispatcher", "<init>", "(Lcom/yandex/div/core/view2/ViewVisibilityCalculator;Lcom/yandex/div/core/view2/DivVisibilityActionDispatcher;)V", "Lcom/yandex/div/core/view2/BindingContext;", "context", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lcom/yandex/div2/Div;", TtmlNode.TAG_DIV, "Lkotlin/Function2;", "", "trackAction", "", "s", "(Lcom/yandex/div/core/view2/BindingContext;Landroid/view/View;Lcom/yandex/div2/Div;Lkotlin/jvm/functions/Function2;)V", "Lcom/yandex/div/core/view2/Div2View;", "scope", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "", "Lcom/yandex/div2/DivSightAction;", "visibilityActions", "t", "(Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div/json/expressions/ExpressionResolver;Landroid/view/View;Lcom/yandex/div2/Div;Ljava/util/List;)V", "action", "", "visibilityPercentage", "o", "(Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div/json/expressions/ExpressionResolver;Landroid/view/View;Lcom/yandex/div2/DivSightAction;I)Z", "actions", "", "delayMs", TtmlNode.TAG_P, "(Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div/json/expressions/ExpressionResolver;Landroid/view/View;Ljava/util/List;J)V", "Lcom/yandex/div/core/view2/CompositeLogId;", "compositeLogId", "l", "(Lcom/yandex/div/core/view2/CompositeLogId;Landroid/view/View;Lcom/yandex/div2/DivSightAction;)V", "w", "(Landroid/view/View;Lcom/yandex/div2/Div;I)V", "", C13832nb.f102296q, "()Ljava/util/Map;", "viewList", "y", "(Ljava/util/List;)V", "u", "r", "(Lcom/yandex/div/core/view2/BindingContext;Landroid/view/View;Lcom/yandex/div2/Div;)V", "root", "rootDiv", CampaignEx.JSON_KEY_AD_Q, "m", "a", "Lcom/yandex/div/core/view2/ViewVisibilityCalculator;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/core/view2/DivVisibilityActionDispatcher;", "Landroid/os/Handler;", "c", "Landroid/os/Handler;", "handler", "Lcom/yandex/div/core/view2/DivVisibilityTokenHolder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div/core/view2/DivVisibilityTokenHolder;", "trackedTokens", "Lcom/yandex/div/core/view2/SightActionIsEnabledObserver;", "e", "Lcom/yandex/div/core/view2/SightActionIsEnabledObserver;", "isEnabledObserver", "Ljava/util/WeakHashMap;", "f", "Ljava/util/WeakHashMap;", "visibleActions", "g", "enqueuedVisibilityActions", "h", "previousVisibilityIsFull", "Lcom/yandex/div/core/util/SynchronizedWeakHashMap;", "i", "Lcom/yandex/div/core/util/SynchronizedWeakHashMap;", "divWithWaitingDisappearActions", "", "Lcom/yandex/div2/DivDisappearAction;", "j", "appearedForDisappearActions", CampaignEx.JSON_KEY_AD_K, "Z", "hasPostedUpdateVisibilityTask", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "updateVisibilityTask", "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
@SourceDebugExtension
public class DivVisibilityActionTracker {

    /* JADX INFO: renamed from: m */
    private static final Companion f132656m = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ViewVisibilityCalculator viewVisibilityCalculator;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DivVisibilityActionDispatcher visibilityActionDispatcher;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Handler handler;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final DivVisibilityTokenHolder trackedTokens;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final SightActionIsEnabledObserver isEnabledObserver;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final WeakHashMap visibleActions;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final WeakHashMap enqueuedVisibilityActions;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final WeakHashMap previousVisibilityIsFull;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final SynchronizedWeakHashMap divWithWaitingDisappearActions;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final WeakHashMap appearedForDisappearActions;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private boolean hasPostedUpdateVisibilityTask;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Runnable updateVisibilityTask;

    @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m150671d2 = {"Lcom/yandex/div/core/view2/DivVisibilityActionTracker$Companion;", "", "()V", "TAG", "", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public DivVisibilityActionTracker(ViewVisibilityCalculator viewVisibilityCalculator, DivVisibilityActionDispatcher visibilityActionDispatcher) {
        Intrinsics.m151744j(viewVisibilityCalculator, "viewVisibilityCalculator");
        Intrinsics.m151744j(visibilityActionDispatcher, "visibilityActionDispatcher");
        this.viewVisibilityCalculator = viewVisibilityCalculator;
        this.visibilityActionDispatcher = visibilityActionDispatcher;
        this.handler = new Handler(Looper.getMainLooper());
        this.trackedTokens = new DivVisibilityTokenHolder();
        this.isEnabledObserver = new SightActionIsEnabledObserver(new Function5<Div2View, ExpressionResolver, View, Div, DivSightAction, Unit>() { // from class: com.yandex.div.core.view2.DivVisibilityActionTracker$isEnabledObserver$1
            {
                super(5);
            }

            /* JADX INFO: renamed from: b */
            public final void m121178b(Div2View scope, ExpressionResolver resolver, View view, Div div, DivSightAction action) {
                Intrinsics.m151744j(scope, "scope");
                Intrinsics.m151744j(resolver, "resolver");
                Intrinsics.m151744j(view, "view");
                Intrinsics.m151744j(div, "div");
                Intrinsics.m151744j(action, "action");
                this.f132672g.m121166t(scope, resolver, view, div, CollectionsKt.m151033e(action));
            }

            @Override // kotlin.jvm.functions.Function5
            /* JADX INFO: renamed from: w */
            public /* bridge */ /* synthetic */ Object mo15299w(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                m121178b((Div2View) obj, (ExpressionResolver) obj2, (View) obj3, (Div) obj4, (DivSightAction) obj5);
                return Unit.f175455a;
            }
        }, new Function5<Div2View, ExpressionResolver, View, Div, DivSightAction, Unit>() { // from class: com.yandex.div.core.view2.DivVisibilityActionTracker$isEnabledObserver$2
            {
                super(5);
            }

            /* JADX INFO: renamed from: b */
            public final void m121179b(Div2View scope, ExpressionResolver resolver, View view, Div div, DivSightAction action) {
                Intrinsics.m151744j(scope, "scope");
                Intrinsics.m151744j(resolver, "resolver");
                Intrinsics.m151744j(view, "<anonymous parameter 2>");
                Intrinsics.m151744j(div, "div");
                Intrinsics.m151744j(action, "action");
                this.f132673g.m121163o(scope, resolver, null, action, 0);
            }

            @Override // kotlin.jvm.functions.Function5
            /* JADX INFO: renamed from: w */
            public /* bridge */ /* synthetic */ Object mo15299w(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                m121179b((Div2View) obj, (ExpressionResolver) obj2, (View) obj3, (Div) obj4, (DivSightAction) obj5);
                return Unit.f175455a;
            }
        });
        this.visibleActions = new WeakHashMap();
        this.enqueuedVisibilityActions = new WeakHashMap();
        this.previousVisibilityIsFull = new WeakHashMap();
        this.divWithWaitingDisappearActions = new SynchronizedWeakHashMap();
        this.appearedForDisappearActions = new WeakHashMap();
        this.updateVisibilityTask = new Runnable() { // from class: com.yandex.div.core.view2.u
            @Override // java.lang.Runnable
            public final void run() {
                DivVisibilityActionTracker.m121169x(this.f134200b);
            }
        };
    }

    /* JADX INFO: renamed from: l */
    private void m121162l(CompositeLogId compositeLogId, View view, DivSightAction action) {
        KLog kLog = KLog.f135483a;
        if (kLog.m123249a(Severity.INFO)) {
            kLog.m123250b(4, "DivVisibilityActionTracker", "cancelTracking: id=" + compositeLogId);
        }
        this.trackedTokens.m121183c(compositeLogId, new Function1<Map<CompositeLogId, ? extends DivSightAction>, Unit>() { // from class: com.yandex.div.core.view2.DivVisibilityActionTracker$cancelTracking$2
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121176b(Map emptyToken) {
                Intrinsics.m151744j(emptyToken, "emptyToken");
                this.f132669g.handler.removeCallbacksAndMessages(emptyToken);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121176b((Map) obj);
                return Unit.f175455a;
            }
        });
        Set set = (Set) this.appearedForDisappearActions.get(view);
        if (!(action instanceof DivDisappearAction) || view == null || set == null) {
            return;
        }
        set.remove(action);
        if (set.isEmpty()) {
            this.appearedForDisappearActions.remove(view);
            this.divWithWaitingDisappearActions.remove(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:6:0x001a  */
    /* JADX INFO: renamed from: o */
    public boolean m121163o(Div2View scope, ExpressionResolver resolver, View view, DivSightAction action, int visibilityPercentage) {
        boolean z2;
        if (!(action instanceof DivVisibilityAction)) {
            if (action instanceof DivDisappearAction) {
                Set set = (Set) this.appearedForDisappearActions.get(view);
                if ((set != null ? set.contains(action) : false) && visibilityPercentage <= ((Number) ((DivDisappearAction) action).visibilityPercentage.mo124184c(resolver)).longValue()) {
                    z2 = true;
                }
            } else {
                KAssert kAssert = KAssert.f135472a;
                if (Assert.m123228q()) {
                    Assert.m123222k("Trying to check visibility for class without known visibility range");
                }
            }
            z2 = false;
        } else if (visibilityPercentage >= ((Number) ((DivVisibilityAction) action).visibilityPercentage.mo124184c(resolver)).longValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        CompositeLogId compositeLogIdM121182b = this.trackedTokens.m121182b(CompositeLogIdKt.m120951a(scope, (String) action.getLogId().mo124184c(resolver)));
        if (view != null && compositeLogIdM121182b == null && z2) {
            return true;
        }
        if ((view == null || compositeLogIdM121182b != null || z2) && (view == null || compositeLogIdM121182b == null || !z2)) {
            if (view != null && compositeLogIdM121182b != null && !z2) {
                m121162l(compositeLogIdM121182b, view, action);
            } else if (view == null && compositeLogIdM121182b != null) {
                m121162l(compositeLogIdM121182b, null, action);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    private void m121164p(final Div2View scope, final ExpressionResolver resolver, final View view, final List actions, long delayMs) {
        HashMap map = new HashMap(actions.size(), 1.0f);
        Iterator it = actions.iterator();
        while (it.hasNext()) {
            DivSightAction divSightAction = (DivSightAction) it.next();
            CompositeLogId compositeLogIdM120951a = CompositeLogIdKt.m120951a(scope, (String) divSightAction.getLogId().mo124184c(resolver));
            KLog kLog = KLog.f135483a;
            if (kLog.m123249a(Severity.INFO)) {
                kLog.m123250b(4, "DivVisibilityActionTracker", "startTracking: id=" + compositeLogIdM120951a);
            }
            Pair pairM150704a = TuplesKt.m150704a(compositeLogIdM120951a, divSightAction);
            map.put(pairM150704a.m150681e(), pairM150704a.m150682f());
        }
        final Map logIds = Collections.synchronizedMap(map);
        DivVisibilityTokenHolder divVisibilityTokenHolder = this.trackedTokens;
        Intrinsics.m151743i(logIds, "logIds");
        divVisibilityTokenHolder.m121181a(logIds);
        final String logId = scope.getLogId();
        HandlerCompat.m27434b(this.handler, new Runnable() { // from class: com.yandex.div.core.view2.DivVisibilityActionTracker$startTracking$$inlined$postDelayed$1
            @Override // java.lang.Runnable
            public final void run() {
                KLog kLog2 = KLog.f135483a;
                if (kLog2.m123249a(Severity.INFO)) {
                    kLog2.m123250b(4, "DivVisibilityActionTracker", "dispatchActions: id=" + CollectionsKt.m151091E0(logIds.keySet(), null, null, null, 0, null, null, 63, null));
                }
                Set waitingActions = (Set) this.f132674b.appearedForDisappearActions.get(view);
                if (waitingActions != null) {
                    List list = actions;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (obj instanceof DivDisappearAction) {
                            arrayList.add(obj);
                        }
                    }
                    Intrinsics.m151743i(waitingActions, "waitingActions");
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        waitingActions.remove((DivDisappearAction) it2.next());
                    }
                    if (waitingActions.isEmpty()) {
                        this.f132674b.appearedForDisappearActions.remove(view);
                        this.f132674b.divWithWaitingDisappearActions.remove(view);
                    }
                }
                if (Intrinsics.m151739e(scope.getLogId(), logId)) {
                    this.f132674b.visibilityActionDispatcher.m121147b(scope, resolver, view, (DivSightAction[]) logIds.values().toArray(new DivSightAction[0]));
                }
            }
        }, logIds, delayMs);
    }

    /* JADX INFO: renamed from: s */
    private void m121165s(BindingContext context, View view, Div div, Function2 trackAction) {
        if (((Boolean) trackAction.invoke(view, div)).booleanValue() && (view instanceof ViewGroup)) {
            for (View view2 : ViewGroupKt.m28099b((ViewGroup) view)) {
                m121165s(context, view2, context.getDivView().m121007u0(view2), trackAction);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m121166t(Div2View scope, ExpressionResolver resolver, View view, Div div, List visibilityActions) {
        DivVisibilityActionTracker divVisibilityActionTracker = this;
        Assert.m123216e();
        int iM121209a = divVisibilityActionTracker.viewVisibilityCalculator.m121209a(view);
        divVisibilityActionTracker.m121168w(view, div, iM121209a);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : visibilityActions) {
            Long lValueOf = Long.valueOf(((Number) DivSightExtensionsKt.m121817a((DivSightAction) obj).mo124184c(resolver)).longValue());
            Object arrayList = linkedHashMap.get(lValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(lValueOf, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            long jLongValue = ((Number) entry.getKey()).longValue();
            List list = (List) entry.getValue();
            List list2 = list;
            ArrayList<DivDisappearAction> arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                if (obj2 instanceof DivDisappearAction) {
                    arrayList2.add(obj2);
                }
            }
            boolean z2 = false;
            for (DivDisappearAction divDisappearAction : arrayList2) {
                boolean z3 = z2;
                boolean z4 = ((long) iM121209a) > ((Number) divDisappearAction.visibilityPercentage.mo124184c(resolver)).longValue();
                z2 = z3 || z4;
                if (z4) {
                    WeakHashMap weakHashMap = divVisibilityActionTracker.appearedForDisappearActions;
                    Object linkedHashSet = weakHashMap.get(view);
                    if (linkedHashSet == null) {
                        linkedHashSet = new LinkedHashSet();
                        weakHashMap.put(view, linkedHashSet);
                    }
                    ((Set) linkedHashSet).add(divDisappearAction);
                }
            }
            if (z2) {
                divVisibilityActionTracker.divWithWaitingDisappearActions.put(view, div);
            }
            ArrayList arrayList3 = new ArrayList(list.size());
            for (Object obj3 : list2) {
                if (m121163o(scope, resolver, view, (DivSightAction) obj3, iM121209a)) {
                    arrayList3.add(obj3);
                }
            }
            if (!arrayList3.isEmpty()) {
                m121164p(scope, resolver, view, arrayList3, jLongValue);
            }
            divVisibilityActionTracker = this;
        }
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m121167v(DivVisibilityActionTracker divVisibilityActionTracker, Div2View div2View, ExpressionResolver expressionResolver, View view, Div div, List list, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackVisibilityActionsOf");
        }
        if ((i3 & 16) != 0) {
            list = BaseDivViewExtensionsKt.m121344S(div.m124531d());
        }
        divVisibilityActionTracker.m121174u(div2View, expressionResolver, view, div, list);
    }

    /* JADX INFO: renamed from: w */
    private void m121168w(View view, Div div, int visibilityPercentage) {
        if (visibilityPercentage > 0) {
            this.visibleActions.put(view, div);
        } else {
            this.visibleActions.remove(view);
        }
        if (this.hasPostedUpdateVisibilityTask) {
            return;
        }
        this.hasPostedUpdateVisibilityTask = true;
        this.handler.post(this.updateVisibilityTask);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final void m121169x(DivVisibilityActionTracker this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.visibilityActionDispatcher.m121148c(this$0.visibleActions);
        this$0.hasPostedUpdateVisibilityTask = false;
    }

    /* JADX INFO: renamed from: m */
    public void m121170m(final BindingContext context, View root, Div div) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(root, "root");
        m121165s(context, root, div, new Function2<View, Div, Boolean>() { // from class: com.yandex.div.core.view2.DivVisibilityActionTracker$cancelTrackingViewsHierarchy$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(View currentView, Div div2) {
                Intrinsics.m151744j(currentView, "currentView");
                this.f132670g.previousVisibilityIsFull.remove(currentView);
                if (div2 != null) {
                    DivVisibilityActionTracker divVisibilityActionTracker = this.f132670g;
                    BindingContext bindingContext = context;
                    DivVisibilityActionTracker.m121167v(divVisibilityActionTracker, bindingContext.getDivView(), bindingContext.getExpressionResolver(), null, div2, null, 16, null);
                }
                return Boolean.TRUE;
            }
        });
    }

    /* JADX INFO: renamed from: n */
    public Map m121171n() {
        return this.divWithWaitingDisappearActions.m120812a();
    }

    /* JADX INFO: renamed from: q */
    public void m121172q(final BindingContext context, View root, Div rootDiv) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(root, "root");
        m121165s(context, root, rootDiv, new Function2<View, Div, Boolean>() { // from class: com.yandex.div.core.view2.DivVisibilityActionTracker$startTrackingViewsHierarchy$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(View currentView, Div div) {
                boolean z2;
                Intrinsics.m151744j(currentView, "currentView");
                boolean zM121210b = this.f132681g.viewVisibilityCalculator.m121210b(currentView);
                if (zM121210b && Intrinsics.m151739e(this.f132681g.previousVisibilityIsFull.get(currentView), Boolean.TRUE)) {
                    z2 = false;
                } else {
                    this.f132681g.previousVisibilityIsFull.put(currentView, Boolean.valueOf(zM121210b));
                    if (div != null) {
                        DivVisibilityActionTracker divVisibilityActionTracker = this.f132681g;
                        BindingContext bindingContext = context;
                        DivVisibilityActionTracker.m121167v(divVisibilityActionTracker, bindingContext.getDivView(), bindingContext.getExpressionResolver(), currentView, div, null, 16, null);
                    }
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            }
        });
    }

    /* JADX INFO: renamed from: r */
    public void m121173r(BindingContext context, View view, Div div) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(div, "div");
        List disappearActions = div.m124531d().getDisappearActions();
        if (disappearActions == null) {
            return;
        }
        Div2View div2ViewM120942a = context.getDivView();
        ExpressionResolver expressionResolverM120943b = context.getExpressionResolver();
        ArrayList arrayList = new ArrayList();
        for (Object obj : disappearActions) {
            if (((Boolean) ((DivDisappearAction) obj).getIsEnabled().mo124184c(context.getExpressionResolver())).booleanValue()) {
                arrayList.add(obj);
            }
        }
        m121166t(div2ViewM120942a, expressionResolverM120943b, view, div, arrayList);
    }

    /* JADX INFO: renamed from: u */
    public void m121174u(final Div2View scope, final ExpressionResolver resolver, final View view, final Div div, final List visibilityActions) {
        Intrinsics.m151744j(scope, "scope");
        Intrinsics.m151744j(resolver, "resolver");
        Intrinsics.m151744j(div, "div");
        Intrinsics.m151744j(visibilityActions, "visibilityActions");
        if (visibilityActions.isEmpty()) {
            return;
        }
        final DivData divData = scope.getDivData();
        if (view == null) {
            List list = visibilityActions;
            this.isEnabledObserver.m121202g(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                m121163o(scope, resolver, view, (DivSightAction) it.next(), 0);
            }
            return;
        }
        if (this.enqueuedVisibilityActions.containsKey(view)) {
            return;
        }
        if (!ViewsKt.m120821e(view) || view.isLayoutRequested()) {
            View viewM120818b = ViewsKt.m120818b(view);
            if (viewM120818b != null) {
                viewM120818b.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.yandex.div.core.view2.DivVisibilityActionTracker$trackVisibilityActionsOf$$inlined$doOnHierarchyLayout$1
                    @Override // android.view.View.OnLayoutChangeListener
                    public void onLayoutChange(View view2, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                        Intrinsics.m151744j(view2, "view");
                        view2.removeOnLayoutChangeListener(this);
                        if (scope.getDivData() == divData) {
                            this.isEnabledObserver.m121203h(view, scope, resolver, div, visibilityActions);
                            DivVisibilityActionTracker divVisibilityActionTracker = this;
                            Div2View div2View = scope;
                            ExpressionResolver expressionResolver = resolver;
                            View view3 = view;
                            Div div2 = div;
                            List list2 = visibilityActions;
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : list2) {
                                if (((Boolean) ((DivSightAction) obj).getIsEnabled().mo124184c(resolver)).booleanValue()) {
                                    arrayList.add(obj);
                                }
                            }
                            divVisibilityActionTracker.m121166t(div2View, expressionResolver, view3, div2, arrayList);
                        }
                        this.enqueuedVisibilityActions.remove(view);
                    }
                });
                Unit unit = Unit.f175455a;
            }
            this.enqueuedVisibilityActions.put(view, div);
            return;
        }
        if (scope.getDivData() == divData) {
            this.isEnabledObserver.m121203h(view, scope, resolver, div, visibilityActions);
            ArrayList arrayList = new ArrayList();
            for (Object obj : visibilityActions) {
                if (((Boolean) ((DivSightAction) obj).getIsEnabled().mo124184c(resolver)).booleanValue()) {
                    arrayList.add(obj);
                }
            }
            m121166t(scope, resolver, view, div, arrayList);
        }
        this.enqueuedVisibilityActions.remove(view);
    }

    /* JADX INFO: renamed from: y */
    public void m121175y(List viewList) {
        Intrinsics.m151744j(viewList, "viewList");
        Iterator it = this.visibleActions.entrySet().iterator();
        while (it.hasNext()) {
            if (!viewList.contains(((Map.Entry) it.next()).getKey())) {
                it.remove();
            }
        }
        if (this.hasPostedUpdateVisibilityTask) {
            return;
        }
        this.hasPostedUpdateVisibilityTask = true;
        this.handler.post(this.updateVisibilityTask);
    }
}
