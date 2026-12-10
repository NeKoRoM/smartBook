package com.fasterxml.jackson.module.kotlin;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.introspect.AnnotatedConstructor;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KAnnotatedElement;
import kotlin.reflect.KClass;
import kotlin.reflect.KFunction;
import kotlin.reflect.KParameter;
import kotlin.reflect.full.KClasses;
import kotlin.reflect.jvm.ReflectJvmMapping;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a%\u0010\b\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\b\u0010\t\u001a5\u0010\u000b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\n*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\n2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a#\u0010\u000f\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\r2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"Lcom/fasterxml/jackson/databind/introspect/AnnotatedConstructor;", "", "f", "(Lcom/fasterxml/jackson/databind/introspect/AnnotatedConstructor;)Z", "Lkotlin/reflect/KFunction;", "", "", "propertyNames", "g", "(Lkotlin/reflect/KFunction;Ljava/util/Set;)Z", "", "e", "(Ljava/util/Collection;Ljava/util/Set;)Ljava/util/Collection;", "Lkotlin/reflect/KClass;", "kConstructor", "h", "(Lkotlin/reflect/KClass;Lkotlin/reflect/KFunction;)Z", "jackson-module-kotlin"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class KotlinNamesAnnotationIntrospectorKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final Collection m65767e(Collection collection, Set set) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            if (!m65769g((KFunction) obj, set)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final boolean m65768f(AnnotatedConstructor annotatedConstructor) {
        if (annotatedConstructor.mo64458w() > 0) {
            Class declaringClass = annotatedConstructor.mo64450k();
            Intrinsics.m151743i(declaringClass, "declaringClass");
            if (KotlinModuleKt.m65757a(declaringClass) && !annotatedConstructor.mo64450k().isEnum()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final boolean m65769g(KFunction kFunction, Set set) {
        Object next;
        if (kFunction.getParameters().size() != 1 || CollectionsKt.m151126j0(set, ((KParameter) kFunction.getParameters().get(0)).getName()) || !Intrinsics.m151739e(ReflectJvmMapping.m151995f(((KParameter) kFunction.getParameters().get(0)).getType()), String.class)) {
            return false;
        }
        Iterator it = ((KAnnotatedElement) kFunction.getParameters().get(0)).getAnnotations().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((Annotation) next) instanceof JsonProperty));
        return ((JsonProperty) next) == null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final boolean m65770h(KClass kClass, KFunction kFunction) {
        KFunction kFunctionM151973i = KClasses.m151973i(kClass);
        if (Intrinsics.m151739e(kFunctionM151973i, kFunction)) {
            return true;
        }
        return kFunctionM151973i == null && kClass.mo151715g().size() == 1;
    }
}
