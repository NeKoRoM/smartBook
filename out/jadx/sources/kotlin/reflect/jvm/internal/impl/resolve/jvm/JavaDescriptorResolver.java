package kotlin.reflect.jvm.internal.impl.resolve.jvm;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaPackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageFragment;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.LightClassOriginKind;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;

/* JADX INFO: loaded from: classes6.dex */
public final class JavaDescriptorResolver {

    /* JADX INFO: renamed from: a */
    private final LazyJavaPackageFragmentProvider f179277a;

    /* JADX INFO: renamed from: b */
    private final JavaResolverCache f179278b;

    public JavaDescriptorResolver(LazyJavaPackageFragmentProvider packageFragmentProvider, JavaResolverCache javaResolverCache) {
        Intrinsics.m151744j(packageFragmentProvider, "packageFragmentProvider");
        Intrinsics.m151744j(javaResolverCache, "javaResolverCache");
        this.f179277a = packageFragmentProvider;
        this.f179278b = javaResolverCache;
    }

    /* JADX INFO: renamed from: a */
    public final LazyJavaPackageFragmentProvider m156653a() {
        return this.f179277a;
    }

    /* JADX INFO: renamed from: b */
    public final ClassDescriptor m156654b(JavaClass javaClass) {
        Intrinsics.m151744j(javaClass, "javaClass");
        FqName fqNameMo153257d = javaClass.mo153257d();
        if (fqNameMo153257d != null && javaClass.mo153244A() == LightClassOriginKind.SOURCE) {
            return this.f179278b.mo153544e(fqNameMo153257d);
        }
        JavaClass javaClassMo153261m = javaClass.mo153261m();
        if (javaClassMo153261m != null) {
            ClassDescriptor classDescriptorM156654b = m156654b(javaClassMo153261m);
            MemberScope memberScopeMo152681F = classDescriptorM156654b != null ? classDescriptorM156654b.mo152681F() : null;
            ClassifierDescriptor classifierDescriptorMo153651f = memberScopeMo152681F != null ? memberScopeMo152681F.mo153651f(javaClass.getName(), NoLookupLocation.FROM_JAVA_LOADER) : null;
            if (classifierDescriptorMo153651f instanceof ClassDescriptor) {
                return (ClassDescriptor) classifierDescriptorMo153651f;
            }
            return null;
        }
        if (fqNameMo153257d == null) {
            return null;
        }
        LazyJavaPackageFragmentProvider lazyJavaPackageFragmentProvider = this.f179277a;
        FqName fqNameM155634e = fqNameMo153257d.m155634e();
        Intrinsics.m151743i(fqNameM155634e, "fqName.parent()");
        LazyJavaPackageFragment lazyJavaPackageFragment = (LazyJavaPackageFragment) CollectionsKt.m151152w0(lazyJavaPackageFragmentProvider.mo152791a(fqNameM155634e));
        if (lazyJavaPackageFragment != null) {
            return lazyJavaPackageFragment.m153761I0(javaClass);
        }
        return null;
    }
}
