package com.yandex.div.evaluable.function;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.evaluable.Evaluable;
import com.yandex.div.evaluable.EvaluableExceptionKt;
import com.yandex.div.evaluable.EvaluableType;
import com.yandex.div.evaluable.EvaluationContext;
import com.yandex.div.evaluable.Function;
import com.yandex.div.evaluable.FunctionArgument;
import com.yandex.div.evaluable.types.Color;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b \u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0014ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u001a\u0010\u001a\u001a\u00020\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010 \u001a\u00020\u001b8\u0016X\u0096D¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006!"}, m150671d2 = {"Lcom/yandex/div/evaluable/function/ColorStringComponentSetter;", "Lcom/yandex/div/evaluable/Function;", "Lcom/yandex/div/evaluable/function/ColorComponentSetter;", "componentSetter", "<init>", "(Lcom/yandex/div/evaluable/function/ColorComponentSetter;)V", "Lcom/yandex/div/evaluable/EvaluationContext;", "evaluationContext", "Lcom/yandex/div/evaluable/ExpressionContext;", "expressionContext", "", "", "args", "c", "(Lcom/yandex/div/evaluable/EvaluationContext;Lcom/yandex/div/evaluable/Evaluable;Ljava/util/List;)Ljava/lang/Object;", "Lcom/yandex/div/evaluable/function/ColorComponentSetter;", "Lcom/yandex/div/evaluable/FunctionArgument;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/List;", "()Ljava/util/List;", "declaredArgs", "Lcom/yandex/div/evaluable/EvaluableType;", "e", "Lcom/yandex/div/evaluable/EvaluableType;", "g", "()Lcom/yandex/div/evaluable/EvaluableType;", "resultType", "", "f", "Z", "i", "()Z", "isPure", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public abstract class ColorStringComponentSetter extends Function {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ColorComponentSetter componentSetter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final List declaredArgs;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final EvaluableType resultType;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final boolean isPure;

    public ColorStringComponentSetter(ColorComponentSetter componentSetter) {
        Intrinsics.m151744j(componentSetter, "componentSetter");
        this.componentSetter = componentSetter;
        this.declaredArgs = CollectionsKt.m151045q(new FunctionArgument(EvaluableType.STRING, false, 2, null), new FunctionArgument(EvaluableType.NUMBER, false, 2, null));
        this.resultType = EvaluableType.COLOR;
        this.isPure = true;
    }

    @Override // com.yandex.div.evaluable.Function
    /* JADX INFO: renamed from: c */
    protected Object mo122930c(EvaluationContext evaluationContext, Evaluable expressionContext, List args) {
        Intrinsics.m151744j(evaluationContext, "evaluationContext");
        Intrinsics.m151744j(expressionContext, "expressionContext");
        Intrinsics.m151744j(args, "args");
        Object obj = args.get(0);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.String");
        try {
            return this.componentSetter.m122935h(evaluationContext, expressionContext, CollectionsKt.m151045q(Color.m123105c(Color.INSTANCE.m123115b((String) obj)), args.get(1)));
        } catch (IllegalArgumentException e3) {
            EvaluableExceptionKt.m122889f(getName(), args, "Unable to convert value to Color, expected format #AARRGGBB.", e3);
            throw new KotlinNothingValueException();
        }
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
