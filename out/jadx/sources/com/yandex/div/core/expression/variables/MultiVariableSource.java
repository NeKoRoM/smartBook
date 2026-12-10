package com.yandex.div.core.expression.variables;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.data.Variable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0010\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000f\u001a\u00020\u00062\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0011\u001a\u00020\u00062\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0010J#\u0010\u0012\u001a\u00020\u00062\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0010J#\u0010\u0013\u001a\u00020\u00062\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0010J#\u0010\u0014\u001a\u00020\u00062\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, m150671d2 = {"Lcom/yandex/div/core/expression/variables/MultiVariableSource;", "Lcom/yandex/div/core/expression/variables/VariableSource;", "Lcom/yandex/div/core/expression/variables/DivVariableController;", "variableController", "Lkotlin/Function1;", "", "", "variableRequestObserver", "<init>", "(Lcom/yandex/div/core/expression/variables/DivVariableController;Lkotlin/jvm/functions/Function1;)V", "name", "Lcom/yandex/div/data/Variable;", "a", "(Ljava/lang/String;)Lcom/yandex/div/data/Variable;", "observer", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/jvm/functions/Function1;)V", "e", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "f", "Lcom/yandex/div/core/expression/variables/DivVariableController;", "Lkotlin/jvm/functions/Function1;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class MultiVariableSource implements VariableSource {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DivVariableController variableController;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Function1 variableRequestObserver;

    public MultiVariableSource(DivVariableController variableController, Function1 variableRequestObserver) {
        Intrinsics.m151744j(variableController, "variableController");
        Intrinsics.m151744j(variableRequestObserver, "variableRequestObserver");
        this.variableController = variableController;
        this.variableRequestObserver = variableRequestObserver;
    }

    @Override // com.yandex.div.core.expression.variables.VariableSource
    /* JADX INFO: renamed from: a */
    public Variable mo120473a(String name) {
        Intrinsics.m151744j(name, "name");
        this.variableRequestObserver.invoke(name);
        return this.variableController.m120454e(name);
    }

    @Override // com.yandex.div.core.expression.variables.VariableSource
    /* JADX INFO: renamed from: b */
    public void mo120474b(Function1 observer) {
        Intrinsics.m151744j(observer, "observer");
        this.variableController.m120458j(observer);
    }

    @Override // com.yandex.div.core.expression.variables.VariableSource
    /* JADX INFO: renamed from: c */
    public void mo120475c(Function1 observer) {
        Intrinsics.m151744j(observer, "observer");
        this.variableController.m120452c(observer);
    }

    @Override // com.yandex.div.core.expression.variables.VariableSource
    /* JADX INFO: renamed from: d */
    public void mo120476d(Function1 observer) {
        Intrinsics.m151744j(observer, "observer");
        this.variableController.m120451b(observer);
    }

    @Override // com.yandex.div.core.expression.variables.VariableSource
    /* JADX INFO: renamed from: e */
    public void mo120477e(Function1 observer) {
        Intrinsics.m151744j(observer, "observer");
        this.variableController.m120457i(observer);
    }

    @Override // com.yandex.div.core.expression.variables.VariableSource
    /* JADX INFO: renamed from: f */
    public void mo120478f(Function1 observer) {
        Intrinsics.m151744j(observer, "observer");
        this.variableController.m120456h(observer);
    }
}
