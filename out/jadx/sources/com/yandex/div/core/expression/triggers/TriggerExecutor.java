package com.yandex.div.core.expression.triggers;

import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.Disposable;
import com.yandex.div.core.Div2Logger;
import com.yandex.div.core.DivViewFacade;
import com.yandex.div.core.expression.variables.VariableController;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.core.view2.divs.DivActionBinder;
import com.yandex.div.core.view2.errors.ErrorCollector;
import com.yandex.div.data.Variable;
import com.yandex.div.evaluable.Evaluable;
import com.yandex.div.evaluable.EvaluableException;
import com.yandex.div.evaluable.Evaluator;
import com.yandex.div.internal.Assert;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivAction;
import com.yandex.div2.DivTrigger;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001cJ\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010&R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010)R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010*R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010+R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R \u00106\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u001a028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010=\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010@\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010B\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u00109R.\u0010J\u001a\u0004\u0018\u00010C2\b\u0010D\u001a\u0004\u0018\u00010C8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\b'\u0010I¨\u0006K"}, m150671d2 = {"Lcom/yandex/div/core/expression/triggers/TriggerExecutor;", "", "", "rawExpression", "Lcom/yandex/div/evaluable/Evaluable;", "condition", "Lcom/yandex/div/evaluable/Evaluator;", "evaluator", "", "Lcom/yandex/div2/DivAction;", "actions", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div2/DivTrigger$Mode;", C14170v8.a.f104004s, "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "Lcom/yandex/div/core/expression/variables/VariableController;", "variableController", "Lcom/yandex/div/core/view2/errors/ErrorCollector;", "errorCollector", "Lcom/yandex/div/core/Div2Logger;", "logger", "Lcom/yandex/div/core/view2/divs/DivActionBinder;", "divActionBinder", "<init>", "(Ljava/lang/String;Lcom/yandex/div/evaluable/Evaluable;Lcom/yandex/div/evaluable/Evaluator;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/core/expression/variables/VariableController;Lcom/yandex/div/core/view2/errors/ErrorCollector;Lcom/yandex/div/core/Div2Logger;Lcom/yandex/div/core/view2/divs/DivActionBinder;)V", "", "f", "()V", "e", "g", "", "c", "()Z", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/evaluable/Evaluable;", "Lcom/yandex/div/evaluable/Evaluator;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/List;", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "Lcom/yandex/div/core/expression/variables/VariableController;", "h", "Lcom/yandex/div/core/view2/errors/ErrorCollector;", "i", "Lcom/yandex/div/core/Div2Logger;", "j", "Lcom/yandex/div/core/view2/divs/DivActionBinder;", "Lkotlin/Function1;", "Lcom/yandex/div/data/Variable;", CampaignEx.JSON_KEY_AD_K, "Lkotlin/jvm/functions/Function1;", "changeTrigger", "Lcom/yandex/div/core/Disposable;", "l", "Lcom/yandex/div/core/Disposable;", "modeObserver", "m", "Lcom/yandex/div2/DivTrigger$Mode;", "currentMode", C13832nb.f102296q, "Z", "wasConditionSatisfied", "o", "observersDisposable", "Lcom/yandex/div/core/DivViewFacade;", "value", TtmlNode.TAG_P, "Lcom/yandex/div/core/DivViewFacade;", "getView", "()Lcom/yandex/div/core/DivViewFacade;", "(Lcom/yandex/div/core/DivViewFacade;)V", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
final class TriggerExecutor {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String rawExpression;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Evaluable condition;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Evaluator evaluator;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final List actions;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Expression mode;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final ExpressionResolver resolver;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final VariableController variableController;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final ErrorCollector errorCollector;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Div2Logger logger;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final DivActionBinder divActionBinder;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Function1 changeTrigger;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private Disposable modeObserver;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private DivTrigger.Mode currentMode;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private boolean wasConditionSatisfied;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private Disposable observersDisposable;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private DivViewFacade view;

