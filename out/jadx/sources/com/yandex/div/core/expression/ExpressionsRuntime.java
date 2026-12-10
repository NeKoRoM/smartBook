package com.yandex.div.core.expression;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.DivViewFacade;
import com.yandex.div.core.expression.local.RuntimeStore;
import com.yandex.div.core.expression.triggers.TriggersController;
import com.yandex.div.core.expression.variables.VariableController;
import com.yandex.div.json.expressions.ExpressionResolver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u000eJ\u000f\u0010\u0014\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0014\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\"\u0010(\u001a\u00020\"8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b \u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0014\u0010+\u001a\u00020)8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010*¨\u0006,"}, m150671d2 = {"Lcom/yandex/div/core/expression/ExpressionsRuntime;", "", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "expressionResolver", "Lcom/yandex/div/core/expression/variables/VariableController;", "variableController", "Lcom/yandex/div/core/expression/triggers/TriggersController;", "triggersController", "Lcom/yandex/div/core/expression/local/RuntimeStore;", "runtimeStore", "<init>", "(Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/core/expression/variables/VariableController;Lcom/yandex/div/core/expression/triggers/TriggersController;Lcom/yandex/div/core/expression/local/RuntimeStore;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "Lcom/yandex/div/core/DivViewFacade;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "h", "(Lcom/yandex/div/core/DivViewFacade;)V", "i", "a", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "c", "()Lcom/yandex/div/json/expressions/ExpressionResolver;", "Lcom/yandex/div/core/expression/variables/VariableController;", "g", "()Lcom/yandex/div/core/expression/variables/VariableController;", "Lcom/yandex/div/core/expression/triggers/TriggersController;", "f", "()Lcom/yandex/div/core/expression/triggers/TriggersController;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div/core/expression/local/RuntimeStore;", "e", "()Lcom/yandex/div/core/expression/local/RuntimeStore;", "", "Z", "getUnsubscribed$div_release", "()Z", "setUnsubscribed$div_release", "(Z)V", "unsubscribed", "Lcom/yandex/div/core/expression/ExpressionResolverImpl;", "()Lcom/yandex/div/core/expression/ExpressionResolverImpl;", "expressionResolverImpl", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class ExpressionsRuntime {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ExpressionResolver expressionResolver;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final VariableController variableController;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final TriggersController triggersController;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final RuntimeStore runtimeStore;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private boolean unsubscribed;

    public ExpressionsRuntime(ExpressionResolver expressionResolver, VariableController variableController, TriggersController triggersController, RuntimeStore runtimeStore) {
        Intrinsics.m151744j(expressionResolver, "expressionResolver");
        Intrinsics.m151744j(variableController, "variableController");
        Intrinsics.m151744j(runtimeStore, "runtimeStore");
        this.expressionResolver = expressionResolver;
        this.variableController = variableController;
        this.triggersController = triggersController;
        this.runtimeStore = runtimeStore;
        this.unsubscribed = true;
    }

    /* JADX INFO: renamed from: d */
    private final ExpressionResolverImpl m120375d() {
        ExpressionResolver expressionResolver = this.expressionResolver;
        ExpressionResolverImpl expressionResolverImpl = expressionResolver instanceof ExpressionResolverImpl ? (ExpressionResolverImpl) expressionResolver : null;
        if (expressionResolverImpl != null) {
            return expressionResolverImpl;
        }
        throw new AssertionError("ExpressionRuntime must have ExpressionResolverImpl as expressionResolver.");
    }

    /* JADX INFO: renamed from: a */
    public final void m120376a() {
        if (this.unsubscribed) {
            return;
        }
        this.unsubscribed = true;
        TriggersController triggersController = this.triggersController;
        if (triggersController != null) {
            triggersController.m120446a();
        }
        this.variableController.mo120469d();
    }

    /* JADX INFO: renamed from: b */
    public final void m120377b() {
        TriggersController triggersController = this.triggersController;
        if (triggersController != null) {
            triggersController.m120446a();
        }
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final ExpressionResolver getExpressionResolver() {
        return this.expressionResolver;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final RuntimeStore getRuntimeStore() {
        return this.runtimeStore;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final TriggersController getTriggersController() {
        return this.triggersController;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final VariableController getVariableController() {
        return this.variableController;
    }

    /* JADX INFO: renamed from: h */
    public final void m120382h(DivViewFacade view) {
        Intrinsics.m151744j(view, "view");
        TriggersController triggersController = this.triggersController;
        if (triggersController != null) {
            triggersController.m120448d(view);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m120383i() {
        if (this.unsubscribed) {
            this.unsubscribed = false;
            m120375d().m120371m();
            this.variableController.mo120470e();
        }
    }
}
