package com.yandex.div.core.view2;

import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.DivDataTag;
import com.yandex.div.core.Div2Logger;
import com.yandex.div.core.DivActionHandler;
import com.yandex.div.core.DivVisibilityChangeListener;
import com.yandex.div.core.dagger.DivScope;
import com.yandex.div.core.view2.divs.DivActionBeaconSender;
import com.yandex.div.internal.KLog;
import com.yandex.div.internal.util.CollectionsKt;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div.logging.Severity;
import com.yandex.div2.DivDisappearAction;
import com.yandex.div2.DivSightAction;
import com.yandex.div2.DivVisibilityAction;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0011\u0018\u0000 (2\u00020\u0001:\u00013B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0012¢\u0006\u0004\b\u0015\u0010\u0016J7\u0010\u0019\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0017H\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ5\u0010\u001d\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00120\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ/\u0010\u001f\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001f\u0010\u0016J#\u0010#\u001a\u00020\u00142\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020!0 H\u0016¢\u0006\u0004\b#\u0010$J\u001d\u0010(\u001a\u00020\u00142\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%H\u0016¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010+R\u0014\u0010\u0007\u001a\u00020\u00068\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b#\u0010,R\u0014\u0010\t\u001a\u00020\b8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010-R \u00102\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u0002000.8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0019\u00101¨\u00064"}, m150671d2 = {"Lcom/yandex/div/core/view2/DivVisibilityActionDispatcher;", "", "Lcom/yandex/div/core/Div2Logger;", "logger", "Lcom/yandex/div/core/DivVisibilityChangeListener;", "visibilityListener", "Lcom/yandex/div/core/DivActionHandler;", "divActionHandler", "Lcom/yandex/div/core/view2/divs/DivActionBeaconSender;", "divActionBeaconSender", "<init>", "(Lcom/yandex/div/core/Div2Logger;Lcom/yandex/div/core/DivVisibilityChangeListener;Lcom/yandex/div/core/DivActionHandler;Lcom/yandex/div/core/view2/divs/DivActionBeaconSender;)V", "Lcom/yandex/div/core/view2/Div2View;", "scope", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lcom/yandex/div2/DivSightAction;", "action", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div/json/expressions/ExpressionResolver;Landroid/view/View;Lcom/yandex/div2/DivSightAction;)V", "", "actionUid", "e", "(Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div/json/expressions/ExpressionResolver;Landroid/view/View;Lcom/yandex/div2/DivSightAction;Ljava/lang/String;)V", "", "actions", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div/json/expressions/ExpressionResolver;Landroid/view/View;[Lcom/yandex/div2/DivSightAction;)V", "a", "", "Lcom/yandex/div2/Div;", "visibleViews", "c", "(Ljava/util/Map;)V", "", "Lcom/yandex/div/DivDataTag;", "tags", "f", "(Ljava/util/List;)V", "Lcom/yandex/div/core/Div2Logger;", "Lcom/yandex/div/core/DivVisibilityChangeListener;", "Lcom/yandex/div/core/DivActionHandler;", "Lcom/yandex/div/core/view2/divs/DivActionBeaconSender;", "", "Lcom/yandex/div/core/view2/CompositeLogId;", "", "Ljava/util/Map;", "actionLogCounters", "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
@SourceDebugExtension
public class DivVisibilityActionDispatcher {

    /* JADX INFO: renamed from: f */
    private static final Companion f132644f = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Div2Logger logger;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DivVisibilityChangeListener visibilityListener;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final DivActionHandler divActionHandler;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final DivActionBeaconSender divActionBeaconSender;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Map actionLogCounters;

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m150671d2 = {"Lcom/yandex/div/core/view2/DivVisibilityActionDispatcher$Companion;", "", "()V", "LIMITLESS_LOG", "", "TAG", "", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public DivVisibilityActionDispatcher(Div2Logger logger, DivVisibilityChangeListener visibilityListener, DivActionHandler divActionHandler, DivActionBeaconSender divActionBeaconSender) {
        Intrinsics.m151744j(logger, "logger");
        Intrinsics.m151744j(visibilityListener, "visibilityListener");
        Intrinsics.m151744j(divActionHandler, "divActionHandler");
        Intrinsics.m151744j(divActionBeaconSender, "divActionBeaconSender");
        this.logger = logger;
        this.visibilityListener = visibilityListener;
        this.divActionHandler = divActionHandler;
        this.divActionBeaconSender = divActionBeaconSender;
        this.actionLogCounters = CollectionsKt.m123527b();
    }

    /* JADX INFO: renamed from: d */
    private void m121144d(Div2View scope, ExpressionResolver resolver, View view, DivSightAction action) {
        if (action instanceof DivVisibilityAction) {
            this.logger.mo119959o(scope, resolver, view, (DivVisibilityAction) action);
        } else {
            Div2Logger div2Logger = this.logger;
            Intrinsics.m151742h(action, "null cannot be cast to non-null type com.yandex.div2.DivDisappearAction");
            div2Logger.mo119962r(scope, resolver, view, (DivDisappearAction) action);
        }
        this.divActionBeaconSender.m121412d(action, resolver);
    }

    /* JADX INFO: renamed from: e */
    private void m121145e(Div2View scope, ExpressionResolver resolver, View view, DivSightAction action, String actionUid) {
        if (action instanceof DivVisibilityAction) {
            this.logger.mo119965u(scope, resolver, view, (DivVisibilityAction) action, actionUid);
        } else {
            Div2Logger div2Logger = this.logger;
            Intrinsics.m151742h(action, "null cannot be cast to non-null type com.yandex.div2.DivDisappearAction");
            div2Logger.mo119950f(scope, resolver, view, (DivDisappearAction) action, actionUid);
        }
        this.divActionBeaconSender.m121412d(action, resolver);
    }

    /* JADX INFO: renamed from: a */
    public void m121146a(Div2View scope, ExpressionResolver resolver, View view, DivSightAction action) {
        Intrinsics.m151744j(scope, "scope");
        Intrinsics.m151744j(resolver, "resolver");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(action, "action");
        CompositeLogId compositeLogIdM120951a = CompositeLogIdKt.m120951a(scope, (String) action.getLogId().mo124184c(resolver));
        Map map = this.actionLogCounters;
        Object obj = map.get(compositeLogIdM120951a);
        if (obj == null) {
            obj = 0;
            map.put(compositeLogIdM120951a, obj);
        }
        int iIntValue = ((Number) obj).intValue();
        KLog kLog = KLog.f135483a;
        Severity severity = Severity.INFO;
        if (kLog.m123249a(severity)) {
            kLog.m123250b(4, "DivVisibilityActionDispatcher", "visibility action dispatched: id=" + compositeLogIdM120951a + ", counter=" + iIntValue);
        }
        long jLongValue = ((Number) action.getLogLimit().mo124184c(resolver)).longValue();
        if (jLongValue == 0 || iIntValue < jLongValue) {
            if (this.divActionHandler.getUseActionUid()) {
                String string = UUID.randomUUID().toString();
                Intrinsics.m151743i(string, "randomUUID().toString()");
                DivActionHandler actionHandler = scope.getActionHandler();
                if (!(actionHandler != null ? actionHandler.handleAction(action, scope, resolver, string) : false) && !this.divActionHandler.handleAction(action, scope, resolver, string)) {
                    m121145e(scope, resolver, view, action, string);
                }
            } else {
                DivActionHandler actionHandler2 = scope.getActionHandler();
                if (!(actionHandler2 != null ? actionHandler2.handleAction(action, scope, resolver) : false) && !this.divActionHandler.handleAction(action, scope, resolver)) {
                    m121144d(scope, resolver, view, action);
                }
            }
            this.actionLogCounters.put(compositeLogIdM120951a, Integer.valueOf(iIntValue + 1));
            if (kLog.m123249a(severity)) {
                kLog.m123250b(4, "DivVisibilityActionDispatcher", "visibility action logged: " + compositeLogIdM120951a);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m121147b(final Div2View scope, final ExpressionResolver resolver, final View view, final DivSightAction[] actions) {
        Intrinsics.m151744j(scope, "scope");
        Intrinsics.m151744j(resolver, "resolver");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(actions, "actions");
        scope.m120991O(new Function0<Unit>() { // from class: com.yandex.div.core.view2.DivVisibilityActionDispatcher$dispatchActions$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168488invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168488invoke() {
                DivSightAction[] divSightActionArr = actions;
                DivVisibilityActionDispatcher divVisibilityActionDispatcher = this;
                Div2View div2View = scope;
                ExpressionResolver expressionResolver = resolver;
                View view2 = view;
                for (DivSightAction divSightAction : divSightActionArr) {
                    divVisibilityActionDispatcher.m121146a(div2View, expressionResolver, view2, divSightAction);
                }
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public void m121148c(Map visibleViews) {
        Intrinsics.m151744j(visibleViews, "visibleViews");
        this.visibilityListener.mo120088a(visibleViews);
    }

    /* JADX INFO: renamed from: f */
    public void m121149f(List tags) {
        Intrinsics.m151744j(tags, "tags");
        if (tags.isEmpty()) {
            this.actionLogCounters.clear();
        } else {
            Iterator it = tags.iterator();
            while (it.hasNext()) {
                final DivDataTag divDataTag = (DivDataTag) it.next();
                kotlin.collections.CollectionsKt.m151066K(this.actionLogCounters.keySet(), new Function1<CompositeLogId, Boolean>() { // from class: com.yandex.div.core.view2.DivVisibilityActionDispatcher$reset$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(CompositeLogId compositeLogId) {
                        Intrinsics.m151744j(compositeLogId, "compositeLogId");
                        return Boolean.valueOf(Intrinsics.m151739e(compositeLogId.getDataTag(), divDataTag.m119933a()));
                    }
                });
            }
        }
        this.actionLogCounters.clear();
    }
}