    public TriggerExecutor(String rawExpression, Evaluable condition, Evaluator evaluator, List actions, Expression mode, ExpressionResolver resolver, VariableController variableController, ErrorCollector errorCollector, Div2Logger logger, DivActionBinder divActionBinder) {
        Intrinsics.m151744j(rawExpression, "rawExpression");
        Intrinsics.m151744j(condition, "condition");
        Intrinsics.m151744j(evaluator, "evaluator");
        Intrinsics.m151744j(actions, "actions");
        Intrinsics.m151744j(mode, "mode");
        Intrinsics.m151744j(resolver, "resolver");
        Intrinsics.m151744j(variableController, "variableController");
        Intrinsics.m151744j(errorCollector, "errorCollector");
        Intrinsics.m151744j(logger, "logger");
        Intrinsics.m151744j(divActionBinder, "divActionBinder");
        this.rawExpression = rawExpression;
        this.condition = condition;
        this.evaluator = evaluator;
        this.actions = actions;
        this.mode = mode;
        this.resolver = resolver;
        this.variableController = variableController;
        this.errorCollector = errorCollector;
        this.logger = logger;
        this.divActionBinder = divActionBinder;
        this.changeTrigger = new Function1<Variable, Unit>() { // from class: com.yandex.div.core.expression.triggers.TriggerExecutor$changeTrigger$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m120442b(Variable variable) {
                Intrinsics.m151744j(variable, "<anonymous parameter 0>");
                this.f132103g.m120440g();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m120442b((Variable) obj);
                return Unit.f175455a;
            }
        };
        this.modeObserver = mode.mo124187g(resolver, new Function1<DivTrigger.Mode, Unit>() { // from class: com.yandex.div.core.expression.triggers.TriggerExecutor$modeObserver$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m120443b(DivTrigger.Mode it) {
                Intrinsics.m151744j(it, "it");
                this.f132104g.currentMode = it;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m120443b((DivTrigger.Mode) obj);
                return Unit.f175455a;
            }
        });
        this.currentMode = DivTrigger.Mode.ON_CONDITION;
        this.observersDisposable = Disposable.f131685v8;
    }

    /* JADX INFO: renamed from: c */
    private final boolean m120437c() throws Exception {
        RuntimeException runtimeException;
        try {
            boolean zBooleanValue = ((Boolean) this.evaluator.m122909d(this.condition)).booleanValue();
            boolean z2 = this.wasConditionSatisfied;
            this.wasConditionSatisfied = zBooleanValue;
            if (zBooleanValue) {
                return (this.currentMode == DivTrigger.Mode.ON_CONDITION && z2 && zBooleanValue) ? false : true;
            }
            return false;
        } catch (Exception e3) {
            if (e3 instanceof ClassCastException) {
                runtimeException = new RuntimeException("Condition evaluated in non-boolean result! (expression: '" + this.rawExpression + "')", e3);
            } else {
                if (!(e3 instanceof EvaluableException)) {
                    throw e3;
                }
                runtimeException = new RuntimeException("Condition evaluation failed! (expression: '" + this.rawExpression + "')", e3);
            }
            this.errorCollector.m122380e(runtimeException);
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m120438e() {
        this.modeObserver.close();
        this.observersDisposable = this.variableController.mo120467b(this.condition.getVariables(), false, this.changeTrigger);
        this.modeObserver = this.mode.mo124187g(this.resolver, new Function1<DivTrigger.Mode, Unit>() { // from class: com.yandex.div.core.expression.triggers.TriggerExecutor$startObserving$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m120444b(DivTrigger.Mode it) {
                Intrinsics.m151744j(it, "it");
                this.f132105g.currentMode = it;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m120444b((DivTrigger.Mode) obj);
                return Unit.f175455a;
            }
        });
        m120440g();
    }

    /* JADX INFO: renamed from: f */
    private final void m120439f() {
        this.modeObserver.close();
        this.observersDisposable.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public final void m120440g() {
        Assert.m123216e();
        DivViewFacade divViewFacade = this.view;
        if (divViewFacade != null && m120437c()) {
            for (DivAction divAction : this.actions) {
                Div2View div2View = divViewFacade instanceof Div2View ? (Div2View) divViewFacade : null;
                if (div2View != null) {
                    this.logger.mo119949e(div2View, divAction);
                }
            }
            DivActionBinder divActionBinder = this.divActionBinder;
            ExpressionResolver expressionResolver = divViewFacade.getExpressionResolver();
            Intrinsics.m151743i(expressionResolver, "viewFacade.expressionResolver");
            DivActionBinder.m121413B(divActionBinder, divViewFacade, expressionResolver, this.actions, "trigger", null, 16, null);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m120441d(DivViewFacade divViewFacade) {
        this.view = divViewFacade;
        if (divViewFacade == null) {
            m120439f();
        } else {
            m120438e();
        }
    }
}
