package kotlinx.serialization.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KTypeProjection;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a!\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\u0006*\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\u000b\u001a\u00020\n*\u0006\u0012\u0002\b\u00030\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\r\u001a\u00020\u0002*\u0006\u0012\u0002\b\u00030\tH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0019\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\t*\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0017\u001a\u00020\u0012*\u00020\u0016H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\"\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00000\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019¨\u0006\u001b"}, m150671d2 = {"Lkotlinx/serialization/descriptors/SerialDescriptor;", "", "", "a", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Ljava/util/Set;", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/List;)[Lkotlinx/serialization/descriptors/SerialDescriptor;", "Lkotlin/reflect/KClass;", "", "f", "(Lkotlin/reflect/KClass;)Ljava/lang/Void;", "e", "(Lkotlin/reflect/KClass;)Ljava/lang/String;", "className", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/reflect/KType;", "", "c", "(Lkotlin/reflect/KType;)Lkotlin/reflect/KClass;", "Lkotlin/reflect/KTypeProjection;", "g", "(Lkotlin/reflect/KTypeProjection;)Lkotlin/reflect/KType;", "[Lkotlinx/serialization/descriptors/SerialDescriptor;", "EMPTY_DESCRIPTOR_ARRAY", "kotlinx-serialization-core"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Platform_commonKt {

    /* JADX INFO: renamed from: a */
    private static final SerialDescriptor[] f182718a = new SerialDescriptor[0];

    /* JADX INFO: renamed from: a */
    public static final Set m160221a(SerialDescriptor serialDescriptor) {
        Intrinsics.m151744j(serialDescriptor, "<this>");
        if (serialDescriptor instanceof CachedNames) {
            return ((CachedNames) serialDescriptor).mo159943a();
        }
        HashSet hashSet = new HashSet(serialDescriptor.getElementsCount());
        int elementsCount = serialDescriptor.getElementsCount();
        for (int i3 = 0; i3 < elementsCount; i3++) {
            hashSet.add(serialDescriptor.mo55171f(i3));
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: b */
    public static final SerialDescriptor[] m160222b(List list) {
        SerialDescriptor[] serialDescriptorArr;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            list = null;
        }
        return (list == null || (serialDescriptorArr = (SerialDescriptor[]) list.toArray(new SerialDescriptor[0])) == null) ? f182718a : serialDescriptorArr;
    }

    /* JADX INFO: renamed from: c */
    public static final KClass m160223c(KType kType) {
        Intrinsics.m151744j(kType, "<this>");
        KClassifier kClassifierMo151824f = kType.mo151824f();
        if (kClassifierMo151824f instanceof KClass) {
            return (KClass) kClassifierMo151824f;
        }
        if (!(kClassifierMo151824f instanceof KTypeParameter)) {
            throw new IllegalArgumentException("Only KClass supported as classifier, got " + kClassifierMo151824f);
        }
        throw new IllegalArgumentException("Captured type parameter " + kClassifierMo151824f + " from generic non-reified function. Such functionality cannot be supported because " + kClassifierMo151824f + " is erased, either specify serializer explicitly or make calling function inline with reified " + kClassifierMo151824f + '.');
    }

    /* JADX INFO: renamed from: d */
    public static final String m160224d(String className) {
        Intrinsics.m151744j(className, "className");
        return "Serializer for class '" + className + "' is not found.\nPlease ensure that class is marked as '@Serializable' and that the serialization compiler plugin is applied.\n";
    }

    /* JADX INFO: renamed from: e */
    public static final String m160225e(KClass kClass) {
        Intrinsics.m151744j(kClass, "<this>");
        String strMo151714I = kClass.mo151714I();
        if (strMo151714I == null) {
            strMo151714I = "<local class name not available>";
        }
        return m160224d(strMo151714I);
    }

    /* JADX INFO: renamed from: f */
    public static final Void m160226f(KClass kClass) {
        Intrinsics.m151744j(kClass, "<this>");
        throw new SerializationException(m160225e(kClass));
    }

    /* JADX INFO: renamed from: g */
    public static final KType m160227g(KTypeProjection kTypeProjection) {
        Intrinsics.m151744j(kTypeProjection, "<this>");
        KType kTypeM151940c = kTypeProjection.m151940c();
        if (kTypeM151940c != null) {
            return kTypeM151940c;
        }
        throw new IllegalArgumentException(("Star projections in type arguments are not allowed, but had " + kTypeProjection.m151940c()).toString());
    }
}
