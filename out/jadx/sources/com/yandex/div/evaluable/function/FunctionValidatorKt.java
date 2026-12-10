package com.yandex.div.evaluable.function;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.evaluable.EvaluableException;
import com.yandex.div.evaluable.EvaluableExceptionKt;
import com.yandex.div.evaluable.EvaluableType;
import com.yandex.div.evaluable.Function;
import com.yandex.div.evaluable.FunctionArgument;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a!\u0010\b\u001a\u00020\u0000*\u00020\u00002\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\u001a)\u0010\u000e\u001a\u00060\fj\u0002`\r2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lcom/yandex/div/evaluable/Function;", "other", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/evaluable/Function;Lcom/yandex/div/evaluable/Function;)Z", "", "Lcom/yandex/div/evaluable/EvaluableType;", "args", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/evaluable/Function;Ljava/util/List;)Lcom/yandex/div/evaluable/Function;", "", "name", "Ljava/lang/Exception;", "Lkotlin/Exception;", "c", "(Ljava/lang/String;Ljava/util/List;)Ljava/lang/Exception;", "div-evaluable"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class FunctionValidatorKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final boolean m123000b(Function function, Function function2) {
        if (!Intrinsics.m151739e(function.getName(), function2.getName())) {
            return false;
        }
        List declaredArgs = function.getDeclaredArgs().size() < function2.getDeclaredArgs().size() ? function.getDeclaredArgs() : function2.getDeclaredArgs();
        List declaredArgs2 = Intrinsics.m151739e(declaredArgs, function.getDeclaredArgs()) ? function2.getDeclaredArgs() : function.getDeclaredArgs();
        if (declaredArgs.isEmpty()) {
            FunctionArgument functionArgument = (FunctionArgument) CollectionsKt.m151152w0(declaredArgs2);
            return functionArgument != null && functionArgument.getIsVariadic();
        }
        int iP = CollectionsKt.m151044p(declaredArgs);
        for (int i3 = 0; i3 < iP; i3++) {
            if (((FunctionArgument) declaredArgs.get(i3)).getType() != ((FunctionArgument) declaredArgs2.get(i3)).getType()) {
                return false;
            }
        }
        if (!((FunctionArgument) CollectionsKt.m151093G0(declaredArgs)).getIsVariadic()) {
            if (declaredArgs.size() == declaredArgs2.size()) {
                return ((FunctionArgument) CollectionsKt.m151093G0(declaredArgs)).getType() == ((FunctionArgument) CollectionsKt.m151093G0(declaredArgs2)).getType();
            }
            if (declaredArgs2.size() == declaredArgs.size() + 1) {
                return !((FunctionArgument) CollectionsKt.m151093G0(declaredArgs2)).getIsVariadic();
            }
            return false;
        }
        EvaluableType type = ((FunctionArgument) CollectionsKt.m151093G0(declaredArgs)).getType();
        int size = declaredArgs2.size();
        for (int iP2 = CollectionsKt.m151044p(declaredArgs); iP2 < size; iP2++) {
            if (((FunctionArgument) declaredArgs2.get(iP2)).getType() != type) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static final Exception m123001c(String name, List args) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(args, "args");
        if (args.isEmpty()) {
            return new EvaluableException("Function requires non empty argument list.", null, 2, null);
        }
        return new EvaluableException("Function has no matching overload for given argument types: " + EvaluableExceptionKt.m122893j(args) + '.', null, 2, null);
    }

    /* JADX INFO: renamed from: d */
    public static final Function m123002d(Function function, List args) {
        Intrinsics.m151744j(function, "<this>");
        Intrinsics.m151744j(args, "args");
        Function.MatchResult matchResultM122937k = function.m122937k(args);
        if (matchResultM122937k instanceof Function.MatchResult.C19006Ok) {
            return function;
        }
        if (matchResultM122937k instanceof Function.MatchResult.ArgCountMismatch) {
            StringBuilder sb = new StringBuilder();
            sb.append(function.m122932e() ? "At least" : "Exactly");
            sb.append(' ');
            sb.append(((Function.MatchResult.ArgCountMismatch) matchResultM122937k).getExpected());
            sb.append(" argument(s) expected.");
            throw new EvaluableException(sb.toString(), null, 2, null);
        }
        if (!(matchResultM122937k instanceof Function.MatchResult.ArgTypeMismatch)) {
            throw new NoWhenBranchMatchedException();
        }
        if (Intrinsics.m151739e(function.m122938l(args), Function.MatchResult.C19006Ok.f134459a)) {
            return function;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Invalid argument type: expected ");
        Function.MatchResult.ArgTypeMismatch argTypeMismatch = (Function.MatchResult.ArgTypeMismatch) matchResultM122937k;
        sb2.append(argTypeMismatch.getExpected());
        sb2.append(", got ");
        sb2.append(argTypeMismatch.getActual());
        sb2.append('.');
        throw new EvaluableException(sb2.toString(), null, 2, null);
    }
}
