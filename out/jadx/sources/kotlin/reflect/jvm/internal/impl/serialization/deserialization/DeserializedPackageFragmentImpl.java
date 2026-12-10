package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolverImpl;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPackageMemberScope;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* JADX INFO: loaded from: classes3.dex */
public abstract class DeserializedPackageFragmentImpl extends DeserializedPackageFragment {

    /* JADX INFO: renamed from: j */
    private final BinaryVersion f179461j;

    /* JADX INFO: renamed from: k */
    private final DeserializedContainerSource f179462k;

    /* JADX INFO: renamed from: l */
    private final NameResolverImpl f179463l;

    /* JADX INFO: renamed from: m */
    private final ProtoBasedClassDataFinder f179464m;

    /* JADX INFO: renamed from: n */
    private ProtoBuf.PackageFragment f179465n;

    /* JADX INFO: renamed from: o */
    private MemberScope f179466o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeserializedPackageFragmentImpl(FqName fqName, StorageManager storageManager, ModuleDescriptor module, ProtoBuf.PackageFragment proto, BinaryVersion metadataVersion, DeserializedContainerSource deserializedContainerSource) {
        super(fqName, storageManager, module);
        Intrinsics.m151744j(fqName, "fqName");
        Intrinsics.m151744j(storageManager, "storageManager");
        Intrinsics.m151744j(module, "module");
        Intrinsics.m151744j(proto, "proto");
        Intrinsics.m151744j(metadataVersion, "metadataVersion");
        this.f179461j = metadataVersion;
        this.f179462k = deserializedContainerSource;
        ProtoBuf.StringTable stringTableM154848L = proto.m154848L();
        Intrinsics.m151743i(stringTableM154848L, "proto.strings");
        ProtoBuf.QualifiedNameTable qualifiedNameTableM154847K = proto.m154847K();
        Intrinsics.m151743i(qualifiedNameTableM154847K, "proto.qualifiedNames");
        NameResolverImpl nameResolverImpl = new NameResolverImpl(stringTableM154848L, qualifiedNameTableM154847K);
        this.f179463l = nameResolverImpl;
        this.f179464m = new ProtoBasedClassDataFinder(proto, nameResolverImpl, metadataVersion, new Function1<ClassId, SourceElement>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializedPackageFragmentImpl$classDataFinder$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SourceElement invoke(ClassId it) {
                Intrinsics.m151744j(it, "it");
                DeserializedContainerSource deserializedContainerSource2 = this.f179467g.f179462k;
                if (deserializedContainerSource2 != null) {
                    return deserializedContainerSource2;
                }
                SourceElement NO_SOURCE = SourceElement.f176800a;
                Intrinsics.m151743i(NO_SOURCE, "NO_SOURCE");
                return NO_SOURCE;
            }
        });
        this.f179465n = proto;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializedPackageFragment
    /* JADX INFO: renamed from: H0 */
    public void mo156826H0(DeserializationComponents components) {
        Intrinsics.m151744j(components, "components");
        ProtoBuf.PackageFragment packageFragment = this.f179465n;
        if (packageFragment == null) {
            throw new IllegalStateException("Repeated call to DeserializedPackageFragmentImpl::initialize");
        }
        this.f179465n = null;
        ProtoBuf.Package packageM154846J = packageFragment.m154846J();
        Intrinsics.m151743i(packageM154846J, "proto.`package`");
        this.f179466o = new DeserializedPackageMemberScope(this, packageM154846J, this.f179463l, this.f179461j, this.f179462k, components, "scope of " + this, new Function0<Collection<? extends Name>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializedPackageFragmentImpl$initialize$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Collection invoke() {
                Collection collectionM156854b = this.f179468g.mo156824E0().m156854b();
                ArrayList arrayList = new ArrayList();
                for (Object obj : collectionM156854b) {
                    ClassId classId = (ClassId) obj;
                    if (!classId.m155628l() && !ClassDeserializer.f179418c.m156780a().contains(classId)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((ClassId) it.next()).m155626j());
                }
                return arrayList2;
            }
        });
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializedPackageFragment
    /* JADX INFO: renamed from: J0, reason: merged with bridge method [inline-methods] */
    public ProtoBasedClassDataFinder mo156824E0() {
        return this.f179464m;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor
    /* JADX INFO: renamed from: q */
    public MemberScope mo152642q() {
        MemberScope memberScope = this.f179466o;
        if (memberScope != null) {
            return memberScope;
        }
        Intrinsics.m151734B("_memberScope");
        return null;
    }
}
