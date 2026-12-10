package com.yandex.div.evaluable.function;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.evaluable.EvaluableType;
import com.yandex.div.evaluable.Function;
import com.yandex.div.evaluable.FunctionArgument;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b \u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u001a\u0010\u0015\u001a\u00020\u00108\u0016X\u0096D¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m150671d2 = {"Lcom/yandex/div/evaluable/function/ArrayOptFunction;", "Lcom/yandex/div/evaluable/Function;", "Lcom/yandex/div/evaluable/EvaluableType;", "resultType", "<init>", "(Lcom/yandex/div/evaluable/EvaluableType;)V", "c", "Lcom/yandex/div/evaluable/EvaluableType;", "g", "()Lcom/yandex/div/evaluable/EvaluableType;", "", "Lcom/yandex/div/evaluable/FunctionArgument;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/List;", "()Ljava/util/List;", "declaredArgs", "", "e", "Z", "i", "()Z", "isPure", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public abstract class ArrayOptFunction extends Function {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final EvaluableType resultType;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final List declaredArgs;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final boolean isPure;

    public ArrayOptFunction(EvaluableType resultType) {
        Intrinsics.m151744j(resultType, "resultType");
        this.resultType = resultType;
        this.declaredArgs = CollectionsKt.m151045q(new FunctionArgument(EvaluableType.ARRAY, false, 2, null), new FunctionArgument(EvaluableType.INTEGER, false, 2, null), new FunctionArgument(resultType, false, 2, null));
    }

    @Override // com.yandex.div.evaluable.Function
    /* JADX INFO: renamed from: d, reason: from getter */
    public List getDeclaredArgs() {
        return this.declaredArgs;
    }

    @Override // com.yandex.div.evaluable.Function
    /* JADX INFO: renamed from: g, reason: from getter */
    public final EvaluableType getResultType() {
        return this.resultType;
    }

    @Override // com.yandex.div.evaluable.Function
    /* JADX INFO: renamed from: i, reason: from getter */
    public boolean getIsPure() {
        return this.isPure;
    }
}
