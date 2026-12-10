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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b \u0018\u00002\u00020\u0001BB\u00126\u0010\t\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00030\u0002ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\u0013\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0014ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014RG\u0010\t\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u001a\u0010 \u001a\u00020\u001b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010&\u001a\u00020!8\u0016X\u0096D¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006'"}, m150671d2 = {"Lcom/yandex/div/evaluable/function/ColorComponentSetter;", "Lcom/yandex/div/evaluable/Function;", "Lkotlin/Function2;", "Lcom/yandex/div/evaluable/types/Color;", "Lkotlin/ParameterName;", "name", "color", "", "value", "componentSetter", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "Lcom/yandex/div/evaluable/EvaluationContext;", "evaluationContext", "Lcom/yandex/div/evaluable/ExpressionContext;", "expressionContext", "", "", "args", "c", "(Lcom/yandex/div/evaluable/EvaluationContext;Lcom/yandex/div/evaluable/Evaluable;Ljava/util/List;)Ljava/lang/Object;", "Lkotlin/jvm/functions/Function2;", "Lcom/yandex/div/evaluable/FunctionArgument;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/List;", "()Ljava/util/List;", "declaredArgs", "Lcom/yandex/div/evaluable/EvaluableType;", "e", "Lcom/yandex/div/evaluable/EvaluableType;", "g", "()Lcom/yandex/div/evaluable/EvaluableType;", "resultType", "", "f", "Z", "i", "()Z", "isPure", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public abstract class ColorComponentSetter extends Function {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Function2 componentSetter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final List declaredArgs;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final EvaluableType resultType;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final boolean isPure;

    public ColorComponentSetter(Function2 componentSetter) {
        Intrinsics.m151744j(componentSetter, "componentSetter");
        this.componentSetter = componentSetter;
        EvaluableType evaluableType = EvaluableType.COLOR;
        this.declaredArgs = CollectionsKt.m151045q(new FunctionArgument(evaluableType, false, 2, null), new FunctionArgument(EvaluableType.NUMBER, false, 2, null));
        this.resultType = evaluableType;
        this.isPure = true;
    }

    @Override // com.yandex.div.evaluable.Function
    /* JADX INFO: renamed from: c */
    protected Object mo122930c(EvaluationContext evaluationContext, Evaluable expressionContext, List args) {
        Intrinsics.m151744j(evaluationContext, "evaluationContext");
        Intrinsics.m151744j(expressionContext, "expressionContext");
        Intrinsics.m151744j(args, "args");
        Object obj = args.get(0);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.yandex.div.evaluable.types.Color");
        int value = ((Color) obj).getValue();
        Object obj2 = args.get(1);
        Intrinsics.m151742h(obj2, "null cannot be cast to non-null type kotlin.Double");
        Double d3 = (Double) obj2;
        d3.doubleValue();
        try {
            return Color.m123105c(((Color) this.componentSetter.invoke(Color.m123105c(value), d3)).getValue());
        } catch (IllegalArgumentException unused) {
            EvaluableExceptionKt.m122890g(getName(), CollectionsKt.m151045q(Color.m123112j(value), d3), "Value out of range 0..1.", null, 8, null);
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
