package kotlin.reflect.full;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KFunction;
import kotlin.reflect.KProperty1;
import kotlin.reflect.KType;
import kotlin.reflect.jvm.internal.KCallableImpl;
import kotlin.reflect.jvm.internal.KClassImpl;
import kotlin.reflect.jvm.internal.KFunctionImpl;
import kotlin.reflect.jvm.internal.KTypeImpl;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u001e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\"6\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0004\u0010\u0005\"(\u0010\f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u000b\u0010\u0007\u001a\u0004\b\t\u0010\n\",\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\r*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0010\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f\",\u0010\u0014\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\r*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0012\u0010\u000f\">\u0010\u0018\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u00150\r\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0017\u0010\u0007\u001a\u0004\b\u0016\u0010\u000f\">\u0010\u001b\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u00150\r\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001a\u0010\u0007\u001a\u0004\b\u0019\u0010\u000f\"\u001c\u0010 \u001a\u00020\u001d*\u0006\u0012\u0002\b\u00030\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f\"\u001c\u0010\"\u001a\u00020\u001d*\u0006\u0012\u0002\b\u00030\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u001f\",\u0010'\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020#*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b&\u0010\u0007\u001a\u0004\b$\u0010%¨\u0006("}, m150671d2 = {"", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/reflect/KClass;", "Lkotlin/reflect/KFunction;", "i", "(Lkotlin/reflect/KClass;)Lkotlin/reflect/KFunction;", "getPrimaryConstructor$annotations", "(Lkotlin/reflect/KClass;)V", "primaryConstructor", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/reflect/KClass;)Lkotlin/reflect/KClass;", "getCompanionObject$annotations", "companionObject", "", "g", "(Lkotlin/reflect/KClass;)Ljava/util/Collection;", "getFunctions$annotations", "functions", "e", "getDeclaredFunctions$annotations", "declaredFunctions", "Lkotlin/reflect/KProperty1;", "h", "getMemberProperties$annotations", "memberProperties", "f", "getDeclaredMemberProperties$annotations", "declaredMemberProperties", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "", CampaignEx.JSON_KEY_AD_K, "(Lkotlin/reflect/jvm/internal/KCallableImpl;)Z", "isExtension", "l", "isNotExtension", "", "j", "(Lkotlin/reflect/KClass;)Ljava/util/List;", "getSuperclasses$annotations", "superclasses", "kotlin-reflection"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmName
@SourceDebugExtension
public final class KClasses {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final Iterable m151965a(KType kType) {
        KClassifier kClassifierMo151824f = kType.mo151824f();
        Function0 function0 = null;
        Object[] objArr = 0;
        KClass kClass = kClassifierMo151824f instanceof KClass ? (KClass) kClassifierMo151824f : null;
        if (kClass == null) {
            throw new KotlinReflectionInternalError("Supertype not a class: " + kType);
        }
        List listMo151716i = kClass.mo151716i();
        if (kType.mo151825k().isEmpty()) {
            return listMo151716i;
        }
        Intrinsics.m151742h(kType, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
        TypeSubstitutor typeSubstitutorM157367f = TypeSubstitutor.m157367f(((KTypeImpl) kType).getType());
        List<KType> list = listMo151716i;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        for (KType kType2 : list) {
            Intrinsics.m151742h(kType2, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
            KotlinType kotlinTypeM157380p = typeSubstitutorM157367f.m157380p(((KTypeImpl) kType2).getType(), Variance.INVARIANT);
            if (kotlinTypeM157380p == null) {
                throw new KotlinReflectionInternalError("Type substitution failed: " + kType2 + " (" + kType + ')');
            }
            Intrinsics.m151743i(kotlinTypeM157380p, "substitutor.substitute((…: $supertype ($current)\")");
            arrayList.add(new KTypeImpl(kotlinTypeM157380p, function0, 2, objArr == true ? 1 : 0));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public static final KClass m151968d(KClass kClass) {
        Object next;
        Intrinsics.m151744j(kClass, "<this>");
        Iterator it = kClass.mo151721x().iterator();
        while (it.hasNext()) {
            next = it.next();
            KClass kClass2 = (KClass) next;
            Intrinsics.m151742h(kClass2, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
            if (((KClassImpl) kClass2).getDescriptor().mo152526k0()) {
                return (KClass) next;
            }
        }
        next = null;
        return (KClass) next;
    }

    /* JADX INFO: renamed from: e */
    public static final Collection m151969e(KClass kClass) {
        Intrinsics.m151744j(kClass, "<this>");
        Collection collectionM152108l = ((KClassImpl.Data) ((KClassImpl) kClass).getData().invoke()).m152108l();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionM152108l) {
            if (obj instanceof KFunction) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public static final Collection m151970f(KClass kClass) {
        Intrinsics.m151744j(kClass, "<this>");
        Collection collectionM152109m = ((KClassImpl.Data) ((KClassImpl) kClass).getData().invoke()).m152109m();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionM152109m) {
            KCallableImpl kCallableImpl = (KCallableImpl) obj;
            if (m151976l(kCallableImpl) && (kCallableImpl instanceof KProperty1)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public static final Collection m151971g(KClass kClass) {
        Intrinsics.m151744j(kClass, "<this>");
        Collection collectionMo151718o = kClass.mo151718o();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionMo151718o) {
            if (obj instanceof KFunction) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public static final Collection m151972h(KClass kClass) {
        Intrinsics.m151744j(kClass, "<this>");
        Collection collectionM152104h = ((KClassImpl.Data) ((KClassImpl) kClass).getData().invoke()).m152104h();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionM152104h) {
            KCallableImpl kCallableImpl = (KCallableImpl) obj;
            if (m151976l(kCallableImpl) && (kCallableImpl instanceof KProperty1)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public static final KFunction m151973i(KClass kClass) {
        Object next;
        Intrinsics.m151744j(kClass, "<this>");
        Iterator it = ((KClassImpl) kClass).mo151715g().iterator();
        while (it.hasNext()) {
            next = it.next();
            KFunction kFunction = (KFunction) next;
            Intrinsics.m151742h(kFunction, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KFunctionImpl");
            FunctionDescriptor functionDescriptorMo152077Y = ((KFunctionImpl) kFunction).mo152077Y();
            Intrinsics.m151742h(functionDescriptorMo152077Y, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ConstructorDescriptor");
            if (((ConstructorDescriptor) functionDescriptorMo152077Y).mo152691l0()) {
                return (KFunction) next;
            }
        }
        next = null;
        return (KFunction) next;
    }

    /* JADX INFO: renamed from: j */
    public static final List m151974j(KClass kClass) {
        Intrinsics.m151744j(kClass, "<this>");
        List listMo151716i = kClass.mo151716i();
        ArrayList arrayList = new ArrayList();
        Iterator it = listMo151716i.iterator();
        while (it.hasNext()) {
            KClassifier kClassifierMo151824f = ((KType) it.next()).mo151824f();
            KClass kClass2 = kClassifierMo151824f instanceof KClass ? (KClass) kClassifierMo151824f : null;
            if (kClass2 != null) {
                arrayList.add(kClass2);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: k */
    private static final boolean m151975k(KCallableImpl kCallableImpl) {
        return kCallableImpl.mo152077Y().mo152668e0() != null;
    }

    /* JADX INFO: renamed from: l */
    private static final boolean m151976l(KCallableImpl kCallableImpl) {
        return !m151975k(kCallableImpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final Iterable m151977m(KProperty1 tmp0, KClass kClass) {
        Intrinsics.m151744j(tmp0, "$tmp0");
        return (Iterable) tmp0.invoke(kClass);
    }
}
