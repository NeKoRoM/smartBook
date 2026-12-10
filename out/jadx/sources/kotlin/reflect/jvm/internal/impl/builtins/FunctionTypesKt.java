package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.BuiltInAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.StringValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class FunctionTypesKt {
    /* JADX INFO: renamed from: a */
    public static final int m152356a(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        AnnotationDescriptor annotationDescriptorMo152860c = kotlinType.getAnnotations().mo152860c(StandardNames.FqNames.f176504D);
        if (annotationDescriptorMo152860c == null) {
            return 0;
        }
        ConstantValue constantValue = (ConstantValue) MapsKt.m151207l(annotationDescriptorMo152860c.mo152849a(), StandardNames.f176483l);
        Intrinsics.m151742h(constantValue, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.constants.IntValue");
        return ((Number) ((IntValue) constantValue).mo156566b()).intValue();
    }

    /* JADX INFO: renamed from: b */
    public static final SimpleType m152357b(KotlinBuiltIns builtIns, Annotations annotations, KotlinType kotlinType, List contextReceiverTypes, List parameterTypes, List list, KotlinType returnType, boolean z2) {
        Intrinsics.m151744j(builtIns, "builtIns");
        Intrinsics.m151744j(annotations, "annotations");
        Intrinsics.m151744j(contextReceiverTypes, "contextReceiverTypes");
        Intrinsics.m151744j(parameterTypes, "parameterTypes");
        Intrinsics.m151744j(returnType, "returnType");
        List listM152362g = m152362g(kotlinType, contextReceiverTypes, parameterTypes, list, returnType, builtIns);
        ClassDescriptor classDescriptorM152361f = m152361f(builtIns, parameterTypes.size() + contextReceiverTypes.size() + (kotlinType == null ? 0 : 1), z2);
        if (kotlinType != null) {
            annotations = m152375t(annotations, builtIns);
        }
        if (!contextReceiverTypes.isEmpty()) {
            annotations = m152374s(annotations, builtIns, contextReceiverTypes.size());
        }
        return KotlinTypeFactory.m157226g(TypeAttributesKt.m157308b(annotations), classDescriptorM152361f, listM152362g);
    }

    /* JADX INFO: renamed from: d */
    public static final Name m152359d(KotlinType kotlinType) {
        String str;
        Intrinsics.m151744j(kotlinType, "<this>");
        AnnotationDescriptor annotationDescriptorMo152860c = kotlinType.getAnnotations().mo152860c(StandardNames.FqNames.f176506E);
        if (annotationDescriptorMo152860c == null) {
            return null;
        }
        Object objZ0 = CollectionsKt.m151112Z0(annotationDescriptorMo152860c.mo152849a().values());
        StringValue stringValue = objZ0 instanceof StringValue ? (StringValue) objZ0 : null;
        if (stringValue != null && (str = (String) stringValue.mo156566b()) != null) {
            if (!Name.m155664i(str)) {
                str = null;
            }
            if (str != null) {
                return Name.m155663g(str);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static final List m152360e(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        m152370o(kotlinType);
        int iM152356a = m152356a(kotlinType);
        if (iM152356a == 0) {
            return CollectionsKt.m151042n();
        }
        List listSubList = kotlinType.mo156537H0().subList(0, iM152356a);
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listSubList, 10));
        Iterator it = listSubList.iterator();
        while (it.hasNext()) {
            KotlinType type = ((TypeProjection) it.next()).getType();
            Intrinsics.m151743i(type, "it.type");
            arrayList.add(type);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public static final ClassDescriptor m152361f(KotlinBuiltIns builtIns, int i3, boolean z2) {
        Intrinsics.m151744j(builtIns, "builtIns");
        ClassDescriptor classDescriptorM152437X = z2 ? builtIns.m152437X(i3) : builtIns.m152419C(i3);
        Intrinsics.m151743i(classDescriptorM152437X, "if (isSuspendFunction) b…tFunction(parameterCount)");
        return classDescriptorM152437X;
    }

    /* JADX INFO: renamed from: g */
    public static final List m152362g(KotlinType kotlinType, List contextReceiverTypes, List parameterTypes, List list, KotlinType returnType, KotlinBuiltIns builtIns) {
        Name name;
        Intrinsics.m151744j(contextReceiverTypes, "contextReceiverTypes");
        Intrinsics.m151744j(parameterTypes, "parameterTypes");
        Intrinsics.m151744j(returnType, "returnType");
        Intrinsics.m151744j(builtIns, "builtIns");
        int i3 = 0;
        ArrayList arrayList = new ArrayList(parameterTypes.size() + contextReceiverTypes.size() + (kotlinType != null ? 1 : 0) + 1);
        List list2 = contextReceiverTypes;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList2.add(TypeUtilsKt.m157600a((KotlinType) it.next()));
        }
        arrayList.addAll(arrayList2);
        kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.m157695a(arrayList, kotlinType != null ? TypeUtilsKt.m157600a(kotlinType) : null);
        for (Object obj : parameterTypes) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            KotlinType kotlinTypeM157623x = (KotlinType) obj;
            if (list == null || (name = (Name) list.get(i3)) == null || name.m155669h()) {
                name = null;
            }
            if (name != null) {
                FqName fqName = StandardNames.FqNames.f176506E;
                Name nameM155663g = Name.m155663g("name");
                String strM155666b = name.m155666b();
                Intrinsics.m151743i(strM155666b, "name.asString()");
                kotlinTypeM157623x = TypeUtilsKt.m157623x(kotlinTypeM157623x, Annotations.f176841A8.m152861a(CollectionsKt.m151105S0(kotlinTypeM157623x.getAnnotations(), new BuiltInAnnotationDescriptor(builtIns, fqName, MapsKt.m151196g(TuplesKt.m150704a(nameM155663g, new StringValue(strM155666b)))))));
            }
            arrayList.add(TypeUtilsKt.m157600a(kotlinTypeM157623x));
            i3 = i4;
        }
        arrayList.add(TypeUtilsKt.m157600a(returnType));
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public static final FunctionClassKind m152363h(DeclarationDescriptor declarationDescriptor) {
        Intrinsics.m151744j(declarationDescriptor, "<this>");
        if ((declarationDescriptor instanceof ClassDescriptor) && KotlinBuiltIns.m152378B0(declarationDescriptor)) {
            return m152364i(DescriptorUtilsKt.m156624m(declarationDescriptor));
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    private static final FunctionClassKind m152364i(FqNameUnsafe fqNameUnsafe) {
        if (!fqNameUnsafe.m155646f() || fqNameUnsafe.m155645e()) {
            return null;
        }
        FunctionClassKind.Companion companion = FunctionClassKind.f176624g;
        String strM155666b = fqNameUnsafe.m155649i().m155666b();
        Intrinsics.m151743i(strM155666b, "shortName().asString()");
        FqName fqNameM155634e = fqNameUnsafe.m155652l().m155634e();
        Intrinsics.m151743i(fqNameM155634e, "toSafe().parent()");
        return companion.m152550b(strM155666b, fqNameM155634e);
    }

    /* JADX INFO: renamed from: j */
    public static final KotlinType m152365j(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        m152370o(kotlinType);
        if (!m152373r(kotlinType)) {
            return null;
        }
        return ((TypeProjection) kotlinType.mo156537H0().get(m152356a(kotlinType))).getType();
    }

    /* JADX INFO: renamed from: k */
    public static final KotlinType m152366k(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        m152370o(kotlinType);
        KotlinType type = ((TypeProjection) CollectionsKt.m151093G0(kotlinType.mo156537H0())).getType();
        Intrinsics.m151743i(type, "arguments.last().type");
        return type;
    }

    /* JADX INFO: renamed from: l */
    public static final List m152367l(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        m152370o(kotlinType);
        List listMo156537H0 = kotlinType.mo156537H0();
        return listMo156537H0.subList(m152356a(kotlinType) + (m152368m(kotlinType) ? 1 : 0), listMo156537H0.size() - 1);
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m152368m(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        return m152370o(kotlinType) && m152373r(kotlinType);
    }

    /* JADX INFO: renamed from: n */
    public static final boolean m152369n(DeclarationDescriptor declarationDescriptor) {
        Intrinsics.m151744j(declarationDescriptor, "<this>");
        FunctionClassKind functionClassKindM152363h = m152363h(declarationDescriptor);
        return functionClassKindM152363h == FunctionClassKind.f176625h || functionClassKindM152363h == FunctionClassKind.f176626i;
    }

    /* JADX INFO: renamed from: o */
    public static final boolean m152370o(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        ClassifierDescriptor classifierDescriptorMo152538d = kotlinType.mo156539J0().mo152538d();
        return classifierDescriptorMo152538d != null && m152369n(classifierDescriptorMo152538d);
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m152371p(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        ClassifierDescriptor classifierDescriptorMo152538d = kotlinType.mo156539J0().mo152538d();
        return (classifierDescriptorMo152538d != null ? m152363h(classifierDescriptorMo152538d) : null) == FunctionClassKind.f176625h;
    }

    /* JADX INFO: renamed from: q */
    public static final boolean m152372q(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        ClassifierDescriptor classifierDescriptorMo152538d = kotlinType.mo156539J0().mo152538d();
        return (classifierDescriptorMo152538d != null ? m152363h(classifierDescriptorMo152538d) : null) == FunctionClassKind.f176626i;
    }

    /* JADX INFO: renamed from: r */
    private static final boolean m152373r(KotlinType kotlinType) {
        return kotlinType.getAnnotations().mo152860c(StandardNames.FqNames.f176502C) != null;
    }

    /* JADX INFO: renamed from: s */
    public static final Annotations m152374s(Annotations annotations, KotlinBuiltIns builtIns, int i3) {
        Intrinsics.m151744j(annotations, "<this>");
        Intrinsics.m151744j(builtIns, "builtIns");
        FqName fqName = StandardNames.FqNames.f176504D;
        return annotations.mo152859X1(fqName) ? annotations : Annotations.f176841A8.m152861a(CollectionsKt.m151105S0(annotations, new BuiltInAnnotationDescriptor(builtIns, fqName, MapsKt.m151196g(TuplesKt.m150704a(StandardNames.f176483l, new IntValue(i3))))));
    }

    /* JADX INFO: renamed from: t */
    public static final Annotations m152375t(Annotations annotations, KotlinBuiltIns builtIns) {
        Intrinsics.m151744j(annotations, "<this>");
        Intrinsics.m151744j(builtIns, "builtIns");
        FqName fqName = StandardNames.FqNames.f176502C;
        return annotations.mo152859X1(fqName) ? annotations : Annotations.f176841A8.m152861a(CollectionsKt.m151105S0(annotations, new BuiltInAnnotationDescriptor(builtIns, fqName, MapsKt.m151206k())));
    }
}
