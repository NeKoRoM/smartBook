package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaConstructor;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class ReflectJavaConstructor extends ReflectJavaMember implements JavaConstructor {

    /* JADX INFO: renamed from: a */
    private final Constructor f177229a;

    public ReflectJavaConstructor(Constructor member) {
        Intrinsics.m151744j(member, "member");
        this.f177229a = member;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaMember
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public Constructor mo153280Q() {
        return this.f177229a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameterListOwner
    public List getTypeParameters() {
        TypeVariable[] typeParameters = mo153280Q().getTypeParameters();
        Intrinsics.m151743i(typeParameters, "member.typeParameters");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable typeVariable : typeParameters) {
            arrayList.add(new ReflectJavaTypeParameter(typeVariable));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaConstructor
    /* JADX INFO: renamed from: h */
    public List mo153282h() {
        Type[] realTypes = mo153280Q().getGenericParameterTypes();
        Intrinsics.m151743i(realTypes, "types");
        if (realTypes.length == 0) {
            return CollectionsKt.m151042n();
        }
        Class declaringClass = mo153280Q().getDeclaringClass();
        if (declaringClass.getDeclaringClass() != null && !Modifier.isStatic(declaringClass.getModifiers())) {
            realTypes = (Type[]) ArraysKt.m150884u(realTypes, 1, realTypes.length);
        }
        Annotation[][] realAnnotations = mo153280Q().getParameterAnnotations();
        if (realAnnotations.length < realTypes.length) {
            throw new IllegalStateException("Illegal generic signature: " + mo153280Q());
        }
        if (realAnnotations.length > realTypes.length) {
            Intrinsics.m151743i(realAnnotations, "annotations");
            realAnnotations = (Annotation[][]) ArraysKt.m150884u(realAnnotations, realAnnotations.length - realTypes.length, realAnnotations.length);
        }
        Intrinsics.m151743i(realTypes, "realTypes");
        Intrinsics.m151743i(realAnnotations, "realAnnotations");
        return m153291R(realTypes, realAnnotations, mo153280Q().isVarArgs());
    }
}
