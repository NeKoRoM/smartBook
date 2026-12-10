package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ClassData;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ClassDataFinder;
import kotlin.reflect.jvm.internal.impl.utils.DeserializationHelpersKt;

/* JADX INFO: loaded from: classes.dex */
public final class JavaClassDataFinder implements ClassDataFinder {

    /* JADX INFO: renamed from: a */
    private final KotlinClassFinder f177894a;

    /* JADX INFO: renamed from: b */
    private final DeserializedDescriptorResolver f177895b;

    public JavaClassDataFinder(KotlinClassFinder kotlinClassFinder, DeserializedDescriptorResolver deserializedDescriptorResolver) {
        Intrinsics.m151744j(kotlinClassFinder, "kotlinClassFinder");
        Intrinsics.m151744j(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        this.f177894a = kotlinClassFinder;
        this.f177895b = deserializedDescriptorResolver;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.ClassDataFinder
    /* JADX INFO: renamed from: a */
    public ClassData mo154141a(ClassId classId) {
        Intrinsics.m151744j(classId, "classId");
        KotlinJvmBinaryClass kotlinJvmBinaryClassM154189b = KotlinClassFinderKt.m154189b(this.f177894a, classId, DeserializationHelpersKt.m157712a(this.f177895b.m154134d().m156790g()));
        if (kotlinJvmBinaryClassM154189b == null) {
            return null;
        }
        Intrinsics.m151739e(kotlinJvmBinaryClassM154189b.mo153173e(), classId);
        return this.f177895b.m154135j(kotlinJvmBinaryClassM154189b);
    }
}
