package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ClassLiteralValue;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;

/* JADX INFO: loaded from: classes9.dex */
final class ReflectClassStructure {

    /* JADX INFO: renamed from: a */
    public static final ReflectClassStructure f177173a = new ReflectClassStructure();

    private ReflectClassStructure() {
    }

    /* JADX INFO: renamed from: a */
    private final ClassLiteralValue m153156a(Class cls) {
        int i3 = 0;
        while (cls.isArray()) {
            i3++;
            cls = cls.getComponentType();
            Intrinsics.m151743i(cls, "currentClass.componentType");
        }
        if (!cls.isPrimitive()) {
            ClassId classIdM153214a = ReflectClassUtilKt.m153214a(cls);
            JavaToKotlinClassMap javaToKotlinClassMap = JavaToKotlinClassMap.f176642a;
            FqName fqNameM155620b = classIdM153214a.m155620b();
            Intrinsics.m151743i(fqNameM155620b, "javaClassId.asSingleFqName()");
            ClassId classIdM152579m = javaToKotlinClassMap.m152579m(fqNameM155620b);
            if (classIdM152579m != null) {
                classIdM153214a = classIdM152579m;
            }
            return new ClassLiteralValue(classIdM153214a, i3);
        }
        if (Intrinsics.m151739e(cls, Void.TYPE)) {
            ClassId classIdM155619m = ClassId.m155619m(StandardNames.FqNames.f176545f.m155652l());
            Intrinsics.m151743i(classIdM155619m, "topLevel(StandardNames.FqNames.unit.toSafe())");
            return new ClassLiteralValue(classIdM155619m, i3);
        }
        PrimitiveType primitiveTypeM156667g = JvmPrimitiveType.m156663b(cls.getName()).m156667g();
        Intrinsics.m151743i(primitiveTypeM156667g, "get(currentClass.name).primitiveType");
        if (i3 > 0) {
            ClassId classIdM155619m2 = ClassId.m155619m(primitiveTypeM156667g.m152465b());
            Intrinsics.m151743i(classIdM155619m2, "topLevel(primitiveType.arrayTypeFqName)");
            return new ClassLiteralValue(classIdM155619m2, i3 - 1);
        }
        ClassId classIdM155619m3 = ClassId.m155619m(primitiveTypeM156667g.m152467d());
        Intrinsics.m151743i(classIdM155619m3, "topLevel(primitiveType.typeFqName)");
        return new ClassLiteralValue(classIdM155619m3, i3);
    }

