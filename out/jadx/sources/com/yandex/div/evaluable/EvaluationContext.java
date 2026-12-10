package com.yandex.div.evaluable;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\f\u0010\u0014R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m150671d2 = {"Lcom/yandex/div/evaluable/EvaluationContext;", "", "Lcom/yandex/div/evaluable/VariableProvider;", "variableProvider", "Lcom/yandex/div/evaluable/StoredValueProvider;", "storedValueProvider", "Lcom/yandex/div/evaluable/FunctionProvider;", "functionProvider", "Lcom/yandex/div/evaluable/WarningSender;", "warningSender", "<init>", "(Lcom/yandex/div/evaluable/VariableProvider;Lcom/yandex/div/evaluable/StoredValueProvider;Lcom/yandex/div/evaluable/FunctionProvider;Lcom/yandex/div/evaluable/WarningSender;)V", "a", "Lcom/yandex/div/evaluable/VariableProvider;", "c", "()Lcom/yandex/div/evaluable/VariableProvider;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/evaluable/StoredValueProvider;", "()Lcom/yandex/div/evaluable/StoredValueProvider;", "Lcom/yandex/div/evaluable/FunctionProvider;", "()Lcom/yandex/div/evaluable/FunctionProvider;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div/evaluable/WarningSender;", "()Lcom/yandex/div/evaluable/WarningSender;", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class EvaluationContext {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final VariableProvider variableProvider;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final StoredValueProvider storedValueProvider;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final FunctionProvider functionProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final WarningSender warningSender;

    public EvaluationContext(VariableProvider variableProvider, StoredValueProvider storedValueProvider, FunctionProvider functionProvider, WarningSender warningSender) {
        Intrinsics.m151744j(variableProvider, "variableProvider");
        Intrinsics.m151744j(storedValueProvider, "storedValueProvider");
        Intrinsics.m151744j(functionProvider, "functionProvider");
        Intrinsics.m151744j(warningSender, "warningSender");
        this.variableProvider = variableProvider;
        this.storedValueProvider = storedValueProvider;
        this.functionProvider = functionProvider;
        this.warningSender = warningSender;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final FunctionProvider getFunctionProvider() {
        return this.functionProvider;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final StoredValueProvider getStoredValueProvider() {
        return this.storedValueProvider;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final VariableProvider getVariableProvider() {
        return this.variableProvider;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final WarningSender getWarningSender() {
        return this.warningSender;
    }
}
