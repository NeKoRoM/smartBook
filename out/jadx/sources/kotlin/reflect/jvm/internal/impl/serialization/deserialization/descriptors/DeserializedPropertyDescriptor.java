package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes6.dex */
public final class DeserializedPropertyDescriptor extends PropertyDescriptorImpl implements DeserializedCallableMemberDescriptor {

    /* JADX INFO: renamed from: E */
    private final ProtoBuf.Property f179667E;

    /* JADX INFO: renamed from: F */
    private final NameResolver f179668F;

    /* JADX INFO: renamed from: G */
    private final TypeTable f179669G;

    /* JADX INFO: renamed from: H */
    private final VersionRequirementTable f179670H;

    /* JADX INFO: renamed from: I */
    private final DeserializedContainerSource f179671I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeserializedPropertyDescriptor(DeclarationDescriptor containingDeclaration, PropertyDescriptor propertyDescriptor, Annotations annotations, Modality modality, DescriptorVisibility visibility, boolean z2, Name name, CallableMemberDescriptor.Kind kind, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, ProtoBuf.Property proto, NameResolver nameResolver, TypeTable typeTable, VersionRequirementTable versionRequirementTable, DeserializedContainerSource deserializedContainerSource) {
        super(containingDeclaration, propertyDescriptor, annotations, modality, visibility, z2, name, kind, SourceElement.f176800a, z3, z4, z7, false, z5, z6);
        Intrinsics.m151744j(containingDeclaration, "containingDeclaration");
        Intrinsics.m151744j(annotations, "annotations");
        Intrinsics.m151744j(modality, "modality");
        Intrinsics.m151744j(visibility, "visibility");
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(kind, "kind");
        Intrinsics.m151744j(proto, "proto");
        Intrinsics.m151744j(nameResolver, "nameResolver");
        Intrinsics.m151744j(typeTable, "typeTable");
        Intrinsics.m151744j(versionRequirementTable, "versionRequirementTable");
        this.f179667E = proto;
        this.f179668F = nameResolver;
        this.f179669G = typeTable;
        this.f179670H = versionRequirementTable;
        this.f179671I = deserializedContainerSource;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl
    /* JADX INFO: renamed from: M0 */
    protected PropertyDescriptorImpl mo153072M0(DeclarationDescriptor newOwner, Modality newModality, DescriptorVisibility newVisibility, PropertyDescriptor propertyDescriptor, CallableMemberDescriptor.Kind kind, Name newName, SourceElement source) {
        Intrinsics.m151744j(newOwner, "newOwner");
        Intrinsics.m151744j(newModality, "newModality");
        Intrinsics.m151744j(newVisibility, "newVisibility");
        Intrinsics.m151744j(kind, "kind");
        Intrinsics.m151744j(newName, "newName");
        Intrinsics.m151744j(source, "source");
        return new DeserializedPropertyDescriptor(newOwner, propertyDescriptor, getAnnotations(), newModality, newVisibility, mo152838B(), newName, kind, mo152839B0(), isConst(), isExternal(), mo152841W(), mo152531q0(), mo156905J(), mo156906Z(), mo156911z(), m157036d1(), mo156907a0());
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberDescriptor
    /* JADX INFO: renamed from: Z */
    public NameResolver mo156906Z() {
        return this.f179668F;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberDescriptor
    /* JADX INFO: renamed from: a0 */
    public DeserializedContainerSource mo156907a0() {
        return this.f179671I;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberDescriptor
    /* JADX INFO: renamed from: c1, reason: merged with bridge method [inline-methods] */
    public ProtoBuf.Property mo156905J() {
        return this.f179667E;
    }

    /* JADX INFO: renamed from: d1 */
    public VersionRequirementTable m157036d1() {
        return this.f179670H;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public boolean isExternal() {
        Boolean boolMo155380d = Flags.f178578D.mo155380d(mo156905J().m154897X());
        Intrinsics.m151743i(boolMo155380d, "IS_EXTERNAL_PROPERTY.get(proto.flags)");
        return boolMo155380d.booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberDescriptor
    /* JADX INFO: renamed from: z */
    public TypeTable mo156911z() {
        return this.f179669G;
    }
}
