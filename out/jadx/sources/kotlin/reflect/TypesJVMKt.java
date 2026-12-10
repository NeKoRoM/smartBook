package kotlin.reflect;

import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.KTypeBase;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u001a)\u0010\u000b\u001a\u00020\u00032\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u0010\"\u001e\u0010\u0015\u001a\u00020\u0003*\u00020\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012\"\u001e\u0010\u0015\u001a\u00020\u0003*\u00020\t8BX\u0083\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m150671d2 = {"Lkotlin/reflect/KType;", "", "forceWrapper", "Ljava/lang/reflect/Type;", "c", "(Lkotlin/reflect/KType;Z)Ljava/lang/reflect/Type;", "Ljava/lang/Class;", "jClass", "", "Lkotlin/reflect/KTypeProjection;", "arguments", "e", "(Ljava/lang/Class;Ljava/util/List;)Ljava/lang/reflect/Type;", "type", "", "h", "(Ljava/lang/reflect/Type;)Ljava/lang/String;", "f", "(Lkotlin/reflect/KType;)Ljava/lang/reflect/Type;", "getJavaType$annotations", "(Lkotlin/reflect/KType;)V", "javaType", "g", "(Lkotlin/reflect/KTypeProjection;)Ljava/lang/reflect/Type;", "(Lkotlin/reflect/KTypeProjection;)V", "kotlin-stdlib"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TypesJVMKt {

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f176105a;

        static {
            int[] iArr = new int[KVariance.values().length];
            try {
                iArr[KVariance.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KVariance.INVARIANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KVariance.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f176105a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Type m151951c(KType kType, boolean z2) {
        KClassifier kClassifierMo151824f = kType.mo151824f();
        if (kClassifierMo151824f instanceof KTypeParameter) {
            return new TypeVariableImpl((KTypeParameter) kClassifierMo151824f);
        }
        if (!(kClassifierMo151824f instanceof KClass)) {
            throw new UnsupportedOperationException("Unsupported type classifier: " + kType);
        }
        KClass kClass = (KClass) kClassifierMo151824f;
        Class clsM151691c = z2 ? JvmClassMappingKt.m151691c(kClass) : JvmClassMappingKt.m151690b(kClass);
        List listMo151825k = kType.mo151825k();
        if (listMo151825k.isEmpty()) {
            return clsM151691c;
        }
        if (!clsM151691c.isArray()) {
            return m151953e(clsM151691c, listMo151825k);
        }
        if (clsM151691c.getComponentType().isPrimitive()) {
            return clsM151691c;
        }
        KTypeProjection kTypeProjection = (KTypeProjection) CollectionsKt.m151113a1(listMo151825k);
        if (kTypeProjection == null) {
            throw new IllegalArgumentException("kotlin.Array must have exactly one type argument: " + kType);
        }
        KVariance variance = kTypeProjection.getVariance();
        KType type = kTypeProjection.getType();
        int i3 = variance == null ? -1 : WhenMappings.f176105a[variance.ordinal()];
        if (i3 == -1 || i3 == 1) {
            return clsM151691c;
        }
        if (i3 != 2 && i3 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        Intrinsics.m151741g(type);
        Type typeM151952d = m151952d(type, false, 1, null);
        return typeM151952d instanceof Class ? clsM151691c : new GenericArrayTypeImpl(typeM151952d);
    }

    /* JADX INFO: renamed from: d */
    static /* synthetic */ Type m151952d(KType kType, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = false;
        }
        return m151951c(kType, z2);
    }

    /* JADX INFO: renamed from: e */
    private static final Type m151953e(Class cls, List list) {
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(m151955g((KTypeProjection) it.next()));
            }
            return new ParameterizedTypeImpl(cls, null, arrayList);
        }
        if (Modifier.isStatic(cls.getModifiers())) {
            List list3 = list;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(list3, 10));
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                arrayList2.add(m151955g((KTypeProjection) it2.next()));
            }
            return new ParameterizedTypeImpl(cls, declaringClass, arrayList2);
        }
        int length = cls.getTypeParameters().length;
        Type typeM151953e = m151953e(declaringClass, list.subList(length, list.size()));
        List listSubList = list.subList(0, length);
        ArrayList arrayList3 = new ArrayList(CollectionsKt.m151055y(listSubList, 10));
        Iterator it3 = listSubList.iterator();
        while (it3.hasNext()) {
            arrayList3.add(m151955g((KTypeProjection) it3.next()));
        }
        return new ParameterizedTypeImpl(cls, typeM151953e, arrayList3);
    }

    /* JADX INFO: renamed from: f */
    public static final Type m151954f(KType kType) {
        Type typeMo151761c;
        Intrinsics.m151744j(kType, "<this>");
        return (!(kType instanceof KTypeBase) || (typeMo151761c = ((KTypeBase) kType).mo151761c()) == null) ? m151952d(kType, false, 1, null) : typeMo151761c;
    }

    /* JADX INFO: renamed from: g */
    private static final Type m151955g(KTypeProjection kTypeProjection) {
        KVariance kVarianceM151941d = kTypeProjection.m151941d();
        if (kVarianceM151941d == null) {
            return WildcardTypeImpl.f176107d.m151959a();
        }
        KType kTypeM151940c = kTypeProjection.m151940c();
        Intrinsics.m151741g(kTypeM151940c);
        int i3 = WhenMappings.f176105a[kVarianceM151941d.ordinal()];
        if (i3 == 1) {
            return new WildcardTypeImpl(null, m151951c(kTypeM151940c, true));
        }
        if (i3 == 2) {
            return m151951c(kTypeM151940c, true);
        }
        if (i3 == 3) {
            return new WildcardTypeImpl(m151951c(kTypeM151940c, true), null);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final String m151956h(Type type) {
        String name;
        if (!(type instanceof Class)) {
            return type.toString();
        }
        Class cls = (Class) type;
        if (cls.isArray()) {
            Sequence sequenceI = SequencesKt.m157785i(type, TypesJVMKt$typeToString$unwrap$1.f176106b);
            name = ((Class) SequencesKt.m157795C(sequenceI)).getName() + StringsKt.m157959F(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, SequencesKt.m157813p(sequenceI));
        } else {
            name = cls.getName();
        }
        Intrinsics.m151741g(name);
        return name;
    }
}
