package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function10;
import kotlin.jvm.functions.Function11;
import kotlin.jvm.functions.Function12;
import kotlin.jvm.functions.Function13;
import kotlin.jvm.functions.Function14;
import kotlin.jvm.functions.Function15;
import kotlin.jvm.functions.Function16;
import kotlin.jvm.functions.Function17;
import kotlin.jvm.functions.Function18;
import kotlin.jvm.functions.Function19;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function20;
import kotlin.jvm.functions.Function21;
import kotlin.jvm.functions.Function22;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.functions.Function9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes14.dex */
@SourceDebugExtension
public final class ReflectClassUtilKt {

    /* JADX INFO: renamed from: a */
    private static final List f177202a;

    /* JADX INFO: renamed from: b */
    private static final Map f177203b;

    /* JADX INFO: renamed from: c */
    private static final Map f177204c;

    /* JADX INFO: renamed from: d */
    private static final Map f177205d;

    static {
        int i3 = 0;
        List listQ = CollectionsKt.m151045q(Reflection.m151767b(Boolean.TYPE), Reflection.m151767b(Byte.TYPE), Reflection.m151767b(Character.TYPE), Reflection.m151767b(Double.TYPE), Reflection.m151767b(Float.TYPE), Reflection.m151767b(Integer.TYPE), Reflection.m151767b(Long.TYPE), Reflection.m151767b(Short.TYPE));
        f177202a = listQ;
        List<KClass> list = listQ;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        for (KClass kClass : list) {
            arrayList.add(TuplesKt.m150704a(JvmClassMappingKt.m151691c(kClass), JvmClassMappingKt.m151692d(kClass)));
        }
        f177203b = MapsKt.m151221z(arrayList);
        List<KClass> list2 = f177202a;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(list2, 10));
        for (KClass kClass2 : list2) {
            arrayList2.add(TuplesKt.m150704a(JvmClassMappingKt.m151692d(kClass2), JvmClassMappingKt.m151691c(kClass2)));
        }
        f177204c = MapsKt.m151221z(arrayList2);
        List listQ2 = CollectionsKt.m151045q(Function0.class, Function1.class, Function2.class, Function3.class, Function4.class, Function5.class, Function6.class, Function7.class, Function8.class, Function9.class, Function10.class, Function11.class, Function12.class, Function13.class, Function14.class, Function15.class, Function16.class, Function17.class, Function18.class, Function19.class, Function20.class, Function21.class, Function22.class);
        ArrayList arrayList3 = new ArrayList(CollectionsKt.m151055y(listQ2, 10));
        for (Object obj : listQ2) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            arrayList3.add(TuplesKt.m150704a((Class) obj, Integer.valueOf(i3)));
            i3 = i4;
        }
        f177205d = MapsKt.m151221z(arrayList3);
    }

    /* JADX INFO: renamed from: a */
    public static final ClassId m153214a(Class cls) {
        ClassId classIdM155619m;
        ClassId classIdM153214a;
        Intrinsics.m151744j(cls, "<this>");
        if (cls.isPrimitive()) {
            throw new IllegalArgumentException("Can't compute ClassId for primitive type: " + cls);
        }
        if (cls.isArray()) {
            throw new IllegalArgumentException("Can't compute ClassId for array type: " + cls);
        }
        if (cls.getEnclosingMethod() == null && cls.getEnclosingConstructor() == null) {
            String simpleName = cls.getSimpleName();
            Intrinsics.m151743i(simpleName, "simpleName");
            if (simpleName.length() != 0) {
                Class<?> declaringClass = cls.getDeclaringClass();
                if (declaringClass == null || (classIdM153214a = m153214a(declaringClass)) == null || (classIdM155619m = classIdM153214a.m155622d(Name.m155663g(cls.getSimpleName()))) == null) {
                    classIdM155619m = ClassId.m155619m(new FqName(cls.getName()));
                }
                Intrinsics.m151743i(classIdM155619m, "declaringClass?.classId?…Id.topLevel(FqName(name))");
                return classIdM155619m;
            }
        }
        FqName fqName = new FqName(cls.getName());
        return new ClassId(fqName.m155634e(), FqName.m155630k(fqName.m155636g()), true);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: b */
    public static final String m153215b(Class cls) {
        Intrinsics.m151744j(cls, "<this>");
        if (!cls.isPrimitive()) {
            if (cls.isArray()) {
                String name = cls.getName();
                Intrinsics.m151743i(name, "name");
                return StringsKt.m157962I(name, '.', '/', false, 4, null);
            }
            StringBuilder sb = new StringBuilder();
            sb.append('L');
            String name2 = cls.getName();
            Intrinsics.m151743i(name2, "name");
            sb.append(StringsKt.m157962I(name2, '.', '/', false, 4, null));
            sb.append(';');
            return sb.toString();
        }
        String name3 = cls.getName();
        switch (name3.hashCode()) {
            case -1325958191:
                if (name3.equals("double")) {
                    return "D";
                }
                break;
            case 104431:
                if (name3.equals("int")) {
                    return "I";
                }
                break;
            case 3039496:
                if (name3.equals("byte")) {
                    return "B";
                }
                break;
            case 3052374:
                if (name3.equals("char")) {
                    return "C";
                }
                break;
            case 3327612:
                if (name3.equals("long")) {
                    return "J";
                }
                break;
            case 3625364:
                if (name3.equals("void")) {
                    return "V";
                }
                break;
            case 64711720:
                if (name3.equals("boolean")) {
                    return "Z";
                }
                break;
            case 97526364:
                if (name3.equals("float")) {
                    return "F";
                }
                break;
            case 109413500:
                if (name3.equals("short")) {
                    return "S";
                }
                break;
        }
        throw new IllegalArgumentException("Unsupported primitive type: " + cls);
    }

    /* JADX INFO: renamed from: c */
    public static final Integer m153216c(Class cls) {
        Intrinsics.m151744j(cls, "<this>");
        return (Integer) f177205d.get(cls);
    }

    /* JADX INFO: renamed from: d */
    public static final List m153217d(Type type) {
        Intrinsics.m151744j(type, "<this>");
        if (!(type instanceof ParameterizedType)) {
            return CollectionsKt.m151042n();
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        if (parameterizedType.getOwnerType() != null) {
            return SequencesKt.m157807O(SequencesKt.m157820w(SequencesKt.m157785i(type, new Function1<ParameterizedType, ParameterizedType>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt$parameterizedTypeArguments$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final ParameterizedType invoke(ParameterizedType it) {
                    Intrinsics.m151744j(it, "it");
                    Type ownerType = it.getOwnerType();
                    if (ownerType instanceof ParameterizedType) {
                        return (ParameterizedType) ownerType;
                    }
                    return null;
                }
            }), new Function1<ParameterizedType, Sequence<? extends Type>>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt$parameterizedTypeArguments$2
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Sequence invoke(ParameterizedType it) {
                    Intrinsics.m151744j(it, "it");
                    Type[] actualTypeArguments = it.getActualTypeArguments();
                    Intrinsics.m151743i(actualTypeArguments, "it.actualTypeArguments");
                    return ArraysKt.m150968c0(actualTypeArguments);
                }
            }));
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        Intrinsics.m151743i(actualTypeArguments, "actualTypeArguments");
        return ArraysKt.m151013y1(actualTypeArguments);
    }

    /* JADX INFO: renamed from: e */
    public static final Class m153218e(Class cls) {
        Intrinsics.m151744j(cls, "<this>");
        return (Class) f177203b.get(cls);
    }

    /* JADX INFO: renamed from: f */
    public static final ClassLoader m153219f(Class cls) {
        Intrinsics.m151744j(cls, "<this>");
        ClassLoader classLoader = cls.getClassLoader();
        if (classLoader != null) {
            return classLoader;
        }
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        Intrinsics.m151743i(systemClassLoader, "getSystemClassLoader()");
        return systemClassLoader;
    }

    /* JADX INFO: renamed from: g */
    public static final Class m153220g(Class cls) {
        Intrinsics.m151744j(cls, "<this>");
        return (Class) f177204c.get(cls);
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m153221h(Class cls) {
        Intrinsics.m151744j(cls, "<this>");
        return Enum.class.isAssignableFrom(cls);
    }
}
