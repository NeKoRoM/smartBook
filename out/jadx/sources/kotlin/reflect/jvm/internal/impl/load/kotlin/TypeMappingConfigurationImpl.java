package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes6.dex */
public final class TypeMappingConfigurationImpl implements TypeMappingConfiguration<JvmType> {

    /* JADX INFO: renamed from: a */
    public static final TypeMappingConfigurationImpl f177934a = new TypeMappingConfigurationImpl();

    private TypeMappingConfigurationImpl() {
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.TypeMappingConfiguration
    /* JADX INFO: renamed from: b */
    public String mo154219b(ClassDescriptor classDescriptor) {
        Intrinsics.m151744j(classDescriptor, "classDescriptor");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.TypeMappingConfiguration
    /* JADX INFO: renamed from: c */
    public KotlinType mo154220c(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "kotlinType");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.TypeMappingConfiguration
    /* JADX INFO: renamed from: d */
    public String mo154221d(ClassDescriptor classDescriptor) {
        Intrinsics.m151744j(classDescriptor, "classDescriptor");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.TypeMappingConfiguration
    /* JADX INFO: renamed from: e */
    public void mo154222e(KotlinType kotlinType, ClassDescriptor descriptor) {
        Intrinsics.m151744j(kotlinType, "kotlinType");
        Intrinsics.m151744j(descriptor, "descriptor");
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.TypeMappingConfiguration
    /* JADX INFO: renamed from: f */
    public KotlinType mo154223f(Collection types) {
        Intrinsics.m151744j(types, "types");
        throw new AssertionError("There should be no intersection type in existing descriptors, but found: " + CollectionsKt.m151091E0(types, null, null, null, 0, null, null, 63, null));
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.TypeMappingConfiguration
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public JvmType mo154218a(ClassDescriptor classDescriptor) {
        Intrinsics.m151744j(classDescriptor, "classDescriptor");
        return null;
    }
}
