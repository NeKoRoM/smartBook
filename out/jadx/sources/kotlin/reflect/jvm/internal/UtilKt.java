package kotlin.reflect.jvm.internal;

import com.json.C14170v8;
import com.kursx.smartbook.p211db.model.Word;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference;
import kotlin.jvm.internal.RepeatableContainer;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KCallable;
import kotlin.reflect.KType;
import kotlin.reflect.KVisibility;
import kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectAnnotationSource;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectJavaClassFinderKt;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectKotlinClass;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.RuntimeModuleData;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.RuntimeSourceElementFactory;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaAnnotation;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaElement;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinarySourceElement;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AnnotationValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ErrorValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.KClassValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.NullValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.TypedArrayValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationContext;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a/\u0010\n\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a5\u0010\u000f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0001*\u0006\u0012\u0002\b\u00030\u0001H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0014*\u00020\u0013H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0019\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018*\u00020\u0017H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018*\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0015\u0010\u001f\u001a\u0004\u0018\u00010\u0019*\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 \u001a!\u0010#\u001a\u0004\u0018\u00010\"*\u0006\u0012\u0002\b\u00030!2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010$\u001a\u001d\u0010&\u001a\u0004\u0018\u00010\"*\u00020%2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010'\u001a\u0017\u0010)\u001a\u0004\u0018\u00010(*\u0004\u0018\u00010\"H\u0000¢\u0006\u0004\b)\u0010*\u001a\u001b\u0010,\u001a\b\u0012\u0002\b\u0003\u0018\u00010+*\u0004\u0018\u00010\"H\u0000¢\u0006\u0004\b,\u0010-\u001a\u001b\u0010/\u001a\b\u0012\u0002\b\u0003\u0018\u00010.*\u0004\u0018\u00010\"H\u0000¢\u0006\u0004\b/\u00100\u001a\u0019\u00103\u001a\u0004\u0018\u00010\"2\u0006\u00102\u001a\u000201H\u0000¢\u0006\u0004\b3\u00104\u001an\u0010E\u001a\u00028\u0001\"\b\b\u0000\u00106*\u000205\"\b\b\u0001\u00108*\u0002072\n\u00109\u001a\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010:\u001a\u00028\u00002\u0006\u0010<\u001a\u00020;2\u0006\u0010>\u001a\u00020=2\u0006\u0010@\u001a\u00020?2\u001d\u0010D\u001a\u0019\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010A¢\u0006\u0002\bCH\u0000¢\u0006\u0004\bE\u0010F\u001a'\u0010J\u001a\u00028\u0000\"\u0004\b\u0000\u0010G2\f\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00000HH\u0080\bø\u0001\u0000¢\u0006\u0004\bJ\u0010K\"\u001a\u0010P\u001a\u00020L8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b&\u0010M\u001a\u0004\bN\u0010O\"\u0018\u0010U\u001a\u00020R*\u00020Q8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bS\u0010T\"\u001a\u0010Y\u001a\u0004\u0018\u00010V*\u0002078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bW\u0010X\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006Z"}, m150671d2 = {"Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;", "Ljava/lang/Class;", TtmlNode.TAG_P, "(Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Ljava/lang/Class;", "Ljava/lang/ClassLoader;", "classLoader", "Lkotlin/reflect/jvm/internal/impl/name/ClassId;", "kotlinClassId", "", "arrayDimensions", "m", "(Ljava/lang/ClassLoader;Lkotlin/reflect/jvm/internal/impl/name/ClassId;I)Ljava/lang/Class;", "", HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, "className", "l", "(Ljava/lang/ClassLoader;Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/Class;", "f", "(Ljava/lang/Class;)Ljava/lang/Class;", "Lkotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;", "Lkotlin/reflect/KVisibility;", CampaignEx.JSON_KEY_AD_Q, "(Lkotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;)Lkotlin/reflect/KVisibility;", "Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;", "", "", "e", "(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;)Ljava/util/List;", "s", "(Ljava/util/List;)Ljava/util/List;", "Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;", "o", "(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;)Ljava/lang/annotation/Annotation;", "Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;", "", "r", "(Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;Ljava/lang/ClassLoader;)Ljava/lang/Object;", "Lkotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue;", "a", "(Lkotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue;Ljava/lang/ClassLoader;)Ljava/lang/Object;", "Lkotlin/reflect/jvm/internal/KFunctionImpl;", "c", "(Ljava/lang/Object;)Lkotlin/reflect/jvm/internal/KFunctionImpl;", "Lkotlin/reflect/jvm/internal/KPropertyImpl;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/Object;)Lkotlin/reflect/jvm/internal/KPropertyImpl;", "Lkotlin/reflect/jvm/internal/KCallableImpl;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;)Lkotlin/reflect/jvm/internal/KCallableImpl;", "Ljava/lang/reflect/Type;", "type", "g", "(Ljava/lang/reflect/Type;)Ljava/lang/Object;", "Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;", "M", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;", "D", "moduleAnchor", "proto", "Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;", "nameResolver", "Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;", "typeTable", "Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/BinaryVersion;", "metadataVersion", "Lkotlin/Function2;", "Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer;", "Lkotlin/ExtensionFunctionType;", "createDescriptor", "deserializeToDescriptor", "(Ljava/lang/Class;Lorg/jetbrains/kotlin/protobuf/MessageLite;Lorg/jetbrains/kotlin/metadata/deserialization/NameResolver;Lorg/jetbrains/kotlin/metadata/deserialization/TypeTable;Lorg/jetbrains/kotlin/metadata/deserialization/BinaryVersion;Lkotlin/jvm/functions/Function2;)Lorg/jetbrains/kotlin/descriptors/CallableDescriptor;", "R", "Lkotlin/Function0;", "block", "reflectionCall", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Lkotlin/reflect/jvm/internal/impl/name/FqName;", "Lkotlin/reflect/jvm/internal/impl/name/FqName;", "getJVM_STATIC", "()Lorg/jetbrains/kotlin/name/FqName;", "JVM_STATIC", "Lkotlin/reflect/KType;", "", CampaignEx.JSON_KEY_AD_K, "(Lkotlin/reflect/KType;)Z", "isInlineClassType", "Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;", "getInstanceReceiverParameter", "(Lorg/jetbrains/kotlin/descriptors/CallableDescriptor;)Lorg/jetbrains/kotlin/descriptors/ReceiverParameterDescriptor;", "instanceReceiverParameter", "kotlin-reflection"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class UtilKt {

    /* JADX INFO: renamed from: a */
    private static final FqName f176360a = new FqName("kotlin.jvm.JvmStatic");

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f176361a;

        static {
            int[] iArr = new int[PrimitiveType.values().length];
            try {
                iArr[PrimitiveType.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PrimitiveType.CHAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PrimitiveType.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PrimitiveType.SHORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PrimitiveType.INT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PrimitiveType.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PrimitiveType.LONG.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[PrimitiveType.DOUBLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f176361a = iArr;
        }
    }

    /* JADX WARN: Incorrect type for immutable var: ssa=boolean[], code=short[], for r7v12, types: [boolean[]] */
    /* JADX WARN: Incorrect type for immutable var: ssa=byte[], code=short[], for r7v14, types: [byte[]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r7v16, types: [int[]] */
    /* JADX WARN: Type inference failed for: r7v17, types: [float[]] */
    /* JADX WARN: Type inference failed for: r7v18, types: [long[]] */
    /* JADX WARN: Type inference failed for: r7v20, types: [double[]] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object[]] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final Object m152279a(ArrayValue arrayValue, ClassLoader classLoader) {
        KotlinType kotlinTypeM156606c;
        Class clsM152292n;
        short[] sArr;
        TypedArrayValue typedArrayValue = arrayValue instanceof TypedArrayValue ? (TypedArrayValue) arrayValue : null;
        if (typedArrayValue == null || (kotlinTypeM156606c = typedArrayValue.m156606c()) == null) {
            return null;
        }
        Iterable iterable = (Iterable) arrayValue.mo156566b();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(m152296r((ConstantValue) it.next(), classLoader));
        }
        PrimitiveType primitiveTypeM152381N = KotlinBuiltIns.m152381N(kotlinTypeM156606c);
        int i3 = 0;
        switch (primitiveTypeM152381N == null ? -1 : WhenMappings.f176361a[primitiveTypeM152381N.ordinal()]) {
            case -1:
                if (!KotlinBuiltIns.m152390c0(kotlinTypeM156606c)) {
                    throw new IllegalStateException(("Not an array type: " + kotlinTypeM156606c).toString());
                }
                KotlinType type = ((TypeProjection) CollectionsKt.m151111Y0(kotlinTypeM156606c.mo156537H0())).getType();
                Intrinsics.m151743i(type, "type.arguments.single().type");
                ClassifierDescriptor classifierDescriptorMo152538d = type.mo156539J0().mo152538d();
                ClassDescriptor classDescriptor = classifierDescriptorMo152538d instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo152538d : null;
                if (classDescriptor == null) {
                    throw new IllegalStateException(("Not a class type: " + type).toString());
                }
                if (KotlinBuiltIns.m152413v0(type)) {
                    int size = ((List) arrayValue.mo156566b()).size();
                    sArr = new String[size];
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.String");
                        sArr[i3] = obj;
                        i3++;
                    }
                } else if (KotlinBuiltIns.m152401l0(classDescriptor)) {
                    int size2 = ((List) arrayValue.mo156566b()).size();
                    sArr = new Class[size2];
                    while (i3 < size2) {
                        Object obj2 = arrayList.get(i3);
                        Intrinsics.m151742h(obj2, "null cannot be cast to non-null type java.lang.Class<*>");
                        sArr[i3] = obj2;
                        i3++;
                    }
                } else {
                    ClassId classIdM156622k = DescriptorUtilsKt.m156622k(classDescriptor);
                    if (classIdM156622k == null || (clsM152292n = m152292n(classLoader, classIdM156622k, 0, 4, null)) == null) {
                        return null;
                    }
                    Object objNewInstance = Array.newInstance((Class<?>) clsM152292n, ((List) arrayValue.mo156566b()).size());
                    Intrinsics.m151742h(objNewInstance, "null cannot be cast to non-null type kotlin.Array<in kotlin.Any?>");
                    sArr = (Object[]) objNewInstance;
                    int size3 = arrayList.size();
                    while (i3 < size3) {
                        sArr[i3] = arrayList.get(i3);
                        i3++;
                    }
                }
                return sArr;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                int size4 = ((List) arrayValue.mo156566b()).size();
                sArr = new boolean[size4];
                while (i3 < size4) {
                    Object obj3 = arrayList.get(i3);
                    Intrinsics.m151742h(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                    sArr[i3] = ((Boolean) obj3).booleanValue();
                    i3++;
                }
                return sArr;
            case 2:
                int size5 = ((List) arrayValue.mo156566b()).size();
                sArr = new char[size5];
                while (i3 < size5) {
                    Object obj4 = arrayList.get(i3);
                    Intrinsics.m151742h(obj4, "null cannot be cast to non-null type kotlin.Char");
                    sArr[i3] = ((Character) obj4).charValue();
                    i3++;
                }
                return sArr;
            case 3:
                int size6 = ((List) arrayValue.mo156566b()).size();
                sArr = new byte[size6];
                while (i3 < size6) {
                    Object obj5 = arrayList.get(i3);
                    Intrinsics.m151742h(obj5, "null cannot be cast to non-null type kotlin.Byte");
                    sArr[i3] = ((Byte) obj5).byteValue();
                    i3++;
                }
                return sArr;
            case 4:
                int size7 = ((List) arrayValue.mo156566b()).size();
                sArr = new short[size7];
                while (i3 < size7) {
                    Object obj6 = arrayList.get(i3);
                    Intrinsics.m151742h(obj6, "null cannot be cast to non-null type kotlin.Short");
                    sArr[i3] = ((Short) obj6).shortValue();
                    i3++;
                }
                return sArr;
            case 5:
                int size8 = ((List) arrayValue.mo156566b()).size();
                sArr = new int[size8];
                while (i3 < size8) {
                    Object obj7 = arrayList.get(i3);
                    Intrinsics.m151742h(obj7, "null cannot be cast to non-null type kotlin.Int");
                    sArr[i3] = ((Integer) obj7).intValue();
                    i3++;
                }
                return sArr;
            case 6:
                int size9 = ((List) arrayValue.mo156566b()).size();
                sArr = new float[size9];
                while (i3 < size9) {
                    Object obj8 = arrayList.get(i3);
                    Intrinsics.m151742h(obj8, "null cannot be cast to non-null type kotlin.Float");
                    sArr[i3] = ((Float) obj8).floatValue();
                    i3++;
                }
                return sArr;
            case 7:
                int size10 = ((List) arrayValue.mo156566b()).size();
                sArr = new long[size10];
                while (i3 < size10) {
                    Object obj9 = arrayList.get(i3);
                    Intrinsics.m151742h(obj9, "null cannot be cast to non-null type kotlin.Long");
                    sArr[i3] = ((Long) obj9).longValue();
                    i3++;
                }
                return sArr;
            case 8:
                int size11 = ((List) arrayValue.mo156566b()).size();
                sArr = new double[size11];
                while (i3 < size11) {
                    Object obj10 = arrayList.get(i3);
                    Intrinsics.m151742h(obj10, "null cannot be cast to non-null type kotlin.Double");
                    sArr[i3] = ((Double) obj10).doubleValue();
                    i3++;
                }
                return sArr;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final KCallableImpl m152280b(Object obj) {
        KCallableImpl kCallableImpl = obj instanceof KCallableImpl ? (KCallableImpl) obj : null;
        if (kCallableImpl != null) {
            return kCallableImpl;
        }
        KFunctionImpl kFunctionImplM152281c = m152281c(obj);
        return kFunctionImplM152281c != null ? kFunctionImplM152281c : m152282d(obj);
    }

    /* JADX INFO: renamed from: c */
    public static final KFunctionImpl m152281c(Object obj) {
        KFunctionImpl kFunctionImpl = obj instanceof KFunctionImpl ? (KFunctionImpl) obj : null;
        if (kFunctionImpl != null) {
            return kFunctionImpl;
        }
        FunctionReference functionReference = obj instanceof FunctionReference ? (FunctionReference) obj : null;
        KCallable kCallableCompute = functionReference != null ? functionReference.compute() : null;
        if (kCallableCompute instanceof KFunctionImpl) {
            return (KFunctionImpl) kCallableCompute;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final KPropertyImpl m152282d(Object obj) {
        KPropertyImpl kPropertyImpl = obj instanceof KPropertyImpl ? (KPropertyImpl) obj : null;
        if (kPropertyImpl != null) {
            return kPropertyImpl;
        }
        PropertyReference propertyReference = obj instanceof PropertyReference ? (PropertyReference) obj : null;
        KCallable kCallableCompute = propertyReference != null ? propertyReference.compute() : null;
        if (kCallableCompute instanceof KPropertyImpl) {
            return (KPropertyImpl) kCallableCompute;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static final List m152283e(Annotated annotated) {
        Annotation annotationM152293o;
        Intrinsics.m151744j(annotated, "<this>");
        Annotations annotations = annotated.getAnnotations();
        ArrayList arrayList = new ArrayList();
        for (AnnotationDescriptor annotationDescriptor : annotations) {
            SourceElement sourceElementMo152851f = annotationDescriptor.mo152851f();
            if (sourceElementMo152851f instanceof ReflectAnnotationSource) {
                annotationM152293o = ((ReflectAnnotationSource) sourceElementMo152851f).m153155d();
            } else if (sourceElementMo152851f instanceof RuntimeSourceElementFactory.RuntimeSourceElement) {
                ReflectJavaElement reflectJavaElementMo153189c = ((RuntimeSourceElementFactory.RuntimeSourceElement) sourceElementMo152851f).mo153189c();
                ReflectJavaAnnotation reflectJavaAnnotation = reflectJavaElementMo153189c instanceof ReflectJavaAnnotation ? (ReflectJavaAnnotation) reflectJavaElementMo153189c : null;
                annotationM152293o = reflectJavaAnnotation != null ? reflectJavaAnnotation.m153225P() : null;
            } else {
                annotationM152293o = m152293o(annotationDescriptor);
            }
            if (annotationM152293o != null) {
                arrayList.add(annotationM152293o);
            }
        }
        return m152297s(arrayList);
    }

    /* JADX INFO: renamed from: f */
    public static final Class m152284f(Class cls) {
        Intrinsics.m151744j(cls, "<this>");
        return Array.newInstance((Class<?>) cls, 0).getClass();
    }

    /* JADX INFO: renamed from: g */
    public static final Object m152285g(Type type) {
        Intrinsics.m151744j(type, "type");
        if (!(type instanceof Class) || !((Class) type).isPrimitive()) {
            return null;
        }
        if (Intrinsics.m151739e(type, Boolean.TYPE)) {
            return Boolean.FALSE;
        }
        if (Intrinsics.m151739e(type, Character.TYPE)) {
            return (char) 0;
        }
        if (Intrinsics.m151739e(type, Byte.TYPE)) {
            return (byte) 0;
        }
        if (Intrinsics.m151739e(type, Short.TYPE)) {
            return (short) 0;
        }
        if (Intrinsics.m151739e(type, Integer.TYPE)) {
            return 0;
        }
        if (Intrinsics.m151739e(type, Float.TYPE)) {
            return Float.valueOf(0.0f);
        }
        if (Intrinsics.m151739e(type, Long.TYPE)) {
            return 0L;
        }
        if (Intrinsics.m151739e(type, Double.TYPE)) {
            return Double.valueOf(0.0d);
        }
        if (Intrinsics.m151739e(type, Void.TYPE)) {
            throw new IllegalStateException("Parameter with void type is illegal");
        }
        throw new UnsupportedOperationException("Unknown primitive: " + type);
    }

    /* JADX INFO: renamed from: h */
    public static final CallableDescriptor m152286h(Class moduleAnchor, MessageLite proto, NameResolver nameResolver, TypeTable typeTable, BinaryVersion metadataVersion, Function2 createDescriptor) {
        List listM154909k0;
        Intrinsics.m151744j(moduleAnchor, "moduleAnchor");
        Intrinsics.m151744j(proto, "proto");
        Intrinsics.m151744j(nameResolver, "nameResolver");
        Intrinsics.m151744j(typeTable, "typeTable");
        Intrinsics.m151744j(metadataVersion, "metadataVersion");
        Intrinsics.m151744j(createDescriptor, "createDescriptor");
        RuntimeModuleData runtimeModuleDataM152247a = ModuleByClassLoaderKt.m152247a(moduleAnchor);
        if (proto instanceof ProtoBuf.Function) {
            listM154909k0 = ((ProtoBuf.Function) proto).m154743j0();
        } else {
            if (!(proto instanceof ProtoBuf.Property)) {
                throw new IllegalStateException(("Unsupported message: " + proto).toString());
            }
            listM154909k0 = ((ProtoBuf.Property) proto).m154909k0();
        }
        List typeParameters = listM154909k0;
        DeserializationComponents deserializationComponentsM153184a = runtimeModuleDataM152247a.m153184a();
        ModuleDescriptor moduleDescriptorM153185b = runtimeModuleDataM152247a.m153185b();
        VersionRequirementTable versionRequirementTableM155419b = VersionRequirementTable.f178623b.m155419b();
        Intrinsics.m151743i(typeParameters, "typeParameters");
        return (CallableDescriptor) createDescriptor.invoke(new MemberDeserializer(new DeserializationContext(deserializationComponentsM153184a, nameResolver, moduleDescriptorM153185b, typeTable, versionRequirementTableM155419b, metadataVersion, null, null, typeParameters)), proto);
    }

    /* JADX INFO: renamed from: i */
    public static final ReceiverParameterDescriptor m152287i(CallableDescriptor callableDescriptor) {
        Intrinsics.m151744j(callableDescriptor, "<this>");
        if (callableDescriptor.mo152666b0() == null) {
            return null;
        }
        DeclarationDescriptor declarationDescriptorMo152520b = callableDescriptor.mo152520b();
        Intrinsics.m151742h(declarationDescriptorMo152520b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        return ((ClassDescriptor) declarationDescriptorMo152520b).mo152683U();
    }

    /* JADX INFO: renamed from: j */
    public static final FqName m152288j() {
        return f176360a;
    }

    /* JADX INFO: renamed from: k */
    public static final boolean m152289k(KType kType) {
        KotlinType type;
        Intrinsics.m151744j(kType, "<this>");
        KTypeImpl kTypeImpl = kType instanceof KTypeImpl ? (KTypeImpl) kType : null;
        return (kTypeImpl == null || (type = kTypeImpl.getType()) == null || !InlineClassesUtilsKt.m156381c(type)) ? false : true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: l */
    private static final Class m152290l(ClassLoader classLoader, String str, String str2, int i3) {
        if (Intrinsics.m151739e(str, "kotlin")) {
            switch (str2.hashCode()) {
                case -901856463:
                    if (str2.equals("BooleanArray")) {
                        return boolean[].class;
                    }
                    break;
                case -763279523:
                    if (str2.equals("ShortArray")) {
                        return short[].class;
                    }
                    break;
                case -755911549:
                    if (str2.equals("CharArray")) {
                        return char[].class;
                    }
                    break;
                case -74930671:
                    if (str2.equals("ByteArray")) {
                        return byte[].class;
                    }
                    break;
                case 22374632:
                    if (str2.equals("DoubleArray")) {
                        return double[].class;
                    }
                    break;
                case 63537721:
                    if (str2.equals("Array")) {
                        return Object[].class;
                    }
                    break;
                case 601811914:
                    if (str2.equals("IntArray")) {
                        return int[].class;
                    }
                    break;
                case 948852093:
                    if (str2.equals("FloatArray")) {
                        return float[].class;
                    }
                    break;
                case 2104330525:
                    if (str2.equals("LongArray")) {
                        return long[].class;
                    }
                    break;
            }
        }
        StringBuilder sb = new StringBuilder();
        if (i3 > 0) {
            for (int i4 = 0; i4 < i3; i4++) {
                sb.append(C14170v8.i.f104246d);
            }
            sb.append("L");
        }
        if (str.length() > 0) {
            sb.append(str + '.');
        }
        sb.append(StringsKt.m157962I(str2, '.', '$', false, 4, null));
        if (i3 > 0) {
            sb.append(Word.TAGS_SPLITTER);
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        return ReflectJavaClassFinderKt.m153168a(classLoader, string);
    }

    /* JADX INFO: renamed from: m */
    private static final Class m152291m(ClassLoader classLoader, ClassId classId, int i3) {
        JavaToKotlinClassMap javaToKotlinClassMap = JavaToKotlinClassMap.f176642a;
        FqNameUnsafe fqNameUnsafeM155639j = classId.m155620b().m155639j();
        Intrinsics.m151743i(fqNameUnsafeM155639j, "kotlinClassId.asSingleFqName().toUnsafe()");
        ClassId classIdM152580n = javaToKotlinClassMap.m152580n(fqNameUnsafeM155639j);
        if (classIdM152580n != null) {
            classId = classIdM152580n;
        }
        String strM155631b = classId.m155624h().m155631b();
        Intrinsics.m151743i(strM155631b, "javaClassId.packageFqName.asString()");
        String strM155631b2 = classId.m155625i().m155631b();
        Intrinsics.m151743i(strM155631b2, "javaClassId.relativeClassName.asString()");
        return m152290l(classLoader, strM155631b, strM155631b2, i3);
    }

    /* JADX INFO: renamed from: n */
    static /* synthetic */ Class m152292n(ClassLoader classLoader, ClassId classId, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i3 = 0;
        }
        return m152291m(classLoader, classId, i3);
    }

    /* JADX INFO: renamed from: o */
    private static final Annotation m152293o(AnnotationDescriptor annotationDescriptor) {
        ClassDescriptor classDescriptorM156620i = DescriptorUtilsKt.m156620i(annotationDescriptor);
        Class clsM152294p = classDescriptorM156620i != null ? m152294p(classDescriptorM156620i) : null;
        if (!(clsM152294p instanceof Class)) {
            clsM152294p = null;
        }
        if (clsM152294p == null) {
            return null;
        }
        Set<Map.Entry> setEntrySet = annotationDescriptor.mo152849a().entrySet();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : setEntrySet) {
            Name name = (Name) entry.getKey();
            ConstantValue constantValue = (ConstantValue) entry.getValue();
            ClassLoader classLoader = clsM152294p.getClassLoader();
            Intrinsics.m151743i(classLoader, "annotationClass.classLoader");
            Object objM152296r = m152296r(constantValue, classLoader);
            Pair pairM150704a = objM152296r != null ? TuplesKt.m150704a(name.m155666b(), objM152296r) : null;
            if (pairM150704a != null) {
                arrayList.add(pairM150704a);
            }
        }
        return (Annotation) AnnotationConstructorCallerKt.m152311e(clsM152294p, MapsKt.m151221z(arrayList), null, 4, null);
    }

    /* JADX INFO: renamed from: p */
    public static final Class m152294p(ClassDescriptor classDescriptor) {
        Intrinsics.m151744j(classDescriptor, "<this>");
        SourceElement source = classDescriptor.mo152521f();
        Intrinsics.m151743i(source, "source");
        if (source instanceof KotlinJvmBinarySourceElement) {
            KotlinJvmBinaryClass kotlinJvmBinaryClassM154190d = ((KotlinJvmBinarySourceElement) source).m154190d();
            Intrinsics.m151742h(kotlinJvmBinaryClassM154190d, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.components.ReflectKotlinClass");
            return ((ReflectKotlinClass) kotlinJvmBinaryClassM154190d).m153172d();
        }
        if (source instanceof RuntimeSourceElementFactory.RuntimeSourceElement) {
            ReflectJavaElement reflectJavaElementMo153189c = ((RuntimeSourceElementFactory.RuntimeSourceElement) source).mo153189c();
            Intrinsics.m151742h(reflectJavaElementMo153189c, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.structure.ReflectJavaClass");
            return ((ReflectJavaClass) reflectJavaElementMo153189c).mo153233a();
        }
        ClassId classIdM156622k = DescriptorUtilsKt.m156622k(classDescriptor);
        if (classIdM156622k == null) {
            return null;
        }
        return m152291m(ReflectClassUtilKt.m153219f(classDescriptor.getClass()), classIdM156622k, 0);
    }

    /* JADX INFO: renamed from: q */
    public static final KVisibility m152295q(DescriptorVisibility descriptorVisibility) {
        Intrinsics.m151744j(descriptorVisibility, "<this>");
        if (Intrinsics.m151739e(descriptorVisibility, DescriptorVisibilities.f176746e)) {
            return KVisibility.PUBLIC;
        }
        if (Intrinsics.m151739e(descriptorVisibility, DescriptorVisibilities.f176744c)) {
            return KVisibility.PROTECTED;
        }
        if (Intrinsics.m151739e(descriptorVisibility, DescriptorVisibilities.f176745d)) {
            return KVisibility.INTERNAL;
        }
        if (Intrinsics.m151739e(descriptorVisibility, DescriptorVisibilities.f176742a) ? true : Intrinsics.m151739e(descriptorVisibility, DescriptorVisibilities.f176743b)) {
            return KVisibility.PRIVATE;
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    private static final Object m152296r(ConstantValue constantValue, ClassLoader classLoader) {
        if (constantValue instanceof AnnotationValue) {
            return m152293o((AnnotationDescriptor) ((AnnotationValue) constantValue).mo156566b());
        }
        if (constantValue instanceof ArrayValue) {
            return m152279a((ArrayValue) constantValue, classLoader);
        }
        if (constantValue instanceof EnumValue) {
            Pair pair = (Pair) ((EnumValue) constantValue).mo156566b();
            ClassId classId = (ClassId) pair.getFirst();
            Name name = (Name) pair.getSecond();
            Class clsM152292n = m152292n(classLoader, classId, 0, 4, null);
            if (clsM152292n != null) {
                return Util.m152278a(clsM152292n, name.m155666b());
            }
        } else if (constantValue instanceof KClassValue) {
            KClassValue.Value value = (KClassValue.Value) ((KClassValue) constantValue).mo156566b();
            if (value instanceof KClassValue.Value.NormalClass) {
                KClassValue.Value.NormalClass normalClass = (KClassValue.Value.NormalClass) value;
                return m152291m(classLoader, normalClass.m156599b(), normalClass.m156598a());
            }
            if (!(value instanceof KClassValue.Value.LocalClass)) {
                throw new NoWhenBranchMatchedException();
            }
            ClassifierDescriptor classifierDescriptorMo152538d = ((KClassValue.Value.LocalClass) value).m156597a().mo156539J0().mo152538d();
            ClassDescriptor classDescriptor = classifierDescriptorMo152538d instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo152538d : null;
            if (classDescriptor != null) {
                return m152294p(classDescriptor);
            }
        } else {
            if (!(constantValue instanceof ErrorValue ? true : constantValue instanceof NullValue)) {
                return constantValue.mo156566b();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    private static final List m152297s(List list) throws IllegalAccessException, InvocationTargetException {
        List listE;
        List<Annotation> list2 = list;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (Intrinsics.m151739e(JvmClassMappingKt.m151690b(JvmClassMappingKt.m151689a((Annotation) it.next())).getSimpleName(), "Container")) {
                    list = new ArrayList();
                    for (Annotation annotation : list2) {
                        Class clsM151690b = JvmClassMappingKt.m151690b(JvmClassMappingKt.m151689a(annotation));
                        if (!Intrinsics.m151739e(clsM151690b.getSimpleName(), "Container") || clsM151690b.getAnnotation(RepeatableContainer.class) == null) {
                            listE = CollectionsKt.m151033e(annotation);
                        } else {
                            Object objInvoke = clsM151690b.getDeclaredMethod("value", null).invoke(annotation, null);
                            Intrinsics.m151742h(objInvoke, "null cannot be cast to non-null type kotlin.Array<out kotlin.Annotation>");
                            listE = ArraysKt.m150870g((Annotation[]) objInvoke);
                        }
                        CollectionsKt.m151060E(list, listE);
                    }
                    break;
                }
            }
        }
        return list;
    }
}
