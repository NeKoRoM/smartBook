package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.name.ClassId;

/* JADX INFO: loaded from: classes11.dex */
public final class KotlinClassFinderKt {
    /* JADX INFO: renamed from: a */
    public static final KotlinJvmBinaryClass m154188a(KotlinClassFinder kotlinClassFinder, JavaClass javaClass, JvmMetadataVersion jvmMetadataVersion) {
        Intrinsics.m151744j(kotlinClassFinder, "<this>");
        Intrinsics.m151744j(javaClass, "javaClass");
        Intrinsics.m151744j(jvmMetadataVersion, "jvmMetadataVersion");
        KotlinClassFinder.Result resultMo153177b = kotlinClassFinder.mo153177b(javaClass, jvmMetadataVersion);
        if (resultMo153177b != null) {
            return resultMo153177b.m154185a();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final KotlinJvmBinaryClass m154189b(KotlinClassFinder kotlinClassFinder, ClassId classId, JvmMetadataVersion jvmMetadataVersion) {
        Intrinsics.m151744j(kotlinClassFinder, "<this>");
        Intrinsics.m151744j(classId, "classId");
        Intrinsics.m151744j(jvmMetadataVersion, "jvmMetadataVersion");
        KotlinClassFinder.Result resultMo153176a = kotlinClassFinder.mo153176a(classId, jvmMetadataVersion);
        if (resultMo153176a != null) {
            return resultMo153176a.m154185a();
        }
        return null;
    }
}
