package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.JavaTypeQualifiersByElementType;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeResolver;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* JADX INFO: loaded from: classes10.dex */
public final class LazyJavaResolverContext {

    /* JADX INFO: renamed from: a */
    private final JavaResolverComponents f177542a;

    /* JADX INFO: renamed from: b */
    private final TypeParameterResolver f177543b;

    /* JADX INFO: renamed from: c */
    private final Lazy f177544c;

    /* JADX INFO: renamed from: d */
    private final Lazy f177545d;

    /* JADX INFO: renamed from: e */
    private final JavaTypeResolver f177546e;

    public LazyJavaResolverContext(JavaResolverComponents components, TypeParameterResolver typeParameterResolver, Lazy delegateForDefaultTypeQualifiers) {
        Intrinsics.m151744j(components, "components");
        Intrinsics.m151744j(typeParameterResolver, "typeParameterResolver");
        Intrinsics.m151744j(delegateForDefaultTypeQualifiers, "delegateForDefaultTypeQualifiers");
        this.f177542a = components;
        this.f177543b = typeParameterResolver;
        this.f177544c = delegateForDefaultTypeQualifiers;
        this.f177545d = delegateForDefaultTypeQualifiers;
        this.f177546e = new JavaTypeResolver(this, typeParameterResolver);
    }

    /* JADX INFO: renamed from: a */
    public final JavaResolverComponents m153622a() {
        return this.f177542a;
    }

    /* JADX INFO: renamed from: b */
    public final JavaTypeQualifiersByElementType m153623b() {
        return (JavaTypeQualifiersByElementType) this.f177545d.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final Lazy m153624c() {
        return this.f177544c;
    }

    /* JADX INFO: renamed from: d */
    public final ModuleDescriptor m153625d() {
        return this.f177542a.m153598m();
    }

    /* JADX INFO: renamed from: e */
    public final StorageManager m153626e() {
        return this.f177542a.m153606u();
    }

    /* JADX INFO: renamed from: f */
    public final TypeParameterResolver m153627f() {
        return this.f177543b;
    }

    /* JADX INFO: renamed from: g */
    public final JavaTypeResolver m153628g() {
        return this.f177546e;
    }
}
