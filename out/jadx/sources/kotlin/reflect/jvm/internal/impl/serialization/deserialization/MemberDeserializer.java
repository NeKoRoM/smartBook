package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.FieldDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertySetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedAnnotations;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedSimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedTypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.NonEmptyDeserializedAnnotations;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class MemberDeserializer {

    /* JADX INFO: renamed from: a */
    private final DeserializationContext f179478a;

    /* JADX INFO: renamed from: b */
    private final AnnotationDeserializer f179479b;

    public MemberDeserializer(DeserializationContext c3) {
        Intrinsics.m151744j(c3, "c");
        this.f179478a = c3;
        this.f179479b = new AnnotationDeserializer(c3.m156815c().m156799p(), c3.m156815c().m156800q());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public final ProtoContainer m156835c(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor instanceof PackageFragmentDescriptor) {
            return new ProtoContainer.Package(((PackageFragmentDescriptor) declarationDescriptor).mo152790d(), this.f179478a.m156819g(), this.f179478a.m156822j(), this.f179478a.m156816d());
        }
        if (declarationDescriptor instanceof DeserializedClassDescriptor) {
            return ((DeserializedClassDescriptor) declarationDescriptor).m156933a1();
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    private final Annotations m156836d(final MessageLite messageLite, int i3, final AnnotatedCallableKind annotatedCallableKind) {
        return !Flags.f178592c.mo155380d(i3).booleanValue() ? Annotations.f176841A8.m152862b() : new NonEmptyDeserializedAnnotations(this.f179478a.m156820h(), new Function0<List<? extends AnnotationDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer$getAnnotations$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final List invoke() {
                List listO1;
                MemberDeserializer memberDeserializer = this.f179480g;
                ProtoContainer protoContainerM156835c = memberDeserializer.m156835c(memberDeserializer.f179478a.m156817e());
                if (protoContainerM156835c != null) {
                    listO1 = CollectionsKt.m151137o1(this.f179480g.f179478a.m156815c().m156787d().mo154077i(protoContainerM156835c, messageLite, annotatedCallableKind));
                } else {
                    listO1 = null;
                }
                return listO1 == null ? CollectionsKt.m151042n() : listO1;
            }
        });
    }

    /* JADX INFO: renamed from: e */
    private final ReceiverParameterDescriptor m156837e() {
        DeclarationDescriptor declarationDescriptorM156817e = this.f179478a.m156817e();
        ClassDescriptor classDescriptor = declarationDescriptorM156817e instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorM156817e : null;
        if (classDescriptor != null) {
            return classDescriptor.mo152683U();
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    private final Annotations m156838f(final ProtoBuf.Property property, final boolean z2) {
        return !Flags.f178592c.mo155380d(property.m154897X()).booleanValue() ? Annotations.f176841A8.m152862b() : new NonEmptyDeserializedAnnotations(this.f179478a.m156820h(), new Function0<List<? extends AnnotationDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer$getPropertyFieldAnnotations$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final List invoke() {
                List listO1;
                MemberDeserializer memberDeserializer = this.f179483g;
                ProtoContainer protoContainerM156835c = memberDeserializer.m156835c(memberDeserializer.f179478a.m156817e());
                if (protoContainerM156835c != null) {
                    boolean z3 = z2;
                    MemberDeserializer memberDeserializer2 = this.f179483g;
                    ProtoBuf.Property property2 = property;
                    listO1 = z3 ? CollectionsKt.m151137o1(memberDeserializer2.f179478a.m156815c().m156787d().mo154078k(protoContainerM156835c, property2)) : CollectionsKt.m151137o1(memberDeserializer2.f179478a.m156815c().m156787d().mo154074f(protoContainerM156835c, property2));
                } else {
                    listO1 = null;
                }
                return listO1 == null ? CollectionsKt.m151042n() : listO1;
            }
        });
    }

    /* JADX INFO: renamed from: g */
    private final Annotations m156839g(final MessageLite messageLite, final AnnotatedCallableKind annotatedCallableKind) {
        return new DeserializedAnnotations(this.f179478a.m156820h(), new Function0<List<? extends AnnotationDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer$getReceiverParameterAnnotations$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final List invoke() {
                List listMo154075g;
                MemberDeserializer memberDeserializer = this.f179486g;
                ProtoContainer protoContainerM156835c = memberDeserializer.m156835c(memberDeserializer.f179478a.m156817e());
                if (protoContainerM156835c != null) {
                    listMo154075g = this.f179486g.f179478a.m156815c().m156787d().mo154075g(protoContainerM156835c, messageLite, annotatedCallableKind);
                } else {
                    listMo154075g = null;
                }
                return listMo154075g == null ? CollectionsKt.m151042n() : listMo154075g;
            }
        });
    }

    /* JADX INFO: renamed from: h */
    private final void m156840h(DeserializedSimpleFunctionDescriptor deserializedSimpleFunctionDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor2, List list, List list2, List list3, KotlinType kotlinType, Modality modality, DescriptorVisibility descriptorVisibility, Map map) {
        deserializedSimpleFunctionDescriptor.mo153119k1(receiverParameterDescriptor, receiverParameterDescriptor2, list, list2, list3, kotlinType, modality, descriptorVisibility, map);
    }

    /* JADX INFO: renamed from: k */
    private final int m156841k(int i3) {
        return (i3 & 63) + ((i3 >> 8) << 6);
    }

    /* JADX INFO: renamed from: n */
    private final ReceiverParameterDescriptor m156842n(ProtoBuf.Type type, DeserializationContext deserializationContext, CallableDescriptor callableDescriptor, int i3) {
        return DescriptorFactory.m156323b(callableDescriptor, deserializationContext.m156821i().m156889q(type), null, Annotations.f176841A8.m152862b(), i3);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0085  */
    /* JADX INFO: renamed from: o */
    private final List m156843o(List list, final MessageLite messageLite, final AnnotatedCallableKind annotatedCallableKind) {
        Annotations annotationsM152862b;
        DeclarationDescriptor declarationDescriptorM156817e = this.f179478a.m156817e();
        Intrinsics.m151742h(declarationDescriptorM156817e, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        CallableDescriptor callableDescriptor = (CallableDescriptor) declarationDescriptorM156817e;
        DeclarationDescriptor declarationDescriptorMo152520b = callableDescriptor.mo152520b();
        Intrinsics.m151743i(declarationDescriptorMo152520b, "callableDescriptor.containingDeclaration");
        final ProtoContainer protoContainerM156835c = m156835c(declarationDescriptorMo152520b);
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list2, 10));
        int i3 = 0;
        for (Object obj : list2) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            final ProtoBuf.ValueParameter valueParameter = (ProtoBuf.ValueParameter) obj;
            int iM155270H = valueParameter.m155276N() ? valueParameter.m155270H() : 0;
            if (protoContainerM156835c != null) {
                Boolean boolMo155380d = Flags.f178592c.mo155380d(iM155270H);
                Intrinsics.m151743i(boolMo155380d, "HAS_ANNOTATIONS.get(flags)");
                if (boolMo155380d.booleanValue()) {
                    final int i5 = i3;
                    annotationsM152862b = new NonEmptyDeserializedAnnotations(this.f179478a.m156820h(), new Function0<List<? extends AnnotationDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer$valueParameters$1$annotations$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final List invoke() {
                            return CollectionsKt.m151137o1(this.f179501g.f179478a.m156815c().m156787d().mo154070a(protoContainerM156835c, messageLite, annotatedCallableKind, i5, valueParameter));
                        }
                    });
                } else {
                    annotationsM152862b = Annotations.f176841A8.m152862b();
                }
            } else {
                annotationsM152862b = Annotations.f176841A8.m152862b();
            }
            Name nameM156853b = NameResolverUtilKt.m156853b(this.f179478a.m156819g(), valueParameter.m155271I());
            KotlinType kotlinTypeM156889q = this.f179478a.m156821i().m156889q(ProtoTypeTableUtilKt.m155412q(valueParameter, this.f179478a.m156822j()));
            Boolean boolMo155380d2 = Flags.f178581G.mo155380d(iM155270H);
            Intrinsics.m151743i(boolMo155380d2, "DECLARES_DEFAULT_VALUE.get(flags)");
            boolean zBooleanValue = boolMo155380d2.booleanValue();
            Boolean boolMo155380d3 = Flags.f178582H.mo155380d(iM155270H);
            Intrinsics.m151743i(boolMo155380d3, "IS_CROSSINLINE.get(flags)");
            boolean zBooleanValue2 = boolMo155380d3.booleanValue();
            Boolean boolMo155380d4 = Flags.f178583I.mo155380d(iM155270H);
            Intrinsics.m151743i(boolMo155380d4, "IS_NOINLINE.get(flags)");
            boolean zBooleanValue3 = boolMo155380d4.booleanValue();
            ProtoBuf.Type typeM155415t = ProtoTypeTableUtilKt.m155415t(valueParameter, this.f179478a.m156822j());
            KotlinType kotlinTypeM156889q2 = typeM155415t != null ? this.f179478a.m156821i().m156889q(typeM155415t) : null;
            SourceElement NO_SOURCE = SourceElement.f176800a;
            Intrinsics.m151743i(NO_SOURCE, "NO_SOURCE");
            ArrayList arrayList2 = arrayList;
            arrayList2.add(new ValueParameterDescriptorImpl(callableDescriptor, null, i3, annotationsM152862b, nameM156853b, kotlinTypeM156889q, zBooleanValue, zBooleanValue2, zBooleanValue3, kotlinTypeM156889q2, NO_SOURCE));
            arrayList = arrayList2;
            i3 = i4;
        }
        return CollectionsKt.m151137o1(arrayList);
    }

    /* JADX INFO: renamed from: i */
    public final ClassConstructorDescriptor m156844i(ProtoBuf.Constructor proto, boolean z2) {
        Intrinsics.m151744j(proto, "proto");
        DeclarationDescriptor declarationDescriptorM156817e = this.f179478a.m156817e();
        Intrinsics.m151742h(declarationDescriptorM156817e, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        ClassDescriptor classDescriptor = (ClassDescriptor) declarationDescriptorM156817e;
        int iM154550G = proto.m154550G();
        AnnotatedCallableKind annotatedCallableKind = AnnotatedCallableKind.FUNCTION;
        DeserializedClassConstructorDescriptor deserializedClassConstructorDescriptor = new DeserializedClassConstructorDescriptor(classDescriptor, null, m156836d(proto, iM154550G, annotatedCallableKind), z2, CallableMemberDescriptor.Kind.DECLARATION, proto, this.f179478a.m156819g(), this.f179478a.m156822j(), this.f179478a.m156823k(), this.f179478a.m156816d(), null, 1024, null);
        MemberDeserializer memberDeserializerM156818f = DeserializationContext.m156813b(this.f179478a, deserializedClassConstructorDescriptor, CollectionsKt.m151042n(), null, null, null, null, 60, null).m156818f();
        List listM154553J = proto.m154553J();
        Intrinsics.m151743i(listM154553J, "proto.valueParameterList");
        deserializedClassConstructorDescriptor.m152919m1(memberDeserializerM156818f.m156843o(listM154553J, proto, annotatedCallableKind), ProtoEnumFlagsUtilsKt.m156868a(ProtoEnumFlags.f179520a, (ProtoBuf.Visibility) Flags.f178593d.mo155380d(proto.m154550G())));
        deserializedClassConstructorDescriptor.m152975c1(classDescriptor.mo152678r());
        deserializedClassConstructorDescriptor.m152968S0(classDescriptor.mo152531q0());
        deserializedClassConstructorDescriptor.mo152970U0(!Flags.f178603n.mo155380d(proto.m154550G()).booleanValue());
        return deserializedClassConstructorDescriptor;
    }

    /* JADX INFO: renamed from: j */
    public final SimpleFunctionDescriptor m156845j(ProtoBuf.Function proto) {
        KotlinType kotlinTypeM156889q;
        Intrinsics.m151744j(proto, "proto");
        int iM154734Z = proto.m154750q0() ? proto.m154734Z() : m156841k(proto.m154736b0());
        AnnotatedCallableKind annotatedCallableKind = AnnotatedCallableKind.FUNCTION;
        Annotations annotationsM156836d = m156836d(proto, iM154734Z, annotatedCallableKind);
        Annotations annotationsM156839g = ProtoTypeTableUtilKt.m155402g(proto) ? m156839g(proto, annotatedCallableKind) : Annotations.f176841A8.m152862b();
        DeserializedSimpleFunctionDescriptor deserializedSimpleFunctionDescriptor = new DeserializedSimpleFunctionDescriptor(this.f179478a.m156817e(), null, annotationsM156836d, NameResolverUtilKt.m156853b(this.f179478a.m156819g(), proto.m154735a0()), ProtoEnumFlagsUtilsKt.m156869b(ProtoEnumFlags.f179520a, (ProtoBuf.MemberKind) Flags.f178604o.mo155380d(iM154734Z)), proto, this.f179478a.m156819g(), this.f179478a.m156822j(), Intrinsics.m151739e(DescriptorUtilsKt.m156623l(this.f179478a.m156817e()).m155632c(NameResolverUtilKt.m156853b(this.f179478a.m156819g(), proto.m154735a0())), SuspendFunctionTypeUtilKt.f179532a) ? VersionRequirementTable.f178623b.m155419b() : this.f179478a.m156823k(), this.f179478a.m156816d(), null, 1024, null);
        DeserializationContext deserializationContext = this.f179478a;
        List listM154743j0 = proto.m154743j0();
        Intrinsics.m151743i(listM154743j0, "proto.typeParameterList");
        DeserializationContext deserializationContextM156813b = DeserializationContext.m156813b(deserializationContext, deserializedSimpleFunctionDescriptor, listM154743j0, null, null, null, null, 60, null);
        ProtoBuf.Type typeM155406k = ProtoTypeTableUtilKt.m155406k(proto, this.f179478a.m156822j());
        ReceiverParameterDescriptor receiverParameterDescriptorM156330i = (typeM155406k == null || (kotlinTypeM156889q = deserializationContextM156813b.m156821i().m156889q(typeM155406k)) == null) ? null : DescriptorFactory.m156330i(deserializedSimpleFunctionDescriptor, kotlinTypeM156889q, annotationsM156839g);
        ReceiverParameterDescriptor receiverParameterDescriptorM156837e = m156837e();
        List listM155398c = ProtoTypeTableUtilKt.m155398c(proto, this.f179478a.m156822j());
        List arrayList = new ArrayList();
        int i3 = 0;
        for (Object obj : listM155398c) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            ReceiverParameterDescriptor receiverParameterDescriptorM156842n = m156842n((ProtoBuf.Type) obj, deserializationContextM156813b, deserializedSimpleFunctionDescriptor, i3);
            if (receiverParameterDescriptorM156842n != null) {
                arrayList.add(receiverParameterDescriptorM156842n);
            }
            i3 = i4;
        }
        List listM156887j = deserializationContextM156813b.m156821i().m156887j();
        MemberDeserializer memberDeserializerM156818f = deserializationContextM156813b.m156818f();
        List listM154747n0 = proto.m154747n0();
        Intrinsics.m151743i(listM154747n0, "proto.valueParameterList");
        List listM156843o = memberDeserializerM156818f.m156843o(listM154747n0, proto, AnnotatedCallableKind.FUNCTION);
        KotlinType kotlinTypeM156889q2 = deserializationContextM156813b.m156821i().m156889q(ProtoTypeTableUtilKt.m155408m(proto, this.f179478a.m156822j()));
        ProtoEnumFlags protoEnumFlags = ProtoEnumFlags.f179520a;
        m156840h(deserializedSimpleFunctionDescriptor, receiverParameterDescriptorM156330i, receiverParameterDescriptorM156837e, arrayList, listM156887j, listM156843o, kotlinTypeM156889q2, protoEnumFlags.m156865b((ProtoBuf.Modality) Flags.f178594e.mo155380d(iM154734Z)), ProtoEnumFlagsUtilsKt.m156868a(protoEnumFlags, (ProtoBuf.Visibility) Flags.f178593d.mo155380d(iM154734Z)), MapsKt.m151206k());
        Boolean boolMo155380d = Flags.f178605p.mo155380d(iM154734Z);
        Intrinsics.m151743i(boolMo155380d, "IS_OPERATOR.get(flags)");
        deserializedSimpleFunctionDescriptor.m152974b1(boolMo155380d.booleanValue());
        Boolean boolMo155380d2 = Flags.f178606q.mo155380d(iM154734Z);
        Intrinsics.m151743i(boolMo155380d2, "IS_INFIX.get(flags)");
        deserializedSimpleFunctionDescriptor.m152972Y0(boolMo155380d2.booleanValue());
        Boolean boolMo155380d3 = Flags.f178609t.mo155380d(iM154734Z);
        Intrinsics.m151743i(boolMo155380d3, "IS_EXTERNAL_FUNCTION.get(flags)");
        deserializedSimpleFunctionDescriptor.m152969T0(boolMo155380d3.booleanValue());
        Boolean boolMo155380d4 = Flags.f178607r.mo155380d(iM154734Z);
        Intrinsics.m151743i(boolMo155380d4, "IS_INLINE.get(flags)");
        deserializedSimpleFunctionDescriptor.m152973a1(boolMo155380d4.booleanValue());
        Boolean boolMo155380d5 = Flags.f178608s.mo155380d(iM154734Z);
        Intrinsics.m151743i(boolMo155380d5, "IS_TAILREC.get(flags)");
        deserializedSimpleFunctionDescriptor.m152977e1(boolMo155380d5.booleanValue());
        Boolean boolMo155380d6 = Flags.f178610u.mo155380d(iM154734Z);
        Intrinsics.m151743i(boolMo155380d6, "IS_SUSPEND.get(flags)");
        deserializedSimpleFunctionDescriptor.m152976d1(boolMo155380d6.booleanValue());
        Boolean boolMo155380d7 = Flags.f178611v.mo155380d(iM154734Z);
        Intrinsics.m151743i(boolMo155380d7, "IS_EXPECT_FUNCTION.get(flags)");
        deserializedSimpleFunctionDescriptor.m152968S0(boolMo155380d7.booleanValue());
        deserializedSimpleFunctionDescriptor.mo152970U0(!Flags.f178612w.mo155380d(iM154734Z).booleanValue());
        Pair pairMo156782a = this.f179478a.m156815c().m156791h().mo156782a(proto, deserializedSimpleFunctionDescriptor, this.f179478a.m156822j(), deserializationContextM156813b.m156821i());
        if (pairMo156782a != null) {
            deserializedSimpleFunctionDescriptor.m152966Q0((CallableDescriptor.UserDataKey) pairMo156782a.m150681e(), pairMo156782a.m150682f());
        }
        return deserializedSimpleFunctionDescriptor;
    }

    /* JADX INFO: renamed from: l */
    public final PropertyDescriptor m156846l(ProtoBuf.Property proto) {
        final ProtoBuf.Property property;
        Annotations annotationsM152862b;
        DeserializedPropertyDescriptor deserializedPropertyDescriptor;
        ReceiverParameterDescriptor receiverParameterDescriptorM156330i;
        Flags.FlagField flagField;
        final DeserializedPropertyDescriptor deserializedPropertyDescriptor2;
        PropertyGetterDescriptorImpl propertyGetterDescriptorImpl;
        PropertySetterDescriptorImpl propertySetterDescriptorImplM156326e;
        final MemberDeserializer memberDeserializer;
        PropertyGetterDescriptorImpl propertyGetterDescriptorImplM156325d;
        KotlinType kotlinTypeM156889q;
        Intrinsics.m151744j(proto, "proto");
        int iM154897X = proto.m154911m0() ? proto.m154897X() : m156841k(proto.m154900a0());
        DeclarationDescriptor declarationDescriptorM156817e = this.f179478a.m156817e();
        Annotations annotationsM156836d = m156836d(proto, iM154897X, AnnotatedCallableKind.PROPERTY);
        ProtoEnumFlags protoEnumFlags = ProtoEnumFlags.f179520a;
        Modality modalityM156865b = protoEnumFlags.m156865b((ProtoBuf.Modality) Flags.f178594e.mo155380d(iM154897X));
        DescriptorVisibility descriptorVisibilityM156868a = ProtoEnumFlagsUtilsKt.m156868a(protoEnumFlags, (ProtoBuf.Visibility) Flags.f178593d.mo155380d(iM154897X));
        Boolean boolMo155380d = Flags.f178613x.mo155380d(iM154897X);
        Intrinsics.m151743i(boolMo155380d, "IS_VAR.get(flags)");
        boolean zBooleanValue = boolMo155380d.booleanValue();
        Name nameM156853b = NameResolverUtilKt.m156853b(this.f179478a.m156819g(), proto.m154899Z());
        CallableMemberDescriptor.Kind kindM156869b = ProtoEnumFlagsUtilsKt.m156869b(protoEnumFlags, (ProtoBuf.MemberKind) Flags.f178604o.mo155380d(iM154897X));
        Boolean boolMo155380d2 = Flags.f178576B.mo155380d(iM154897X);
        Intrinsics.m151743i(boolMo155380d2, "IS_LATEINIT.get(flags)");
        boolean zBooleanValue2 = boolMo155380d2.booleanValue();
        Boolean boolMo155380d3 = Flags.f178575A.mo155380d(iM154897X);
        Intrinsics.m151743i(boolMo155380d3, "IS_CONST.get(flags)");
        boolean zBooleanValue3 = boolMo155380d3.booleanValue();
        Boolean boolMo155380d4 = Flags.f178578D.mo155380d(iM154897X);
        Intrinsics.m151743i(boolMo155380d4, "IS_EXTERNAL_PROPERTY.get(flags)");
        boolean zBooleanValue4 = boolMo155380d4.booleanValue();
        Boolean boolMo155380d5 = Flags.f178579E.mo155380d(iM154897X);
        Intrinsics.m151743i(boolMo155380d5, "IS_DELEGATED.get(flags)");
        boolean zBooleanValue5 = boolMo155380d5.booleanValue();
        Boolean boolMo155380d6 = Flags.f178580F.mo155380d(iM154897X);
        Intrinsics.m151743i(boolMo155380d6, "IS_EXPECT_PROPERTY.get(flags)");
        DeserializedPropertyDescriptor deserializedPropertyDescriptor3 = new DeserializedPropertyDescriptor(declarationDescriptorM156817e, null, annotationsM156836d, modalityM156865b, descriptorVisibilityM156868a, zBooleanValue, nameM156853b, kindM156869b, zBooleanValue2, zBooleanValue3, zBooleanValue4, zBooleanValue5, boolMo155380d6.booleanValue(), proto, this.f179478a.m156819g(), this.f179478a.m156822j(), this.f179478a.m156823k(), this.f179478a.m156816d());
        DeserializationContext deserializationContext = this.f179478a;
        List listM154909k0 = proto.m154909k0();
        Intrinsics.m151743i(listM154909k0, "proto.typeParameterList");
        DeserializationContext deserializationContextM156813b = DeserializationContext.m156813b(deserializationContext, deserializedPropertyDescriptor3, listM154909k0, null, null, null, null, 60, null);
        Boolean boolMo155380d7 = Flags.f178614y.mo155380d(iM154897X);
        Intrinsics.m151743i(boolMo155380d7, "HAS_GETTER.get(flags)");
        boolean zBooleanValue6 = boolMo155380d7.booleanValue();
        if (zBooleanValue6 && ProtoTypeTableUtilKt.m155403h(proto)) {
            property = proto;
            annotationsM152862b = m156839g(property, AnnotatedCallableKind.PROPERTY_GETTER);
        } else {
            property = proto;
            annotationsM152862b = Annotations.f176841A8.m152862b();
        }
        KotlinType kotlinTypeM156889q2 = deserializationContextM156813b.m156821i().m156889q(ProtoTypeTableUtilKt.m155409n(property, this.f179478a.m156822j()));
        List listM156887j = deserializationContextM156813b.m156821i().m156887j();
        ReceiverParameterDescriptor receiverParameterDescriptorM156837e = m156837e();
        ProtoBuf.Type typeM155407l = ProtoTypeTableUtilKt.m155407l(property, this.f179478a.m156822j());
        if (typeM155407l == null || (kotlinTypeM156889q = deserializationContextM156813b.m156821i().m156889q(typeM155407l)) == null) {
            deserializedPropertyDescriptor = deserializedPropertyDescriptor3;
            receiverParameterDescriptorM156330i = null;
        } else {
            deserializedPropertyDescriptor = deserializedPropertyDescriptor3;
            receiverParameterDescriptorM156330i = DescriptorFactory.m156330i(deserializedPropertyDescriptor, kotlinTypeM156889q, annotationsM152862b);
        }
        List listM155399d = ProtoTypeTableUtilKt.m155399d(property, this.f179478a.m156822j());
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listM155399d, 10));
        int i3 = 0;
        for (Object obj : listM155399d) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            arrayList.add(m156842n((ProtoBuf.Type) obj, deserializationContextM156813b, deserializedPropertyDescriptor, i3));
            i3 = i4;
        }
        deserializedPropertyDescriptor.m153081Y0(kotlinTypeM156889q2, listM156887j, receiverParameterDescriptorM156837e, receiverParameterDescriptorM156330i, arrayList);
        Boolean boolMo155380d8 = Flags.f178592c.mo155380d(iM154897X);
        Intrinsics.m151743i(boolMo155380d8, "HAS_ANNOTATIONS.get(flags)");
        boolean zBooleanValue7 = boolMo155380d8.booleanValue();
        Flags.FlagField flagField2 = Flags.f178593d;
        ProtoBuf.Visibility visibility = (ProtoBuf.Visibility) flagField2.mo155380d(iM154897X);
        Flags.FlagField flagField3 = Flags.f178594e;
        int iM155379b = Flags.m155379b(zBooleanValue7, visibility, (ProtoBuf.Modality) flagField3.mo155380d(iM154897X), false, false, false);
        if (zBooleanValue6) {
            int iM154898Y = proto.m154912n0() ? proto.m154898Y() : iM155379b;
            Boolean boolMo155380d9 = Flags.f178584J.mo155380d(iM154898Y);
            Intrinsics.m151743i(boolMo155380d9, "IS_NOT_DEFAULT.get(getterFlags)");
            boolean zBooleanValue8 = boolMo155380d9.booleanValue();
            Boolean boolMo155380d10 = Flags.f178585K.mo155380d(iM154898Y);
            Intrinsics.m151743i(boolMo155380d10, "IS_EXTERNAL_ACCESSOR.get(getterFlags)");
            boolean zBooleanValue9 = boolMo155380d10.booleanValue();
            Boolean boolMo155380d11 = Flags.f178586L.mo155380d(iM154898Y);
            Intrinsics.m151743i(boolMo155380d11, "IS_INLINE_ACCESSOR.get(getterFlags)");
            boolean zBooleanValue10 = boolMo155380d11.booleanValue();
            Annotations annotationsM156836d2 = m156836d(property, iM154898Y, AnnotatedCallableKind.PROPERTY_GETTER);
            if (zBooleanValue8) {
                ProtoEnumFlags protoEnumFlags2 = ProtoEnumFlags.f179520a;
                flagField = flagField3;
                deserializedPropertyDescriptor2 = deserializedPropertyDescriptor;
                propertyGetterDescriptorImplM156325d = new PropertyGetterDescriptorImpl(deserializedPropertyDescriptor, annotationsM156836d2, protoEnumFlags2.m156865b((ProtoBuf.Modality) flagField3.mo155380d(iM154898Y)), ProtoEnumFlagsUtilsKt.m156868a(protoEnumFlags2, (ProtoBuf.Visibility) flagField2.mo155380d(iM154898Y)), !zBooleanValue8, zBooleanValue9, zBooleanValue10, deserializedPropertyDescriptor.getKind(), null, SourceElement.f176800a);
            } else {
                flagField = flagField3;
                deserializedPropertyDescriptor2 = deserializedPropertyDescriptor;
                propertyGetterDescriptorImplM156325d = DescriptorFactory.m156325d(deserializedPropertyDescriptor2, annotationsM156836d2);
                Intrinsics.m151743i(propertyGetterDescriptorImplM156325d, "{\n                Descri…nnotations)\n            }");
            }
            propertyGetterDescriptorImplM156325d.m153108M0(deserializedPropertyDescriptor2.getReturnType());
            propertyGetterDescriptorImpl = propertyGetterDescriptorImplM156325d;
        } else {
            deserializationContextM156813b = deserializationContextM156813b;
            flagField = flagField3;
            flagField2 = flagField2;
            deserializedPropertyDescriptor2 = deserializedPropertyDescriptor;
            propertyGetterDescriptorImpl = null;
        }
        Boolean boolMo155380d12 = Flags.f178615z.mo155380d(iM154897X);
        Intrinsics.m151743i(boolMo155380d12, "HAS_SETTER.get(flags)");
        if (boolMo155380d12.booleanValue()) {
            if (proto.m154919u0()) {
                iM155379b = proto.m154905f0();
            }
            int i5 = iM155379b;
            Boolean boolMo155380d13 = Flags.f178584J.mo155380d(i5);
            Intrinsics.m151743i(boolMo155380d13, "IS_NOT_DEFAULT.get(setterFlags)");
            boolean zBooleanValue11 = boolMo155380d13.booleanValue();
            Boolean boolMo155380d14 = Flags.f178585K.mo155380d(i5);
            Intrinsics.m151743i(boolMo155380d14, "IS_EXTERNAL_ACCESSOR.get(setterFlags)");
            boolean zBooleanValue12 = boolMo155380d14.booleanValue();
            Boolean boolMo155380d15 = Flags.f178586L.mo155380d(i5);
            Intrinsics.m151743i(boolMo155380d15, "IS_INLINE_ACCESSOR.get(setterFlags)");
            boolean zBooleanValue13 = boolMo155380d15.booleanValue();
            AnnotatedCallableKind annotatedCallableKind = AnnotatedCallableKind.PROPERTY_SETTER;
            Annotations annotationsM156836d3 = m156836d(property, i5, annotatedCallableKind);
            if (zBooleanValue11) {
                ProtoEnumFlags protoEnumFlags3 = ProtoEnumFlags.f179520a;
                PropertySetterDescriptorImpl propertySetterDescriptorImpl = new PropertySetterDescriptorImpl(deserializedPropertyDescriptor2, annotationsM156836d3, protoEnumFlags3.m156865b((ProtoBuf.Modality) flagField.mo155380d(i5)), ProtoEnumFlagsUtilsKt.m156868a(protoEnumFlags3, (ProtoBuf.Visibility) flagField2.mo155380d(i5)), !zBooleanValue11, zBooleanValue12, zBooleanValue13, deserializedPropertyDescriptor2.getKind(), null, SourceElement.f176800a);
                propertySetterDescriptorImpl.m153112N0((ValueParameterDescriptor) CollectionsKt.m151111Y0(DeserializationContext.m156813b(deserializationContextM156813b, propertySetterDescriptorImpl, CollectionsKt.m151042n(), null, null, null, null, 60, null).m156818f().m156843o(CollectionsKt.m151033e(proto.m154906g0()), property, annotatedCallableKind)));
                propertySetterDescriptorImplM156326e = propertySetterDescriptorImpl;
            } else {
                propertySetterDescriptorImplM156326e = DescriptorFactory.m156326e(deserializedPropertyDescriptor2, annotationsM156836d3, Annotations.f176841A8.m152862b());
                Intrinsics.m151743i(propertySetterDescriptorImplM156326e, "{\n                Descri…          )\n            }");
            }
        } else {
            propertySetterDescriptorImplM156326e = null;
        }
        Boolean boolMo155380d16 = Flags.f178577C.mo155380d(iM154897X);
        Intrinsics.m151743i(boolMo155380d16, "HAS_CONSTANT.get(flags)");
        if (boolMo155380d16.booleanValue()) {
            memberDeserializer = this;
            deserializedPropertyDescriptor2.m153153I0(new Function0<NullableLazyValue<? extends ConstantValue<?>>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer$loadProperty$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final NullableLazyValue invoke() {
                    StorageManager storageManagerM156820h = this.f179489g.f179478a.m156820h();
                    final MemberDeserializer memberDeserializer2 = this.f179489g;
                    final ProtoBuf.Property property2 = property;
                    final DeserializedPropertyDescriptor deserializedPropertyDescriptor4 = deserializedPropertyDescriptor2;
                    return storageManagerM156820h.mo157060g(new Function0<ConstantValue<?>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer$loadProperty$4.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final ConstantValue invoke() {
                            MemberDeserializer memberDeserializer3 = memberDeserializer2;
                            ProtoContainer protoContainerM156835c = memberDeserializer3.m156835c(memberDeserializer3.f179478a.m156817e());
                            Intrinsics.m151741g(protoContainerM156835c);
                            AnnotationAndConstantLoader annotationAndConstantLoaderM156787d = memberDeserializer2.f179478a.m156815c().m156787d();
                            ProtoBuf.Property property3 = property2;
                            KotlinType returnType = deserializedPropertyDescriptor4.getReturnType();
                            Intrinsics.m151743i(returnType, "property.returnType");
                            return (ConstantValue) annotationAndConstantLoaderM156787d.mo154051e(protoContainerM156835c, property3, returnType);
                        }
                    });
                }
            });
        } else {
            memberDeserializer = this;
        }
        DeclarationDescriptor declarationDescriptorM156817e2 = memberDeserializer.f179478a.m156817e();
        ClassDescriptor classDescriptor = declarationDescriptorM156817e2 instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorM156817e2 : null;
        if ((classDescriptor != null ? classDescriptor.getKind() : null) == ClassKind.ANNOTATION_CLASS) {
            deserializedPropertyDescriptor2.m153153I0(new Function0<NullableLazyValue<? extends ConstantValue<?>>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer$loadProperty$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final NullableLazyValue invoke() {
                    StorageManager storageManagerM156820h = this.f179495g.f179478a.m156820h();
                    final MemberDeserializer memberDeserializer2 = this.f179495g;
                    final ProtoBuf.Property property2 = property;
                    final DeserializedPropertyDescriptor deserializedPropertyDescriptor4 = deserializedPropertyDescriptor2;
                    return storageManagerM156820h.mo157060g(new Function0<ConstantValue<?>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer$loadProperty$5.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final ConstantValue invoke() {
                            MemberDeserializer memberDeserializer3 = memberDeserializer2;
                            ProtoContainer protoContainerM156835c = memberDeserializer3.m156835c(memberDeserializer3.f179478a.m156817e());
                            Intrinsics.m151741g(protoContainerM156835c);
                            AnnotationAndConstantLoader annotationAndConstantLoaderM156787d = memberDeserializer2.f179478a.m156815c().m156787d();
                            ProtoBuf.Property property3 = property2;
                            KotlinType returnType = deserializedPropertyDescriptor4.getReturnType();
                            Intrinsics.m151743i(returnType, "property.returnType");
                            return (ConstantValue) annotationAndConstantLoaderM156787d.mo154052j(protoContainerM156835c, property3, returnType);
                        }
                    });
                }
            });
        }
        deserializedPropertyDescriptor2.m153076S0(propertyGetterDescriptorImpl, propertySetterDescriptorImplM156326e, new FieldDescriptorImpl(memberDeserializer.m156838f(property, false), deserializedPropertyDescriptor2), new FieldDescriptorImpl(memberDeserializer.m156838f(property, true), deserializedPropertyDescriptor2));
        return deserializedPropertyDescriptor2;
    }

    /* JADX INFO: renamed from: m */
    public final TypeAliasDescriptor m156847m(ProtoBuf.TypeAlias proto) {
        Intrinsics.m151744j(proto, "proto");
        Annotations.Companion companion = Annotations.f176841A8;
        List listM155146N = proto.m155146N();
        Intrinsics.m151743i(listM155146N, "proto.annotationList");
        List<ProtoBuf.Annotation> list = listM155146N;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        for (ProtoBuf.Annotation it : list) {
            AnnotationDeserializer annotationDeserializer = this.f179479b;
            Intrinsics.m151743i(it, "it");
            arrayList.add(annotationDeserializer.m156767a(it, this.f179478a.m156819g()));
        }
        DeserializedTypeAliasDescriptor deserializedTypeAliasDescriptor = new DeserializedTypeAliasDescriptor(this.f179478a.m156820h(), this.f179478a.m156817e(), companion.m152861a(arrayList), NameResolverUtilKt.m156853b(this.f179478a.m156819g(), proto.m155151T()), ProtoEnumFlagsUtilsKt.m156868a(ProtoEnumFlags.f179520a, (ProtoBuf.Visibility) Flags.f178593d.mo155380d(proto.m155150S())), proto, this.f179478a.m156819g(), this.f179478a.m156822j(), this.f179478a.m156823k(), this.f179478a.m156816d());
        DeserializationContext deserializationContext = this.f179478a;
        List listM155154W = proto.m155154W();
        Intrinsics.m151743i(listM155154W, "proto.typeParameterList");
        DeserializationContext deserializationContextM156813b = DeserializationContext.m156813b(deserializationContext, deserializedTypeAliasDescriptor, listM155154W, null, null, null, null, 60, null);
        deserializedTypeAliasDescriptor.m157041M0(deserializationContextM156813b.m156821i().m156887j(), deserializationContextM156813b.m156821i().m156888l(ProtoTypeTableUtilKt.m155413r(proto, this.f179478a.m156822j()), false), deserializationContextM156813b.m156821i().m156888l(ProtoTypeTableUtilKt.m155400e(proto, this.f179478a.m156822j()), false));
        return deserializedTypeAliasDescriptor;
    }
}
