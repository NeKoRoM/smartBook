package com.yandex.div.evaluable.function;

import com.yandex.div.evaluable.Evaluable;
import com.yandex.div.evaluable.EvaluableType;
import com.yandex.div.evaluable.EvaluationContext;
import com.yandex.div.evaluable.types.Color;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0014ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0012\u001a\u00020\r8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0013"}, m150671d2 = {"Lcom/yandex/div/evaluable/function/GetOptColorFromArrayWithColorFallback;", "Lcom/yandex/div/evaluable/function/ArrayOptFunction;", "<init>", "()V", "Lcom/yandex/div/evaluable/EvaluationContext;", "evaluationContext", "Lcom/yandex/div/evaluable/ExpressionContext;", "expressionContext", "", "", "args", "c", "(Lcom/yandex/div/evaluable/EvaluationContext;Lcom/yandex/div/evaluable/Evaluable;Ljava/util/List;)Ljava/lang/Object;", "", "g", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "name", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class GetOptColorFromArrayWithColorFallback extends ArrayOptFunction {

    /* JADX INFO: renamed from: f */
    public static final GetOptColorFromArrayWithColorFallback f134936f = new GetOptColorFromArrayWithColorFallback();

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private static final String name = "getOptColorFromArray";

    private GetOptColorFromArrayWithColorFallback() {
        super(EvaluableType.COLOR);
    }

    @Override // com.yandex.div.evaluable.Function
    /* JADX INFO: renamed from: c */
    protected Object mo122930c(EvaluationContext evaluationContext, Evaluable expressionContext, List args) {
        Object objM150685b;
        Intrinsics.m151744j(evaluationContext, "evaluationContext");
        Intrinsics.m151744j(expressionContext, "expressionContext");
        Intrinsics.m151744j(args, "args");
        Object obj = args.get(2);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.yandex.div.evaluable.types.Color");
        int value = ((Color) obj).getValue();
        Object objM122956g = ArrayFunctionsKt.m122956g(getName(), args);
        Object obj2 = null;
        Color color = objM122956g instanceof Color ? (Color) objM122956g : null;
        if (color != null) {
            return color;
        }
        String str = objM122956g instanceof String ? (String) objM122956g : null;
        if (str != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM150685b = Result.m150685b(Color.m123105c(Color.INSTANCE.m123115b(str)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM150685b = Result.m150685b(ResultKt.m150694a(th));
            }
            obj2 = (Color) (Result.m150690g(objM150685b) ? null : objM150685b);
        }
        return obj2 == null ? Color.m123105c(value) : obj2;
    }

    @Override // com.yandex.div.evaluable.Function
    /* JADX INFO: renamed from: f */
    public String getName() {
        return name;
    }
}
