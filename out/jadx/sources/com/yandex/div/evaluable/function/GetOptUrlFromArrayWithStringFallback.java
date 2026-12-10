package com.yandex.div.evaluable.function;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.evaluable.Evaluable;
import com.yandex.div.evaluable.EvaluableType;
import com.yandex.div.evaluable.EvaluationContext;
import com.yandex.div.evaluable.FunctionArgument;
import com.yandex.div.evaluable.types.Url;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0014ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0012\u001a\u00020\r8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0019"}, m150671d2 = {"Lcom/yandex/div/evaluable/function/GetOptUrlFromArrayWithStringFallback;", "Lcom/yandex/div/evaluable/function/ArrayOptFunction;", "<init>", "()V", "Lcom/yandex/div/evaluable/EvaluationContext;", "evaluationContext", "Lcom/yandex/div/evaluable/ExpressionContext;", "expressionContext", "", "", "args", "c", "(Lcom/yandex/div/evaluable/EvaluationContext;Lcom/yandex/div/evaluable/Evaluable;Ljava/util/List;)Ljava/lang/Object;", "", "g", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "name", "Lcom/yandex/div/evaluable/FunctionArgument;", "h", "Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/util/List;", "declaredArgs", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class GetOptUrlFromArrayWithStringFallback extends ArrayOptFunction {

    /* JADX INFO: renamed from: f */
    public static final GetOptUrlFromArrayWithStringFallback f134980f = new GetOptUrlFromArrayWithStringFallback();

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private static final String name = "getOptUrlFromArray";

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private static final List declaredArgs = CollectionsKt.m151045q(new FunctionArgument(EvaluableType.ARRAY, false, 2, null), new FunctionArgument(EvaluableType.INTEGER, false, 2, null), new FunctionArgument(EvaluableType.STRING, false, 2, null));

    private GetOptUrlFromArrayWithStringFallback() {
        super(EvaluableType.URL);
    }

    @Override // com.yandex.div.evaluable.Function
    /* JADX INFO: renamed from: c */
    protected Object mo122930c(EvaluationContext evaluationContext, Evaluable expressionContext, List args) {
        Intrinsics.m151744j(evaluationContext, "evaluationContext");
        Intrinsics.m151744j(expressionContext, "expressionContext");
        Intrinsics.m151744j(args, "args");
        Object obj = args.get(2);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        Object objM122956g = ArrayFunctionsKt.m122956g(getName(), args);
        String strM122958i = ArrayFunctionsKt.m122958i(objM122956g instanceof String ? (String) objM122956g : null);
        if (strM122958i != null) {
            return Url.m123123a(strM122958i);
        }
        String strM122958i2 = ArrayFunctionsKt.m122958i(str);
        if (strM122958i2 != null) {
            return Url.m123123a(strM122958i2);
        }
        ArrayFunctionsKt.m122959j(getName(), args, "Unable to convert value to Url.");
        throw new KotlinNothingValueException();
    }

    @Override // com.yandex.div.evaluable.function.ArrayOptFunction, com.yandex.div.evaluable.Function
    /* JADX INFO: renamed from: d */
    public List getDeclaredArgs() {
        return declaredArgs;
    }

    @Override // com.yandex.div.evaluable.Function
    /* JADX INFO: renamed from: f */
    public String getName() {
        return name;
    }
}
