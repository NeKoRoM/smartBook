package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.FunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedAnnotations;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedTypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.DefinitelyNotNullType;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.SpecialTypesKt;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionForAbsentTypeParameter;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributeTranslator;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class TypeDeserializer {

    /* JADX INFO: renamed from: a */
    private final DeserializationContext f179534a;

    /* JADX INFO: renamed from: b */
    private final TypeDeserializer f179535b;

    /* JADX INFO: renamed from: c */
    private final String f179536c;

    /* JADX INFO: renamed from: d */
    private final String f179537d;

    /* JADX INFO: renamed from: e */
    private final Function1 f179538e;

    /* JADX INFO: renamed from: f */
    private final Function1 f179539f;

    /* JADX INFO: renamed from: g */
    private final Map f179540g;

    public TypeDeserializer(DeserializationContext c3, TypeDeserializer typeDeserializer, List typeParameterProtos, String debugName, String containerPresentableName) {
        Map linkedHashMap;
        Intrinsics.m151744j(c3, "c");
        Intrinsics.m151744j(typeParameterProtos, "typeParameterProtos");
        Intrinsics.m151744j(debugName, "debugName");
        Intrinsics.m151744j(containerPresentableName, "containerPresentableName");
        this.f179534a = c3;
        this.f179535b = typeDeserializer;
        this.f179536c = debugName;
        this.f179537d = containerPresentableName;
        this.f179538e = c3.m156820h().mo157056c(new Function1<Integer, ClassifierDescriptor>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer$classifierDescriptors$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final ClassifierDescriptor m156890b(int i3) {
                return this.f179541g.m156873d(i3);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m156890b(((Number) obj).intValue());
            }
        });
        this.f179539f = c3.m156820h().mo157056c(new Function1<Integer, ClassifierDescriptor>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer$typeAliasDescriptors$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final ClassifierDescriptor m156891b(int i3) {
                return this.f179544g.m156875f(i3);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m156891b(((Number) obj).intValue());
            }
        });
        if (typeParameterProtos.isEmpty()) {
            linkedHashMap = MapsKt.m151206k();
        } else {
            linkedHashMap = new LinkedHashMap();
            Iterator it = typeParameterProtos.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                ProtoBuf.TypeParameter typeParameter = (ProtoBuf.TypeParameter) it.next();
                linkedHashMap.put(Integer.valueOf(typeParameter.m155199J()), new DeserializedTypeParameterDescriptor(this.f179534a, typeParameter, i3));
                i3++;
            }
        }
        this.f179540g = linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public final ClassifierDescriptor m156873d(int i3) {
        ClassId classIdM156852a = NameResolverUtilKt.m156852a(this.f179534a.m156819g(), i3);
        return classIdM156852a.m155627k() ? this.f179534a.m156815c().m156785b(classIdM156852a) : FindClassInModuleKt.m152734b(this.f179534a.m156815c().m156799p(), classIdM156852a);
    }

    /* JADX INFO: renamed from: e */
    private final SimpleType m156874e(int i3) {
        if (NameResolverUtilKt.m156852a(this.f179534a.m156819g(), i3).m155627k()) {
            return this.f179534a.m156815c().m156797n().mo156832a();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public final ClassifierDescriptor m156875f(int i3) {
        ClassId classIdM156852a = NameResolverUtilKt.m156852a(this.f179534a.m156819g(), i3);
        if (classIdM156852a.m155627k()) {
            return null;
        }
        return FindClassInModuleKt.m152736d(this.f179534a.m156815c().m156799p(), classIdM156852a);
    }

    /* JADX INFO: renamed from: g */
    private final SimpleType m156876g(KotlinType kotlinType, KotlinType kotlinType2) {
        KotlinBuiltIns kotlinBuiltInsM157608i = TypeUtilsKt.m157608i(kotlinType);
        Annotations annotations = kotlinType.getAnnotations();
        KotlinType kotlinTypeM152365j = FunctionTypesKt.m152365j(kotlinType);
        List listM152360e = FunctionTypesKt.m152360e(kotlinType);
        List listN0 = CollectionsKt.m151134n0(FunctionTypesKt.m152367l(kotlinType), 1);
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listN0, 10));
        Iterator it = listN0.iterator();
        while (it.hasNext()) {
            arrayList.add(((TypeProjection) it.next()).getType());
        }
        return FunctionTypesKt.m152357b(kotlinBuiltInsM157608i, annotations, kotlinTypeM152365j, listM152360e, arrayList, null, kotlinType2, true).mo153881N0(kotlinType.mo153952K0());
    }

    /* JADX INFO: renamed from: h */
    private final SimpleType m156877h(TypeAttributes typeAttributes, TypeConstructor typeConstructor, List list, boolean z2) {
        SimpleType simpleTypeM156878i;
        int size;
        int size2 = typeConstructor.getParameters().size() - list.size();
        if (size2 != 0) {
            simpleTypeM156878i = null;
            if (size2 == 1 && (size = list.size() - 1) >= 0) {
                TypeConstructor typeConstructorMo152527m = typeConstructor.mo152898o().m152437X(size).mo152527m();
                Intrinsics.m151743i(typeConstructorMo152527m, "functionTypeConstructor.…on(arity).typeConstructor");
                simpleTypeM156878i = KotlinTypeFactory.m157229j(typeAttributes, typeConstructorMo152527m, list, z2, null, 16, null);
            }
        } else {
            simpleTypeM156878i = m156878i(typeAttributes, typeConstructor, list, z2);
        }
        return simpleTypeM156878i == null ? ErrorUtils.f180078a.m157583f(ErrorTypeKind.f180019R, list, typeConstructor, new String[0]) : simpleTypeM156878i;
    }

    /* JADX INFO: renamed from: i */
    private final SimpleType m156878i(TypeAttributes typeAttributes, TypeConstructor typeConstructor, List list, boolean z2) {
        SimpleType simpleTypeM157229j = KotlinTypeFactory.m157229j(typeAttributes, typeConstructor, list, z2, null, 16, null);
        if (FunctionTypesKt.m152371p(simpleTypeM157229j)) {
            return m156883p(simpleTypeM157229j);
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    private final TypeParameterDescriptor m156879k(int i3) {
        TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) this.f179540g.get(Integer.valueOf(i3));
        if (typeParameterDescriptor != null) {
            return typeParameterDescriptor;
        }
        TypeDeserializer typeDeserializer = this.f179535b;
        if (typeDeserializer != null) {
            return typeDeserializer.m156879k(i3);
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    private static final List m156880m(ProtoBuf.Type type, TypeDeserializer typeDeserializer) {
        List argumentList = type.m155043S();
        Intrinsics.m151743i(argumentList, "argumentList");
        List list = argumentList;
        ProtoBuf.Type typeM155405j = ProtoTypeTableUtilKt.m155405j(type, typeDeserializer.f179534a.m156822j());
        List listM156880m = typeM155405j != null ? m156880m(typeM155405j, typeDeserializer) : null;
        if (listM156880m == null) {
            listM156880m = CollectionsKt.m151042n();
        }
        return CollectionsKt.m151106T0(list, listM156880m);
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ SimpleType m156881n(TypeDeserializer typeDeserializer, ProtoBuf.Type type, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = true;
        }
        return typeDeserializer.m156888l(type, z2);
    }

    /* JADX INFO: renamed from: o */
    private final TypeAttributes m156882o(List list, Annotations annotations, TypeConstructor typeConstructor, DeclarationDescriptor declarationDescriptor) {
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((TypeAttributeTranslator) it.next()).mo157172a(annotations, typeConstructor, declarationDescriptor));
        }
        return TypeAttributes.f179844c.m157305g(CollectionsKt.m151054A(arrayList));
    }

    /* JADX INFO: renamed from: p */
    private final SimpleType m156883p(KotlinType kotlinType) {
        KotlinType type;
        TypeProjection typeProjection = (TypeProjection) CollectionsKt.m151095I0(FunctionTypesKt.m152367l(kotlinType));
        if (typeProjection == null || (type = typeProjection.getType()) == null) {
            return null;
        }
        ClassifierDescriptor classifierDescriptorMo152538d = type.mo156539J0().mo152538d();
        FqName fqNameM156623l = classifierDescriptorMo152538d != null ? DescriptorUtilsKt.m156623l(classifierDescriptorMo152538d) : null;
        if (type.mo156537H0().size() != 1 || (!Intrinsics.m151739e(fqNameM156623l, StandardNames.f176488q) && !Intrinsics.m151739e(fqNameM156623l, TypeDeserializerKt.f179548a))) {
            return (SimpleType) kotlinType;
        }
        KotlinType type2 = ((TypeProjection) CollectionsKt.m151111Y0(type.mo156537H0())).getType();
        Intrinsics.m151743i(type2, "continuationArgumentType.arguments.single().type");
        DeclarationDescriptor declarationDescriptorM156817e = this.f179534a.m156817e();
        CallableDescriptor callableDescriptor = declarationDescriptorM156817e instanceof CallableDescriptor ? (CallableDescriptor) declarationDescriptorM156817e : null;
        return Intrinsics.m151739e(callableDescriptor != null ? DescriptorUtilsKt.m156619h(callableDescriptor) : null, SuspendFunctionTypeUtilKt.f179532a) ? m156876g(kotlinType, type2) : m156876g(kotlinType, type2);
    }

    /* JADX INFO: renamed from: r */
    private final TypeProjection m156884r(TypeParameterDescriptor typeParameterDescriptor, ProtoBuf.Type.Argument argument) {
        if (argument.m155083u() == ProtoBuf.Type.Argument.Projection.STAR) {
            return typeParameterDescriptor == null ? new StarProjectionForAbsentTypeParameter(this.f179534a.m156815c().m156799p().mo152775o()) : new StarProjectionImpl(typeParameterDescriptor);
        }
        ProtoEnumFlags protoEnumFlags = ProtoEnumFlags.f179520a;
        ProtoBuf.Type.Argument.Projection projectionM155083u = argument.m155083u();
        Intrinsics.m151743i(projectionM155083u, "typeArgumentProto.projection");
        Variance varianceM156866c = protoEnumFlags.m156866c(projectionM155083u);
        ProtoBuf.Type typeM155411p = ProtoTypeTableUtilKt.m155411p(argument, this.f179534a.m156822j());
        return typeM155411p == null ? new TypeProjectionImpl(ErrorUtils.m157577d(ErrorTypeKind.f179994B0, argument.toString())) : new TypeProjectionImpl(varianceM156866c, m156889q(typeM155411p));
    }

    /* JADX INFO: renamed from: s */
    private final TypeConstructor m156885s(ProtoBuf.Type type) {
        ClassifierDescriptor classifierDescriptorM156886t;
        Object next;
        if (type.m155058j0()) {
            classifierDescriptorM156886t = (ClassifierDescriptor) this.f179538e.invoke(Integer.valueOf(type.m155044T()));
            if (classifierDescriptorM156886t == null) {
                classifierDescriptorM156886t = m156886t(this, type, type.m155044T());
            }
        } else if (type.m155067s0()) {
            classifierDescriptorM156886t = m156879k(type.m155054e0());
            if (classifierDescriptorM156886t == null) {
                return ErrorUtils.f180078a.m157582e(ErrorTypeKind.f180017P, String.valueOf(type.m155054e0()), this.f179537d);
            }
        } else if (type.m155068t0()) {
            String string = this.f179534a.m156819g().getString(type.m155055f0());
            Iterator it = m156887j().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.m151739e(((TypeParameterDescriptor) next).getName().m155666b(), string));
            classifierDescriptorM156886t = (TypeParameterDescriptor) next;
            if (classifierDescriptorM156886t == null) {
                return ErrorUtils.f180078a.m157582e(ErrorTypeKind.f180018Q, string, this.f179534a.m156817e().toString());
            }
        } else {
            if (!type.m155066r0()) {
                return ErrorUtils.f180078a.m157582e(ErrorTypeKind.f180021T, new String[0]);
            }
            classifierDescriptorM156886t = (ClassifierDescriptor) this.f179539f.invoke(Integer.valueOf(type.m155053d0()));
            if (classifierDescriptorM156886t == null) {
                classifierDescriptorM156886t = m156886t(this, type, type.m155053d0());
            }
        }
        TypeConstructor typeConstructorMo152527m = classifierDescriptorM156886t.mo152527m();
        Intrinsics.m151743i(typeConstructorMo152527m, "classifier.typeConstructor");
        return typeConstructorMo152527m;
    }

    /* JADX INFO: renamed from: t */
    private static final ClassDescriptor m156886t(final TypeDeserializer typeDeserializer, ProtoBuf.Type type, int i3) {
        ClassId classIdM156852a = NameResolverUtilKt.m156852a(typeDeserializer.f179534a.m156819g(), i3);
        List listP = SequencesKt.m157808P(SequencesKt.m157796D(SequencesKt.m157785i(type, new Function1<ProtoBuf.Type, ProtoBuf.Type>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer$typeConstructor$notFoundClass$typeParametersCount$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ProtoBuf.Type invoke(ProtoBuf.Type it) {
                Intrinsics.m151744j(it, "it");
                return ProtoTypeTableUtilKt.m155405j(it, this.f179546g.f179534a.m156822j());
            }
        }), new Function1<ProtoBuf.Type, Integer>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer$typeConstructor$notFoundClass$typeParametersCount$2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Integer invoke(ProtoBuf.Type it) {
                Intrinsics.m151744j(it, "it");
                return Integer.valueOf(it.m155042R());
            }
        }));
        int iP = SequencesKt.m157813p(SequencesKt.m157785i(classIdM156852a, C25066x1c22db09.f179545b));
        while (listP.size() < iP) {
            listP.add(0);
        }
        return typeDeserializer.f179534a.m156815c().m156800q().m152782d(classIdM156852a, listP);
    }

    /* JADX INFO: renamed from: j */
    public final List m156887j() {
        return CollectionsKt.m151137o1(this.f179540g.values());
    }

    /* JADX INFO: renamed from: l */
    public final SimpleType m156888l(final ProtoBuf.Type proto, boolean z2) {
        SimpleType simpleTypeM157229j;
        SimpleType simpleTypeM157260j;
        Intrinsics.m151744j(proto, "proto");
        SimpleType simpleTypeM156874e = proto.m155058j0() ? m156874e(proto.m155044T()) : proto.m155066r0() ? m156874e(proto.m155053d0()) : null;
        if (simpleTypeM156874e != null) {
            return simpleTypeM156874e;
        }
        TypeConstructor typeConstructorM156885s = m156885s(proto);
        if (ErrorUtils.m157578m(typeConstructorM156885s.mo152538d())) {
            return ErrorUtils.f180078a.m157581c(ErrorTypeKind.f180069w0, typeConstructorM156885s, typeConstructorM156885s.toString());
        }
        DeserializedAnnotations deserializedAnnotations = new DeserializedAnnotations(this.f179534a.m156820h(), new Function0<List<? extends AnnotationDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer$simpleType$annotations$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final List invoke() {
                return this.f179542g.f179534a.m156815c().m156787d().mo154076h(proto, this.f179542g.f179534a.m156819g());
            }
        });
        TypeAttributes typeAttributesM156882o = m156882o(this.f179534a.m156815c().m156805v(), deserializedAnnotations, typeConstructorM156885s, this.f179534a.m156817e());
        List listM156880m = m156880m(proto, this);
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listM156880m, 10));
        int i3 = 0;
        for (Object obj : listM156880m) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            List parameters = typeConstructorM156885s.getParameters();
            Intrinsics.m151743i(parameters, "constructor.parameters");
            arrayList.add(m156884r((TypeParameterDescriptor) CollectionsKt.m151154x0(parameters, i3), (ProtoBuf.Type.Argument) obj));
            i3 = i4;
        }
        List listO1 = CollectionsKt.m151137o1(arrayList);
        ClassifierDescriptor classifierDescriptorMo152538d = typeConstructorM156885s.mo152538d();
        if (z2 && (classifierDescriptorMo152538d instanceof TypeAliasDescriptor)) {
            SimpleType simpleTypeM157221b = KotlinTypeFactory.m157221b((TypeAliasDescriptor) classifierDescriptorMo152538d, listO1);
            simpleTypeM157229j = simpleTypeM157221b.mo153881N0(KotlinTypeKt.m157238b(simpleTypeM157221b) || proto.m155050a0()).mo153883P0(m156882o(this.f179534a.m156815c().m156805v(), Annotations.f176841A8.m152861a(CollectionsKt.m151104R0(deserializedAnnotations, simpleTypeM157221b.getAnnotations())), typeConstructorM156885s, this.f179534a.m156817e()));
        } else {
            Boolean boolMo155380d = Flags.f178590a.mo155380d(proto.m155046W());
            Intrinsics.m151743i(boolMo155380d, "SUSPEND_TYPE.get(proto.flags)");
            if (boolMo155380d.booleanValue()) {
                simpleTypeM157229j = m156877h(typeAttributesM156882o, typeConstructorM156885s, listO1, proto.m155050a0());
            } else {
                simpleTypeM157229j = KotlinTypeFactory.m157229j(typeAttributesM156882o, typeConstructorM156885s, listO1, proto.m155050a0(), null, 16, null);
                Boolean boolMo155380d2 = Flags.f178591b.mo155380d(proto.m155046W());
                Intrinsics.m151743i(boolMo155380d2, "DEFINITELY_NOT_NULL_TYPE.get(proto.flags)");
                if (boolMo155380d2.booleanValue()) {
                    DefinitelyNotNullType definitelyNotNullTypeM157176c = DefinitelyNotNullType.Companion.m157176c(DefinitelyNotNullType.f179770f, simpleTypeM157229j, true, false, 4, null);
                    if (definitelyNotNullTypeM157176c == null) {
                        throw new IllegalStateException(("null DefinitelyNotNullType for '" + simpleTypeM157229j + '\'').toString());
                    }
                    simpleTypeM157229j = definitelyNotNullTypeM157176c;
                }
            }
        }
        ProtoBuf.Type typeM155396a = ProtoTypeTableUtilKt.m155396a(proto, this.f179534a.m156822j());
        if (typeM155396a != null && (simpleTypeM157260j = SpecialTypesKt.m157260j(simpleTypeM157229j, m156888l(typeM155396a, false))) != null) {
            simpleTypeM157229j = simpleTypeM157260j;
        }
        return proto.m155058j0() ? this.f179534a.m156815c().m156803t().mo152875a(NameResolverUtilKt.m156852a(this.f179534a.m156819g(), proto.m155044T()), simpleTypeM157229j) : simpleTypeM157229j;
    }

    /* JADX INFO: renamed from: q */
    public final KotlinType m156889q(ProtoBuf.Type proto) {
        Intrinsics.m151744j(proto, "proto");
        if (!proto.m155060l0()) {
            return m156888l(proto, true);
        }
        String string = this.f179534a.m156819g().getString(proto.m155047X());
        SimpleType simpleTypeM156881n = m156881n(this, proto, false, 2, null);
        ProtoBuf.Type typeM155401f = ProtoTypeTableUtilKt.m155401f(proto, this.f179534a.m156822j());
        Intrinsics.m151741g(typeM155401f);
        return this.f179534a.m156815c().m156795l().mo154142a(proto, string, simpleTypeM156881n, m156881n(this, typeM155401f, false, 2, null));
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f179536c);
        if (this.f179535b == null) {
            str = "";
        } else {
            str = ". Child of " + this.f179535b.f179536c;
        }
        sb.append(str);
        return sb.toString();
    }
}
