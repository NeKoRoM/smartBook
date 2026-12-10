package com.yandex.div.core.expression.variables;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.Disposable;
import com.yandex.div.core.view2.errors.ErrorCollector;
import com.yandex.div.data.Variable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J9\u0010\u0011\u001a\u00020\u00102\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J=\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001e\u001a\u00020\u000e2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000eH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\"\u0010!R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010#R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010$¨\u0006%"}, m150671d2 = {"Lcom/yandex/div/core/expression/variables/LocalVariableController;", "Lcom/yandex/div/core/expression/variables/VariableController;", "delegate", "Lcom/yandex/div/core/expression/variables/VariableSource;", "localVariables", "<init>", "(Lcom/yandex/div/core/expression/variables/VariableController;Lcom/yandex/div/core/expression/variables/VariableSource;)V", "", "", "names", "", "invokeOnSubscription", "Lkotlin/Function1;", "Lcom/yandex/div/data/Variable;", "", "observer", "Lcom/yandex/div/core/Disposable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/List;ZLkotlin/jvm/functions/Function1;)Lcom/yandex/div/core/Disposable;", "name", "Lcom/yandex/div/core/view2/errors/ErrorCollector;", "errorCollector", "c", "(Ljava/lang/String;Lcom/yandex/div/core/view2/errors/ErrorCollector;ZLkotlin/jvm/functions/Function1;)Lcom/yandex/div/core/Disposable;", "a", "(Ljava/lang/String;)Lcom/yandex/div/data/Variable;", "variable", "g", "(Lcom/yandex/div/data/Variable;)V", "callback", "f", "(Lkotlin/jvm/functions/Function1;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()V", "e", "Lcom/yandex/div/core/expression/variables/VariableController;", "Lcom/yandex/div/core/expression/variables/VariableSource;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class LocalVariableController implements VariableController {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final VariableController delegate;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final VariableSource localVariables;

    public LocalVariableController(VariableController delegate, VariableSource localVariables) {
        Intrinsics.m151744j(delegate, "delegate");
        Intrinsics.m151744j(localVariables, "localVariables");
        this.delegate = delegate;
        this.localVariables = localVariables;
    }

    @Override // com.yandex.div.core.expression.variables.VariableController
    /* JADX INFO: renamed from: a */
    public Variable mo120466a(String name) {
        Intrinsics.m151744j(name, "name");
        Variable variableMo120473a = this.localVariables.mo120473a(name);
        return variableMo120473a == null ? this.delegate.mo120466a(name) : variableMo120473a;
    }

    @Override // com.yandex.div.core.expression.variables.VariableController
    /* JADX INFO: renamed from: b */
    public Disposable mo120467b(List names, boolean invokeOnSubscription, Function1 observer) {
        Intrinsics.m151744j(names, "names");
        Intrinsics.m151744j(observer, "observer");
        return this.delegate.mo120467b(names, invokeOnSubscription, observer);
    }

    @Override // com.yandex.div.core.expression.variables.VariableController
    /* JADX INFO: renamed from: c */
    public Disposable mo120468c(String name, ErrorCollector errorCollector, boolean invokeOnSubscription, Function1 observer) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(observer, "observer");
        return this.delegate.mo120468c(name, errorCollector, invokeOnSubscription, observer);
    }

    @Override // com.yandex.div.core.expression.variables.VariableController
    /* JADX INFO: renamed from: d */
    public void mo120469d() {
        this.delegate.mo120469d();
    }

    @Override // com.yandex.div.core.expression.variables.VariableController
    /* JADX INFO: renamed from: e */
    public void mo120470e() {
        this.delegate.mo120470e();
    }

    @Override // com.yandex.div.core.expression.variables.VariableController
    /* JADX INFO: renamed from: f */
    public void mo120471f(Function1 callback) {
        Intrinsics.m151744j(callback, "callback");
        this.delegate.mo120471f(callback);
    }

    @Override // com.yandex.div.core.expression.variables.VariableController
    /* JADX INFO: renamed from: g */
    public void mo120472g(Variable variable) {
        Intrinsics.m151744j(variable, "variable");
        this.delegate.mo120472g(variable);
    }

    @Override // com.yandex.div.evaluable.VariableProvider
    public /* synthetic */ Object get(String str) {
        return AbstractC18880a.m120504a(this, str);
    }
}
