package com.yandex.div.evaluable.function;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.evaluable.Evaluable;
import com.yandex.div.evaluable.EvaluableType;
import com.yandex.div.evaluable.EvaluationContext;
import com.yandex.div.evaluable.Function;
import com.yandex.div.evaluable.FunctionArgument;
import com.yandex.div.evaluable.types.Color;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b \u0018\u00002\u00020\u0001B\u001e\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J3\u0010\u000f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0014ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001a\u0010\u001c\u001a\u00020\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\"\u001a\u00020\u001d8\u0016X\u0096D¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006#"}, m150671d2 = {"Lcom/yandex/div/evaluable/function/ColorComponentGetter;", "Lcom/yandex/div/evaluable/Function;", "Lkotlin/Function1;", "Lcom/yandex/div/evaluable/types/Color;", "", "componentGetter", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/yandex/div/evaluable/EvaluationContext;", "evaluationContext", "Lcom/yandex/div/evaluable/ExpressionContext;", "expressionContext", "", "", "args", "c", "(Lcom/yandex/div/evaluable/EvaluationContext;Lcom/yandex/div/evaluable/Evaluable;Ljava/util/List;)Ljava/lang/Object;", "Lkotlin/jvm/functions/Function1;", "Lcom/yandex/div/evaluable/FunctionArgument;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/List;", "()Ljava/util/List;", "declaredArgs", "Lcom/yandex/div/evaluable/EvaluableType;", "e", "Lcom/yandex/div/evaluable/EvaluableType;", "g", "()Lcom/yandex/div/evaluable/EvaluableType;", "resultType", "", "f", "Z", "i", "()Z", "isPure", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public abstract class ColorComponentGetter extends Function {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Function1 componentGetter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final List declaredArgs;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final EvaluableType resultType;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final boolean isPure;

    public ColorComponentGetter(Function1 componentGetter) {
        Intrinsics.m151744j(componentGetter, "componentGetter");
        this.componentGetter = componentGetter;
        this.declaredArgs = CollectionsKt.m151033e(new FunctionArgument(EvaluableType.COLOR, false, 2, null));
        this.resultType = EvaluableType.NUMBER;
        this.isPure = true;
    }

    @Override // com.yandex.div.evaluable.Function
    /* JADX INFO: renamed from: c */
    protected Object mo122930c(EvaluationContext evaluationContext, Evaluable expressionContext, List args) {
        Intrinsics.m151744j(evaluationContext, "evaluationContext");
        Intrinsics.m151744j(expressionContext, "expressionContext");
        Intrinsics.m151744j(args, "args");
        Function1 function1 = this.componentGetter;
        Object objU0 = CollectionsKt.m151148u0(args);
        Intrinsics.m151742h(objU0, "null cannot be cast to non-null type com.yandex.div.evaluable.types.Color");
        return Double.valueOf(ColorFunctionsKt.m122968c(((Number) function1.invoke((Color) objU0)).intValue()));
    }

    @Override // com.yandex.div.evaluable.Function
    /* JADX INFO: renamed from: d, reason: from getter */
    public List getDeclaredArgs() {
        return this.declaredArgs;
    }

    @Override // com.yandex.div.evaluable.Function
    /* JADX INFO: renamed from: g, reason: from getter */
    public EvaluableType getResultType() {
        return this.resultType;
    }

    @Override // com.yandex.div.evaluable.Function
    /* JADX INFO: renamed from: i, reason: from getter */
    public boolean getIsPure() {
        return this.isPure;
    }
}
