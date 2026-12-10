package com.yandex.div.core.expression.variables;

import com.yandex.div.data.Variable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.yandex.div.core.expression.variables.a */
/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class AbstractC18880a {
    /* JADX INFO: renamed from: a */
    public static Object m120504a(VariableController variableController, String name) {
        Intrinsics.m151744j(name, "name");
        Variable variableMo120466a = variableController.mo120466a(name);
        if (variableMo120466a != null) {
            return variableMo120466a.m122821c();
        }
        return null;
    }
}
