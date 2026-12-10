package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JavaDescriptorResolver;

/* JADX INFO: loaded from: classes.dex */
public final class SingleModuleClassResolver implements ModuleClassResolver {

    /* JADX INFO: renamed from: a */
    public JavaDescriptorResolver f177553a;

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.ModuleClassResolver
    /* JADX INFO: renamed from: a */
    public ClassDescriptor mo153635a(JavaClass javaClass) {
        Intrinsics.m151744j(javaClass, "javaClass");
        return m153636b().m156654b(javaClass);
    }

    /* JADX INFO: renamed from: b */
    public final JavaDescriptorResolver m153636b() {
        JavaDescriptorResolver javaDescriptorResolver = this.f177553a;
        if (javaDescriptorResolver != null) {
            return javaDescriptorResolver;
        }
        Intrinsics.m151734B("resolver");
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m153637c(JavaDescriptorResolver javaDescriptorResolver) {
        Intrinsics.m151744j(javaDescriptorResolver, "<set-?>");
        this.f177553a = javaDescriptorResolver;
    }
}