    /* JADX INFO: renamed from: c */
    private final void m153157c(Class cls, KotlinJvmBinaryClass.MemberVisitor memberVisitor) throws InvocationTargetException {
        Constructor<?>[] constructorArr;
        int i3;
        Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
        Intrinsics.m151743i(declaredConstructors, "klass.declaredConstructors");
        int length = declaredConstructors.length;
        int i4 = 0;
        while (i4 < length) {
            Constructor<?> constructor = declaredConstructors[i4];
            Name name = SpecialNames.f178779j;
            SignatureSerializer signatureSerializer = SignatureSerializer.f177187a;
            Intrinsics.m151743i(constructor, "constructor");
            KotlinJvmBinaryClass.MethodAnnotationVisitor methodAnnotationVisitorMo154058a = memberVisitor.mo154058a(name, signatureSerializer.m153191a(constructor));
            if (methodAnnotationVisitorMo154058a == null) {
                constructorArr = declaredConstructors;
                i3 = length;
            } else {
                Annotation[] declaredAnnotations = constructor.getDeclaredAnnotations();
                Intrinsics.m151743i(declaredAnnotations, "constructor.declaredAnnotations");
                for (Annotation annotation : declaredAnnotations) {
                    Intrinsics.m151743i(annotation, "annotation");
                    m153160f(methodAnnotationVisitorMo154058a, annotation);
                }
                Annotation[][] parameterAnnotations = constructor.getParameterAnnotations();
                Intrinsics.m151743i(parameterAnnotations, "parameterAnnotations");
                if (!(parameterAnnotations.length == 0)) {
                    int length2 = constructor.getParameterTypes().length - parameterAnnotations.length;
                    int length3 = parameterAnnotations.length;
                    for (int i5 = 0; i5 < length3; i5++) {
                        Annotation[] annotations = parameterAnnotations[i5];
                        Intrinsics.m151743i(annotations, "annotations");
                        int length4 = annotations.length;
                        int i6 = 0;
                        while (i6 < length4) {
                            Annotation annotation2 = annotations[i6];
                            Class clsM151690b = JvmClassMappingKt.m151690b(JvmClassMappingKt.m151689a(annotation2));
                            Constructor<?>[] constructorArr2 = declaredConstructors;
                            int i7 = length;
                            ClassId classIdM153214a = ReflectClassUtilKt.m153214a(clsM151690b);
                            int i8 = length2;
                            Intrinsics.m151743i(annotation2, "annotation");
                            KotlinJvmBinaryClass.AnnotationArgumentVisitor annotationArgumentVisitorMo154060b = methodAnnotationVisitorMo154058a.mo154060b(i5 + length2, classIdM153214a, new ReflectAnnotationSource(annotation2));
                            if (annotationArgumentVisitorMo154060b != null) {
                                f177173a.m153162h(annotationArgumentVisitorMo154060b, annotation2, clsM151690b);
                            }
                            i6++;
                            declaredConstructors = constructorArr2;
                            length = i7;
                            length2 = i8;
                        }
                    }
                }
                constructorArr = declaredConstructors;
                i3 = length;
                methodAnnotationVisitorMo154058a.mo152346a();
            }
            i4++;
            declaredConstructors = constructorArr;
            length = i3;
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m153158d(Class cls, KotlinJvmBinaryClass.MemberVisitor memberVisitor) throws InvocationTargetException {
        Field[] declaredFields = cls.getDeclaredFields();
        Intrinsics.m151743i(declaredFields, "klass.declaredFields");
        for (Field field : declaredFields) {
            Name nameM155663g = Name.m155663g(field.getName());
            Intrinsics.m151743i(nameM155663g, "identifier(field.name)");
            SignatureSerializer signatureSerializer = SignatureSerializer.f177187a;
            Intrinsics.m151743i(field, "field");
            KotlinJvmBinaryClass.AnnotationVisitor annotationVisitorMo154059b = memberVisitor.mo154059b(nameM155663g, signatureSerializer.m153192b(field), null);
            if (annotationVisitorMo154059b != null) {
                Annotation[] declaredAnnotations = field.getDeclaredAnnotations();
                Intrinsics.m151743i(declaredAnnotations, "field.declaredAnnotations");
                for (Annotation annotation : declaredAnnotations) {
                    Intrinsics.m151743i(annotation, "annotation");
                    m153160f(annotationVisitorMo154059b, annotation);
                }
                annotationVisitorMo154059b.mo152346a();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m153159e(Class cls, KotlinJvmBinaryClass.MemberVisitor memberVisitor) throws InvocationTargetException {
        Method[] methodArr;
        Method[] declaredMethods = cls.getDeclaredMethods();
        Intrinsics.m151743i(declaredMethods, "klass.declaredMethods");
        int length = declaredMethods.length;
        int i3 = 0;
        while (i3 < length) {
            Method method = declaredMethods[i3];
            Name nameM155663g = Name.m155663g(method.getName());
            Intrinsics.m151743i(nameM155663g, "identifier(method.name)");
            SignatureSerializer signatureSerializer = SignatureSerializer.f177187a;
            Intrinsics.m151743i(method, "method");
            KotlinJvmBinaryClass.MethodAnnotationVisitor methodAnnotationVisitorMo154058a = memberVisitor.mo154058a(nameM155663g, signatureSerializer.m153193c(method));
            if (methodAnnotationVisitorMo154058a == null) {
                methodArr = declaredMethods;
            } else {
                Annotation[] declaredAnnotations = method.getDeclaredAnnotations();
                Intrinsics.m151743i(declaredAnnotations, "method.declaredAnnotations");
                for (Annotation annotation : declaredAnnotations) {
                    Intrinsics.m151743i(annotation, "annotation");
                    m153160f(methodAnnotationVisitorMo154058a, annotation);
                }
                Annotation[][] parameterAnnotations = method.getParameterAnnotations();
                Intrinsics.m151743i(parameterAnnotations, "method.parameterAnnotations");
                Annotation[][] annotationArr = parameterAnnotations;
                int length2 = annotationArr.length;
                for (int i4 = 0; i4 < length2; i4++) {
                    Annotation[] annotations = annotationArr[i4];
                    Intrinsics.m151743i(annotations, "annotations");
                    int length3 = annotations.length;
                    int i5 = 0;
                    while (i5 < length3) {
                        Annotation annotation2 = annotations[i5];
                        Class clsM151690b = JvmClassMappingKt.m151690b(JvmClassMappingKt.m151689a(annotation2));
                        ClassId classIdM153214a = ReflectClassUtilKt.m153214a(clsM151690b);
                        Method[] methodArr2 = declaredMethods;
                        Intrinsics.m151743i(annotation2, "annotation");
                        KotlinJvmBinaryClass.AnnotationArgumentVisitor annotationArgumentVisitorMo154060b = methodAnnotationVisitorMo154058a.mo154060b(i4, classIdM153214a, new ReflectAnnotationSource(annotation2));
                        if (annotationArgumentVisitorMo154060b != null) {
                            f177173a.m153162h(annotationArgumentVisitorMo154060b, annotation2, clsM151690b);
                        }
                        i5++;
                        declaredMethods = methodArr2;
                    }
                }
                methodArr = declaredMethods;
                methodAnnotationVisitorMo154058a.mo152346a();
            }
            i3++;
            declaredMethods = methodArr;
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m153160f(KotlinJvmBinaryClass.AnnotationVisitor annotationVisitor, Annotation annotation) throws InvocationTargetException {
        Class clsM151690b = JvmClassMappingKt.m151690b(JvmClassMappingKt.m151689a(annotation));
        KotlinJvmBinaryClass.AnnotationArgumentVisitor annotationArgumentVisitorMo152347c = annotationVisitor.mo152347c(ReflectClassUtilKt.m153214a(clsM151690b), new ReflectAnnotationSource(annotation));
        if (annotationArgumentVisitorMo152347c != null) {
            f177173a.m153162h(annotationArgumentVisitorMo152347c, annotation, clsM151690b);
        }
    }

    /* JADX INFO: renamed from: g */
    private final void m153161g(KotlinJvmBinaryClass.AnnotationArgumentVisitor annotationArgumentVisitor, Name name, Object obj) throws InvocationTargetException {
        Class<?> enclosingClass = obj.getClass();
        if (Intrinsics.m151739e(enclosingClass, Class.class)) {
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type java.lang.Class<*>");
            annotationArgumentVisitor.mo154100d(name, m153156a((Class) obj));
            return;
        }
        if (ReflectKotlinClassKt.f177180a.contains(enclosingClass)) {
            annotationArgumentVisitor.mo154101e(name, obj);
            return;
        }
        if (ReflectClassUtilKt.m153221h(enclosingClass)) {
            if (!enclosingClass.isEnum()) {
                enclosingClass = enclosingClass.getEnclosingClass();
            }
            Intrinsics.m151743i(enclosingClass, "if (clazz.isEnum) clazz else clazz.enclosingClass");
            ClassId classIdM153214a = ReflectClassUtilKt.m153214a(enclosingClass);
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.Enum<*>");
            Name nameM155663g = Name.m155663g(((Enum) obj).name());
            Intrinsics.m151743i(nameM155663g, "identifier((value as Enum<*>).name)");
            annotationArgumentVisitor.mo154098b(name, classIdM153214a, nameM155663g);
            return;
        }
        if (Annotation.class.isAssignableFrom(enclosingClass)) {
            Class<?>[] interfaces = enclosingClass.getInterfaces();
            Intrinsics.m151743i(interfaces, "clazz.interfaces");
            Class annotationClass = (Class) ArraysKt.m150975f1(interfaces);
            Intrinsics.m151743i(annotationClass, "annotationClass");
            KotlinJvmBinaryClass.AnnotationArgumentVisitor annotationArgumentVisitorMo154099c = annotationArgumentVisitor.mo154099c(name, ReflectClassUtilKt.m153214a(annotationClass));
            if (annotationArgumentVisitorMo154099c == null) {
                return;
            }
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.Annotation");
            m153162h(annotationArgumentVisitorMo154099c, (Annotation) obj, annotationClass);
            return;
        }
        if (!enclosingClass.isArray()) {
            throw new UnsupportedOperationException("Unsupported annotation argument value (" + enclosingClass + "): " + obj);
        }
        KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor annotationArrayArgumentVisitorMo154102f = annotationArgumentVisitor.mo154102f(name);
        if (annotationArrayArgumentVisitorMo154102f == null) {
            return;
        }
        Class<?> componentType = enclosingClass.getComponentType();
        int i3 = 0;
        if (componentType.isEnum()) {
            Intrinsics.m151743i(componentType, "componentType");
            ClassId classIdM153214a2 = ReflectClassUtilKt.m153214a(componentType);
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr = (Object[]) obj;
            int length = objArr.length;
            while (i3 < length) {
                Object obj2 = objArr[i3];
                Intrinsics.m151742h(obj2, "null cannot be cast to non-null type kotlin.Enum<*>");
                Name nameM155663g2 = Name.m155663g(((Enum) obj2).name());
                Intrinsics.m151743i(nameM155663g2, "identifier((element as Enum<*>).name)");
                annotationArrayArgumentVisitorMo154102f.mo154110d(classIdM153214a2, nameM155663g2);
                i3++;
            }
        } else if (Intrinsics.m151739e(componentType, Class.class)) {
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr2 = (Object[]) obj;
            int length2 = objArr2.length;
            while (i3 < length2) {
                Object obj3 = objArr2[i3];
                Intrinsics.m151742h(obj3, "null cannot be cast to non-null type java.lang.Class<*>");
                annotationArrayArgumentVisitorMo154102f.mo154111e(m153156a((Class) obj3));
                i3++;
            }
        } else if (Annotation.class.isAssignableFrom(componentType)) {
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr3 = (Object[]) obj;
            int length3 = objArr3.length;
            while (i3 < length3) {
                Object obj4 = objArr3[i3];
                Intrinsics.m151743i(componentType, "componentType");
                KotlinJvmBinaryClass.AnnotationArgumentVisitor annotationArgumentVisitorMo154109c = annotationArrayArgumentVisitorMo154102f.mo154109c(ReflectClassUtilKt.m153214a(componentType));
                if (annotationArgumentVisitorMo154109c != null) {
                    Intrinsics.m151742h(obj4, "null cannot be cast to non-null type kotlin.Annotation");
                    m153162h(annotationArgumentVisitorMo154109c, (Annotation) obj4, componentType);
                }
                i3++;
            }
        } else {
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr4 = (Object[]) obj;
            int length4 = objArr4.length;
            while (i3 < length4) {
                annotationArrayArgumentVisitorMo154102f.mo154108b(objArr4[i3]);
                i3++;
            }
        }
        annotationArrayArgumentVisitorMo154102f.mo154107a();
    }

    /* JADX INFO: renamed from: h */
    private final void m153162h(KotlinJvmBinaryClass.AnnotationArgumentVisitor annotationArgumentVisitor, Annotation annotation, Class cls) throws InvocationTargetException {
        Method[] declaredMethods = cls.getDeclaredMethods();
        Intrinsics.m151743i(declaredMethods, "annotationType.declaredMethods");
        for (Method method : declaredMethods) {
            try {
                Object objInvoke = method.invoke(annotation, null);
                Intrinsics.m151741g(objInvoke);
                Name nameM155663g = Name.m155663g(method.getName());
                Intrinsics.m151743i(nameM155663g, "identifier(method.name)");
                m153161g(annotationArgumentVisitor, nameM155663g, objInvoke);
            } catch (IllegalAccessException unused) {
            }
        }
        annotationArgumentVisitor.mo154105a();
    }

    /* JADX INFO: renamed from: b */
    public final void m153163b(Class klass, KotlinJvmBinaryClass.AnnotationVisitor visitor) throws InvocationTargetException {
        Intrinsics.m151744j(klass, "klass");
        Intrinsics.m151744j(visitor, "visitor");
        Annotation[] declaredAnnotations = klass.getDeclaredAnnotations();
        Intrinsics.m151743i(declaredAnnotations, "klass.declaredAnnotations");
        for (Annotation annotation : declaredAnnotations) {
            Intrinsics.m151743i(annotation, "annotation");
            m153160f(visitor, annotation);
        }
        visitor.mo152346a();
    }

    /* JADX INFO: renamed from: i */
    public final void m153164i(Class klass, KotlinJvmBinaryClass.MemberVisitor memberVisitor) throws InvocationTargetException {
        Intrinsics.m151744j(klass, "klass");
        Intrinsics.m151744j(memberVisitor, "memberVisitor");
        m153159e(klass, memberVisitor);
        m153157c(klass, memberVisitor);
        m153158d(klass, memberVisitor);
    }
}
