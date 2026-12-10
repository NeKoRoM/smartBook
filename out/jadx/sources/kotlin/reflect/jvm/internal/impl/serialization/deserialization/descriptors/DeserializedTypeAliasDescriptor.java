package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutionKt;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;

/* JADX INFO: loaded from: classes5.dex */
public final class DeserializedTypeAliasDescriptor extends AbstractTypeAliasDescriptor implements DeserializedMemberDescriptor {

    /* JADX INFO: renamed from: j */
    private final StorageManager f179677j;

    /* JADX INFO: renamed from: k */
    private final ProtoBuf.TypeAlias f179678k;

    /* JADX INFO: renamed from: l */
    private final NameResolver f179679l;

    /* JADX INFO: renamed from: m */
    private final TypeTable f179680m;

    /* JADX INFO: renamed from: n */
    private final VersionRequirementTable f179681n;

    /* JADX INFO: renamed from: o */
    private final DeserializedContainerSource f179682o;

    /* JADX INFO: renamed from: p */
    private Collection f179683p;

    /* JADX INFO: renamed from: q */
    private SimpleType f179684q;

    /* JADX INFO: renamed from: r */
    private SimpleType f179685r;

    /* JADX INFO: renamed from: s */
    private List f179686s;

    /* JADX INFO: renamed from: t */
    private SimpleType f179687t;

    /* JADX WARN: Illegal instructions before constructor call */
    public DeserializedTypeAliasDescriptor(StorageManager storageManager, DeclarationDescriptor containingDeclaration, Annotations annotations, Name name, DescriptorVisibility visibility, ProtoBuf.TypeAlias proto, NameResolver nameResolver, TypeTable typeTable, VersionRequirementTable versionRequirementTable, DeserializedContainerSource deserializedContainerSource) {
        Intrinsics.m151744j(storageManager, "storageManager");
        Intrinsics.m151744j(containingDeclaration, "containingDeclaration");
        Intrinsics.m151744j(annotations, "annotations");
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(visibility, "visibility");
        Intrinsics.m151744j(proto, "proto");
        Intrinsics.m151744j(nameResolver, "nameResolver");
        Intrinsics.m151744j(typeTable, "typeTable");
        Intrinsics.m151744j(versionRequirementTable, "versionRequirementTable");
        SourceElement NO_SOURCE = SourceElement.f176800a;
        Intrinsics.m151743i(NO_SOURCE, "NO_SOURCE");
        super(containingDeclaration, annotations, name, NO_SOURCE, visibility);
        this.f179677j = storageManager;
        this.f179678k = proto;
        this.f179679l = nameResolver;
        this.f179680m = typeTable;
        this.f179681n = versionRequirementTable;
        this.f179682o = deserializedContainerSource;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor
    /* JADX INFO: renamed from: I0 */
    protected List mo152889I0() {
        List list = this.f179686s;
        if (list != null) {
            return list;
        }
        Intrinsics.m151734B("typeConstructorParameters");
        return null;
    }

    /* JADX INFO: renamed from: K0 */
    public ProtoBuf.TypeAlias m157039K0() {
        return this.f179678k;
    }

    /* JADX INFO: renamed from: L0 */
    public VersionRequirementTable m157040L0() {
        return this.f179681n;
    }

    /* JADX INFO: renamed from: M0 */
    public final void m157041M0(List declaredTypeParameters, SimpleType underlyingType, SimpleType expandedType) {
        Intrinsics.m151744j(declaredTypeParameters, "declaredTypeParameters");
        Intrinsics.m151744j(underlyingType, "underlyingType");
        Intrinsics.m151744j(expandedType, "expandedType");
        m152890J0(declaredTypeParameters);
        this.f179684q = underlyingType;
        this.f179685r = expandedType;
        this.f179686s = TypeParameterUtilsKt.m152828d(this);
        this.f179687t = m152886E0();
        this.f179683p = m152888H0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.Substitutable
    /* JADX INFO: renamed from: N0, reason: merged with bridge method [inline-methods] */
    public TypeAliasDescriptor mo152680c(TypeSubstitutor substitutor) {
        Intrinsics.m151744j(substitutor, "substitutor");
        if (substitutor.m157377k()) {
            return this;
        }
        StorageManager storageManagerMo152891c0 = mo152891c0();
        DeclarationDescriptor containingDeclaration = mo152520b();
        Intrinsics.m151743i(containingDeclaration, "containingDeclaration");
        Annotations annotations = getAnnotations();
        Intrinsics.m151743i(annotations, "annotations");
        Name name = getName();
        Intrinsics.m151743i(name, "name");
        DeserializedTypeAliasDescriptor deserializedTypeAliasDescriptor = new DeserializedTypeAliasDescriptor(storageManagerMo152891c0, containingDeclaration, annotations, name, getVisibility(), m157039K0(), mo156906Z(), mo156911z(), m157040L0(), mo156907a0());
        List listMo152533s = mo152533s();
        SimpleType simpleTypeMo152824y0 = mo152824y0();
        Variance variance = Variance.INVARIANT;
        KotlinType kotlinTypeM157379n = substitutor.m157379n(simpleTypeMo152824y0, variance);
        Intrinsics.m151743i(kotlinTypeM157379n, "substitutor.safeSubstitu…Type, Variance.INVARIANT)");
        SimpleType simpleTypeM157356a = TypeSubstitutionKt.m157356a(kotlinTypeM157379n);
        KotlinType kotlinTypeM157379n2 = substitutor.m157379n(mo152822Y(), variance);
        Intrinsics.m151743i(kotlinTypeM157379n2, "substitutor.safeSubstitu…Type, Variance.INVARIANT)");
        deserializedTypeAliasDescriptor.m157041M0(listMo152533s, simpleTypeM157356a, TypeSubstitutionKt.m157356a(kotlinTypeM157379n2));
        return deserializedTypeAliasDescriptor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor
    /* JADX INFO: renamed from: Y */
    public SimpleType mo152822Y() {
        SimpleType simpleType = this.f179685r;
        if (simpleType != null) {
            return simpleType;
        }
        Intrinsics.m151734B("expandedType");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberDescriptor
    /* JADX INFO: renamed from: Z */
    public NameResolver mo156906Z() {
        return this.f179679l;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberDescriptor
    /* JADX INFO: renamed from: a0 */
    public DeserializedContainerSource mo156907a0() {
        return this.f179682o;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor
    /* JADX INFO: renamed from: c0 */
    protected StorageManager mo152891c0() {
        return this.f179677j;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor
    /* JADX INFO: renamed from: k */
    public ClassDescriptor mo152823k() {
        if (KotlinTypeKt.m157237a(mo152822Y())) {
            return null;
        }
        ClassifierDescriptor classifierDescriptorMo152538d = mo152822Y().mo156539J0().mo152538d();
        if (classifierDescriptorMo152538d instanceof ClassDescriptor) {
            return (ClassDescriptor) classifierDescriptorMo152538d;
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
    /* JADX INFO: renamed from: r */
    public SimpleType mo152678r() {
        SimpleType simpleType = this.f179687t;
        if (simpleType != null) {
            return simpleType;
        }
        Intrinsics.m151734B("defaultTypeImpl");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor
    /* JADX INFO: renamed from: y0 */
    public SimpleType mo152824y0() {
        SimpleType simpleType = this.f179684q;
        if (simpleType != null) {
            return simpleType;
        }
        Intrinsics.m151734B("underlyingType");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberDescriptor
    /* JADX INFO: renamed from: z */
    public TypeTable mo156911z() {
        return this.f179680m;
    }
}
