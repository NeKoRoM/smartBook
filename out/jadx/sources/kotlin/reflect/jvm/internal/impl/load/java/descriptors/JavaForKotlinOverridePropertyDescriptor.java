package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;

/* JADX INFO: loaded from: classes11.dex */
public final class JavaForKotlinOverridePropertyDescriptor extends JavaPropertyDescriptor {

    /* JADX INFO: renamed from: H */
    private final SimpleFunctionDescriptor f177486H;

    /* JADX INFO: renamed from: I */
    private final SimpleFunctionDescriptor f177487I;

    /* JADX INFO: renamed from: J */
    private final PropertyDescriptor f177488J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaForKotlinOverridePropertyDescriptor(ClassDescriptor ownerDescriptor, SimpleFunctionDescriptor getterMethod, SimpleFunctionDescriptor simpleFunctionDescriptor, PropertyDescriptor overriddenProperty) {
        super(ownerDescriptor, Annotations.f176841A8.m152862b(), getterMethod.mo152525i(), getterMethod.getVisibility(), simpleFunctionDescriptor != null, overriddenProperty.getName(), getterMethod.mo152521f(), null, CallableMemberDescriptor.Kind.DECLARATION, false, null);
        Intrinsics.m151744j(ownerDescriptor, "ownerDescriptor");
        Intrinsics.m151744j(getterMethod, "getterMethod");
        Intrinsics.m151744j(overriddenProperty, "overriddenProperty");
        this.f177486H = getterMethod;
        this.f177487I = simpleFunctionDescriptor;
        this.f177488J = overriddenProperty;
    }
}
