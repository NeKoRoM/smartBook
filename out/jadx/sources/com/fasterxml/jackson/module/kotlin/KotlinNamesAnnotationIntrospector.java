package com.fasterxml.jackson.module.kotlin;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.introspect.Annotated;
import com.fasterxml.jackson.databind.introspect.AnnotatedConstructor;
import com.fasterxml.jackson.databind.introspect.AnnotatedField;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.introspect.AnnotatedParameter;
import com.fasterxml.jackson.databind.introspect.NopAnnotationIntrospector;
import com.fasterxml.jackson.databind.util.BeanUtil;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KFunction;
import kotlin.reflect.KParameter;
import kotlin.reflect.KProperty1;
import kotlin.reflect.full.KClasses;
import kotlin.reflect.jvm.ReflectJvmMapping;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00122\u0006\u0010\f\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001e\u001a\u0004\u0018\u00010\u001c2\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\r2\u0006\u0010\f\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R!\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00068\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.¨\u0006/"}, m150671d2 = {"Lcom/fasterxml/jackson/module/kotlin/KotlinNamesAnnotationIntrospector;", "Lcom/fasterxml/jackson/databind/introspect/NopAnnotationIntrospector;", "Lcom/fasterxml/jackson/module/kotlin/KotlinModule;", "module", "Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;", "cache", "", "Lkotlin/reflect/KClass;", "ignoredClassesForImplyingJsonCreator", "<init>", "(Lcom/fasterxml/jackson/module/kotlin/KotlinModule;Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;Ljava/util/Set;)V", "Lcom/fasterxml/jackson/databind/introspect/AnnotatedConstructor;", "member", "", "D0", "(Lcom/fasterxml/jackson/databind/introspect/AnnotatedConstructor;)Z", "Lcom/fasterxml/jackson/databind/introspect/AnnotatedParameter;", "param", "", "B0", "(Lcom/fasterxml/jackson/databind/introspect/AnnotatedParameter;)Ljava/lang/String;", "Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;", "t", "(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;)Ljava/lang/String;", "Lcom/fasterxml/jackson/databind/cfg/MapperConfig;", "config", "Lcom/fasterxml/jackson/databind/introspect/AnnotatedField;", "field", "Lcom/fasterxml/jackson/databind/PropertyName;", "implName", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/AnnotatedField;Lcom/fasterxml/jackson/databind/PropertyName;)Lcom/fasterxml/jackson/databind/PropertyName;", "Lcom/fasterxml/jackson/databind/introspect/Annotated;", "q0", "(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Z", "c", "Lcom/fasterxml/jackson/module/kotlin/KotlinModule;", "getModule", "()Lcom/fasterxml/jackson/module/kotlin/KotlinModule;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;", "getCache", "()Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;", "f", "Ljava/util/Set;", "C0", "()Ljava/util/Set;", "jackson-module-kotlin"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class KotlinNamesAnnotationIntrospector extends NopAnnotationIntrospector {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final KotlinModule module;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ReflectionCache cache;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Set ignoredClassesForImplyingJsonCreator;

    public KotlinNamesAnnotationIntrospector(KotlinModule module, ReflectionCache cache, Set ignoredClassesForImplyingJsonCreator) {
        Intrinsics.m151744j(module, "module");
        Intrinsics.m151744j(cache, "cache");
        Intrinsics.m151744j(ignoredClassesForImplyingJsonCreator, "ignoredClassesForImplyingJsonCreator");
        this.module = module;
        this.cache = cache;
        this.ignoredClassesForImplyingJsonCreator = ignoredClassesForImplyingJsonCreator;
    }

    /* JADX INFO: renamed from: B0 */
    private final String m65759B0(AnnotatedParameter param) {
        List parameters;
        KParameter kParameter;
        List parameters2;
        List parameters3;
        KParameter kParameter2;
        KFunction kFunctionM151997h;
        List parameters4;
        KParameter kParameter3;
        List parameters5;
        Class clsMo64450k = param.mo64450k();
        Intrinsics.m151743i(clsMo64450k, "param.declaringClass");
        if (!KotlinModuleKt.m65757a(clsMo64450k)) {
            return null;
        }
        Member memberMo64451n = param.m64500s().mo64451n();
        int size = 0;
        if (memberMo64451n instanceof Constructor) {
            Constructor constructor = (Constructor) memberMo64451n;
            int length = constructor.getParameterTypes().length;
            try {
                KFunction kFunctionM151997h2 = ReflectJvmMapping.m151997h(constructor);
                if (kFunctionM151997h2 != null && (parameters5 = kFunctionM151997h2.getParameters()) != null) {
                    size = parameters5.size();
                }
            } catch (UnsupportedOperationException | KotlinReflectionInternalError unused) {
            }
            if (size <= 0 || size != length || (kFunctionM151997h = ReflectJvmMapping.m151997h(constructor)) == null || (parameters4 = kFunctionM151997h.getParameters()) == null || (kParameter3 = (KParameter) parameters4.get(param.m64499r())) == null) {
                return null;
            }
            return kParameter3.getName();
        }
        if (!(memberMo64451n instanceof Method)) {
            return null;
        }
        try {
            KFunction kFunctionM151998i = ReflectJvmMapping.m151998i((Method) memberMo64451n);
            int iM64499r = ((kFunctionM151998i != null && (parameters = kFunctionM151998i.getParameters()) != null && (kParameter = (KParameter) CollectionsKt.m151152w0(parameters)) != null) ? kParameter.getKind() : null) != KParameter.Kind.VALUE ? param.m64499r() + 1 : param.m64499r();
            if (kFunctionM151998i != null && (parameters2 = kFunctionM151998i.getParameters()) != null) {
                size = parameters2.size();
            }
            if (size > iM64499r && kFunctionM151998i != null && (parameters3 = kFunctionM151998i.getParameters()) != null && (kParameter2 = (KParameter) parameters3.get(iM64499r)) != null) {
                return kParameter2.getName();
            }
            return null;
        } catch (KotlinReflectionInternalError unused2) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:53:0x00f4 A[EDGE_INSN: B:53:0x00f4->B:84:0x0165 BREAK  A[LOOP:1: B:63:0x0116->B:96:0x0116]] */
    /* JADX INFO: renamed from: D0 */
    public final boolean m65760D0(AnnotatedConstructor member) {
        Object next;
        boolean z2;
        Collection collectionM151969e;
        Object next2;
        Object next3;
        boolean z3;
        ReflectionCache reflectionCache = this.cache;
        Class clsMo64450k = member.mo64450k();
        if (clsMo64450k == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<kotlin.Any>");
        }
        KClass kClassM65781c = reflectionCache.m65781c(clsMo64450k);
        if (getIgnoredClassesForImplyingJsonCreator().contains(kClassM65781c)) {
            return false;
        }
        ReflectionCache reflectionCache2 = this.cache;
        Constructor constructorMo64412b = member.mo64412b();
        if (constructorMo64412b == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.Constructor<kotlin.Any>");
        }
        KFunction kFunctionM65782d = reflectionCache2.m65782d(constructorMo64412b);
        if (kFunctionM65782d == null) {
            return false;
        }
        Collection collectionM151972h = KClasses.m151972h(kClassM65781c);
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(collectionM151972h, 10));
        Iterator it = collectionM151972h.iterator();
        while (it.hasNext()) {
            arrayList.add(((KProperty1) it.next()).getName());
        }
        Set setT1 = CollectionsKt.m151147t1(arrayList);
        if (KotlinNamesAnnotationIntrospectorKt.m65769g(kFunctionM65782d, setT1)) {
            return false;
        }
        List parameters = kFunctionM65782d.getParameters();
        if (!(parameters instanceof Collection) || !parameters.isEmpty()) {
            Iterator it2 = parameters.iterator();
            while (it2.hasNext()) {
                if (((KParameter) it2.next()).getName() == null) {
                    return false;
                }
            }
        }
        if (!KotlinNamesAnnotationIntrospectorKt.m65770h(kClassM65781c, kFunctionM65782d)) {
            return false;
        }
        Collection collectionM65767e = KotlinNamesAnnotationIntrospectorKt.m65767e(kClassM65781c.mo151715g(), setT1);
        if (!(collectionM65767e instanceof Collection) || !collectionM65767e.isEmpty()) {
            Iterator it3 = collectionM65767e.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    z2 = false;
                    break;
                }
                Iterator it4 = ((KFunction) it3.next()).getAnnotations().iterator();
                do {
                    if (!it4.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it4.next();
                } while (!(((Annotation) next) instanceof JsonCreator));
                if (((JsonCreator) next) != null) {
                    z2 = true;
                    break;
                }
            }
        } else {
            z2 = false;
            break;
        }
        Class clsM63133s = member.mo64415e().m63133s();
        Intrinsics.m151743i(clsM63133s, "member.type.rawClass");
        KClass kClassM151968d = KClasses.m151968d(JvmClassMappingKt.m151693e(clsM63133s));
        if (kClassM151968d != null && (collectionM151969e = KClasses.m151969e(kClassM151968d)) != null) {
            Collection collectionM65767e2 = KotlinNamesAnnotationIntrospectorKt.m65767e(collectionM151969e, setT1);
            if (!(collectionM65767e2 instanceof Collection) || !collectionM65767e2.isEmpty()) {
                Iterator it5 = collectionM65767e2.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        z3 = false;
                        break;
                    }
                    KFunction kFunction = (KFunction) it5.next();
                    Iterator it6 = kFunction.getAnnotations().iterator();
                    do {
                        if (!it6.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it6.next();
                    } while (!(((Annotation) next2) instanceof JsonCreator));
                    if (((JsonCreator) next2) != null) {
                        Iterator it7 = kFunction.getAnnotations().iterator();
                        do {
                            if (!it7.hasNext()) {
                                next3 = null;
                                break;
                            }
                            next3 = it7.next();
                        } while (!(((Annotation) next3) instanceof JvmStatic));
                        if (((JvmStatic) next3) != null) {
                            z3 = true;
                            break;
                        }
                    }
                }
            } else {
                z3 = false;
                break;
            }
        } else {
            z3 = false;
            break;
        }
        return (z2 || z3) ? false : true;
    }

    /* JADX INFO: renamed from: C0, reason: from getter */
    public final Set getIgnoredClassesForImplyingJsonCreator() {
        return this.ignoredClassesForImplyingJsonCreator;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: T */
    public PropertyName mo62878T(MapperConfig config, AnnotatedField field, PropertyName implName) {
        String strM65481e;
        Intrinsics.m151744j(config, "config");
        Intrinsics.m151744j(field, "field");
        Intrinsics.m151744j(implName, "implName");
        String origSimple = implName.m63331c();
        Class clsMo64450k = field.mo64450k();
        Intrinsics.m151743i(clsMo64450k, "field.declaringClass");
        if (KotlinModuleKt.m65757a(clsMo64450k)) {
            Intrinsics.m151743i(origSimple, "origSimple");
            if (StringsKt.m157971R(origSimple, "is", false, 2, null) && (strM65481e = BeanUtil.m65481e(origSimple, 2)) != null && !strM65481e.equals(origSimple)) {
                return PropertyName.m63329a(strM65481e);
            }
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: q0 */
    public boolean mo62915q0(Annotated member) {
        Intrinsics.m151744j(member, "member");
        if (member instanceof AnnotatedConstructor) {
            AnnotatedConstructor annotatedConstructor = (AnnotatedConstructor) member;
            if (KotlinNamesAnnotationIntrospectorKt.m65768f(annotatedConstructor)) {
                return this.cache.m65779a(annotatedConstructor, new Function1<AnnotatedConstructor, Boolean>() { // from class: com.fasterxml.jackson.module.kotlin.KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$2
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(AnnotatedConstructor it) {
                        Intrinsics.m151744j(it, "it");
                        return Boolean.valueOf(this.f71678g.m65760D0(it));
                    }
                });
            }
        }
        return false;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: t */
    public String mo62920t(AnnotatedMember member) {
        String strA1;
        Intrinsics.m151744j(member, "member");
        if (!(member instanceof AnnotatedMethod)) {
            if (member instanceof AnnotatedParameter) {
                return m65759B0((AnnotatedParameter) member);
            }
            return null;
        }
        AnnotatedMethod annotatedMethod = (AnnotatedMethod) member;
        String name = annotatedMethod.getName();
        Intrinsics.m151743i(name, "member.name");
        if (!StringsKt.m158005V(name, '-', false, 2, null) || annotatedMethod.mo64458w() != 0) {
            return null;
        }
        String name2 = annotatedMethod.getName();
        Intrinsics.m151743i(name2, "member.name");
        if (StringsKt.m157971R(name2, "get", false, 2, null)) {
            String name3 = annotatedMethod.getName();
            Intrinsics.m151743i(name3, "member.name");
            strA1 = StringsKt.m158016a1(name3, "get", null, 2, null);
        } else {
            String name4 = annotatedMethod.getName();
            Intrinsics.m151743i(name4, "member.name");
            if (StringsKt.m157971R(name4, "is", false, 2, null)) {
                String name5 = annotatedMethod.getName();
                Intrinsics.m151743i(name5, "member.name");
                strA1 = StringsKt.m158016a1(name5, "is", null, 2, null);
            } else {
                strA1 = null;
            }
        }
        if (strA1 == null) {
            return null;
        }
        if (strA1.length() > 0) {
            StringBuilder sb = new StringBuilder();
            char cCharAt = strA1.charAt(0);
            Locale locale = Locale.getDefault();
            Intrinsics.m151743i(locale, "getDefault()");
            sb.append(CharsKt.m157863d(cCharAt, locale).toString());
            String strSubstring = strA1.substring(1);
            Intrinsics.m151743i(strSubstring, "(this as java.lang.String).substring(startIndex)");
            sb.append(strSubstring);
            strA1 = sb.toString();
        }
        if (strA1 == null) {
            return null;
        }
        return StringsKt.m158030h1(strA1, '-', null, 2, null);
    }
}
