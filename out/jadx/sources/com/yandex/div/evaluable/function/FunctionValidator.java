package com.yandex.div.evaluable.function;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.evaluable.EvaluableException;
import com.yandex.div.evaluable.Function;
import com.yandex.div.evaluable.FunctionArgument;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lcom/yandex/div/evaluable/function/FunctionValidator;", "", "<init>", "()V", "Lcom/yandex/div/evaluable/Function;", "function", "a", "(Lcom/yandex/div/evaluable/Function;)Lcom/yandex/div/evaluable/Function;", "nonValidatedFunction", "", "overloadedFunctions", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/evaluable/Function;Ljava/util/List;)Lcom/yandex/div/evaluable/Function;", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class FunctionValidator {

    /* JADX INFO: renamed from: a */
    public static final FunctionValidator f134677a = new FunctionValidator();

    private FunctionValidator() {
    }

    /* JADX INFO: renamed from: a */
    public final Function m122997a(Function function) {
        Intrinsics.m151744j(function, "function");
        List declaredArgs = function.getDeclaredArgs();
        int iP = CollectionsKt.m151044p(declaredArgs);
        for (int i3 = 0; i3 < iP; i3++) {
            if (((FunctionArgument) declaredArgs.get(i3)).getIsVariadic()) {
                throw new EvaluableException("Variadic argument allowed at the end of list only", null, 2, null);
            }
        }
        return function;
    }

    /* JADX INFO: renamed from: b */
    public final Function m122998b(Function nonValidatedFunction, List overloadedFunctions) {
        Intrinsics.m151744j(nonValidatedFunction, "nonValidatedFunction");
        Intrinsics.m151744j(overloadedFunctions, "overloadedFunctions");
        Iterator it = overloadedFunctions.iterator();
        while (it.hasNext()) {
            Function function = (Function) it.next();
            if (FunctionValidatorKt.m123000b(nonValidatedFunction, function)) {
                throw new EvaluableException("Function " + function + " has conflict with " + function, null, 2, null);
            }
        }
        return nonValidatedFunction;
    }
}
