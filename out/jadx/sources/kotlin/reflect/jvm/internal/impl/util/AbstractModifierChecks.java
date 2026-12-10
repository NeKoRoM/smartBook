package kotlin.reflect.jvm.internal.impl.util;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractModifierChecks {
    /* JADX INFO: renamed from: a */
    public final CheckResult m157651a(FunctionDescriptor functionDescriptor) {
        Intrinsics.m151744j(functionDescriptor, "functionDescriptor");
        for (Checks checks : mo157652b()) {
            if (checks.m157663b(functionDescriptor)) {
                return checks.m157662a(functionDescriptor);
            }
        }
        return CheckResult.IllegalFunctionName.f180117b;
    }

    /* JADX INFO: renamed from: b */
    public abstract List mo157652b();
}
