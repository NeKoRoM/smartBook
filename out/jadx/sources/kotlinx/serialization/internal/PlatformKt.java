package kotlinx.serialization.internal;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Polymorphic;
import kotlinx.serialization.PolymorphicSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationException;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0002\b\t\u001a#\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a+\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001aM\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\r\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\n\b\u0001\u0010\t*\u0004\u0018\u00018\u0000*\u0012\u0012\u0004\u0012\u00028\u00010\nj\b\u0012\u0004\u0012\u00028\u0001`\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0011\u001a\u00020\u0010*\u0006\u0012\u0002\b\u00030\u0002H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0014\u001a\u00020\u0010*\u0006\u0012\u0002\b\u00030\u0013H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001aO\u0010\u0017\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\"\u0010\u0016\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00060\r\"\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0006H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001aO\u0010\u0019\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00132\"\u0010\u0016\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00060\r\"\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0006H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001aO\u0010\u001b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00132\"\u0010\u0016\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00060\r\"\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u001a\u001a%\u0010\u001c\u001a\u0004\u0018\u00010\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a#\u0010\u001e\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a#\u0010 \u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0002¢\u0006\u0004\b \u0010\u001f\u001aQ\u0010\"\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\"\b\b\u0000\u0010\u0001*\u00020\u00002\n\u0010!\u001a\u0006\u0012\u0002\b\u00030\u00132\"\u0010\u0016\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00060\r\"\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0006H\u0002¢\u0006\u0004\b\"\u0010\u001a\u001aM\u0010$\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010#\u001a\u00020\u00002\"\u0010\u0016\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00060\r\"\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0006H\u0002¢\u0006\u0004\b$\u0010%\u001a!\u0010(\u001a\u0004\u0018\u00010\u0000*\u0006\u0012\u0002\b\u00030\u00132\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)\u001a)\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0002¢\u0006\u0004\b*\u0010+\u001a+\u0010,\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0002¢\u0006\u0004\b,\u0010+\u001a\u001d\u0010.\u001a\u00020\u00032\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00000\u0002H\u0000¢\u0006\u0004\b.\u0010\u0005¨\u0006/"}, m150671d2 = {"", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/reflect/KClass;", "", CampaignEx.JSON_KEY_AD_K, "(Lkotlin/reflect/KClass;)Z", "Lkotlinx/serialization/KSerializer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/reflect/KClass;)Lkotlinx/serialization/KSerializer;", "E", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "eClass", "", CampaignEx.JSON_KEY_AD_Q, "(Ljava/util/ArrayList;Lkotlin/reflect/KClass;)[Ljava/lang/Object;", "", "o", "(Lkotlin/reflect/KClass;)Ljava/lang/Void;", "Ljava/lang/Class;", TtmlNode.TAG_P, "(Ljava/lang/Class;)Ljava/lang/Void;", "args", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/reflect/KClass;[Lkotlinx/serialization/KSerializer;)Lkotlinx/serialization/KSerializer;", "c", "(Ljava/lang/Class;[Lkotlinx/serialization/KSerializer;)Lkotlinx/serialization/KSerializer;", "f", "g", "(Ljava/lang/Class;)Ljava/lang/Object;", "l", "(Ljava/lang/Class;)Z", "m", "jClass", "j", "companion", "i", "(Ljava/lang/Object;[Lkotlinx/serialization/KSerializer;)Lkotlinx/serialization/KSerializer;", "", "companionName", "a", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;", "e", "(Ljava/lang/Class;)Lkotlinx/serialization/KSerializer;", "h", "rootClass", C13832nb.f102296q, "kotlinx-serialization-core"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PlatformKt {
    /* JADX INFO: renamed from: a */
    private static final Object m160204a(Class cls, String str) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final KSerializer m160205b(KClass kClass) {
        Intrinsics.m151744j(kClass, "<this>");
        return m160207d(kClass, new KSerializer[0]);
    }

    /* JADX INFO: renamed from: c */
    public static final KSerializer m160206c(Class cls, KSerializer... args) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.m151744j(cls, "<this>");
        Intrinsics.m151744j(args, "args");
        if (cls.isEnum() && m160215l(cls)) {
            return m160208e(cls);
        }
        KSerializer kSerializerM160213j = m160213j(cls, (KSerializer[]) Arrays.copyOf(args, args.length));
        if (kSerializerM160213j != null) {
            return kSerializerM160213j;
        }
        KSerializer kSerializerM160211h = m160211h(cls);
        if (kSerializerM160211h != null) {
            return kSerializerM160211h;
        }
        KSerializer kSerializerM160209f = m160209f(cls, (KSerializer[]) Arrays.copyOf(args, args.length));
        if (kSerializerM160209f != null) {
            return kSerializerM160209f;
        }
        if (m160216m(cls)) {
            return new PolymorphicSerializer(JvmClassMappingKt.m151693e(cls));
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final KSerializer m160207d(KClass kClass, KSerializer... args) {
        Intrinsics.m151744j(kClass, "<this>");
        Intrinsics.m151744j(args, "args");
        return m160206c(JvmClassMappingKt.m151690b(kClass), (KSerializer[]) Arrays.copyOf(args, args.length));
    }

    /* JADX INFO: renamed from: e */
    private static final KSerializer m160208e(Class cls) {
        Object[] enumConstants = cls.getEnumConstants();
        String canonicalName = cls.getCanonicalName();
        Intrinsics.m151743i(canonicalName, "getCanonicalName(...)");
        Intrinsics.m151742h(enumConstants, "null cannot be cast to non-null type kotlin.Array<out kotlin.Enum<*>>");
        return new EnumSerializer(canonicalName, (Enum[]) enumConstants);
    }

    /* JADX INFO: renamed from: f */
    private static final KSerializer m160209f(Class cls, KSerializer... kSerializerArr) {
        Field field;
        KSerializer kSerializerM160212i;
        Object objM160210g = m160210g(cls);
        if (objM160210g != null && (kSerializerM160212i = m160212i(objM160210g, (KSerializer[]) Arrays.copyOf(kSerializerArr, kSerializerArr.length))) != null) {
            return kSerializerM160212i;
        }
        try {
            Class<?>[] declaredClasses = cls.getDeclaredClasses();
            Intrinsics.m151743i(declaredClasses, "getDeclaredClasses(...)");
            int length = declaredClasses.length;
            int i3 = 0;
            Class<?> cls2 = null;
            boolean z2 = false;
            while (true) {
                if (i3 >= length) {
                    if (z2) {
                        break;
                    }
                } else {
                    Class<?> cls3 = declaredClasses[i3];
                    if (Intrinsics.m151739e(cls3.getSimpleName(), "$serializer")) {
                        if (!z2) {
                            z2 = true;
                            cls2 = cls3;
                        }
                    }
                    i3++;
                }
                cls2 = null;
                break;
            }
            Object obj = (cls2 == null || (field = cls2.getField("INSTANCE")) == null) ? null : field.get(null);
            if (obj instanceof KSerializer) {
                return (KSerializer) obj;
            }
            return null;
        } catch (NoSuchFieldException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    private static final Object m160210g(Class cls) {
        Class<?> cls2;
        Class<?>[] declaredClasses = cls.getDeclaredClasses();
        Intrinsics.m151743i(declaredClasses, "getDeclaredClasses(...)");
        int length = declaredClasses.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                cls2 = null;
                break;
            }
            cls2 = declaredClasses[i3];
            if (cls2.getAnnotation(NamedCompanion.class) != null) {
                break;
            }
            i3++;
        }
        if (cls2 == null) {
            return null;
        }
        String simpleName = cls2.getSimpleName();
        Intrinsics.m151743i(simpleName, "getSimpleName(...)");
        return m160204a(cls, simpleName);
    }

    /* JADX INFO: renamed from: h */
    private static final KSerializer m160211h(Class cls) throws IllegalAccessException, InvocationTargetException {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            return null;
        }
        int i3 = 0;
        if (StringsKt.m157971R(canonicalName, "java.", false, 2, null) || StringsKt.m157971R(canonicalName, "kotlin.", false, 2, null)) {
            return null;
        }
        Field[] declaredFields = cls.getDeclaredFields();
        Intrinsics.m151743i(declaredFields, "getDeclaredFields(...)");
        int length = declaredFields.length;
        Field field = null;
        int i4 = 0;
        boolean z2 = false;
        while (true) {
            if (i4 >= length) {
                if (!z2) {
                    break;
                }
                break;
            }
            Field field2 = declaredFields[i4];
            if (Intrinsics.m151739e(field2.getName(), "INSTANCE") && Intrinsics.m151739e(field2.getType(), cls) && Modifier.isStatic(field2.getModifiers())) {
                if (!z2) {
                    field = field2;
                    z2 = true;
                }
            }
            i4++;
            field = null;
            break;
        }
        if (field == null) {
            return null;
        }
        Object obj = field.get(null);
        Method[] methods = cls.getMethods();
        Intrinsics.m151743i(methods, "getMethods(...)");
        int length2 = methods.length;
        Method method = null;
        boolean z3 = false;
        while (true) {
            if (i3 >= length2) {
                if (!z3) {
                    break;
                }
                break;
            }
            Method method2 = methods[i3];
            if (Intrinsics.m151739e(method2.getName(), "serializer")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                Intrinsics.m151743i(parameterTypes, "getParameterTypes(...)");
                if (parameterTypes.length == 0 && Intrinsics.m151739e(method2.getReturnType(), KSerializer.class)) {
                    if (!z3) {
                        method = method2;
                        z3 = true;
                    }
                }
            }
            i3++;
            method = null;
            break;
        }
        if (method == null) {
            return null;
        }
        Object objInvoke = method.invoke(obj, null);
        if (objInvoke instanceof KSerializer) {
            return (KSerializer) objInvoke;
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    private static final KSerializer m160212i(Object obj, KSerializer... kSerializerArr) throws IllegalAccessException, InvocationTargetException {
        Class[] clsArr;
        try {
            if (kSerializerArr.length == 0) {
                clsArr = new Class[0];
            } else {
                int length = kSerializerArr.length;
                Class[] clsArr2 = new Class[length];
                for (int i3 = 0; i3 < length; i3++) {
                    clsArr2[i3] = KSerializer.class;
                }
                clsArr = clsArr2;
            }
            Object objInvoke = obj.getClass().getDeclaredMethod("serializer", (Class[]) Arrays.copyOf(clsArr, clsArr.length)).invoke(obj, Arrays.copyOf(kSerializerArr, kSerializerArr.length));
            if (objInvoke instanceof KSerializer) {
                return (KSerializer) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (InvocationTargetException e3) {
            Throwable cause = e3.getCause();
            if (cause == null) {
                throw e3;
            }
            String message = cause.getMessage();
            if (message == null) {
                message = e3.getMessage();
            }
            throw new InvocationTargetException(cause, message);
        }
    }

    /* JADX INFO: renamed from: j */
    private static final KSerializer m160213j(Class cls, KSerializer... kSerializerArr) {
        Object objM160204a = m160204a(cls, "Companion");
        if (objM160204a == null) {
            return null;
        }
        return m160212i(objM160204a, (KSerializer[]) Arrays.copyOf(kSerializerArr, kSerializerArr.length));
    }

    /* JADX INFO: renamed from: k */
    public static final boolean m160214k(KClass kClass) {
        Intrinsics.m151744j(kClass, "<this>");
        return JvmClassMappingKt.m151690b(kClass).isInterface();
    }

    /* JADX INFO: renamed from: l */
    private static final boolean m160215l(Class cls) {
        return cls.getAnnotation(Serializable.class) == null && cls.getAnnotation(Polymorphic.class) == null;
    }

    /* JADX INFO: renamed from: m */
    private static final boolean m160216m(Class cls) {
        if (cls.getAnnotation(Polymorphic.class) != null) {
            return true;
        }
        Serializable serializable = (Serializable) cls.getAnnotation(Serializable.class);
        return serializable != null && Intrinsics.m151739e(Reflection.m151767b(serializable.with()), Reflection.m151767b(PolymorphicSerializer.class));
    }

    /* JADX INFO: renamed from: n */
    public static final boolean m160217n(KClass rootClass) {
        Intrinsics.m151744j(rootClass, "rootClass");
        return JvmClassMappingKt.m151690b(rootClass).isArray();
    }

    /* JADX INFO: renamed from: o */
    public static final Void m160218o(KClass kClass) {
        Intrinsics.m151744j(kClass, "<this>");
        Platform_commonKt.m160226f(kClass);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: p */
    public static final Void m160219p(Class cls) {
        Intrinsics.m151744j(cls, "<this>");
        throw new SerializationException(Platform_commonKt.m160225e(JvmClassMappingKt.m151693e(cls)));
    }

    /* JADX INFO: renamed from: q */
    public static final Object[] m160220q(ArrayList arrayList, KClass eClass) {
        Intrinsics.m151744j(arrayList, "<this>");
        Intrinsics.m151744j(eClass, "eClass");
        Object objNewInstance = Array.newInstance((Class<?>) JvmClassMappingKt.m151690b(eClass), arrayList.size());
        Intrinsics.m151742h(objNewInstance, "null cannot be cast to non-null type kotlin.Array<E of kotlinx.serialization.internal.PlatformKt.toNativeArrayImpl>");
        Object[] array = arrayList.toArray((Object[]) objNewInstance);
        Intrinsics.m151743i(array, "toArray(...)");
        return array;
    }
}
