package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PackageFragmentDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* JADX INFO: loaded from: classes5.dex */
public abstract class DeserializedPackageFragment extends PackageFragmentDescriptorImpl {

    /* JADX INFO: renamed from: i */
    private final StorageManager f179460i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeserializedPackageFragment(FqName fqName, StorageManager storageManager, ModuleDescriptor module) {
        super(module, fqName);
        Intrinsics.m151744j(fqName, "fqName");
        Intrinsics.m151744j(storageManager, "storageManager");
        Intrinsics.m151744j(module, "module");
        this.f179460i = storageManager;
    }

    /* JADX INFO: renamed from: E0 */
    public abstract ClassDataFinder mo156824E0();

    /* JADX INFO: renamed from: G0 */
    public boolean m156825G0(Name name) {
        Intrinsics.m151744j(name, "name");
        MemberScope memberScopeMo152642q = mo152642q();
        return (memberScopeMo152642q instanceof DeserializedMemberScope) && ((DeserializedMemberScope) memberScopeMo152642q).m156975q().contains(name);
    }

    /* JADX INFO: renamed from: H0 */
    public abstract void mo156826H0(DeserializationComponents deserializationComponents);
}
