package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AnnotationValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.BooleanValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ByteValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.CharValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValueFactory;
import kotlin.reflect.jvm.internal.impl.resolve.constants.DoubleValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ErrorValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.FloatValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.KClassValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.LongValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ShortValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.StringValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.UByteValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.UIntValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ULongValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.UShortValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class AnnotationDeserializer {

    /* JADX INFO: renamed from: a */
    private final ModuleDescriptor f179411a;

    /* JADX INFO: renamed from: b */
    private final NotFoundClasses f179412b;

    /* JADX INFO: loaded from: classes4.dex */
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f179413a;

        static {
            int[] iArr = new int[ProtoBuf.Annotation.Argument.Value.Type.values().length];
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.BYTE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.CHAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.SHORT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.INT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.LONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.DOUBLE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.BOOLEAN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.STRING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.CLASS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.ENUM.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.ANNOTATION.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[ProtoBuf.Annotation.Argument.Value.Type.ARRAY.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            f179413a = iArr;
        }
    }

    public AnnotationDeserializer(ModuleDescriptor module, NotFoundClasses notFoundClasses) {
        Intrinsics.m151744j(module, "module");
        Intrinsics.m151744j(notFoundClasses, "notFoundClasses");
        this.f179411a = module;
        this.f179412b = notFoundClasses;
    }

    /* JADX INFO: renamed from: b */
    private final boolean m156762b(ConstantValue constantValue, KotlinType kotlinType, ProtoBuf.Annotation.Argument.Value value) {
        ProtoBuf.Annotation.Argument.Value.Type typeM154355P = value.m154355P();
        int i3 = typeM154355P == null ? -1 : WhenMappings.f179413a[typeM154355P.ordinal()];
        if (i3 == 10) {
            ClassifierDescriptor classifierDescriptorMo152538d = kotlinType.mo156539J0().mo152538d();
            ClassDescriptor classDescriptor = classifierDescriptorMo152538d instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo152538d : null;
            if (classDescriptor != null && !KotlinBuiltIns.m152401l0(classDescriptor)) {
                return false;
            }
        } else {
            if (i3 != 13) {
                return Intrinsics.m151739e(constantValue.mo156556a(this.f179411a), kotlinType);
            }
            if (!(constantValue instanceof ArrayValue) || ((List) ((ArrayValue) constantValue).mo156566b()).size() != value.m154347G().size()) {
                throw new IllegalStateException(("Deserialized ArrayValue should have the same number of elements as the original array value: " + constantValue).toString());
            }
            KotlinType kotlinTypeM152445k = m156763c().m152445k(kotlinType);
            Intrinsics.m151743i(kotlinTypeM152445k, "builtIns.getArrayElementType(expectedType)");
            ArrayValue arrayValue = (ArrayValue) constantValue;
            Iterable iterableO = CollectionsKt.m151043o((Collection) arrayValue.mo156566b());
            if (!(iterableO instanceof Collection) || !((Collection) iterableO).isEmpty()) {
                Iterator it = iterableO.iterator();
                while (it.hasNext()) {
                    int iMo2657a = ((IntIterator) it).mo2657a();
                    ConstantValue constantValue2 = (ConstantValue) ((List) arrayValue.mo156566b()).get(iMo2657a);
                    ProtoBuf.Annotation.Argument.Value valueM154345E = value.m154345E(iMo2657a);
                    Intrinsics.m151743i(valueM154345E, "value.getArrayElement(i)");
                    if (!m156762b(constantValue2, kotlinTypeM152445k, valueM154345E)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    private final KotlinBuiltIns m156763c() {
        return this.f179411a.mo152775o();
    }

    /* JADX INFO: renamed from: d */
    private final Pair m156764d(ProtoBuf.Annotation.Argument argument, Map map, NameResolver nameResolver) {
        ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) map.get(NameResolverUtilKt.m156853b(nameResolver, argument.m154305t()));
        if (valueParameterDescriptor == null) {
            return null;
        }
        Name nameM156853b = NameResolverUtilKt.m156853b(nameResolver, argument.m154305t());
        KotlinType type = valueParameterDescriptor.getType();
        Intrinsics.m151743i(type, "parameter.type");
        ProtoBuf.Annotation.Argument.Value valueM154306u = argument.m154306u();
        Intrinsics.m151743i(valueM154306u, "proto.value");
        return new Pair(nameM156853b, m156766g(type, valueM154306u, nameResolver));
    }

    /* JADX INFO: renamed from: e */
    private final ClassDescriptor m156765e(ClassId classId) {
        return FindClassInModuleKt.m152735c(this.f179411a, classId, this.f179412b);
    }

    /* JADX INFO: renamed from: g */
    private final ConstantValue m156766g(KotlinType kotlinType, ProtoBuf.Annotation.Argument.Value value, NameResolver nameResolver) {
        ConstantValue constantValueM156768f = m156768f(kotlinType, value, nameResolver);
        if (!m156762b(constantValueM156768f, kotlinType, value)) {
            constantValueM156768f = null;
        }
        if (constantValueM156768f != null) {
            return constantValueM156768f;
        }
        return ErrorValue.f179242b.m156575a("Unexpected argument value: actual type " + value.m154355P() + " != expected type " + kotlinType);
    }

    /* JADX INFO: renamed from: a */
    public final AnnotationDescriptor m156767a(ProtoBuf.Annotation proto, NameResolver nameResolver) {
        Intrinsics.m151744j(proto, "proto");
        Intrinsics.m151744j(nameResolver, "nameResolver");
        ClassDescriptor classDescriptorM156765e = m156765e(NameResolverUtilKt.m156852a(nameResolver, proto.m154291x()));
        Map mapK = MapsKt.m151206k();
        if (proto.m154289u() != 0 && !ErrorUtils.m157578m(classDescriptorM156765e) && DescriptorUtils.m156372t(classDescriptorM156765e)) {
            Collection collectionMo152523g = classDescriptorM156765e.mo152523g();
            Intrinsics.m151743i(collectionMo152523g, "annotationClass.constructors");
            ClassConstructorDescriptor classConstructorDescriptor = (ClassConstructorDescriptor) CollectionsKt.m151112Z0(collectionMo152523g);
            if (classConstructorDescriptor != null) {
                List listMo152669h = classConstructorDescriptor.mo152669h();
                Intrinsics.m151743i(listMo152669h, "constructor.valueParameters");
                List list = listMo152669h;
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(list, 10)), 16));
                for (Object obj : list) {
                    linkedHashMap.put(((ValueParameterDescriptor) obj).getName(), obj);
                }
                List<ProtoBuf.Annotation.Argument> listM154290v = proto.m154290v();
                Intrinsics.m151743i(listM154290v, "proto.argumentList");
                ArrayList arrayList = new ArrayList();
                for (ProtoBuf.Annotation.Argument it : listM154290v) {
                    Intrinsics.m151743i(it, "it");
                    Pair pairM156764d = m156764d(it, linkedHashMap, nameResolver);
                    if (pairM156764d != null) {
                        arrayList.add(pairM156764d);
                    }
                }
                mapK = MapsKt.m151221z(arrayList);
            }
        }
        return new AnnotationDescriptorImpl(classDescriptorM156765e.mo152678r(), mapK, SourceElement.f176800a);
    }

    /* JADX INFO: renamed from: f */
    public final ConstantValue m156768f(KotlinType expectedType, ProtoBuf.Annotation.Argument.Value value, NameResolver nameResolver) {
        ConstantValue uByteValue;
        Intrinsics.m151744j(expectedType, "expectedType");
        Intrinsics.m151744j(value, "value");
        Intrinsics.m151744j(nameResolver, "nameResolver");
        Boolean boolMo155380d = Flags.f178589O.mo155380d(value.m154351L());
        Intrinsics.m151743i(boolMo155380d, "IS_UNSIGNED.get(value.flags)");
        boolean zBooleanValue = boolMo155380d.booleanValue();
        ProtoBuf.Annotation.Argument.Value.Type typeM154355P = value.m154355P();
        switch (typeM154355P == null ? -1 : WhenMappings.f179413a[typeM154355P.ordinal()]) {
            case 1:
                byte bM154353N = (byte) value.m154353N();
                uByteValue = zBooleanValue ? new UByteValue(bM154353N) : new ByteValue(bM154353N);
                break;
            case 2:
                return new CharValue((char) value.m154353N());
            case 3:
                short sM154353N = (short) value.m154353N();
                uByteValue = zBooleanValue ? new UShortValue(sM154353N) : new ShortValue(sM154353N);
                break;
            case 4:
                int iM154353N = (int) value.m154353N();
                return zBooleanValue ? new UIntValue(iM154353N) : new IntValue(iM154353N);
            case 5:
                long jM154353N = value.m154353N();
                return zBooleanValue ? new ULongValue(jM154353N) : new LongValue(jM154353N);
            case 6:
                return new FloatValue(value.m154352M());
            case 7:
                return new DoubleValue(value.m154349J());
            case 8:
                return new BooleanValue(value.m154353N() != 0);
            case 9:
                return new StringValue(nameResolver.getString(value.m154354O()));
            case 10:
                return new KClassValue(NameResolverUtilKt.m156852a(nameResolver, value.m154348H()), value.m154344D());
            case 11:
                return new EnumValue(NameResolverUtilKt.m156852a(nameResolver, value.m154348H()), NameResolverUtilKt.m156853b(nameResolver, value.m154350K()));
            case 12:
                ProtoBuf.Annotation annotationM154343C = value.m154343C();
                Intrinsics.m151743i(annotationM154343C, "value.annotation");
                return new AnnotationValue(m156767a(annotationM154343C, nameResolver));
            case 13:
                ConstantValueFactory constantValueFactory = ConstantValueFactory.f179238a;
                List listM154347G = value.m154347G();
                Intrinsics.m151743i(listM154347G, "value.arrayElementList");
                List<ProtoBuf.Annotation.Argument.Value> list = listM154347G;
                ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
                for (ProtoBuf.Annotation.Argument.Value it : list) {
                    SimpleType simpleTypeM152443i = m156763c().m152443i();
                    Intrinsics.m151743i(simpleTypeM152443i, "builtIns.anyType");
                    Intrinsics.m151743i(it, "it");
                    arrayList.add(m156768f(simpleTypeM152443i, it, nameResolver));
                }
                return constantValueFactory.m156569b(arrayList, expectedType);
            default:
                throw new IllegalStateException(("Unsupported annotation argument type: " + value.m154355P() + " (expected " + expectedType + ')').toString());
        }
        return uByteValue;
    }
}
