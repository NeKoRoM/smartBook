package kotlin.reflect.jvm.internal.impl.util;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

/* JADX INFO: loaded from: classes12.dex */
@SourceDebugExtension
final class NoDefaultAndVarargsCheck implements Check {

    /* JADX INFO: renamed from: a */
    public static final NoDefaultAndVarargsCheck f180135a = new NoDefaultAndVarargsCheck();

    /* JADX INFO: renamed from: b */
    private static final String f180136b = "should not have varargs or parameters with default values";

    private NoDefaultAndVarargsCheck() {
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.Check
    /* JADX INFO: renamed from: a */
    public String mo157658a(FunctionDescriptor functionDescriptor) {
        return Check.DefaultImpls.m157660a(this, functionDescriptor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.Check
    /* JADX INFO: renamed from: b */
    public boolean mo157659b(FunctionDescriptor functionDescriptor) {
        Intrinsics.m151744j(functionDescriptor, "functionDescriptor");
        List listMo152669h = functionDescriptor.mo152669h();
        Intrinsics.m151743i(listMo152669h, "functionDescriptor.valueParameters");
        List<ValueParameterDescriptor> list = listMo152669h;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        for (ValueParameterDescriptor it : list) {
            Intrinsics.m151743i(it, "it");
            if (DescriptorUtilsKt.m156614c(it) || it.mo152837z0() != null) {
                return false;
            }
        }
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.Check
    public String getDescription() {
        return f180136b;
    }
}
