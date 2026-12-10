package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class JavaToKotlinClassMapper {

    /* JADX INFO: renamed from: a */
    public static final JavaToKotlinClassMapper f176662a = new JavaToKotlinClassMapper();

    private JavaToKotlinClassMapper() {
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ ClassDescriptor m152587f(JavaToKotlinClassMapper javaToKotlinClassMapper, FqName fqName, KotlinBuiltIns kotlinBuiltIns, Integer num, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            num = null;
        }
        return javaToKotlinClassMapper.m152592e(fqName, kotlinBuiltIns, num);
    }

    /* JADX INFO: renamed from: a */
    public final ClassDescriptor m152588a(ClassDescriptor mutable) {
        Intrinsics.m151744j(mutable, "mutable");
        FqName fqNameM152581o = JavaToKotlinClassMap.f176642a.m152581o(DescriptorUtils.m156365m(mutable));
        if (fqNameM152581o != null) {
            ClassDescriptor classDescriptorM152449o = DescriptorUtilsKt.m156621j(mutable).m152449o(fqNameM152581o);
            Intrinsics.m151743i(classDescriptorM152449o, "descriptor.builtIns.getB…Name(oppositeClassFqName)");
            return classDescriptorM152449o;
        }
        throw new IllegalArgumentException("Given class " + mutable + " is not a mutable collection");
    }

    /* JADX INFO: renamed from: b */
    public final ClassDescriptor m152589b(ClassDescriptor readOnly) {
        Intrinsics.m151744j(readOnly, "readOnly");
        FqName fqNameM152582p = JavaToKotlinClassMap.f176642a.m152582p(DescriptorUtils.m156365m(readOnly));
        if (fqNameM152582p != null) {
            ClassDescriptor classDescriptorM152449o = DescriptorUtilsKt.m156621j(readOnly).m152449o(fqNameM152582p);
            Intrinsics.m151743i(classDescriptorM152449o, "descriptor.builtIns.getB…Name(oppositeClassFqName)");
            return classDescriptorM152449o;
        }
        throw new IllegalArgumentException("Given class " + readOnly + " is not a read-only collection");
    }

    /* JADX INFO: renamed from: c */
    public final boolean m152590c(ClassDescriptor mutable) {
        Intrinsics.m151744j(mutable, "mutable");
        return JavaToKotlinClassMap.f176642a.m152577k(DescriptorUtils.m156365m(mutable));
    }

    /* JADX INFO: renamed from: d */
    public final boolean m152591d(ClassDescriptor readOnly) {
        Intrinsics.m151744j(readOnly, "readOnly");
        return JavaToKotlinClassMap.f176642a.m152578l(DescriptorUtils.m156365m(readOnly));
    }

    /* JADX INFO: renamed from: e */
    public final ClassDescriptor m152592e(FqName fqName, KotlinBuiltIns builtIns, Integer num) {
        Intrinsics.m151744j(fqName, "fqName");
        Intrinsics.m151744j(builtIns, "builtIns");
        ClassId classIdM152579m = (num == null || !Intrinsics.m151739e(fqName, JavaToKotlinClassMap.f176642a.m152575h())) ? JavaToKotlinClassMap.f176642a.m152579m(fqName) : StandardNames.m152478a(num.intValue());
        if (classIdM152579m != null) {
            return builtIns.m152449o(classIdM152579m.m155620b());
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final Collection m152593g(FqName fqName, KotlinBuiltIns builtIns) {
        Intrinsics.m151744j(fqName, "fqName");
        Intrinsics.m151744j(builtIns, "builtIns");
        ClassDescriptor classDescriptorM152587f = m152587f(this, fqName, builtIns, null, 4, null);
        if (classDescriptorM152587f == null) {
            return SetsKt.m151242e();
        }
        FqName fqNameM152582p = JavaToKotlinClassMap.f176642a.m152582p(DescriptorUtilsKt.m156624m(classDescriptorM152587f));
        if (fqNameM152582p == null) {
            return SetsKt.m151241d(classDescriptorM152587f);
        }
        ClassDescriptor classDescriptorM152449o = builtIns.m152449o(fqNameM152582p);
        Intrinsics.m151743i(classDescriptorM152449o, "builtIns.getBuiltInClass…otlinMutableAnalogFqName)");
        return CollectionsKt.m151045q(classDescriptorM152587f, classDescriptorM152449o);
    }
}
