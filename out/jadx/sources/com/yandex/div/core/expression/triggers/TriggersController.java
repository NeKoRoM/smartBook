package com.yandex.div.core.expression.triggers;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.Div2Logger;
import com.yandex.div.core.DivViewFacade;
import com.yandex.div.core.expression.variables.VariableController;
import com.yandex.div.core.view2.divs.DivActionBinder;
import com.yandex.div.core.view2.errors.ErrorCollector;
import com.yandex.div.evaluable.Evaluable;
import com.yandex.div.evaluable.EvaluableException;
import com.yandex.div.evaluable.Evaluator;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivTrigger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010%\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\n\b\u0010\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u0004\u0018\u00010\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0019\u001a\u00020\u00182\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010#R\u0014\u0010\t\u001a\u00020\b8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010$R\u0014\u0010\u000b\u001a\u00020\n8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\r\u001a\u00020\f8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b'\u0010(R,\u0010.\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0*0)8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010\u001d8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u001e\u00104\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00108\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b2\u00103¨\u00065"}, m150671d2 = {"Lcom/yandex/div/core/expression/triggers/TriggersController;", "", "Lcom/yandex/div/core/expression/variables/VariableController;", "variableController", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "expressionResolver", "Lcom/yandex/div/evaluable/Evaluator;", "evaluator", "Lcom/yandex/div/core/view2/errors/ErrorCollector;", "errorCollector", "Lcom/yandex/div/core/Div2Logger;", "logger", "Lcom/yandex/div/core/view2/divs/DivActionBinder;", "divActionBinder", "<init>", "(Lcom/yandex/div/core/expression/variables/VariableController;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/evaluable/Evaluator;Lcom/yandex/div/core/view2/errors/ErrorCollector;Lcom/yandex/div/core/Div2Logger;Lcom/yandex/div/core/view2/divs/DivActionBinder;)V", "", "", "variables", "", "c", "(Ljava/util/List;)Ljava/lang/Throwable;", "Lcom/yandex/div2/DivTrigger;", "divTriggers", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/List;)V", "a", "()V", "Lcom/yandex/div/core/DivViewFacade;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/core/DivViewFacade;)V", "Lcom/yandex/div/core/expression/variables/VariableController;", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "Lcom/yandex/div/evaluable/Evaluator;", "Lcom/yandex/div/core/view2/errors/ErrorCollector;", "e", "Lcom/yandex/div/core/Div2Logger;", "f", "Lcom/yandex/div/core/view2/divs/DivActionBinder;", "", "", "Lcom/yandex/div/core/expression/triggers/TriggerExecutor;", "g", "Ljava/util/Map;", "executors", "h", "Lcom/yandex/div/core/DivViewFacade;", "currentView", "i", "Ljava/util/List;", "activeTriggers", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public class TriggersController {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final VariableController variableController;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ExpressionResolver expressionResolver;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Evaluator evaluator;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ErrorCollector errorCollector;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Div2Logger logger;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final DivActionBinder divActionBinder;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Map executors;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private DivViewFacade currentView;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private List activeTriggers;

    public TriggersController(VariableController variableController, ExpressionResolver expressionResolver, Evaluator evaluator, ErrorCollector errorCollector, Div2Logger logger, DivActionBinder divActionBinder) {
        Intrinsics.m151744j(variableController, "variableController");
        Intrinsics.m151744j(expressionResolver, "expressionResolver");
        Intrinsics.m151744j(evaluator, "evaluator");
        Intrinsics.m151744j(errorCollector, "errorCollector");
        Intrinsics.m151744j(logger, "logger");
        Intrinsics.m151744j(divActionBinder, "divActionBinder");
        this.variableController = variableController;
        this.expressionResolver = expressionResolver;
        this.evaluator = evaluator;
        this.errorCollector = errorCollector;
        this.logger = logger;
        this.divActionBinder = divActionBinder;
        this.executors = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: c */
    private Throwable m120445c(List variables) {
        if (variables.isEmpty()) {
            return new RuntimeException("No variables defined!");
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m120446a() {
        this.currentView = null;
        Iterator it = this.executors.entrySet().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) ((Map.Entry) it.next()).getValue()).iterator();
            while (it2.hasNext()) {
                ((TriggerExecutor) it2.next()).m120441d(null);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m120447b(List divTriggers) {
        Intrinsics.m151744j(divTriggers, "divTriggers");
        if (this.activeTriggers == divTriggers) {
            return;
        }
        this.activeTriggers = divTriggers;
        DivViewFacade divViewFacade = this.currentView;
        Map map = this.executors;
        Object arrayList = map.get(divTriggers);
        if (arrayList == null) {
            arrayList = new ArrayList();
            map.put(divTriggers, arrayList);
        }
        List list = (List) arrayList;
        m120446a();
        Iterator it = divTriggers.iterator();
        while (it.hasNext()) {
            DivTrigger divTrigger = (DivTrigger) it.next();
            String string = divTrigger.condition.getRawValue().toString();
            try {
                Evaluable evaluableM122868a = Evaluable.INSTANCE.m122868a(string);
                Throwable thM120445c = m120445c(evaluableM122868a.getVariables());
                if (thM120445c != null) {
                    this.errorCollector.m122380e(new IllegalStateException("Invalid condition: '" + divTrigger.condition + '\'', thM120445c));
                } else {
                    list.add(new TriggerExecutor(string, evaluableM122868a, this.evaluator, divTrigger.actions, divTrigger.mode, this.expressionResolver, this.variableController, this.errorCollector, this.logger, this.divActionBinder));
                }
            } catch (EvaluableException unused) {
            }
        }
        if (divViewFacade != null) {
            m120448d(divViewFacade);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m120448d(DivViewFacade view) {
        List list;
        Intrinsics.m151744j(view, "view");
        this.currentView = view;
        List list2 = this.activeTriggers;
        if (list2 == null || (list = (List) this.executors.get(list2)) == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((TriggerExecutor) it.next()).m120441d(view);
        }
    }
}
