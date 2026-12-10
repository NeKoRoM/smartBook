package com.yandex.div.core.expression.local;

import com.yandex.div.core.expression.ExpressionResolverImpl;
import com.yandex.div.core.expression.ExpressionsRuntime;
import com.yandex.div.core.expression.variables.VariableController;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Lcom/yandex/div/core/expression/ExpressionResolverImpl$OnCreateCallback;", "c", "()Lcom/yandex/div/core/expression/ExpressionResolverImpl$OnCreateCallback;"}, m150672k = 3, m150673mv = {1, 5, 1})
final class RuntimeStore$onCreateCallback$2 extends Lambda implements Function0<ExpressionResolverImpl.OnCreateCallback> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ RuntimeStore f132053g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RuntimeStore$onCreateCallback$2(RuntimeStore runtimeStore) {
        super(0);
        this.f132053g = runtimeStore;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m120411f(RuntimeStore this$0, ExpressionResolverImpl resolver, VariableController variableController) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(resolver, "resolver");
        Intrinsics.m151744j(variableController, "variableController");
        ExpressionsRuntime expressionsRuntime = new ExpressionsRuntime(resolver, variableController, null, this$0);
        RuntimeStore.m120400i(this$0, expressionsRuntime, null, 2, null);
        expressionsRuntime.m120383i();
    }

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final ExpressionResolverImpl.OnCreateCallback invoke() {
        final RuntimeStore runtimeStore = this.f132053g;
        return new ExpressionResolverImpl.OnCreateCallback() { // from class: com.yandex.div.core.expression.local.a
            @Override // com.yandex.div.core.expression.ExpressionResolverImpl.OnCreateCallback
            /* JADX INFO: renamed from: a */
            public final void mo120373a(ExpressionResolverImpl expressionResolverImpl, VariableController variableController) {
                RuntimeStore$onCreateCallback$2.m120411f(runtimeStore, expressionResolverImpl, variableController);
            }
        };
    }
}
