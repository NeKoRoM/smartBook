package com.yandex.div.evaluable.function;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.evaluable.EvaluableException;
import com.yandex.div.evaluable.Function;
import com.yandex.div.evaluable.FunctionProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0010!\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0014J%\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u0018R&\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001cR&\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001c¨\u0006\u001f"}, m150671d2 = {"Lcom/yandex/div/evaluable/function/FunctionRegistry;", "Lcom/yandex/div/evaluable/FunctionProvider;", "<init>", "()V", "Lcom/yandex/div/evaluable/Function;", "function", "", "overloadedFunctions", "f", "(Lcom/yandex/div/evaluable/Function;Ljava/util/List;)Lcom/yandex/div/evaluable/Function;", "", "name", "Lcom/yandex/div/evaluable/EvaluableType;", "args", "", "isMethod", "c", "(Ljava/lang/String;Ljava/util/List;Z)Lcom/yandex/div/evaluable/Function;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/evaluable/Function;)V", "method", "e", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Ljava/util/List;)Lcom/yandex/div/evaluable/Function;", "a", "", "", "Ljava/util/Map;", "knownFunctions", "knownMethods", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class FunctionRegistry implements FunctionProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Map knownFunctions = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Map knownMethods = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    private final Function m122993c(String name, List args, boolean isMethod) throws Exception {
        List list;
        Object next;
        Object obj = null;
        if (isMethod) {
            Object obj2 = this.knownMethods.get(name);
            if (obj2 == null) {
                throw new EvaluableException("Unknown method name: " + name + '.', null, 2, null);
            }
            list = (List) obj2;
        } else {
            Object obj3 = this.knownFunctions.get(name);
            if (obj3 == null) {
                throw new EvaluableException("Unknown function name: " + name + '.', null, 2, null);
            }
            list = (List) obj3;
        }
        if (list.size() == 1) {
            return FunctionValidatorKt.m123002d((Function) CollectionsKt.m151148u0(list), args);
        }
        List list2 = list;
        Iterator it = list2.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.m151739e(((Function) next).m122937k(args), Function.MatchResult.C19006Ok.f134459a));
        Function function = (Function) next;
        if (function != null) {
            return function;
        }
        Iterator it2 = list2.iterator();
        boolean z2 = false;
        Object obj4 = null;
        while (true) {
            if (!it2.hasNext()) {
                if (!z2) {
                    break;
                }
                obj = obj4;
                break;
            }
            Object next2 = it2.next();
            if (Intrinsics.m151739e(((Function) next2).m122938l(args), Function.MatchResult.C19006Ok.f134459a)) {
                if (z2) {
                    break;
                }
                obj4 = next2;
                z2 = true;
            }
        }
        Function function2 = (Function) obj;
        if (function2 != null) {
            return function2;
        }
        throw FunctionValidatorKt.m123001c(name, args);
    }

    /* JADX INFO: renamed from: f */
    private final Function m122994f(Function function, List overloadedFunctions) {
        FunctionValidator functionValidator = FunctionValidator.f134677a;
        return functionValidator.m122998b(functionValidator.m122997a(function), overloadedFunctions);
    }

    @Override // com.yandex.div.evaluable.FunctionProvider
    /* JADX INFO: renamed from: a */
    public Function mo122947a(String name, List args) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(args, "args");
        return m122993c(name, args, true);
    }

    @Override // com.yandex.div.evaluable.FunctionProvider
    /* JADX INFO: renamed from: b */
    public Function mo122948b(String name, List args) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(args, "args");
        return m122993c(name, args, false);
    }

    /* JADX INFO: renamed from: d */
    public final void m122995d(Function function) {
        Intrinsics.m151744j(function, "function");
        Map map = this.knownFunctions;
        String name = function.getName();
        Object arrayList = map.get(name);
        if (arrayList == null) {
            arrayList = new ArrayList();
            map.put(name, arrayList);
        }
        List list = (List) arrayList;
        if (list.contains(function)) {
            return;
        }
        list.add(m122994f(function, list));
    }

    /* JADX INFO: renamed from: e */
    public final void m122996e(Function method) {
        Intrinsics.m151744j(method, "method");
        Map map = this.knownMethods;
        String name = method.getName();
        Object arrayList = map.get(name);
        if (arrayList == null) {
            arrayList = new ArrayList();
            map.put(name, arrayList);
        }
        List list = (List) arrayList;
        if (list.contains(method)) {
            return;
        }
        list.add(m122994f(method, list));
    }
}
