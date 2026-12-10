package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class AnnotatedCreatorCollector extends CollectorBase {

    /* JADX INFO: renamed from: d */
    private final TypeResolutionContext f70835d;

    /* JADX INFO: renamed from: e */
    private final boolean f70836e;

    /* JADX INFO: renamed from: f */
    private AnnotatedConstructor f70837f;

    AnnotatedCreatorCollector(AnnotationIntrospector annotationIntrospector, TypeResolutionContext typeResolutionContext, boolean z2) {
        super(annotationIntrospector);
        this.f70835d = typeResolutionContext;
        this.f70836e = z2;
    }

    /* JADX INFO: renamed from: i */
    private List m64461i(JavaType javaType, Class cls) {
        ClassUtil.Ctor ctor;
        ArrayList arrayList;
        int i3;
        List listEmptyList;
        if (javaType.m63103H()) {
            ctor = null;
            arrayList = null;
        } else {
            ctor = null;
            arrayList = null;
            for (ClassUtil.Ctor ctor2 : ClassUtil.m65482A(javaType.m63133s())) {
                if (m64468t(ctor2.m65549a())) {
                    if (ctor2.m65552d() == 0) {
                        ctor = ctor2;
                    } else {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(ctor2);
                    }
                }
            }
        }
        if (arrayList == null) {
            listEmptyList = Collections.emptyList();
            if (ctor == null) {
                return listEmptyList;
            }
            i3 = 0;
        } else {
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(size);
            for (int i4 = 0; i4 < size; i4++) {
                arrayList2.add(null);
            }
            i3 = size;
            listEmptyList = arrayList2;
        }
        if (cls != null) {
            MemberKey[] memberKeyArr = null;
            for (ClassUtil.Ctor ctor3 : ClassUtil.m65482A(cls)) {
                if (ctor3.m65552d() == 0) {
                    if (ctor != null) {
                        this.f70837f = m64470q(ctor, ctor3);
                        ctor = null;
                    }
                } else if (arrayList != null) {
                    if (memberKeyArr == null) {
                        memberKeyArr = new MemberKey[i3];
                        for (int i5 = 0; i5 < i3; i5++) {
                            memberKeyArr[i5] = new MemberKey(((ClassUtil.Ctor) arrayList.get(i5)).m65549a());
                        }
                    }
                    MemberKey memberKey = new MemberKey(ctor3.m65549a());
                    for (int i6 = 0; i6 < i3; i6++) {
                        if (memberKey.equals(memberKeyArr[i6])) {
                            listEmptyList.set(i6, m64472s((ClassUtil.Ctor) arrayList.get(i6), ctor3));
                            break;
                        }
                    }
                }
            }
        }
        if (ctor != null) {
            this.f70837f = m64470q(ctor, null);
        }
        for (int i7 = 0; i7 < i3; i7++) {
            if (((AnnotatedConstructor) listEmptyList.get(i7)) == null) {
                listEmptyList.set(i7, m64472s((ClassUtil.Ctor) arrayList.get(i7), null));
            }
        }
        return listEmptyList;
    }

    /* JADX INFO: renamed from: j */
    private List m64462j(TypeFactory typeFactory, JavaType javaType, Class cls) {
        ArrayList arrayList = null;
        for (Method method : ClassUtil.m65548z(javaType.m63133s())) {
            if (m64463k(method)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(method);
            }
        }
        if (arrayList == null) {
            return Collections.emptyList();
        }
        TypeResolutionContext typeResolutionContext = this.f70835d;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            arrayList2.add(null);
        }
        if (cls != null) {
            MemberKey[] memberKeyArr = null;
            for (Method method2 : cls.getDeclaredMethods()) {
                if (m64463k(method2)) {
                    if (memberKeyArr == null) {
                        memberKeyArr = new MemberKey[size];
                        for (int i4 = 0; i4 < size; i4++) {
                            memberKeyArr[i4] = new MemberKey((Method) arrayList.get(i4));
                        }
                    }
                    MemberKey memberKey = new MemberKey(method2);
                    for (int i5 = 0; i5 < size; i5++) {
                        if (memberKey.equals(memberKeyArr[i5])) {
                            arrayList2.set(i5, m64471r((Method) arrayList.get(i5), typeResolutionContext, method2));
                            break;
                        }
                    }
                }
            }
        }
        for (int i6 = 0; i6 < size; i6++) {
            if (((AnnotatedMethod) arrayList2.get(i6)) == null) {
                Method method3 = (Method) arrayList.get(i6);
                arrayList2.set(i6, m64471r(method3, MethodGenericTypeResolver.m64613e(method3, javaType, typeFactory, typeResolutionContext), null));
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: k */
    private static boolean m64463k(Method method) {
        return Modifier.isStatic(method.getModifiers()) && !method.isSynthetic();
    }

    /* JADX INFO: renamed from: m */
    private AnnotationMap m64464m(ClassUtil.Ctor ctor, ClassUtil.Ctor ctor2) {
        if (!this.f70836e) {
            return CollectorBase.m64576a();
        }
        AnnotationCollector annotationCollectorM64580e = m64580e(ctor.m65550b());
        if (ctor2 != null) {
            annotationCollectorM64580e = m64579d(annotationCollectorM64580e, ctor2.m65550b());
        }
        return annotationCollectorM64580e.mo64508b();
    }

    /* JADX INFO: renamed from: n */
    private final AnnotationMap m64465n(AnnotatedElement annotatedElement, AnnotatedElement annotatedElement2) {
        AnnotationCollector annotationCollectorM64580e = m64580e(annotatedElement.getDeclaredAnnotations());
        if (annotatedElement2 != null) {
            annotationCollectorM64580e = m64579d(annotationCollectorM64580e, annotatedElement2.getDeclaredAnnotations());
        }
        return annotationCollectorM64580e.mo64508b();
    }

    /* JADX INFO: renamed from: o */
    private AnnotationMap[] m64466o(Annotation[][] annotationArr, Annotation[][] annotationArr2) {
        if (!this.f70836e) {
            return CollectorBase.f70892b;
        }
        int length = annotationArr.length;
        AnnotationMap[] annotationMapArr = new AnnotationMap[length];
        for (int i3 = 0; i3 < length; i3++) {
            AnnotationCollector annotationCollectorM64579d = m64579d(AnnotationCollector.m64506e(), annotationArr[i3]);
            if (annotationArr2 != null) {
                annotationCollectorM64579d = m64579d(annotationCollectorM64579d, annotationArr2[i3]);
            }
            annotationMapArr[i3] = annotationCollectorM64579d.mo64508b();
        }
        return annotationMapArr;
    }

    /* JADX INFO: renamed from: p */
    public static AnnotatedClass.Creators m64467p(AnnotationIntrospector annotationIntrospector, TypeFactory typeFactory, TypeResolutionContext typeResolutionContext, JavaType javaType, Class cls, boolean z2) {
        return new AnnotatedCreatorCollector(annotationIntrospector, typeResolutionContext, z2 | (cls != null)).m64469l(typeFactory, javaType, cls);
    }

    /* JADX INFO: renamed from: t */
    private static boolean m64468t(Constructor constructor) {
        return !constructor.isSynthetic();
    }

    /* JADX INFO: renamed from: l */
    AnnotatedClass.Creators m64469l(TypeFactory typeFactory, JavaType javaType, Class cls) {
        List listM64461i = m64461i(javaType, cls);
        List listM64462j = m64462j(typeFactory, javaType, cls);
        if (this.f70836e) {
            AnnotatedConstructor annotatedConstructor = this.f70837f;
            if (annotatedConstructor != null && this.f70894a.mo62917r0(annotatedConstructor)) {
                this.f70837f = null;
            }
            int size = listM64461i.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                if (this.f70894a.mo62917r0((AnnotatedMember) listM64461i.get(size))) {
                    listM64461i.remove(size);
                }
            }
            int size2 = listM64462j.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    break;
                }
                if (this.f70894a.mo62917r0((AnnotatedMember) listM64462j.get(size2))) {
                    listM64462j.remove(size2);
                }
            }
        }
        return new AnnotatedClass.Creators(this.f70837f, listM64461i, listM64462j);
    }

    /* JADX INFO: renamed from: q */
    protected AnnotatedConstructor m64470q(ClassUtil.Ctor ctor, ClassUtil.Ctor ctor2) {
        return new AnnotatedConstructor(this.f70835d, ctor.m65549a(), m64464m(ctor, ctor2), CollectorBase.f70892b);
    }

    /* JADX INFO: renamed from: r */
    protected AnnotatedMethod m64471r(Method method, TypeResolutionContext typeResolutionContext, Method method2) {
        int length = method.getParameterTypes().length;
        if (this.f70894a == null) {
            return new AnnotatedMethod(typeResolutionContext, method, CollectorBase.m64576a(), CollectorBase.m64577b(length));
        }
        if (length == 0) {
            return new AnnotatedMethod(typeResolutionContext, method, m64465n(method, method2), CollectorBase.f70892b);
        }
        return new AnnotatedMethod(typeResolutionContext, method, m64465n(method, method2), m64466o(method.getParameterAnnotations(), method2 == null ? null : method2.getParameterAnnotations()));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0075  */
    /* JADX INFO: renamed from: s */
    protected AnnotatedConstructor m64472s(ClassUtil.Ctor ctor, ClassUtil.Ctor ctor2) {
        Annotation[][] annotationArr;
        int iM65552d = ctor.m65552d();
        if (this.f70894a == null) {
            return new AnnotatedConstructor(this.f70835d, ctor.m65549a(), CollectorBase.m64576a(), CollectorBase.m64577b(iM65552d));
        }
        if (iM65552d == 0) {
            return new AnnotatedConstructor(this.f70835d, ctor.m65549a(), m64464m(ctor, ctor2), CollectorBase.f70892b);
        }
        Annotation[][] annotationArrM65553e = ctor.m65553e();
        annotationMapArrM64466o = null;
        AnnotationMap[] annotationMapArrM64466o = null;
        if (iM65552d != annotationArrM65553e.length) {
            Class clsM65551c = ctor.m65551c();
            if (ClassUtil.m65493L(clsM65551c) && iM65552d == annotationArrM65553e.length + 2) {
                annotationArr = new Annotation[annotationArrM65553e.length + 2][];
                System.arraycopy(annotationArrM65553e, 0, annotationArr, 2, annotationArrM65553e.length);
                annotationMapArrM64466o = m64466o(annotationArr, null);
            } else {
                if (clsM65551c.isMemberClass() && iM65552d == annotationArrM65553e.length + 1) {
                    annotationArr = new Annotation[annotationArrM65553e.length + 1][];
                    System.arraycopy(annotationArrM65553e, 0, annotationArr, 1, annotationArrM65553e.length);
                    annotationArr[0] = CollectorBase.f70893c;
                    annotationMapArrM64466o = m64466o(annotationArr, null);
                }
                if (annotationMapArrM64466o == null) {
                    throw new IllegalStateException(String.format("Internal error: constructor for %s has mismatch: %d parameters; %d sets of annotations", ctor.m65551c().getName(), Integer.valueOf(iM65552d), Integer.valueOf(annotationArrM65553e.length)));
                }
            }
            annotationArrM65553e = annotationArr;
            if (annotationMapArrM64466o == null) {
                throw new IllegalStateException(String.format("Internal error: constructor for %s has mismatch: %d parameters; %d sets of annotations", ctor.m65551c().getName(), Integer.valueOf(iM65552d), Integer.valueOf(annotationArrM65553e.length)));
            }
        } else {
            annotationMapArrM64466o = m64466o(annotationArrM65553e, ctor2 != null ? ctor2.m65553e() : null);
        }
        return new AnnotatedConstructor(this.f70835d, ctor.m65549a(), m64464m(ctor, ctor2), annotationMapArrM64466o);
    }
}
