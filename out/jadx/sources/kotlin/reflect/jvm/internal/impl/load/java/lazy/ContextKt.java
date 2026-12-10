package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassOrPackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.load.java.JavaTypeQualifiersByElementType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameterListOwner;

/* JADX INFO: loaded from: classes7.dex */
public final class ContextKt {
    /* JADX INFO: renamed from: a */
    private static final LazyJavaResolverContext m153575a(LazyJavaResolverContext lazyJavaResolverContext, DeclarationDescriptor declarationDescriptor, JavaTypeParameterListOwner javaTypeParameterListOwner, int i3, Lazy lazy) {
        return new LazyJavaResolverContext(lazyJavaResolverContext.m153622a(), javaTypeParameterListOwner != null ? new LazyJavaTypeParameterResolver(lazyJavaResolverContext, declarationDescriptor, javaTypeParameterListOwner, i3) : lazyJavaResolverContext.m153627f(), lazy);
    }

    /* JADX INFO: renamed from: b */
    public static final LazyJavaResolverContext m153576b(LazyJavaResolverContext lazyJavaResolverContext, TypeParameterResolver typeParameterResolver) {
        Intrinsics.m151744j(lazyJavaResolverContext, "<this>");
        Intrinsics.m151744j(typeParameterResolver, "typeParameterResolver");
        return new LazyJavaResolverContext(lazyJavaResolverContext.m153622a(), typeParameterResolver, lazyJavaResolverContext.m153624c());
    }

    /* JADX INFO: renamed from: c */
    public static final LazyJavaResolverContext m153577c(final LazyJavaResolverContext lazyJavaResolverContext, final ClassOrPackageFragmentDescriptor containingDeclaration, JavaTypeParameterListOwner javaTypeParameterListOwner, int i3) {
        Intrinsics.m151744j(lazyJavaResolverContext, "<this>");
        Intrinsics.m151744j(containingDeclaration, "containingDeclaration");
        return m153575a(lazyJavaResolverContext, containingDeclaration, javaTypeParameterListOwner, i3, LazyKt.m150665a(LazyThreadSafetyMode.NONE, new Function0<JavaTypeQualifiersByElementType>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt$childForClassOrPackage$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final JavaTypeQualifiersByElementType invoke() {
                return ContextKt.m153581g(lazyJavaResolverContext, containingDeclaration.getAnnotations());
            }
        }));
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ LazyJavaResolverContext m153578d(LazyJavaResolverContext lazyJavaResolverContext, ClassOrPackageFragmentDescriptor classOrPackageFragmentDescriptor, JavaTypeParameterListOwner javaTypeParameterListOwner, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            javaTypeParameterListOwner = null;
        }
        if ((i4 & 4) != 0) {
            i3 = 0;
        }
        return m153577c(lazyJavaResolverContext, classOrPackageFragmentDescriptor, javaTypeParameterListOwner, i3);
    }

    /* JADX INFO: renamed from: e */
    public static final LazyJavaResolverContext m153579e(LazyJavaResolverContext lazyJavaResolverContext, DeclarationDescriptor containingDeclaration, JavaTypeParameterListOwner typeParameterOwner, int i3) {
        Intrinsics.m151744j(lazyJavaResolverContext, "<this>");
        Intrinsics.m151744j(containingDeclaration, "containingDeclaration");
        Intrinsics.m151744j(typeParameterOwner, "typeParameterOwner");
        return m153575a(lazyJavaResolverContext, containingDeclaration, typeParameterOwner, i3, lazyJavaResolverContext.m153624c());
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ LazyJavaResolverContext m153580f(LazyJavaResolverContext lazyJavaResolverContext, DeclarationDescriptor declarationDescriptor, JavaTypeParameterListOwner javaTypeParameterListOwner, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i3 = 0;
        }
        return m153579e(lazyJavaResolverContext, declarationDescriptor, javaTypeParameterListOwner, i3);
    }

    /* JADX INFO: renamed from: g */
    public static final JavaTypeQualifiersByElementType m153581g(LazyJavaResolverContext lazyJavaResolverContext, Annotations additionalAnnotations) {
        Intrinsics.m151744j(lazyJavaResolverContext, "<this>");
        Intrinsics.m151744j(additionalAnnotations, "additionalAnnotations");
        return lazyJavaResolverContext.m153622a().m153586a().m153332c(lazyJavaResolverContext.m153623b(), additionalAnnotations);
    }

    /* JADX INFO: renamed from: h */
    public static final LazyJavaResolverContext m153582h(final LazyJavaResolverContext lazyJavaResolverContext, final Annotations additionalAnnotations) {
        Intrinsics.m151744j(lazyJavaResolverContext, "<this>");
        Intrinsics.m151744j(additionalAnnotations, "additionalAnnotations");
        return additionalAnnotations.isEmpty() ? lazyJavaResolverContext : new LazyJavaResolverContext(lazyJavaResolverContext.m153622a(), lazyJavaResolverContext.m153627f(), LazyKt.m150665a(LazyThreadSafetyMode.NONE, new Function0<JavaTypeQualifiersByElementType>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt$copyWithNewDefaultTypeQualifiers$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final JavaTypeQualifiersByElementType invoke() {
                return ContextKt.m153581g(lazyJavaResolverContext, additionalAnnotations);
            }
        }));
    }

    /* JADX INFO: renamed from: i */
    public static final LazyJavaResolverContext m153583i(LazyJavaResolverContext lazyJavaResolverContext, JavaResolverComponents components) {
        Intrinsics.m151744j(lazyJavaResolverContext, "<this>");
        Intrinsics.m151744j(components, "components");
        return new LazyJavaResolverContext(components, lazyJavaResolverContext.m153627f(), lazyJavaResolverContext.m153624c());
    }
}
