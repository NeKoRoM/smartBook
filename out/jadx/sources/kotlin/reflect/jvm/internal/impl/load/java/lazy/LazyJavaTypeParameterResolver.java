package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaTypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameterListOwner;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class LazyJavaTypeParameterResolver implements TypeParameterResolver {

    /* JADX INFO: renamed from: a */
    private final LazyJavaResolverContext f177547a;

    /* JADX INFO: renamed from: b */
    private final DeclarationDescriptor f177548b;

    /* JADX INFO: renamed from: c */
    private final int f177549c;

    /* JADX INFO: renamed from: d */
    private final Map f177550d;

    /* JADX INFO: renamed from: e */
    private final MemoizedFunctionToNullable f177551e;

    public LazyJavaTypeParameterResolver(LazyJavaResolverContext c3, DeclarationDescriptor containingDeclaration, JavaTypeParameterListOwner typeParameterOwner, int i3) {
        Intrinsics.m151744j(c3, "c");
        Intrinsics.m151744j(containingDeclaration, "containingDeclaration");
        Intrinsics.m151744j(typeParameterOwner, "typeParameterOwner");
        this.f177547a = c3;
        this.f177548b = containingDeclaration;
        this.f177549c = i3;
        this.f177550d = CollectionsKt.m157698d(typeParameterOwner.getTypeParameters());
        this.f177551e = c3.m153626e().mo157056c(new Function1<JavaTypeParameter, LazyJavaTypeParameterDescriptor>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaTypeParameterResolver$resolve$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final LazyJavaTypeParameterDescriptor invoke(JavaTypeParameter typeParameter) {
                Intrinsics.m151744j(typeParameter, "typeParameter");
                Integer num = (Integer) this.f177552g.f177550d.get(typeParameter);
                if (num == null) {
                    return null;
                }
                LazyJavaTypeParameterResolver lazyJavaTypeParameterResolver = this.f177552g;
                return new LazyJavaTypeParameterDescriptor(ContextKt.m153582h(ContextKt.m153576b(lazyJavaTypeParameterResolver.f177547a, lazyJavaTypeParameterResolver), lazyJavaTypeParameterResolver.f177548b.getAnnotations()), typeParameter, lazyJavaTypeParameterResolver.f177549c + num.intValue(), lazyJavaTypeParameterResolver.f177548b);
            }
        });
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.TypeParameterResolver
    /* JADX INFO: renamed from: a */
    public TypeParameterDescriptor mo153633a(JavaTypeParameter javaTypeParameter) {
        Intrinsics.m151744j(javaTypeParameter, "javaTypeParameter");
        LazyJavaTypeParameterDescriptor lazyJavaTypeParameterDescriptor = (LazyJavaTypeParameterDescriptor) this.f177551e.invoke(javaTypeParameter);
        return lazyJavaTypeParameterDescriptor != null ? lazyJavaTypeParameterDescriptor : this.f177547a.m153627f().mo153633a(javaTypeParameter);
    }
}
