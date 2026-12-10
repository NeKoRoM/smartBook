package com.yandex.div.core.expression;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.DivDataTag;
import com.yandex.div.core.Div2Logger;
import com.yandex.div.core.dagger.DivScope;
import com.yandex.div.core.expression.local.RuntimeStore;
import com.yandex.div.core.expression.storedvalues.StoredValuesController;
import com.yandex.div.core.expression.triggers.TriggersController;
import com.yandex.div.core.expression.variables.DivVariableController;
import com.yandex.div.core.expression.variables.DivVariablesParserKt;
import com.yandex.div.core.expression.variables.GlobalVariableController;
import com.yandex.div.core.expression.variables.VariableController;
import com.yandex.div.core.expression.variables.VariableControllerImpl;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.core.view2.divs.DivActionBinder;
import com.yandex.div.core.view2.errors.ErrorCollector;
import com.yandex.div.core.view2.errors.ErrorCollectors;
import com.yandex.div.data.StoredValue;
import com.yandex.div.data.Variable;
import com.yandex.div.data.VariableDeclarationException;
import com.yandex.div.evaluable.Evaluable;
import com.yandex.div.evaluable.EvaluationContext;
import com.yandex.div.evaluable.Evaluator;
import com.yandex.div.evaluable.StoredValueProvider;
import com.yandex.div.evaluable.WarningSender;
import com.yandex.div.evaluable.function.GeneratedBuiltinFunctionProvider;
import com.yandex.div2.DivData;
import com.yandex.div2.DivVariable;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\b\u0003\b\u0011\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0012¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0019H\u0012¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010 \u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u001eH\u0010¢\u0006\u0004\b \u0010!J\u001d\u0010$\u001a\u00020\u00162\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00190\"H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u001eH\u0010¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u0007\u001a\u00020\u00068\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b'\u0010-R\u0014\u0010\t\u001a\u00020\b8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010.R\u0014\u0010\u000b\u001a\u00020\n8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\r\u001a\u00020\f8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b1\u00102RT\u00108\u001aB\u0012\f\u0012\n 5*\u0004\u0018\u00010404\u0012\f\u0012\n 5*\u0004\u0018\u00010\u001b0\u001b 5* \u0012\f\u0012\n 5*\u0004\u0018\u00010404\u0012\f\u0012\n 5*\u0004\u0018\u00010\u001b0\u001b\u0018\u000106038\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0017\u00107R&\u0010<\u001a\u0014\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u0002040:098\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b \u0010;¨\u0006="}, m150671d2 = {"Lcom/yandex/div/core/expression/ExpressionsRuntimeProvider;", "", "Lcom/yandex/div/core/expression/variables/DivVariableController;", "divVariableController", "Lcom/yandex/div/core/expression/variables/GlobalVariableController;", "globalVariableController", "Lcom/yandex/div/core/view2/divs/DivActionBinder;", "divActionBinder", "Lcom/yandex/div/core/view2/errors/ErrorCollectors;", "errorCollectors", "Lcom/yandex/div/core/Div2Logger;", "logger", "Lcom/yandex/div/core/expression/storedvalues/StoredValuesController;", "storedValuesController", "<init>", "(Lcom/yandex/div/core/expression/variables/DivVariableController;Lcom/yandex/div/core/expression/variables/GlobalVariableController;Lcom/yandex/div/core/view2/divs/DivActionBinder;Lcom/yandex/div/core/view2/errors/ErrorCollectors;Lcom/yandex/div/core/Div2Logger;Lcom/yandex/div/core/expression/storedvalues/StoredValuesController;)V", "Lcom/yandex/div/core/expression/variables/VariableController;", "v", "Lcom/yandex/div2/DivData;", "data", "Lcom/yandex/div/core/view2/errors/ErrorCollector;", "errorCollector", "", "g", "(Lcom/yandex/div/core/expression/variables/VariableController;Lcom/yandex/div2/DivData;Lcom/yandex/div/core/view2/errors/ErrorCollector;)V", "Lcom/yandex/div/DivDataTag;", "tag", "Lcom/yandex/div/core/expression/ExpressionsRuntime;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div2/DivData;Lcom/yandex/div/DivDataTag;)Lcom/yandex/div/core/expression/ExpressionsRuntime;", "Lcom/yandex/div/core/view2/Div2View;", "div2View", "h", "(Lcom/yandex/div/DivDataTag;Lcom/yandex/div2/DivData;Lcom/yandex/div/core/view2/Div2View;)Lcom/yandex/div/core/expression/ExpressionsRuntime;", "", "tags", "i", "(Ljava/util/List;)V", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "c", "(Lcom/yandex/div/core/view2/Div2View;)V", "a", "Lcom/yandex/div/core/expression/variables/DivVariableController;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/core/expression/variables/GlobalVariableController;", "Lcom/yandex/div/core/view2/divs/DivActionBinder;", "Lcom/yandex/div/core/view2/errors/ErrorCollectors;", "e", "Lcom/yandex/div/core/Div2Logger;", "f", "Lcom/yandex/div/core/expression/storedvalues/StoredValuesController;", "", "", "kotlin.jvm.PlatformType", "", "Ljava/util/Map;", "runtimes", "Ljava/util/WeakHashMap;", "", "Ljava/util/WeakHashMap;", "divDataTags", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
@SourceDebugExtension
public class ExpressionsRuntimeProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivVariableController divVariableController;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final GlobalVariableController globalVariableController;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final DivActionBinder divActionBinder;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ErrorCollectors errorCollectors;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Div2Logger logger;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final StoredValuesController storedValuesController;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Map runtimes;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final WeakHashMap divDataTags;

    public ExpressionsRuntimeProvider(DivVariableController divVariableController, GlobalVariableController globalVariableController, DivActionBinder divActionBinder, ErrorCollectors errorCollectors, Div2Logger logger, StoredValuesController storedValuesController) {
        Intrinsics.m151744j(divVariableController, "divVariableController");
        Intrinsics.m151744j(globalVariableController, "globalVariableController");
        Intrinsics.m151744j(divActionBinder, "divActionBinder");
        Intrinsics.m151744j(errorCollectors, "errorCollectors");
        Intrinsics.m151744j(logger, "logger");
        Intrinsics.m151744j(storedValuesController, "storedValuesController");
        this.divVariableController = divVariableController;
        this.globalVariableController = globalVariableController;
        this.divActionBinder = divActionBinder;
        this.errorCollectors = errorCollectors;
        this.logger = logger;
        this.storedValuesController = storedValuesController;
        this.runtimes = Collections.synchronizedMap(new LinkedHashMap());
        this.divDataTags = new WeakHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    private ExpressionsRuntime m120386d(DivData data, DivDataTag tag) {
        final ErrorCollector errorCollectorM122383a = this.errorCollectors.m122383a(tag, data);
        VariableControllerImpl variableControllerImpl = new VariableControllerImpl(null, 1, 0 == true ? 1 : 0);
        List list = data.variables;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    variableControllerImpl.mo120472g(DivVariablesParserKt.m120461a((DivVariable) it.next()));
                } catch (VariableDeclarationException e3) {
                    errorCollectorM122383a.m122380e(e3);
                }
            }
        }
        variableControllerImpl.m120499n(this.divVariableController.getVariableSource());
        variableControllerImpl.m120499n(this.globalVariableController.getVariableSource());
        Evaluator evaluator = new Evaluator(new EvaluationContext(variableControllerImpl, new StoredValueProvider() { // from class: com.yandex.div.core.expression.b
            @Override // com.yandex.div.evaluable.StoredValueProvider
            public final Object get(String str) {
                return ExpressionsRuntimeProvider.m120388f(this.f132043a, errorCollectorM122383a, str);
            }
        }, GeneratedBuiltinFunctionProvider.f134678a, new WarningSender() { // from class: com.yandex.div.core.expression.ExpressionsRuntimeProvider$createRuntimeFor$evaluationContext$2
            @Override // com.yandex.div.evaluable.WarningSender
            /* JADX INFO: renamed from: a */
            public final void mo120393a(Evaluable expressionContext, String message) {
                Intrinsics.m151744j(expressionContext, "expressionContext");
                Intrinsics.m151744j(message, "message");
                errorCollectorM122383a.m122381f(new Throwable("Warning occurred while evaluating '" + expressionContext.getRawExpr() + "': " + message));
            }
        }));
        final RuntimeStore runtimeStore = new RuntimeStore(evaluator, errorCollectorM122383a);
        ExpressionResolverImpl expressionResolverImpl = new ExpressionResolverImpl(variableControllerImpl, evaluator, errorCollectorM122383a, new ExpressionResolverImpl.OnCreateCallback() { // from class: com.yandex.div.core.expression.c
            @Override // com.yandex.div.core.expression.ExpressionResolverImpl.OnCreateCallback
            /* JADX INFO: renamed from: a */
            public final void mo120373a(ExpressionResolverImpl expressionResolverImpl2, VariableController variableController) {
                ExpressionsRuntimeProvider.m120387e(runtimeStore, expressionResolverImpl2, variableController);
            }
        });
        ExpressionsRuntime expressionsRuntime = new ExpressionsRuntime(expressionResolverImpl, variableControllerImpl, new TriggersController(variableControllerImpl, expressionResolverImpl, evaluator, errorCollectorM122383a, this.logger, this.divActionBinder), runtimeStore);
        runtimeStore.m120406h(expressionsRuntime, "root_runtime_path");
        return expressionsRuntime;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m120387e(RuntimeStore runtimeStore, ExpressionResolverImpl resolver, VariableController variableController) {
        Intrinsics.m151744j(runtimeStore, "$runtimeStore");
        Intrinsics.m151744j(resolver, "resolver");
        Intrinsics.m151744j(variableController, "variableController");
        ExpressionsRuntime expressionsRuntime = new ExpressionsRuntime(resolver, variableController, null, runtimeStore);
        expressionsRuntime.m120383i();
        RuntimeStore.m120400i(runtimeStore, expressionsRuntime, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Object m120388f(ExpressionsRuntimeProvider this$0, ErrorCollector errorCollector, String storedValueName) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(errorCollector, "$errorCollector");
        Intrinsics.m151744j(storedValueName, "storedValueName");
        StoredValue storedValueM120430c = this$0.storedValuesController.m120430c(storedValueName, errorCollector);
        if (storedValueM120430c != null) {
            return storedValueM120430c.m122802c();
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    private void m120389g(VariableController v2, DivData data, ErrorCollector errorCollector) {
        boolean z2;
        List<DivVariable> list = data.variables;
        if (list != null) {
            for (DivVariable divVariable : list) {
                Variable variableMo120466a = v2.mo120466a(ExpressionsRuntimeProviderKt.m120395b(divVariable));
                if (variableMo120466a == null) {
                    try {
                        v2.mo120472g(DivVariablesParserKt.m120461a(divVariable));
                    } catch (VariableDeclarationException e3) {
                        errorCollector.m122380e(e3);
                    }
                } else {
                    if (divVariable instanceof DivVariable.Bool) {
                        z2 = variableMo120466a instanceof Variable.BooleanVariable;
                    } else if (divVariable instanceof DivVariable.Integer) {
                        z2 = variableMo120466a instanceof Variable.IntegerVariable;
                    } else if (divVariable instanceof DivVariable.Number) {
                        z2 = variableMo120466a instanceof Variable.DoubleVariable;
                    } else if (divVariable instanceof DivVariable.Str) {
                        z2 = variableMo120466a instanceof Variable.StringVariable;
                    } else if (divVariable instanceof DivVariable.Color) {
                        z2 = variableMo120466a instanceof Variable.ColorVariable;
                    } else if (divVariable instanceof DivVariable.Url) {
                        z2 = variableMo120466a instanceof Variable.UrlVariable;
                    } else if (divVariable instanceof DivVariable.Dict) {
                        z2 = variableMo120466a instanceof Variable.DictVariable;
                    } else {
                        if (!(divVariable instanceof DivVariable.Array)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        z2 = variableMo120466a instanceof Variable.ArrayVariable;
                    }
                    if (!z2) {
                        errorCollector.m122380e(new IllegalArgumentException(StringsKt.m157939f("\n                           Variable inconsistency detected!\n                           at DivData: " + ExpressionsRuntimeProviderKt.m120395b(divVariable) + " (" + divVariable + ")\n                           at VariableController: " + v2.mo120466a(ExpressionsRuntimeProviderKt.m120395b(divVariable)) + "\n                        ")));
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m120390c(Div2View view) {
        RuntimeStore runtimeStoreM120379e;
        Intrinsics.m151744j(view, "view");
        Set set = (Set) this.divDataTags.get(view);
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ExpressionsRuntime expressionsRuntime = (ExpressionsRuntime) this.runtimes.get((String) it.next());
                if (expressionsRuntime != null && (runtimeStoreM120379e = expressionsRuntime.getRuntimeStore()) != null) {
                    runtimeStoreM120379e.m120403a();
                }
            }
        }
        this.divDataTags.remove(view);
    }

    /* JADX INFO: renamed from: h */
    public ExpressionsRuntime m120391h(DivDataTag tag, DivData data, Div2View div2View) {
        Intrinsics.m151744j(tag, "tag");
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(div2View, "div2View");
        Map runtimes = this.runtimes;
        Intrinsics.m151743i(runtimes, "runtimes");
        String strM119933a = tag.m119933a();
        Object objM120386d = runtimes.get(strM119933a);
        if (objM120386d == null) {
            objM120386d = m120386d(data, tag);
            runtimes.put(strM119933a, objM120386d);
        }
        ExpressionsRuntime result = (ExpressionsRuntime) objM120386d;
        ErrorCollector errorCollectorM122383a = this.errorCollectors.m122383a(tag, data);
        WeakHashMap weakHashMap = this.divDataTags;
        Object linkedHashSet = weakHashMap.get(div2View);
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet();
            weakHashMap.put(div2View, linkedHashSet);
        }
        String strM119933a2 = tag.m119933a();
        Intrinsics.m151743i(strM119933a2, "tag.id");
        ((Set) linkedHashSet).add(strM119933a2);
        m120389g(result.getVariableController(), data, errorCollectorM122383a);
        TriggersController triggersControllerM120380f = result.getTriggersController();
        if (triggersControllerM120380f != null) {
            List listN = data.variableTriggers;
            if (listN == null) {
                listN = CollectionsKt.m151042n();
            }
            triggersControllerM120380f.m120447b(listN);
        }
        Intrinsics.m151743i(result, "result");
        return result;
    }

    /* JADX INFO: renamed from: i */
    public void m120392i(List tags) {
        Intrinsics.m151744j(tags, "tags");
        if (tags.isEmpty()) {
            this.runtimes.clear();
            return;
        }
        Iterator it = tags.iterator();
        while (it.hasNext()) {
            this.runtimes.remove(((DivDataTag) it.next()).m119933a());
        }
    }
}
