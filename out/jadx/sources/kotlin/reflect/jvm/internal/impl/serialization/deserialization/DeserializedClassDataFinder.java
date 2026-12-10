package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderKt;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class DeserializedClassDataFinder implements ClassDataFinder {

    /* JADX INFO: renamed from: a */
    private final PackageFragmentProvider f179459a;

    public DeserializedClassDataFinder(PackageFragmentProvider packageFragmentProvider) {
        Intrinsics.m151744j(packageFragmentProvider, "packageFragmentProvider");
        this.f179459a = packageFragmentProvider;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.ClassDataFinder
    /* JADX INFO: renamed from: a */
    public ClassData mo154141a(ClassId classId) {
        ClassData classDataMo154141a;
        Intrinsics.m151744j(classId, "classId");
        PackageFragmentProvider packageFragmentProvider = this.f179459a;
        FqName fqNameM155624h = classId.m155624h();
        Intrinsics.m151743i(fqNameM155624h, "classId.packageFqName");
        for (PackageFragmentDescriptor packageFragmentDescriptor : PackageFragmentProviderKt.m152799c(packageFragmentProvider, fqNameM155624h)) {
            if ((packageFragmentDescriptor instanceof DeserializedPackageFragment) && (classDataMo154141a = ((DeserializedPackageFragment) packageFragmentDescriptor).mo156824E0().mo154141a(classId)) != null) {
                return classDataMo154141a;
            }
        }
        return null;
    }
}
