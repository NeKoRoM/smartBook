package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderOptimized;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractDeserializedPackageFragmentProvider implements PackageFragmentProviderOptimized {

    /* JADX INFO: renamed from: a */
    private final StorageManager f179397a;

    /* JADX INFO: renamed from: b */
    private final KotlinMetadataFinder f179398b;

    /* JADX INFO: renamed from: c */
    private final ModuleDescriptor f179399c;

    /* JADX INFO: renamed from: d */
    protected DeserializationComponents f179400d;

    /* JADX INFO: renamed from: e */
    private final MemoizedFunctionToNullable f179401e;

    public AbstractDeserializedPackageFragmentProvider(StorageManager storageManager, KotlinMetadataFinder finder, ModuleDescriptor moduleDescriptor) {
        Intrinsics.m151744j(storageManager, "storageManager");
        Intrinsics.m151744j(finder, "finder");
        Intrinsics.m151744j(moduleDescriptor, "moduleDescriptor");
        this.f179397a = storageManager;
        this.f179398b = finder;
        this.f179399c = moduleDescriptor;
        this.f179401e = storageManager.mo157056c(new Function1<FqName, PackageFragmentDescriptor>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.AbstractDeserializedPackageFragmentProvider$fragments$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final PackageFragmentDescriptor invoke(FqName fqName) {
                Intrinsics.m151744j(fqName, "fqName");
                DeserializedPackageFragment deserializedPackageFragmentMo152651d = this.f179402g.mo152651d(fqName);
                if (deserializedPackageFragmentMo152651d == null) {
                    return null;
                }
                deserializedPackageFragmentMo152651d.mo156826H0(this.f179402g.m156754e());
                return deserializedPackageFragmentMo152651d;
            }
        });
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider
    /* JADX INFO: renamed from: a */
    public List mo152791a(FqName fqName) {
        Intrinsics.m151744j(fqName, "fqName");
        return CollectionsKt.m151046r(this.f179401e.invoke(fqName));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderOptimized
    /* JADX INFO: renamed from: b */
    public void mo152793b(FqName fqName, Collection packageFragments) {
        Intrinsics.m151744j(fqName, "fqName");
        Intrinsics.m151744j(packageFragments, "packageFragments");
        kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.m157695a(packageFragments, this.f179401e.invoke(fqName));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderOptimized
    /* JADX INFO: renamed from: c */
    public boolean mo152794c(FqName fqName) {
        Intrinsics.m151744j(fqName, "fqName");
        return (this.f179401e.mo157086v(fqName) ? (PackageFragmentDescriptor) this.f179401e.invoke(fqName) : mo152651d(fqName)) == null;
    }

    /* JADX INFO: renamed from: d */
    protected abstract DeserializedPackageFragment mo152651d(FqName fqName);

    /* JADX INFO: renamed from: e */
    protected final DeserializationComponents m156754e() {
        DeserializationComponents deserializationComponents = this.f179400d;
        if (deserializationComponents != null) {
            return deserializationComponents;
        }
        Intrinsics.m151734B("components");
        return null;
    }

    /* JADX INFO: renamed from: f */
    protected final KotlinMetadataFinder m156755f() {
        return this.f179398b;
    }

    /* JADX INFO: renamed from: g */
    protected final ModuleDescriptor m156756g() {
        return this.f179399c;
    }

    /* JADX INFO: renamed from: h */
    protected final StorageManager m156757h() {
        return this.f179397a;
    }

    /* JADX INFO: renamed from: i */
    protected final void m156758i(DeserializationComponents deserializationComponents) {
        Intrinsics.m151744j(deserializationComponents, "<set-?>");
        this.f179400d = deserializationComponents;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider
    /* JADX INFO: renamed from: p */
    public Collection mo152792p(FqName fqName, Function1 nameFilter) {
        Intrinsics.m151744j(fqName, "fqName");
        Intrinsics.m151744j(nameFilter, "nameFilter");
        return SetsKt.m151242e();
    }
}
