package com.yandex.div.core.expression.local;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.yandex.div.core.expression.ExpressionResolverImpl;
import com.yandex.div.core.expression.ExpressionsRuntime;
import com.yandex.div.core.expression.variables.VariableControllerImpl;
import com.yandex.div.core.view2.errors.ErrorCollector;
import com.yandex.div.data.Variable;
import com.yandex.div.evaluable.EvaluationContext;
import com.yandex.div.evaluable.Evaluator;
import com.yandex.div.internal.Assert;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivBase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\fJ?\u0010\u0018\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\b2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ3\u0010\u001e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\b2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u0004\u0018\u00010\r2\u0006\u0010!\u001a\u00020 H\u0000¢\u0006\u0004\b\"\u0010#J#\u0010%\u001a\u00020\n2\u0006\u0010$\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\bH\u0000¢\u0006\u0004\b%\u0010&J9\u0010'\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\b2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\u0006\u0010!\u001a\u00020 H\u0000¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\nH\u0000¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\nH\u0000¢\u0006\u0004\b+\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010-R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\"\u00104\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\r028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u00103R\"\u00105\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0006\u0012\u0004\u0018\u00010\r028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u00103R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020\r068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u001b\u0010=\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010;\u001a\u0004\b/\u0010<¨\u0006>"}, m150671d2 = {"Lcom/yandex/div/core/expression/local/RuntimeStore;", "", "Lcom/yandex/div/evaluable/Evaluator;", "evaluator", "Lcom/yandex/div/core/view2/errors/ErrorCollector;", "errorCollector", "<init>", "(Lcom/yandex/div/evaluable/Evaluator;Lcom/yandex/div/core/view2/errors/ErrorCollector;)V", "", PglCryptUtils.KEY_MESSAGE, "", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/String;)V", "Lcom/yandex/div/core/expression/ExpressionsRuntime;", "parentRuntime", "path", "", "Lcom/yandex/div/data/Variable;", "variables", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/core/expression/ExpressionsRuntime;Ljava/lang/String;Ljava/util/List;)Lcom/yandex/div/core/expression/ExpressionsRuntime;", "j", "parentPath", "existingRuntime", "e", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/yandex/div/core/expression/ExpressionsRuntime;)Lcom/yandex/div/core/expression/ExpressionsRuntime;", "Lcom/yandex/div2/DivBase;", "child", "m", "(Lcom/yandex/div2/DivBase;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/yandex/div/core/expression/ExpressionsRuntime;", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "g", "(Lcom/yandex/div/json/expressions/ExpressionResolver;)Lcom/yandex/div/core/expression/ExpressionsRuntime;", "runtime", "h", "(Lcom/yandex/div/core/expression/ExpressionsRuntime;Ljava/lang/String;)V", "l", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "a", "()V", C13832nb.f102296q, "Lcom/yandex/div/evaluable/Evaluator;", "Lcom/yandex/div/core/view2/errors/ErrorCollector;", "", "c", "Z", "warningShown", "", "Ljava/util/Map;", "pathToRuntimes", "resolverToRuntime", "", "f", "Ljava/util/Set;", "allRuntimes", "Lcom/yandex/div/core/expression/ExpressionResolverImpl$OnCreateCallback;", "Lkotlin/Lazy;", "()Lcom/yandex/div/core/expression/ExpressionResolverImpl$OnCreateCallback;", "onCreateCallback", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class RuntimeStore {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Evaluator evaluator;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ErrorCollector errorCollector;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean warningShown;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Map pathToRuntimes;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Map resolverToRuntime;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Set allRuntimes;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Lazy onCreateCallback;

    public RuntimeStore(Evaluator evaluator, ErrorCollector errorCollector) {
        Intrinsics.m151744j(evaluator, "evaluator");
        Intrinsics.m151744j(errorCollector, "errorCollector");
        this.evaluator = evaluator;
        this.errorCollector = errorCollector;
        this.pathToRuntimes = new LinkedHashMap();
        this.resolverToRuntime = new LinkedHashMap();
        this.allRuntimes = new LinkedHashSet();
        this.onCreateCallback = LazyKt.m150666b(new RuntimeStore$onCreateCallback$2(this));
    }

    /* JADX INFO: renamed from: b */
    private final ExpressionsRuntime m120396b(ExpressionsRuntime parentRuntime, String path, List variables) {
        VariableControllerImpl variableControllerImpl = new VariableControllerImpl(parentRuntime.getVariableController());
        Iterator it = variables.iterator();
        while (it.hasNext()) {
            variableControllerImpl.mo120472g((Variable) it.next());
        }
        ExpressionsRuntime expressionsRuntime = new ExpressionsRuntime(new ExpressionResolverImpl(variableControllerImpl, new Evaluator(new EvaluationContext(variableControllerImpl, this.evaluator.getEvaluationContext().getStoredValueProvider(), this.evaluator.getEvaluationContext().getFunctionProvider(), this.evaluator.getEvaluationContext().getWarningSender())), this.errorCollector, m120397c()), variableControllerImpl, null, parentRuntime.getRuntimeStore());
        m120406h(expressionsRuntime, path);
        return expressionsRuntime;
    }

    /* JADX INFO: renamed from: c */
    private final ExpressionResolverImpl.OnCreateCallback m120397c() {
        return (ExpressionResolverImpl.OnCreateCallback) this.onCreateCallback.getValue();
    }

    /* JADX INFO: renamed from: e */
    private final ExpressionsRuntime m120398e(String path, String parentPath, List variables, ExpressionsRuntime existingRuntime) {
        if (existingRuntime == null) {
            ExpressionsRuntime expressionsRuntime = parentPath != null ? (ExpressionsRuntime) this.pathToRuntimes.get(parentPath) : null;
            if (expressionsRuntime == null && (expressionsRuntime = (ExpressionsRuntime) this.pathToRuntimes.get("root_runtime_path")) == null) {
                m120402k("Root runtime is not specified.");
                return null;
            }
            existingRuntime = expressionsRuntime;
        }
        List list = variables;
        if (list != null && !list.isEmpty()) {
            return m120396b(existingRuntime, path, variables);
        }
        this.pathToRuntimes.put(path, existingRuntime);
        return existingRuntime;
    }

    /* JADX INFO: renamed from: f */
    static /* synthetic */ ExpressionsRuntime m120399f(RuntimeStore runtimeStore, String str, String str2, List list, ExpressionsRuntime expressionsRuntime, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            expressionsRuntime = null;
        }
        return runtimeStore.m120398e(str, str2, list, expressionsRuntime);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m120400i(RuntimeStore runtimeStore, ExpressionsRuntime expressionsRuntime, String str, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            str = null;
        }
        runtimeStore.m120406h(expressionsRuntime, str);
    }

    /* JADX INFO: renamed from: j */
    private final void m120401j(String path) {
        if (((ExpressionsRuntime) this.pathToRuntimes.get(path)) != null) {
            Set setEntrySet = this.pathToRuntimes.entrySet();
            ArrayList<Map.Entry> arrayList = new ArrayList();
            for (Object obj : setEntrySet) {
                if (StringsKt.m158007W((String) ((Map.Entry) obj).getKey(), path, false, 2, null)) {
                    arrayList.add(obj);
                }
            }
            for (Map.Entry entry : arrayList) {
                String str = (String) entry.getKey();
                ExpressionsRuntime expressionsRuntime = (ExpressionsRuntime) entry.getValue();
                this.pathToRuntimes.remove(str);
                TypeIntrinsics.m151800d(this.resolverToRuntime).remove(expressionsRuntime != null ? expressionsRuntime.getExpressionResolver() : null);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    private final void m120402k(String message) {
        Assert.m123222k(message);
        this.errorCollector.m122380e(new AssertionError(message));
    }

    /* JADX INFO: renamed from: a */
    public final void m120403a() {
        this.warningShown = false;
        Iterator it = this.allRuntimes.iterator();
        while (it.hasNext()) {
            ((ExpressionsRuntime) it.next()).m120376a();
        }
    }

    /* JADX INFO: renamed from: d */
    public final ExpressionsRuntime m120404d(String path, String parentPath, List variables) {
        Intrinsics.m151744j(path, "path");
        ExpressionsRuntime expressionsRuntime = (ExpressionsRuntime) this.pathToRuntimes.get(path);
        return expressionsRuntime == null ? m120399f(this, path, parentPath, variables, null, 8, null) : expressionsRuntime;
    }

    /* JADX INFO: renamed from: g */
    public final ExpressionsRuntime m120405g(ExpressionResolver resolver) {
        Intrinsics.m151744j(resolver, "resolver");
        return (ExpressionsRuntime) this.resolverToRuntime.get(resolver);
    }

    /* JADX INFO: renamed from: h */
    public final void m120406h(ExpressionsRuntime runtime, String path) {
        Intrinsics.m151744j(runtime, "runtime");
        this.resolverToRuntime.put(runtime.getExpressionResolver(), runtime);
        this.allRuntimes.add(runtime);
        if (path != null) {
            this.pathToRuntimes.put(path, runtime);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m120407l(String path, String parentPath, List variables, ExpressionResolver resolver) {
        Intrinsics.m151744j(path, "path");
        Intrinsics.m151744j(resolver, "resolver");
        ExpressionsRuntime expressionsRuntime = (ExpressionsRuntime) this.pathToRuntimes.get(path);
        if (Intrinsics.m151739e(resolver, expressionsRuntime != null ? expressionsRuntime.getExpressionResolver() : null)) {
            return;
        }
        ExpressionsRuntime expressionsRuntimeM120405g = m120405g(resolver);
        if (expressionsRuntimeM120405g == null) {
            m120402k("ExpressionResolverImpl didn't call RuntimeStore#putRuntime on create.");
        } else {
            m120401j(path);
            m120398e(path, parentPath, variables, expressionsRuntimeM120405g);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m120408m(DivBase child) {
        Intrinsics.m151744j(child, "child");
        if (this.warningShown || child.getVariables() == null) {
            return;
        }
        this.warningShown = true;
        this.errorCollector.m122381f(new Throwable("You are using local variables. Please ensure that all elements that use local variables and all of their parents recursively have an 'id' attribute."));
    }

    /* JADX INFO: renamed from: n */
    public final void m120409n() {
        for (ExpressionsRuntime expressionsRuntime : CollectionsKt.m151147t1(this.pathToRuntimes.values())) {
            if (expressionsRuntime != null) {
                expressionsRuntime.m120383i();
            }
        }
    }
}
