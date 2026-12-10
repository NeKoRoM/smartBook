package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* JADX INFO: loaded from: classes10.dex */
public final class BinaryClassAnnotationAndConstantLoaderImplKt {
    /* JADX INFO: renamed from: a */
    public static final BinaryClassAnnotationAndConstantLoaderImpl m154112a(ModuleDescriptor module, NotFoundClasses notFoundClasses, StorageManager storageManager, KotlinClassFinder kotlinClassFinder, JvmMetadataVersion jvmMetadataVersion) {
        Intrinsics.m151744j(module, "module");
        Intrinsics.m151744j(notFoundClasses, "notFoundClasses");
        Intrinsics.m151744j(storageManager, "storageManager");
        Intrinsics.m151744j(kotlinClassFinder, "kotlinClassFinder");
        Intrinsics.m151744j(jvmMetadataVersion, "jvmMetadataVersion");
        BinaryClassAnnotationAndConstantLoaderImpl binaryClassAnnotationAndConstantLoaderImpl = new BinaryClassAnnotationAndConstantLoaderImpl(module, notFoundClasses, storageManager, kotlinClassFinder);
        binaryClassAnnotationAndConstantLoaderImpl.m154096N(jvmMetadataVersion);
        return binaryClassAnnotationAndConstantLoaderImpl;
    }
}
