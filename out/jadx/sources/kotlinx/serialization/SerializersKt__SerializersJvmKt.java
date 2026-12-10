package kotlinx.serialization;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.PlatformKt;
import kotlinx.serialization.internal.PrimitivesKt;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\u0006\u001a-\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a/\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003*\u00020\u00002\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001aI\u0010\u0013\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003\"\b\b\u0000\u0010\u000f*\u00020\u0004*\u00020\u00002\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0014\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00030\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a+\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\f*\u00020\u0001H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m150671d2 = {"Lkotlinx/serialization/modules/SerializersModule;", "Ljava/lang/reflect/Type;", "type", "Lkotlinx/serialization/KSerializer;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlinx/serialization/modules/SerializersModule;Ljava/lang/reflect/Type;)Lkotlinx/serialization/KSerializer;", "g", "", "failOnMissingTypeArgSerializer", "e", "(Lkotlinx/serialization/modules/SerializersModule;Ljava/lang/reflect/Type;Z)Lkotlinx/serialization/KSerializer;", "Ljava/lang/Class;", "h", "(Lkotlinx/serialization/modules/SerializersModule;Ljava/lang/Class;Z)Lkotlinx/serialization/KSerializer;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "jClass", "", "typeArgumentsSerializers", "c", "(Lkotlinx/serialization/modules/SerializersModule;Ljava/lang/Class;Ljava/util/List;)Lkotlinx/serialization/KSerializer;", "Ljava/lang/reflect/GenericArrayType;", "a", "(Lkotlinx/serialization/modules/SerializersModule;Ljava/lang/reflect/GenericArrayType;Z)Lkotlinx/serialization/KSerializer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/reflect/Type;)Ljava/lang/Class;", "kotlinx-serialization-core"}, m150672k = 5, m150673mv = {2, 0, 0}, m150675xi = 48, m150676xs = "kotlinx/serialization/SerializersKt")
@SourceDebugExtension
final /* synthetic */ class SerializersKt__SerializersJvmKt {
    /* JADX INFO: renamed from: a */
    private static final KSerializer m159863a(SerializersModule serializersModule, GenericArrayType genericArrayType, boolean z2) {
        KSerializer kSerializerM159860g;
        KClass kClassM151693e;
        Type genericComponentType = genericArrayType.getGenericComponentType();
        if (genericComponentType instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) genericComponentType).getUpperBounds();
            Intrinsics.m151743i(upperBounds, "getUpperBounds(...)");
            genericComponentType = (Type) ArraysKt.m150994p0(upperBounds);
        }
        Intrinsics.m151741g(genericComponentType);
        if (z2) {
            kSerializerM159860g = SerializersKt.m159856c(serializersModule, genericComponentType);
        } else {
            kSerializerM159860g = SerializersKt.m159860g(serializersModule, genericComponentType);
            if (kSerializerM159860g == null) {
                return null;
            }
        }
        if (genericComponentType instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) genericComponentType).getRawType();
            Intrinsics.m151742h(rawType, "null cannot be cast to non-null type java.lang.Class<*>");
            kClassM151693e = JvmClassMappingKt.m151693e((Class) rawType);
        } else {
            if (!(genericComponentType instanceof KClass)) {
                throw new IllegalStateException("unsupported type in GenericArray: " + Reflection.m151767b(genericComponentType.getClass()));
            }
            kClassM151693e = (KClass) genericComponentType;
        }
        Intrinsics.m151742h(kClassM151693e, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
        KSerializer kSerializerM159896a = BuiltinSerializersKt.m159896a(kClassM151693e, kSerializerM159860g);
        Intrinsics.m151742h(kSerializerM159896a, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
        return kSerializerM159896a;
    }

    /* JADX INFO: renamed from: b */
    private static final Class m159864b(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            Intrinsics.m151743i(rawType, "getRawType(...)");
            return m159864b(rawType);
        }
        if (type instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) type).getUpperBounds();
            Intrinsics.m151743i(upperBounds, "getUpperBounds(...)");
            Object objP0 = ArraysKt.m150994p0(upperBounds);
            Intrinsics.m151743i(objP0, "first(...)");
            return m159864b((Type) objP0);
        }
        if (type instanceof GenericArrayType) {
            Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
            Intrinsics.m151743i(genericComponentType, "getGenericComponentType(...)");
            return m159864b(genericComponentType);
        }
        throw new IllegalArgumentException("type should be an instance of Class<?>, GenericArrayType, ParametrizedType or WildcardType, but actual argument " + type + " has type " + Reflection.m151767b(type.getClass()));
    }

    /* JADX INFO: renamed from: c */
    private static final KSerializer m159865c(SerializersModule serializersModule, Class cls, List list) throws IllegalAccessException, InvocationTargetException {
        KSerializer[] kSerializerArr = (KSerializer[]) list.toArray(new KSerializer[0]);
        KSerializer kSerializerM160206c = PlatformKt.m160206c(cls, (KSerializer[]) Arrays.copyOf(kSerializerArr, kSerializerArr.length));
        if (kSerializerM160206c != null) {
            return kSerializerM160206c;
        }
        KClass kClassM151693e = JvmClassMappingKt.m151693e(cls);
        KSerializer kSerializerM160255b = PrimitivesKt.m160255b(kClassM151693e);
        if (kSerializerM160255b != null) {
            return kSerializerM160255b;
        }
        KSerializer kSerializerMo160762b = serializersModule.mo160762b(kClassM151693e, list);
        if (kSerializerMo160762b != null) {
            return kSerializerMo160762b;
        }
        if (cls.isInterface()) {
            return new PolymorphicSerializer(JvmClassMappingKt.m151693e(cls));
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final KSerializer m159866d(SerializersModule serializersModule, Type type) {
        Intrinsics.m151744j(serializersModule, "<this>");
        Intrinsics.m151744j(type, "type");
        KSerializer kSerializerM159867e = m159867e(serializersModule, type, true);
        if (kSerializerM159867e != null) {
            return kSerializerM159867e;
        }
        PlatformKt.m160219p(m159864b(type));
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: e */
    private static final KSerializer m159867e(SerializersModule serializersModule, Type type, boolean z2) {
        ArrayList<KSerializer> arrayList;
        if (type instanceof GenericArrayType) {
            return m159863a(serializersModule, (GenericArrayType) type, z2);
        }
        if (type instanceof Class) {
            return m159870h(serializersModule, (Class) type, z2);
        }
        if (!(type instanceof ParameterizedType)) {
            if (type instanceof WildcardType) {
                Type[] upperBounds = ((WildcardType) type).getUpperBounds();
                Intrinsics.m151743i(upperBounds, "getUpperBounds(...)");
                Object objP0 = ArraysKt.m150994p0(upperBounds);
                Intrinsics.m151743i(objP0, "first(...)");
                return m159868f(serializersModule, (Type) objP0, false, 2, null);
            }
            throw new IllegalArgumentException("type should be an instance of Class<?>, GenericArrayType, ParametrizedType or WildcardType, but actual argument " + type + " has type " + Reflection.m151767b(type.getClass()));
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        Type rawType = parameterizedType.getRawType();
        Intrinsics.m151742h(rawType, "null cannot be cast to non-null type java.lang.Class<*>");
        Class cls = (Class) rawType;
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        Intrinsics.m151741g(actualTypeArguments);
        if (z2) {
            arrayList = new ArrayList(actualTypeArguments.length);
            for (Type type2 : actualTypeArguments) {
                Intrinsics.m151741g(type2);
                arrayList.add(SerializersKt.m159856c(serializersModule, type2));
            }
        } else {
            arrayList = new ArrayList(actualTypeArguments.length);
            for (Type type3 : actualTypeArguments) {
                Intrinsics.m151741g(type3);
                KSerializer kSerializerM159860g = SerializersKt.m159860g(serializersModule, type3);
                if (kSerializerM159860g == null) {
                    return null;
                }
                arrayList.add(kSerializerM159860g);
            }
        }
        if (Set.class.isAssignableFrom(cls)) {
            KSerializer kSerializerM159909n = BuiltinSerializersKt.m159909n((KSerializer) arrayList.get(0));
            Intrinsics.m151742h(kSerializerM159909n, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
            return kSerializerM159909n;
        }
        if (List.class.isAssignableFrom(cls) || Collection.class.isAssignableFrom(cls)) {
            KSerializer kSerializerM159903h = BuiltinSerializersKt.m159903h((KSerializer) arrayList.get(0));
            Intrinsics.m151742h(kSerializerM159903h, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
            return kSerializerM159903h;
        }
        if (Map.class.isAssignableFrom(cls)) {
            KSerializer kSerializerM159906k = BuiltinSerializersKt.m159906k((KSerializer) arrayList.get(0), (KSerializer) arrayList.get(1));
            Intrinsics.m151742h(kSerializerM159906k, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
            return kSerializerM159906k;
        }
        if (Map.Entry.class.isAssignableFrom(cls)) {
            KSerializer kSerializerM159905j = BuiltinSerializersKt.m159905j((KSerializer) arrayList.get(0), (KSerializer) arrayList.get(1));
            Intrinsics.m151742h(kSerializerM159905j, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
            return kSerializerM159905j;
        }
        if (Pair.class.isAssignableFrom(cls)) {
            KSerializer kSerializerM159908m = BuiltinSerializersKt.m159908m((KSerializer) arrayList.get(0), (KSerializer) arrayList.get(1));
            Intrinsics.m151742h(kSerializerM159908m, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
            return kSerializerM159908m;
        }
        if (Triple.class.isAssignableFrom(cls)) {
            KSerializer kSerializerM159911p = BuiltinSerializersKt.m159911p((KSerializer) arrayList.get(0), (KSerializer) arrayList.get(1), (KSerializer) arrayList.get(2));
            Intrinsics.m151742h(kSerializerM159911p, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
            return kSerializerM159911p;
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
        for (KSerializer kSerializer : arrayList) {
            Intrinsics.m151742h(kSerializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any?>");
            arrayList2.add(kSerializer);
        }
        return m159865c(serializersModule, cls, arrayList2);
    }

    /* JADX INFO: renamed from: f */
    static /* synthetic */ KSerializer m159868f(SerializersModule serializersModule, Type type, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = true;
        }
        return m159867e(serializersModule, type, z2);
    }

    /* JADX INFO: renamed from: g */
    public static final KSerializer m159869g(SerializersModule serializersModule, Type type) {
        Intrinsics.m151744j(serializersModule, "<this>");
        Intrinsics.m151744j(type, "type");
        return m159867e(serializersModule, type, false);
    }

    /* JADX INFO: renamed from: h */
    private static final KSerializer m159870h(SerializersModule serializersModule, Class cls, boolean z2) {
        KSerializer kSerializerM159860g;
        if (!cls.isArray() || cls.getComponentType().isPrimitive()) {
            Intrinsics.m151742h(cls, "null cannot be cast to non-null type java.lang.Class<kotlin.Any>");
            return m159865c(serializersModule, cls, CollectionsKt.m151042n());
        }
        Class<?> componentType = cls.getComponentType();
        Intrinsics.m151743i(componentType, "getComponentType(...)");
        if (z2) {
            kSerializerM159860g = SerializersKt.m159856c(serializersModule, componentType);
        } else {
            kSerializerM159860g = SerializersKt.m159860g(serializersModule, componentType);
            if (kSerializerM159860g == null) {
                return null;
            }
        }
        KClass kClassM151693e = JvmClassMappingKt.m151693e(componentType);
        Intrinsics.m151742h(kClassM151693e, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
        KSerializer kSerializerM159896a = BuiltinSerializersKt.m159896a(kClassM151693e, kSerializerM159860g);
        Intrinsics.m151742h(kSerializerM159896a, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
        return kSerializerM159896a;
    }
}
