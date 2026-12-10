package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.ReflectionTypes;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: loaded from: classes8.dex */
final class IsKPropertyCheck implements Check {

    /* JADX INFO: renamed from: a */
    public static final IsKPropertyCheck f180129a = new IsKPropertyCheck();

    /* JADX INFO: renamed from: b */
    private static final String f180130b = "second parameter must be of type KProperty<*> or its supertype";

    private IsKPropertyCheck() {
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
        ValueParameterDescriptor secondParameter = (ValueParameterDescriptor) functionDescriptor.mo152669h().get(1);
        ReflectionTypes.Companion companion = ReflectionTypes.f176455k;
        Intrinsics.m151743i(secondParameter, "secondParameter");
        KotlinType kotlinTypeM152476a = companion.m152476a(DescriptorUtilsKt.m156627p(secondParameter));
        if (kotlinTypeM152476a == null) {
            return false;
        }
        KotlinType type = secondParameter.getType();
        Intrinsics.m151743i(type, "secondParameter.type");
        return TypeUtilsKt.m157617r(kotlinTypeM152476a, TypeUtilsKt.m157621v(type));
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.Check
    public String getDescription() {
        return f180130b;
    }
}
