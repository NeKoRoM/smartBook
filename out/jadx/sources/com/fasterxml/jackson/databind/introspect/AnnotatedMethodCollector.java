package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class AnnotatedMethodCollector extends CollectorBase {

    /* JADX INFO: renamed from: d */
    private final ClassIntrospector.MixInResolver f70849d;

    /* JADX INFO: renamed from: e */
    private final boolean f70850e;

    /* JADX INFO: loaded from: classes8.dex */
    private static final class MethodBuilder {

        /* JADX INFO: renamed from: a */
        public TypeResolutionContext f70851a;

        /* JADX INFO: renamed from: b */
        public Method f70852b;

        /* JADX INFO: renamed from: c */
        public AnnotationCollector f70853c;

        public MethodBuilder(TypeResolutionContext typeResolutionContext, Method method, AnnotationCollector annotationCollector) {
            this.f70851a = typeResolutionContext;
            this.f70852b = method;
            this.f70853c = annotationCollector;
        }

        /* JADX INFO: renamed from: a */
        public AnnotatedMethod m64497a() {
            Method method = this.f70852b;
            if (method == null) {
                return null;
            }
            return new AnnotatedMethod(this.f70851a, method, this.f70853c.mo64508b(), null);
        }
    }

    AnnotatedMethodCollector(AnnotationIntrospector annotationIntrospector, ClassIntrospector.MixInResolver mixInResolver, boolean z2) {
        super(annotationIntrospector);
        this.f70849d = annotationIntrospector == null ? null : mixInResolver;
        this.f70850e = z2;
    }

    /* JADX INFO: renamed from: i */
    private void m64492i(TypeResolutionContext typeResolutionContext, Class cls, Map map, Class cls2) {
        if (cls2 != null) {
            m64495j(typeResolutionContext, cls, map, cls2);
        }
        if (cls == null) {
            return;
        }
        for (Method method : ClassUtil.m65548z(cls)) {
            if (m64493k(method)) {
                MemberKey memberKey = new MemberKey(method);
                MethodBuilder methodBuilder = (MethodBuilder) map.get(memberKey);
                if (methodBuilder == null) {
                    map.put(memberKey, new MethodBuilder(typeResolutionContext, method, this.f70894a == null ? AnnotationCollector.m64506e() : m64580e(method.getDeclaredAnnotations())));
                } else {
                    if (this.f70850e) {
                        methodBuilder.f70853c = m64581f(methodBuilder.f70853c, method.getDeclaredAnnotations());
                    }
                    Method method2 = methodBuilder.f70852b;
                    if (method2 == null) {
                        methodBuilder.f70852b = method;
                    } else if (Modifier.isAbstract(method2.getModifiers()) && !Modifier.isAbstract(method.getModifiers())) {
                        methodBuilder.f70852b = method;
                        methodBuilder.f70851a = typeResolutionContext;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: k */
    private static boolean m64493k(Method method) {
        return (Modifier.isStatic(method.getModifiers()) || method.isSynthetic() || method.isBridge() || method.getParameterTypes().length > 2) ? false : true;
    }

    /* JADX INFO: renamed from: m */
    public static AnnotatedMethodMap m64494m(AnnotationIntrospector annotationIntrospector, TypeResolutionContext typeResolutionContext, ClassIntrospector.MixInResolver mixInResolver, TypeFactory typeFactory, JavaType javaType, List list, Class cls, boolean z2) {
        return new AnnotatedMethodCollector(annotationIntrospector, mixInResolver, z2).m64496l(typeFactory, typeResolutionContext, javaType, list, cls);
    }

    /* JADX INFO: renamed from: j */
    protected void m64495j(TypeResolutionContext typeResolutionContext, Class cls, Map map, Class cls2) {
        if (this.f70894a == null) {
            return;
        }
        Iterator it = ClassUtil.m65545w(cls2, cls, true).iterator();
        while (it.hasNext()) {
            for (Method method : ((Class) it.next()).getDeclaredMethods()) {
                if (m64493k(method)) {
                    MemberKey memberKey = new MemberKey(method);
                    MethodBuilder methodBuilder = (MethodBuilder) map.get(memberKey);
                    Annotation[] declaredAnnotations = method.getDeclaredAnnotations();
                    if (methodBuilder == null) {
                        map.put(memberKey, new MethodBuilder(typeResolutionContext, null, m64580e(declaredAnnotations)));
                    } else {
                        methodBuilder.f70853c = m64581f(methodBuilder.f70853c, declaredAnnotations);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    AnnotatedMethodMap m64496l(TypeFactory typeFactory, TypeResolutionContext typeResolutionContext, JavaType javaType, List list, Class cls) {
        Class clsMo63541a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        m64492i(typeResolutionContext, javaType.m63133s(), linkedHashMap, cls);
        Iterator it = list.iterator();
        while (true) {
            Class clsMo63541a2 = null;
            if (!it.hasNext()) {
                break;
            }
            JavaType javaType2 = (JavaType) it.next();
            ClassIntrospector.MixInResolver mixInResolver = this.f70849d;
            if (mixInResolver != null) {
                clsMo63541a2 = mixInResolver.mo63541a(javaType2.m63133s());
            }
            m64492i(new TypeResolutionContext.Basic(typeFactory, javaType2.mo63126k()), javaType2.m63133s(), linkedHashMap, clsMo63541a2);
        }
        ClassIntrospector.MixInResolver mixInResolver2 = this.f70849d;
        if (mixInResolver2 != null && (clsMo63541a = mixInResolver2.mo63541a(Object.class)) != null) {
            m64495j(typeResolutionContext, javaType.m63133s(), linkedHashMap, clsMo63541a);
            if (this.f70894a != null && !linkedHashMap.isEmpty()) {
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    MemberKey memberKey = (MemberKey) entry.getKey();
                    if ("hashCode".equals(memberKey.m64608b()) && memberKey.m64607a() == 0) {
                        try {
                            Method declaredMethod = Object.class.getDeclaredMethod(memberKey.m64608b(), null);
                            if (declaredMethod != null) {
                                MethodBuilder methodBuilder = (MethodBuilder) entry.getValue();
                                methodBuilder.f70853c = m64581f(methodBuilder.f70853c, declaredMethod.getDeclaredAnnotations());
                                methodBuilder.f70852b = declaredMethod;
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        }
        if (linkedHashMap.isEmpty()) {
            return new AnnotatedMethodMap();
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap.size());
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            AnnotatedMethod annotatedMethodM64497a = ((MethodBuilder) entry2.getValue()).m64497a();
            if (annotatedMethodM64497a != null) {
                linkedHashMap2.put(entry2.getKey(), annotatedMethodM64497a);
            }
        }
        return new AnnotatedMethodMap(linkedHashMap2);
    }
}
