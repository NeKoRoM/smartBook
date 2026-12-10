package kotlin.reflect.jvm;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KFunction;
import kotlin.reflect.KMutableProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;
import kotlin.reflect.KType;
import kotlin.reflect.TypesJVMKt;
import kotlin.reflect.full.KClasses;
import kotlin.reflect.jvm.internal.KCallableImpl;
import kotlin.reflect.jvm.internal.KPackageImpl;
import kotlin.reflect.jvm.internal.KPropertyImpl;
import kotlin.reflect.jvm.internal.KTypeImpl;
import kotlin.reflect.jvm.internal.UtilKt;
import kotlin.reflect.jvm.internal.calls.Caller;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectKotlinClass;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\"\u001b\u0010\b\u001a\u0004\u0018\u00010\u0005*\u0006\u0012\u0002\b\u00030\u00048F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\"\u001b\u0010\f\u001a\u0004\u0018\u00010\t*\u0006\u0012\u0002\b\u00030\u00048F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\"\u001b\u0010\u0010\u001a\u0004\u0018\u00010\t*\u0006\u0012\u0002\b\u00030\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\"\u001b\u0010\u0014\u001a\u0004\u0018\u00010\t*\u0006\u0012\u0002\b\u00030\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\"/\u0010\u001b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0016\"\u0004\b\u0000\u0010\u0015*\b\u0012\u0004\u0012\u00028\u00000\u00118F¢\u0006\f\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018\"\u0015\u0010 \u001a\u00020\u001d*\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f\"\u001b\u0010#\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0004*\u00020\u00058F¢\u0006\u0006\u001a\u0004\b!\u0010\"\"\u001b\u0010&\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0011*\u00020\t8F¢\u0006\u0006\u001a\u0004\b$\u0010%\"-\u0010&\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0011\"\b\b\u0000\u0010\u0015*\u00020'*\b\u0012\u0004\u0012\u00028\u00000\u00168F¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006*"}, m150671d2 = {"Ljava/lang/reflect/Member;", "Lkotlin/reflect/KDeclarationContainer;", "g", "(Ljava/lang/reflect/Member;)Lkotlin/reflect/KDeclarationContainer;", "Lkotlin/reflect/KProperty;", "Ljava/lang/reflect/Field;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/reflect/KProperty;)Ljava/lang/reflect/Field;", "javaField", "Ljava/lang/reflect/Method;", "c", "(Lkotlin/reflect/KProperty;)Ljava/lang/reflect/Method;", "javaGetter", "Lkotlin/reflect/KMutableProperty;", "e", "(Lkotlin/reflect/KMutableProperty;)Ljava/lang/reflect/Method;", "javaSetter", "Lkotlin/reflect/KFunction;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/reflect/KFunction;)Ljava/lang/reflect/Method;", "javaMethod", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Ljava/lang/reflect/Constructor;", "a", "(Lkotlin/reflect/KFunction;)Ljava/lang/reflect/Constructor;", "getJavaConstructor$annotations", "(Lkotlin/reflect/KFunction;)V", "javaConstructor", "Lkotlin/reflect/KType;", "Ljava/lang/reflect/Type;", "f", "(Lkotlin/reflect/KType;)Ljava/lang/reflect/Type;", "javaType", "j", "(Ljava/lang/reflect/Field;)Lkotlin/reflect/KProperty;", "kotlinProperty", "i", "(Ljava/lang/reflect/Method;)Lkotlin/reflect/KFunction;", "kotlinFunction", "", "h", "(Ljava/lang/reflect/Constructor;)Lkotlin/reflect/KFunction;", "kotlin-reflection"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmName
@SourceDebugExtension
public final class ReflectJvmMapping {

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f176127a;

        static {
            int[] iArr = new int[KotlinClassHeader.Kind.values().length];
            try {
                iArr[KotlinClassHeader.Kind.FILE_FACADE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KotlinClassHeader.Kind.MULTIFILE_CLASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KotlinClassHeader.Kind.MULTIFILE_CLASS_PART.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f176127a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Constructor m151990a(KFunction kFunction) {
        Caller callerMo152074V;
        Intrinsics.m151744j(kFunction, "<this>");
        KCallableImpl kCallableImplM152280b = UtilKt.m152280b(kFunction);
        Member memberMo152301a = (kCallableImplM152280b == null || (callerMo152074V = kCallableImplM152280b.mo152074V()) == null) ? null : callerMo152074V.getMember();
        if (memberMo152301a instanceof Constructor) {
            return (Constructor) memberMo152301a;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final Field m151991b(KProperty kProperty) {
        Intrinsics.m151744j(kProperty, "<this>");
        KPropertyImpl kPropertyImplM152282d = UtilKt.m152282d(kProperty);
        if (kPropertyImplM152282d != null) {
            return kPropertyImplM152282d.m152219g0();
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final Method m151992c(KProperty kProperty) {
        Intrinsics.m151744j(kProperty, "<this>");
        return m151993d(kProperty.getGetter());
    }

    /* JADX INFO: renamed from: d */
    public static final Method m151993d(KFunction kFunction) {
        Caller callerMo152074V;
        Intrinsics.m151744j(kFunction, "<this>");
        KCallableImpl kCallableImplM152280b = UtilKt.m152280b(kFunction);
        Member memberMo152301a = (kCallableImplM152280b == null || (callerMo152074V = kCallableImplM152280b.mo152074V()) == null) ? null : callerMo152074V.getMember();
        if (memberMo152301a instanceof Method) {
            return (Method) memberMo152301a;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static final Method m151994e(KMutableProperty kMutableProperty) {
        Intrinsics.m151744j(kMutableProperty, "<this>");
        return m151993d(kMutableProperty.getSetter());
    }

    /* JADX INFO: renamed from: f */
    public static final Type m151995f(KType kType) {
        Intrinsics.m151744j(kType, "<this>");
        Type typeMo151761c = ((KTypeImpl) kType).mo151761c();
        return typeMo151761c == null ? TypesJVMKt.m151954f(kType) : typeMo151761c;
    }

    /* JADX INFO: renamed from: g */
    private static final KDeclarationContainer m151996g(Member member) {
        KotlinClassHeader kotlinClassHeaderMo153170b;
        ReflectKotlinClass.Factory factory = ReflectKotlinClass.f177175c;
        Class<?> declaringClass = member.getDeclaringClass();
        Intrinsics.m151743i(declaringClass, "declaringClass");
        ReflectKotlinClass reflectKotlinClassM153174a = factory.m153174a(declaringClass);
        KotlinClassHeader.Kind kindM154237c = (reflectKotlinClassM153174a == null || (kotlinClassHeaderMo153170b = reflectKotlinClassM153174a.mo153170b()) == null) ? null : kotlinClassHeaderMo153170b.m154237c();
        int i3 = kindM154237c == null ? -1 : WhenMappings.f176127a[kindM154237c.ordinal()];
        if (i3 != 1 && i3 != 2 && i3 != 3) {
            return null;
        }
        Class<?> declaringClass2 = member.getDeclaringClass();
        Intrinsics.m151743i(declaringClass2, "declaringClass");
        return new KPackageImpl(declaringClass2);
    }

    /* JADX INFO: renamed from: h */
    public static final KFunction m151997h(Constructor constructor) {
        Object next;
        Intrinsics.m151744j(constructor, "<this>");
        Class declaringClass = constructor.getDeclaringClass();
        Intrinsics.m151743i(declaringClass, "declaringClass");
        Iterator it = JvmClassMappingKt.m151693e(declaringClass).mo151715g().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.m151739e(m151990a((KFunction) next), constructor)) {
                return (KFunction) next;
            }
        }
        next = null;
        return (KFunction) next;
    }

    /* JADX INFO: renamed from: i */
    public static final KFunction m151998i(Method method) {
        Object next;
        Intrinsics.m151744j(method, "<this>");
        Object obj = null;
        if (Modifier.isStatic(method.getModifiers())) {
            KDeclarationContainer kDeclarationContainerM151996g = m151996g(method);
            if (kDeclarationContainerM151996g != null) {
                Collection collectionMo151718o = kDeclarationContainerM151996g.mo151718o();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : collectionMo151718o) {
                    if (obj2 instanceof KFunction) {
                        arrayList.add(obj2);
                    }
                }
                for (Object obj3 : arrayList) {
                    if (Intrinsics.m151739e(m151993d((KFunction) obj3), method)) {
                        obj = obj3;
                        break;
                    }
                }
                return (KFunction) obj;
            }
            Class<?> declaringClass = method.getDeclaringClass();
            Intrinsics.m151743i(declaringClass, "declaringClass");
            KClass kClassM151968d = KClasses.m151968d(JvmClassMappingKt.m151693e(declaringClass));
            if (kClassM151968d != null) {
                Iterator it = KClasses.m151971g(kClassM151968d).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    Method methodM151993d = m151993d((KFunction) next);
                    if (methodM151993d != null && Intrinsics.m151739e(methodM151993d.getName(), method.getName()) && Arrays.equals(methodM151993d.getParameterTypes(), method.getParameterTypes()) && Intrinsics.m151739e(methodM151993d.getReturnType(), method.getReturnType())) {
                        break;
                    }
                }
                KFunction kFunction = (KFunction) next;
                if (kFunction != null) {
                    return kFunction;
                }
            }
        }
        Class<?> declaringClass2 = method.getDeclaringClass();
        Intrinsics.m151743i(declaringClass2, "declaringClass");
        for (Object obj4 : KClasses.m151971g(JvmClassMappingKt.m151693e(declaringClass2))) {
            if (Intrinsics.m151739e(m151993d((KFunction) obj4), method)) {
                obj = obj4;
                break;
            }
        }
        return (KFunction) obj;
    }

    /* JADX INFO: renamed from: j */
    public static final KProperty m151999j(Field field) {
        Intrinsics.m151744j(field, "<this>");
        Object obj = null;
        if (field.isSynthetic()) {
            return null;
        }
        KDeclarationContainer kDeclarationContainerM151996g = m151996g(field);
        if (kDeclarationContainerM151996g == null) {
            Class<?> declaringClass = field.getDeclaringClass();
            Intrinsics.m151743i(declaringClass, "declaringClass");
            for (Object obj2 : KClasses.m151972h(JvmClassMappingKt.m151693e(declaringClass))) {
                if (Intrinsics.m151739e(m151991b((KProperty1) obj2), field)) {
                    obj = obj2;
                    break;
                }
            }
            return (KProperty) obj;
        }
        Collection collectionMo151718o = kDeclarationContainerM151996g.mo151718o();
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : collectionMo151718o) {
            if (obj3 instanceof KProperty) {
                arrayList.add(obj3);
            }
        }
        for (Object obj4 : arrayList) {
            if (Intrinsics.m151739e(m151991b((KProperty) obj4), field)) {
                obj = obj4;
                break;
            }
        }
        return (KProperty) obj;
    }
}
