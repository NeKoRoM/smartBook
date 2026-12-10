package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;

/* JADX INFO: loaded from: classes14.dex */
@SourceDebugExtension
public final class ReflectJavaMethod extends ReflectJavaMember implements JavaMethod {

    /* JADX INFO: renamed from: a */
    private final Method f177233a;

    public ReflectJavaMethod(Method member) {
        Intrinsics.m151744j(member, "member");
        this.f177233a = member;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod
    /* JADX INFO: renamed from: O */
    public boolean mo153292O() {
        return mo153296p() != null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaMember
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public Method mo153280Q() {
        return this.f177233a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public ReflectJavaType getReturnType() {
        ReflectJavaType.Factory factory = ReflectJavaType.f177239a;
        Type genericReturnType = mo153280Q().getGenericReturnType();
        Intrinsics.m151743i(genericReturnType, "member.genericReturnType");
        return factory.m153302a(genericReturnType);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameterListOwner
    public List getTypeParameters() {
        TypeVariable<Method>[] typeParameters = mo153280Q().getTypeParameters();
        Intrinsics.m151743i(typeParameters, "member.typeParameters");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Method> typeVariable : typeParameters) {
            arrayList.add(new ReflectJavaTypeParameter(typeVariable));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod
    /* JADX INFO: renamed from: h */
    public List mo153295h() {
        Type[] genericParameterTypes = mo153280Q().getGenericParameterTypes();
        Intrinsics.m151743i(genericParameterTypes, "member.genericParameterTypes");
        Annotation[][] parameterAnnotations = mo153280Q().getParameterAnnotations();
        Intrinsics.m151743i(parameterAnnotations, "member.parameterAnnotations");
        return m153291R(genericParameterTypes, parameterAnnotations, mo153280Q().isVarArgs());
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod
    /* JADX INFO: renamed from: p */
    public JavaAnnotationArgument mo153296p() {
        Object defaultValue = mo153280Q().getDefaultValue();
        if (defaultValue != null) {
            return ReflectJavaAnnotationArgument.f177209b.m153231a(defaultValue, null);
        }
        return null;
    }
}
