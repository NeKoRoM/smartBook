package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: loaded from: classes7.dex */
public final class ModuleAwareClassDescriptorKt {
    /* JADX INFO: renamed from: a */
    public static final MemberScope m153023a(ClassDescriptor classDescriptor, TypeSubstitution typeSubstitution, KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m151744j(classDescriptor, "<this>");
        Intrinsics.m151744j(typeSubstitution, "typeSubstitution");
        Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
        return ModuleAwareClassDescriptor.f177060b.m153021a(classDescriptor, typeSubstitution, kotlinTypeRefiner);
    }

    /* JADX INFO: renamed from: b */
    public static final MemberScope m153024b(ClassDescriptor classDescriptor, KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m151744j(classDescriptor, "<this>");
        Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
        return ModuleAwareClassDescriptor.f177060b.m153022b(classDescriptor, kotlinTypeRefiner);
    }
}
