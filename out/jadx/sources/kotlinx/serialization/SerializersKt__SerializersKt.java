package kotlinx.serialization;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.HashMapSerializer;
import kotlinx.serialization.internal.HashSetSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.LinkedHashSetSerializer;
import kotlinx.serialization.internal.PlatformKt;
import kotlinx.serialization.internal.Platform_commonKt;
import kotlinx.serialization.internal.PrimitivesKt;
import kotlinx.serialization.modules.SerializersModule;
import kotlinx.serialization.modules.SerializersModuleBuildersKt;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u001f\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a!\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002*\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002*\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\t\u0010\b\u001a-\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002*\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\r\u001a9\u0010\u0010\u001a\u0012\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0018\u00010\u000e*\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00000\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a)\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0012*\u00020\u0003*\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a+\u0010\u0016\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0002\"\b\b\u0000\u0010\u0012*\u00020\u0003*\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0015\u001aI\u0010\u001b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0003\u0018\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00030\u00132\u0014\u0010\u0017\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u000e2\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0018H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a9\u0010\u001d\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0003\u0018\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00030\u00132\u0014\u0010\u0017\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u000eH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001aI\u0010\u001f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0003\u0018\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00030\u00132\u0014\u0010\u0017\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u000e2\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0018H\u0002¢\u0006\u0004\b\u001f\u0010\u001c\u001a3\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002\"\b\b\u0000\u0010\u0012*\u00020\u0003*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010 \u001a\u00020\nH\u0002¢\u0006\u0004\b!\u0010\"¨\u0006#"}, m150671d2 = {"Lkotlin/reflect/KType;", "type", "Lkotlinx/serialization/KSerializer;", "", CampaignEx.JSON_KEY_AD_K, "(Lkotlin/reflect/KType;)Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/modules/SerializersModule;", "g", "(Lkotlinx/serialization/modules/SerializersModule;Lkotlin/reflect/KType;)Lkotlinx/serialization/KSerializer;", "l", "", "failOnMissingTypeArgSerializer", "h", "(Lkotlinx/serialization/modules/SerializersModule;Lkotlin/reflect/KType;Z)Lkotlinx/serialization/KSerializer;", "", "typeArguments", "m", "(Lkotlinx/serialization/modules/SerializersModule;Ljava/util/List;Z)Ljava/util/List;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/reflect/KClass;", "f", "(Lkotlin/reflect/KClass;)Lkotlinx/serialization/KSerializer;", "j", "serializers", "Lkotlin/Function0;", "Lkotlin/reflect/KClassifier;", "elementClassifierIfArray", "e", "(Lkotlin/reflect/KClass;Ljava/util/List;Lkotlin/jvm/functions/Function0;)Lkotlinx/serialization/KSerializer;", "c", "(Lkotlin/reflect/KClass;Ljava/util/List;)Lkotlinx/serialization/KSerializer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "shouldBeNullable", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlinx/serialization/KSerializer;Z)Lkotlinx/serialization/KSerializer;", "kotlinx-serialization-core"}, m150672k = 5, m150673mv = {2, 0, 0}, m150675xi = 48, m150676xs = "kotlinx/serialization/SerializersKt")
@SourceDebugExtension
final /* synthetic */ class SerializersKt__SerializersKt {
    /* JADX INFO: renamed from: b */
    private static final KSerializer m159872b(KClass kClass, List list, Function0 function0) {
        if (Intrinsics.m151739e(kClass, Reflection.m151767b(Collection.class)) || Intrinsics.m151739e(kClass, Reflection.m151767b(List.class)) || Intrinsics.m151739e(kClass, Reflection.m151767b(List.class)) || Intrinsics.m151739e(kClass, Reflection.m151767b(ArrayList.class))) {
            return new ArrayListSerializer((KSerializer) list.get(0));
        }
        if (Intrinsics.m151739e(kClass, Reflection.m151767b(HashSet.class))) {
            return new HashSetSerializer((KSerializer) list.get(0));
        }
        if (Intrinsics.m151739e(kClass, Reflection.m151767b(Set.class)) || Intrinsics.m151739e(kClass, Reflection.m151767b(Set.class)) || Intrinsics.m151739e(kClass, Reflection.m151767b(LinkedHashSet.class))) {
            return new LinkedHashSetSerializer((KSerializer) list.get(0));
        }
        if (Intrinsics.m151739e(kClass, Reflection.m151767b(HashMap.class))) {
            return new HashMapSerializer((KSerializer) list.get(0), (KSerializer) list.get(1));
        }
        if (Intrinsics.m151739e(kClass, Reflection.m151767b(Map.class)) || Intrinsics.m151739e(kClass, Reflection.m151767b(Map.class)) || Intrinsics.m151739e(kClass, Reflection.m151767b(LinkedHashMap.class))) {
            return new LinkedHashMapSerializer((KSerializer) list.get(0), (KSerializer) list.get(1));
        }
        if (Intrinsics.m151739e(kClass, Reflection.m151767b(Map.Entry.class))) {
            return BuiltinSerializersKt.m159905j((KSerializer) list.get(0), (KSerializer) list.get(1));
        }
        if (Intrinsics.m151739e(kClass, Reflection.m151767b(Pair.class))) {
            return BuiltinSerializersKt.m159908m((KSerializer) list.get(0), (KSerializer) list.get(1));
        }
        if (Intrinsics.m151739e(kClass, Reflection.m151767b(Triple.class))) {
            return BuiltinSerializersKt.m159911p((KSerializer) list.get(0), (KSerializer) list.get(1), (KSerializer) list.get(2));
        }
        if (!PlatformKt.m160217n(kClass)) {
            return null;
        }
        Object objInvoke = function0.invoke();
        Intrinsics.m151742h(objInvoke, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
        return BuiltinSerializersKt.m159896a((KClass) objInvoke, (KSerializer) list.get(0));
    }

    /* JADX INFO: renamed from: c */
    private static final KSerializer m159873c(KClass kClass, List list) {
        KSerializer[] kSerializerArr = (KSerializer[]) list.toArray(new KSerializer[0]);
        return PlatformKt.m160207d(kClass, (KSerializer[]) Arrays.copyOf(kSerializerArr, kSerializerArr.length));
    }

    /* JADX INFO: renamed from: d */
    private static final KSerializer m159874d(KSerializer kSerializer, boolean z2) {
        if (z2) {
            return BuiltinSerializersKt.m159916u(kSerializer);
        }
        Intrinsics.m151742h(kSerializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.SerializersKt__SerializersKt.nullable?>");
        return kSerializer;
    }

    /* JADX INFO: renamed from: e */
    public static final KSerializer m159875e(KClass kClass, List serializers, Function0 elementClassifierIfArray) {
        Intrinsics.m151744j(kClass, "<this>");
        Intrinsics.m151744j(serializers, "serializers");
        Intrinsics.m151744j(elementClassifierIfArray, "elementClassifierIfArray");
        KSerializer kSerializerM159872b = m159872b(kClass, serializers, elementClassifierIfArray);
        return kSerializerM159872b == null ? m159873c(kClass, serializers) : kSerializerM159872b;
    }

    /* JADX INFO: renamed from: f */
    public static final KSerializer m159876f(KClass kClass) {
        Intrinsics.m151744j(kClass, "<this>");
        KSerializer kSerializerM159858e = SerializersKt.m159858e(kClass);
        if (kSerializerM159858e != null) {
            return kSerializerM159858e;
        }
        Platform_commonKt.m160226f(kClass);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: g */
    public static final KSerializer m159877g(SerializersModule serializersModule, KType type) {
        Intrinsics.m151744j(serializersModule, "<this>");
        Intrinsics.m151744j(type, "type");
        KSerializer kSerializerM159878h = m159878h(serializersModule, type, true);
        if (kSerializerM159878h != null) {
            return kSerializerM159878h;
        }
        PlatformKt.m160218o(Platform_commonKt.m160223c(type));
        throw new KotlinNothingValueException();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0045  */
    /* JADX WARN: Code duplicated, block: B:33:0x0082  */
    /* JADX INFO: renamed from: h */
    private static final KSerializer m159878h(SerializersModule serializersModule, KType kType, boolean z2) {
        KSerializer kSerializerM159852m;
        KSerializer kSerializerMo160762b;
        PolymorphicSerializer polymorphicSerializer;
        KClass kClassM160223c = Platform_commonKt.m160223c(kType);
        boolean zMo151826p = kType.mo151826p();
        List listMo151825k = kType.mo151825k();
        final ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listMo151825k, 10));
        Iterator it = listMo151825k.iterator();
        while (it.hasNext()) {
            arrayList.add(Platform_commonKt.m160227g((KTypeProjection) it.next()));
        }
        if (arrayList.isEmpty()) {
            if (!PlatformKt.m160214k(kClassM160223c) || SerializersModule.m160766c(serializersModule, kClassM160223c, null, 2, null) == null) {
                kSerializerM159852m = SerializersCacheKt.m159852m(kClassM160223c, zMo151826p);
            } else {
                kSerializerM159852m = null;
            }
        } else if (serializersModule.getHasInterfaceContextualSerializers()) {
            kSerializerM159852m = null;
        } else {
            Object objM159853n = SerializersCacheKt.m159853n(kClassM160223c, arrayList, zMo151826p);
            if (Result.m150690g(objM159853n)) {
                objM159853n = null;
            }
            kSerializerM159852m = (KSerializer) objM159853n;
        }
        if (kSerializerM159852m != null) {
            return kSerializerM159852m;
        }
        if (arrayList.isEmpty()) {
            kSerializerMo160762b = SerializersKt.m159858e(kClassM160223c);
            if (kSerializerMo160762b == null && (kSerializerMo160762b = SerializersModule.m160766c(serializersModule, kClassM160223c, null, 2, null)) == null) {
                if (PlatformKt.m160214k(kClassM160223c)) {
                    polymorphicSerializer = new PolymorphicSerializer(kClassM160223c);
                    kSerializerMo160762b = polymorphicSerializer;
                } else {
                    kSerializerMo160762b = null;
                }
            }
        } else {
            List listM159862i = SerializersKt.m159862i(serializersModule, arrayList, z2);
            if (listM159862i == null) {
                return null;
            }
            KSerializer kSerializerM159854a = SerializersKt.m159854a(kClassM160223c, listM159862i, new Function0() { // from class: kotlinx.serialization.l
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SerializersKt__SerializersKt.m159879i(arrayList);
                }
            });
            if (kSerializerM159854a == null) {
                kSerializerMo160762b = serializersModule.mo160762b(kClassM160223c, listM159862i);
                if (kSerializerMo160762b == null) {
                    if (PlatformKt.m160214k(kClassM160223c)) {
                        polymorphicSerializer = new PolymorphicSerializer(kClassM160223c);
                        kSerializerMo160762b = polymorphicSerializer;
                    } else {
                        kSerializerMo160762b = null;
                    }
                }
            } else {
                kSerializerMo160762b = kSerializerM159854a;
            }
        }
        if (kSerializerMo160762b != null) {
            return m159874d(kSerializerMo160762b, zMo151826p);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final KClassifier m159879i(List typeArguments) {
        Intrinsics.m151744j(typeArguments, "$typeArguments");
        return ((KType) typeArguments.get(0)).mo151824f();
    }

    /* JADX INFO: renamed from: j */
    public static final KSerializer m159880j(KClass kClass) {
        Intrinsics.m151744j(kClass, "<this>");
        KSerializer kSerializerM160205b = PlatformKt.m160205b(kClass);
        return kSerializerM160205b == null ? PrimitivesKt.m160255b(kClass) : kSerializerM160205b;
    }

    /* JADX INFO: renamed from: k */
    public static final KSerializer m159881k(KType type) {
        Intrinsics.m151744j(type, "type");
        return SerializersKt.m159861h(SerializersModuleBuildersKt.m160773a(), type);
    }

    /* JADX INFO: renamed from: l */
    public static final KSerializer m159882l(SerializersModule serializersModule, KType type) {
        Intrinsics.m151744j(serializersModule, "<this>");
        Intrinsics.m151744j(type, "type");
        return m159878h(serializersModule, type, false);
    }

    /* JADX INFO: renamed from: m */
    public static final List m159883m(SerializersModule serializersModule, List typeArguments, boolean z2) {
        ArrayList arrayList;
        Intrinsics.m151744j(serializersModule, "<this>");
        Intrinsics.m151744j(typeArguments, "typeArguments");
        if (z2) {
            List list = typeArguments;
            arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(SerializersKt.m159857d(serializersModule, (KType) it.next()));
            }
        } else {
            List list2 = typeArguments;
            arrayList = new ArrayList(CollectionsKt.m151055y(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                KSerializer kSerializerM159861h = SerializersKt.m159861h(serializersModule, (KType) it2.next());
                if (kSerializerM159861h == null) {
                    return null;
                }
                arrayList.add(kSerializerM159861h);
            }
        }
        return arrayList;
    }
}
