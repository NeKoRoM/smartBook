package com.fasterxml.jackson.module.kotlin;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.Module;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.introspect.Annotated;
import com.fasterxml.jackson.databind.introspect.AnnotatedField;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.introspect.AnnotatedParameter;
import com.fasterxml.jackson.databind.introspect.NopAnnotationIntrospector;
import com.fasterxml.jackson.databind.jsontype.NamedType;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KFunction;
import kotlin.reflect.KMutableProperty1;
import kotlin.reflect.KParameter;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;
import kotlin.reflect.KType;
import kotlin.reflect.full.KClasses;
import kotlin.reflect.full.KClassifiers;
import kotlin.reflect.jvm.ReflectJvmMapping;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000 :2\u00020\u0001:\u0001MB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u0004\u0018\u00010\u0006*\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0006*\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0014\u001a\u0004\u0018\u00010\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0006*\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001a\u001a\u00020\u0006*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u0004\u0018\u00010\u0006*\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u001f\u001a\u0004\u0018\u00010\u0006*\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ\u0015\u0010 \u001a\u0004\u0018\u00010\u0006*\u00020\u0016H\u0002¢\u0006\u0004\b \u0010\u0018J\u0017\u0010\"\u001a\u00020\u0006*\u0006\u0012\u0002\b\u00030!H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u0006*\u0006\u0012\u0002\b\u00030!H\u0002¢\u0006\u0004\b$\u0010#J\u0015\u0010&\u001a\u0004\u0018\u00010\u0006*\u00020%H\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020\u0006*\u0006\u0012\u0002\b\u00030!2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\u00020\u0006*\u0006\u0012\u0002\b\u00030!2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b,\u0010+J\u001f\u0010-\u001a\u00020\u0006*\u0006\u0012\u0002\b\u00030!2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b-\u0010+J\u0013\u0010/\u001a\u00020\u0006*\u00020.H\u0002¢\u0006\u0004\b/\u00100J\u0019\u00103\u001a\u0004\u0018\u00010\u00062\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J%\u0010:\u001a\u0004\u0018\u0001092\n\u00106\u001a\u0006\u0012\u0002\b\u0003052\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b:\u0010;J\u001d\u0010>\u001a\b\u0012\u0002\b\u0003\u0018\u00010=2\u0006\u0010<\u001a\u000207H\u0016¢\u0006\u0004\b>\u0010?J\u001d\u0010@\u001a\b\u0012\u0002\b\u0003\u0018\u00010=2\u0006\u0010<\u001a\u000207H\u0016¢\u0006\u0004\b@\u0010?J\u001f\u0010C\u001a\n\u0012\u0004\u0012\u00020B\u0018\u00010A2\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\bC\u0010DR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010JR\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010J¨\u0006N"}, m150671d2 = {"Lcom/fasterxml/jackson/module/kotlin/KotlinAnnotationIntrospector;", "Lcom/fasterxml/jackson/databind/introspect/NopAnnotationIntrospector;", "Lcom/fasterxml/jackson/databind/Module$SetupContext;", "context", "Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;", "cache", "", "nullToEmptyCollection", "nullToEmptyMap", "nullIsSameAsDefault", "<init>", "(Lcom/fasterxml/jackson/databind/Module$SetupContext;Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;ZZZ)V", "Lcom/fasterxml/jackson/databind/introspect/AnnotatedField;", "J0", "(Lcom/fasterxml/jackson/databind/introspect/AnnotatedField;)Ljava/lang/Boolean;", "Ljava/lang/reflect/AccessibleObject;", "R0", "(Ljava/lang/reflect/AccessibleObject;)Ljava/lang/Boolean;", "byAnnotation", "byNullability", "V0", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)Ljava/lang/Boolean;", "Ljava/lang/reflect/Method;", "S0", "(Ljava/lang/reflect/Method;)Ljava/lang/Boolean;", "Lkotlin/reflect/KProperty1;", "T0", "(Lkotlin/reflect/KProperty1;)Z", "Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;", "K0", "(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;)Ljava/lang/Boolean;", "I0", "H0", "Lkotlin/reflect/KFunction;", "N0", "(Lkotlin/reflect/KFunction;)Z", "U0", "Lcom/fasterxml/jackson/databind/introspect/AnnotatedParameter;", "L0", "(Lcom/fasterxml/jackson/databind/introspect/AnnotatedParameter;)Ljava/lang/Boolean;", "", "index", "M0", "(Lkotlin/reflect/KFunction;I)Z", "O0", "P0", "Lkotlin/reflect/KType;", "Q0", "(Lkotlin/reflect/KType;)Z", "Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;", "m", "s0", "(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;)Ljava/lang/Boolean;", "Lcom/fasterxml/jackson/databind/cfg/MapperConfig;", "config", "Lcom/fasterxml/jackson/databind/introspect/Annotated;", "a", "Lcom/fasterxml/jackson/annotation/JsonCreator$Mode;", "i", "(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/Annotated;)Lcom/fasterxml/jackson/annotation/JsonCreator$Mode;", "am", "Lcom/fasterxml/jackson/databind/ser/std/StdSerializer;", "G0", "(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Lcom/fasterxml/jackson/databind/ser/std/StdSerializer;", "F0", "", "Lcom/fasterxml/jackson/databind/jsontype/NamedType;", "c0", "(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Ljava/util/List;", "c", "Lcom/fasterxml/jackson/databind/Module$SetupContext;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;", "f", "Z", "g", "h", "Companion", "jackson-module-kotlin"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class KotlinAnnotationIntrospector extends NopAnnotationIntrospector {

    /* JADX INFO: renamed from: j */
    private static final KType f71639j = KClassifiers.m151985c(Reflection.m151767b(Unit.class), null, false, null, 7, null);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Module.SetupContext context;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ReflectionCache cache;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final boolean nullToEmptyCollection;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final boolean nullToEmptyMap;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final boolean nullIsSameAsDefault;

    public KotlinAnnotationIntrospector(Module.SetupContext context, ReflectionCache cache, boolean z2, boolean z3, boolean z4) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(cache, "cache");
        this.context = context;
        this.cache = cache;
        this.nullToEmptyCollection = z2;
        this.nullToEmptyMap = z3;
        this.nullIsSameAsDefault = z4;
    }

    /* JADX INFO: renamed from: H0 */
    private final Boolean m65729H0(Method method) {
        KFunction kFunctionM151998i = ReflectJvmMapping.m151998i(method);
        if (kFunctionM151998i == null) {
            return null;
        }
        Boolean boolM65740S0 = m65740S0(method);
        if (m65735N0(kFunctionM151998i)) {
            return m65743V0(boolM65740S0, Boolean.valueOf(m65738Q0(kFunctionM151998i.getReturnType())));
        }
        if (m65742U0(kFunctionM151998i)) {
            return m65743V0(boolM65740S0, Boolean.valueOf(m65736O0(kFunctionM151998i, 0)));
        }
        return null;
    }

    /* JADX INFO: renamed from: I0 */
    private final Boolean m65730I0(AnnotatedMethod annotatedMethod) {
        KProperty1 kProperty1;
        KMutableProperty1 kMutableProperty1;
        Class<?> declaringClass = annotatedMethod.mo64451n().getDeclaringClass();
        Intrinsics.m151743i(declaringClass, "member.declaringClass");
        Iterator it = KClasses.m151970f(JvmClassMappingKt.m151693e(declaringClass)).iterator();
        do {
            if (!it.hasNext()) {
                return null;
            }
            kProperty1 = (KProperty1) it.next();
            if (Intrinsics.m151739e(ReflectJvmMapping.m151992c(kProperty1), annotatedMethod.mo64451n())) {
                break;
            }
            kMutableProperty1 = kProperty1 instanceof KMutableProperty1 ? (KMutableProperty1) kProperty1 : null;
        } while (!Intrinsics.m151739e(kMutableProperty1 != null ? ReflectJvmMapping.m151994e(kMutableProperty1) : null, annotatedMethod.mo64451n()));
        Method methodMo64451n = annotatedMethod.mo64451n();
        Intrinsics.m151743i(methodMo64451n, "this.member");
        return m65743V0(m65740S0(methodMo64451n), Boolean.valueOf(m65741T0(kProperty1)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J0 */
    public final Boolean m65731J0(AnnotatedField annotatedField) {
        KType returnType;
        Member memberMo64451n = annotatedField.mo64451n();
        if (memberMo64451n == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.Field");
        }
        Boolean boolM65739R0 = m65739R0((Field) memberMo64451n);
        Member memberMo64451n2 = annotatedField.mo64451n();
        if (memberMo64451n2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.Field");
        }
        KProperty kPropertyM151999j = ReflectJvmMapping.m151999j((Field) memberMo64451n2);
        Boolean boolValueOf = null;
        if (kPropertyM151999j != null && (returnType = kPropertyM151999j.getReturnType()) != null) {
            boolValueOf = Boolean.valueOf(m65738Q0(returnType));
        }
        return m65743V0(boolM65739R0, boolValueOf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K0 */
    public final Boolean m65732K0(AnnotatedMethod annotatedMethod) {
        Boolean boolM65730I0 = m65730I0(annotatedMethod);
        if (boolM65730I0 != null) {
            return boolM65730I0;
        }
        Method methodMo64451n = annotatedMethod.mo64451n();
        Intrinsics.m151743i(methodMo64451n, "this.member");
        return m65729H0(methodMo64451n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L0 */
    public final Boolean m65733L0(AnnotatedParameter annotatedParameter) {
        Member member = annotatedParameter.mo64451n();
        JsonProperty jsonProperty = (JsonProperty) annotatedParameter.mo64413c(JsonProperty.class);
        Boolean boolValueOf = null;
        Boolean boolValueOf2 = jsonProperty == null ? null : Boolean.valueOf(jsonProperty.required());
        if (member instanceof Constructor) {
            Intrinsics.m151743i(member, "member");
            KFunction kFunctionM151997h = ReflectJvmMapping.m151997h((Constructor) member);
            if (kFunctionM151997h != null) {
                boolValueOf = Boolean.valueOf(m65734M0(kFunctionM151997h, annotatedParameter.m64499r()));
            }
        } else if (member instanceof Method) {
            Intrinsics.m151743i(member, "member");
            KFunction kFunctionM151998i = ReflectJvmMapping.m151998i((Method) member);
            if (kFunctionM151998i != null) {
                boolValueOf = Boolean.valueOf(m65736O0(kFunctionM151998i, annotatedParameter.m64499r()));
            }
        }
        return m65743V0(boolValueOf2, boolValueOf);
    }

    /* JADX INFO: renamed from: M0 */
    private final boolean m65734M0(KFunction kFunction, int i3) {
        return m65737P0(kFunction, i3);
    }

    /* JADX INFO: renamed from: N0 */
    private final boolean m65735N0(KFunction kFunction) {
        return kFunction.getParameters().size() == 1;
    }

    /* JADX INFO: renamed from: O0 */
    private final boolean m65736O0(KFunction kFunction, int i3) {
        return m65737P0(kFunction, i3 + 1);
    }

    /* JADX INFO: renamed from: P0 */
    private final boolean m65737P0(KFunction kFunction, int i3) {
        KParameter kParameter = (KParameter) kFunction.getParameters().get(i3);
        KType type = kParameter.getType();
        Type typeM151995f = ReflectJvmMapping.m151995f(type);
        boolean zIsPrimitive = typeM151995f instanceof Class ? ((Class) typeM151995f).isPrimitive() : false;
        if (type.mo151826p() || kParameter.mo151935m()) {
            return false;
        }
        return !zIsPrimitive || this.context.mo63209k(DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES);
    }

    /* JADX INFO: renamed from: Q0 */
    private final boolean m65738Q0(KType kType) {
        return !kType.mo151826p();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0026  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: R0 */
    private final Boolean m65739R0(AccessibleObject accessibleObject) {
        Annotation[] annotations = accessibleObject.getAnnotations();
        if (annotations == null) {
            return null;
        }
        for (Annotation annotation : annotations) {
            if (Intrinsics.m151739e(JvmClassMappingKt.m151689a(annotation), Reflection.m151767b(JsonProperty.class))) {
                if (annotation == null) {
                    return null;
                }
                return Boolean.valueOf(((JsonProperty) annotation).required());
            }
        }
        annotation = null;
        if (annotation == null) {
            return null;
        }
        return Boolean.valueOf(((JsonProperty) annotation).required());
    }

    /* JADX INFO: renamed from: S0 */
    private final Boolean m65740S0(Method method) {
        Annotation annotation;
        Annotation[] annotations = method.getAnnotations();
        Intrinsics.m151743i(annotations, "this.annotations");
        int length = annotations.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                annotation = null;
                break;
            }
            annotation = annotations[i3];
            if (Intrinsics.m151739e(JvmClassMappingKt.m151690b(JvmClassMappingKt.m151689a(annotation)), JsonProperty.class)) {
                break;
            }
            i3++;
        }
        JsonProperty jsonProperty = annotation instanceof JsonProperty ? (JsonProperty) annotation : null;
        if (jsonProperty == null) {
            return null;
        }
        return Boolean.valueOf(jsonProperty.required());
    }

    /* JADX INFO: renamed from: T0 */
    private final boolean m65741T0(KProperty1 kProperty1) {
        return m65738Q0(kProperty1.getReturnType());
    }

    /* JADX INFO: renamed from: U0 */
    private final boolean m65742U0(KFunction kFunction) {
        return kFunction.getParameters().size() == 2 && Intrinsics.m151739e(kFunction.getReturnType(), f71639j);
    }

    /* JADX INFO: renamed from: V0 */
    private final Boolean m65743V0(Boolean byAnnotation, Boolean byNullability) {
        if (byAnnotation == null || byNullability == null) {
            return byNullability != null ? byNullability : byAnnotation;
        }
        return Boolean.valueOf(byAnnotation.booleanValue() || byNullability.booleanValue());
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: F0, reason: merged with bridge method [inline-methods] */
    public StdSerializer mo62861C(Annotated am) {
        Intrinsics.m151744j(am, "am");
        return mo62886a0(am);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public StdSerializer mo62886a0(Annotated am) {
        Collection collectionM151972h;
        Object next;
        KProperty1 kProperty1;
        KType returnType;
        Class clsM151690b;
        Intrinsics.m151744j(am, "am");
        if (!(am instanceof AnnotatedMethod) || !KotlinVersion.CURRENT.isAtLeast(1, 5)) {
            return null;
        }
        Method methodMo64451n = ((AnnotatedMethod) am).mo64451n();
        Class<?> returnType2 = methodMo64451n.getReturnType();
        Intrinsics.m151743i(returnType2, "this.returnType");
        if (ExtensionsKt.m65715a(returnType2)) {
            return null;
        }
        Class<?> declaringClass = methodMo64451n.getDeclaringClass();
        Intrinsics.m151743i(declaringClass, "getter\n                        .declaringClass");
        try {
            collectionM151972h = KClasses.m151972h(JvmClassMappingKt.m151693e(declaringClass));
        } catch (Error unused) {
            collectionM151972h = null;
        }
        if (collectionM151972h == null) {
            kProperty1 = null;
        } else {
            Iterator it = collectionM151972h.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.m151739e(ReflectJvmMapping.m151992c((KProperty1) next), methodMo64451n));
            kProperty1 = (KProperty1) next;
        }
        KClassifier kClassifierMo151824f = (kProperty1 == null || (returnType = kProperty1.getReturnType()) == null) ? null : returnType.getClassifier();
        KClass kClass = kClassifierMo151824f instanceof KClass ? (KClass) kClassifierMo151824f : null;
        if (kClass == null) {
            return null;
        }
        if (!kClass.mo151719t()) {
            kClass = null;
        }
        if (kClass == null || (clsM151690b = JvmClassMappingKt.m151690b(kClass)) == null) {
            return null;
        }
        Class<?> innerClazz = methodMo64451n.getReturnType();
        ValueClassStaticJsonValueSerializer.Companion companion = ValueClassStaticJsonValueSerializer.INSTANCE;
        Intrinsics.m151743i(innerClazz, "innerClazz");
        ValueClassStaticJsonValueSerializer valueClassStaticJsonValueSerializerM65813a = companion.m65813a(clsM151690b, innerClazz);
        return valueClassStaticJsonValueSerializerM65813a == null ? new ValueClassBoxSerializer(clsM151690b, innerClazz) : valueClassStaticJsonValueSerializerM65813a;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: c0 */
    public List mo62890c0(Annotated a3) {
        Intrinsics.m151744j(a3, "a");
        Class it = a3.mo64414d();
        Intrinsics.m151743i(it, "it");
        if (!KotlinModuleKt.m65757a(it)) {
            it = null;
        }
        if (it == null) {
            return null;
        }
        List listMo151717n = JvmClassMappingKt.m151693e(it).mo151717n();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listMo151717n, 10));
        Iterator it2 = listMo151717n.iterator();
        while (it2.hasNext()) {
            arrayList.add(new NamedType(JvmClassMappingKt.m151690b((KClass) it2.next())));
        }
        List listR1 = CollectionsKt.m151143r1(arrayList);
        return listR1.isEmpty() ? null : listR1;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: i */
    public JsonCreator.Mode mo62899i(MapperConfig config, Annotated a3) {
        Intrinsics.m151744j(config, "config");
        Intrinsics.m151744j(a3, "a");
        return super.mo62899i(config, a3);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: s0 */
    public Boolean mo62919s0(final AnnotatedMember m2) {
        Intrinsics.m151744j(m2, "m");
        return this.cache.m65780b(m2, new Function1<AnnotatedMember, Boolean>() { // from class: com.fasterxml.jackson.module.kotlin.KotlinAnnotationIntrospector$hasRequiredMarker$hasRequired$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(AnnotatedMember it) {
                Intrinsics.m151744j(it, "it");
                Boolean boolM65733L0 = null;
                try {
                    if (this.f71645g.nullToEmptyCollection && m2.mo64415e().mo63099D()) {
                        boolM65733L0 = Boolean.FALSE;
                    } else if (this.f71645g.nullToEmptyMap && m2.mo64415e().mo63107L()) {
                        boolM65733L0 = Boolean.FALSE;
                    } else {
                        Class<?> declaringClass = m2.mo64451n().getDeclaringClass();
                        Intrinsics.m151743i(declaringClass, "m.member.declaringClass");
                        if (KotlinModuleKt.m65757a(declaringClass)) {
                            AnnotatedMember annotatedMember = m2;
                            if (annotatedMember instanceof AnnotatedField) {
                                boolM65733L0 = this.f71645g.m65731J0((AnnotatedField) annotatedMember);
                            } else if (annotatedMember instanceof AnnotatedMethod) {
                                boolM65733L0 = this.f71645g.m65732K0((AnnotatedMethod) annotatedMember);
                            } else if (annotatedMember instanceof AnnotatedParameter) {
                                boolM65733L0 = this.f71645g.m65733L0((AnnotatedParameter) annotatedMember);
                            }
                        }
                    }
                } catch (UnsupportedOperationException unused) {
                }
                return boolM65733L0;
            }
        });
    }
}
