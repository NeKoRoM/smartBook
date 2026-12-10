package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

/* JADX INFO: loaded from: classes2.dex */
public final class CompanionObjectMappingUtilsKt {
    /* JADX INFO: renamed from: a */
    public static final boolean m152353a(CompanionObjectMapping companionObjectMapping, ClassDescriptor classDescriptor) {
        Intrinsics.m151744j(companionObjectMapping, "<this>");
        Intrinsics.m151744j(classDescriptor, "classDescriptor");
        if (DescriptorUtils.m156376x(classDescriptor)) {
            Set setM152352b = companionObjectMapping.m152352b();
            ClassId classIdM156622k = DescriptorUtilsKt.m156622k(classDescriptor);
            if (CollectionsKt.m151126j0(setM152352b, classIdM156622k != null ? classIdM156622k.m155623g() : null)) {
                return true;
            }
        }
        return false;
    }
}
