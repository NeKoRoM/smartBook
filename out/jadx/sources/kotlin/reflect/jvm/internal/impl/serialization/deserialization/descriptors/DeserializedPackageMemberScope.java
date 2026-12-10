package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.incremental.UtilsKt;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationContext;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public class DeserializedPackageMemberScope extends DeserializedMemberScope {

    /* JADX INFO: renamed from: g */
    private final PackageFragmentDescriptor f179664g;

    /* JADX INFO: renamed from: h */
    private final String f179665h;

    /* JADX INFO: renamed from: i */
    private final FqName f179666i;

    public DeserializedPackageMemberScope(PackageFragmentDescriptor packageDescriptor, ProtoBuf.Package proto, NameResolver nameResolver, BinaryVersion metadataVersion, DeserializedContainerSource deserializedContainerSource, DeserializationComponents components, String debugName, Function0 classNames) {
        Intrinsics.m151744j(packageDescriptor, "packageDescriptor");
        Intrinsics.m151744j(proto, "proto");
        Intrinsics.m151744j(nameResolver, "nameResolver");
        Intrinsics.m151744j(metadataVersion, "metadataVersion");
        Intrinsics.m151744j(components, "components");
        Intrinsics.m151744j(debugName, "debugName");
        Intrinsics.m151744j(classNames, "classNames");
        ProtoBuf.TypeTable typeTableM154810S = proto.m154810S();
        Intrinsics.m151743i(typeTableM154810S, "proto.typeTable");
        TypeTable typeTable = new TypeTable(typeTableM154810S);
        VersionRequirementTable.Companion companion = VersionRequirementTable.f178623b;
        ProtoBuf.VersionRequirementTable versionRequirementTableM154811T = proto.m154811T();
        Intrinsics.m151743i(versionRequirementTableM154811T, "proto.versionRequirementTable");
        DeserializationContext deserializationContextM156784a = components.m156784a(packageDescriptor, nameResolver, typeTable, companion.m155418a(versionRequirementTableM154811T), metadataVersion, deserializedContainerSource);
        List listM154803L = proto.m154803L();
        Intrinsics.m151743i(listM154803L, "proto.functionList");
        List listM154806O = proto.m154806O();
        Intrinsics.m151743i(listM154806O, "proto.propertyList");
        List listM154809R = proto.m154809R();
        Intrinsics.m151743i(listM154809R, "proto.typeAliasList");
        super(deserializationContextM156784a, listM154803L, listM154806O, listM154809R, classNames);
        this.f179664g = packageDescriptor;
        this.f179665h = debugName;
        this.f179666i = packageDescriptor.mo152790d();
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* JADX INFO: renamed from: f */
    public ClassifierDescriptor mo153651f(Name name, LookupLocation location) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(location, "location");
        m157034z(name, location);
        return super.mo153651f(name, location);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
    /* JADX INFO: renamed from: i */
    protected void mo156940i(Collection result, Function1 nameFilter) {
        Intrinsics.m151744j(result, "result");
        Intrinsics.m151744j(nameFilter, "nameFilter");
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
    /* JADX INFO: renamed from: m */
    protected ClassId mo156943m(Name name) {
        Intrinsics.m151744j(name, "name");
        return new ClassId(this.f179666i, name);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
    /* JADX INFO: renamed from: s */
    protected Set mo156944s() {
        return SetsKt.m151242e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
    /* JADX INFO: renamed from: t */
    protected Set mo156945t() {
        return SetsKt.m151242e();
    }

    public String toString() {
        return this.f179665h;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
    /* JADX INFO: renamed from: u */
    protected Set mo156946u() {
        return SetsKt.m151242e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
    /* JADX INFO: renamed from: w */
    protected boolean mo156976w(Name name) {
        Intrinsics.m151744j(name, "name");
        if (!super.mo156976w(name)) {
            Iterable iterableM156794k = m156974p().m156815c().m156794k();
            if (!(iterableM156794k instanceof Collection) || !((Collection) iterableM156794k).isEmpty()) {
                Iterator it = iterableM156794k.iterator();
                while (it.hasNext()) {
                    if (((ClassDescriptorFactory) it.next()).mo152501a(this.f179666i, name)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public List mo152947g(DescriptorKindFilter kindFilter, Function1 nameFilter) {
        Intrinsics.m151744j(kindFilter, "kindFilter");
        Intrinsics.m151744j(nameFilter, "nameFilter");
        Collection collectionM156973j = m156973j(kindFilter, nameFilter, NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS);
        Iterable iterableM156794k = m156974p().m156815c().m156794k();
        ArrayList arrayList = new ArrayList();
        Iterator it = iterableM156794k.iterator();
        while (it.hasNext()) {
            CollectionsKt.m151060E(arrayList, ((ClassDescriptorFactory) it.next()).mo152503c(this.f179666i));
        }
        return CollectionsKt.m151106T0(collectionM156973j, arrayList);
    }

    /* JADX INFO: renamed from: z */
    public void m157034z(Name name, LookupLocation location) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(location, "location");
        UtilsKt.m153311b(m156974p().m156815c().m156798o(), location, this.f179664g, name);
    }
}
