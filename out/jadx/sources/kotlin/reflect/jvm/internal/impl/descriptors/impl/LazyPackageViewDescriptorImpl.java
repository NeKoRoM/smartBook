package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderKt;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.ChainedMemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.LazyScopeAdapter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* JADX INFO: loaded from: classes12.dex */
public class LazyPackageViewDescriptorImpl extends DeclarationDescriptorImpl implements PackageViewDescriptor {

    /* JADX INFO: renamed from: j */
    static final /* synthetic */ KProperty[] f177043j = {Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(LazyPackageViewDescriptorImpl.class), "fragments", "getFragments()Ljava/util/List;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(LazyPackageViewDescriptorImpl.class), "empty", "getEmpty()Z"))};

    /* JADX INFO: renamed from: d */
    private final ModuleDescriptorImpl f177044d;

    /* JADX INFO: renamed from: f */
    private final FqName f177045f;

    /* JADX INFO: renamed from: g */
    private final NotNullLazyValue f177046g;

    /* JADX INFO: renamed from: h */
    private final NotNullLazyValue f177047h;

    /* JADX INFO: renamed from: i */
    private final MemberScope f177048i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyPackageViewDescriptorImpl(ModuleDescriptorImpl module, FqName fqName, StorageManager storageManager) {
        super(Annotations.f176841A8.m152862b(), fqName.m155637h());
        Intrinsics.m151744j(module, "module");
        Intrinsics.m151744j(fqName, "fqName");
        Intrinsics.m151744j(storageManager, "storageManager");
        this.f177044d = module;
        this.f177045f = fqName;
        this.f177046g = storageManager.mo157058e(new Function0<List<? extends PackageFragmentDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.impl.LazyPackageViewDescriptorImpl$fragments$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final List invoke() {
                return PackageFragmentProviderKt.m152799c(this.f177050g.mo152800C0().m153038M0(), this.f177050g.mo152802d());
            }
        });
        this.f177047h = storageManager.mo157058e(new Function0<Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.impl.LazyPackageViewDescriptorImpl$empty$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(PackageFragmentProviderKt.m152798b(this.f177049g.mo152800C0().m153038M0(), this.f177049g.mo152802d()));
            }
        });
        this.f177048i = new LazyScopeAdapter(storageManager, new Function0<MemberScope>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.impl.LazyPackageViewDescriptorImpl$memberScope$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final MemberScope invoke() {
                if (this.f177051g.isEmpty()) {
                    return MemberScope.Empty.f179350b;
                }
                List listMo152801K = this.f177051g.mo152801K();
                ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listMo152801K, 10));
                Iterator it = listMo152801K.iterator();
                while (it.hasNext()) {
                    arrayList.add(((PackageFragmentDescriptor) it.next()).mo152642q());
                }
                List listU0 = CollectionsKt.m151107U0(arrayList, new SubpackagesScope(this.f177051g.mo152800C0(), this.f177051g.mo152802d()));
                return ChainedMemberScope.f179303d.m156673a("package view scope for " + this.f177051g.mo152802d() + " in " + this.f177051g.mo152800C0().getName(), listU0);
            }
        });
    }

    /* JADX INFO: renamed from: E0 */
    protected final boolean m153010E0() {
        return ((Boolean) StorageKt.m157096a(this.f177047h, this, f177043j[1])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public ModuleDescriptorImpl mo152800C0() {
        return this.f177044d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor
    /* JADX INFO: renamed from: K */
    public List mo152801K() {
        return (List) StorageKt.m157096a(this.f177046g, this, f177043j[0]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: V */
    public Object mo152675V(DeclarationDescriptorVisitor visitor, Object obj) {
        Intrinsics.m151744j(visitor, "visitor");
        return visitor.mo152693b(this, obj);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor
    /* JADX INFO: renamed from: d */
    public FqName mo152802d() {
        return this.f177045f;
    }

    public boolean equals(Object obj) {
        PackageViewDescriptor packageViewDescriptor = obj instanceof PackageViewDescriptor ? (PackageViewDescriptor) obj : null;
        return packageViewDescriptor != null && Intrinsics.m151739e(mo152802d(), packageViewDescriptor.mo152802d()) && Intrinsics.m151739e(mo152800C0(), packageViewDescriptor.mo152800C0());
    }

    public int hashCode() {
        return (mo152800C0().hashCode() * 31) + mo152802d().hashCode();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor
    public boolean isEmpty() {
        return m153010E0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
    public PackageViewDescriptor mo152520b() {
        if (mo152802d().m155633d()) {
            return null;
        }
        ModuleDescriptorImpl moduleDescriptorImplMo152800C0 = mo152800C0();
        FqName fqNameM155634e = mo152802d().m155634e();
        Intrinsics.m151743i(fqNameM155634e, "fqName.parent()");
        return moduleDescriptorImplMo152800C0.mo152772L(fqNameM155634e);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor
    /* JADX INFO: renamed from: q */
    public MemberScope mo152803q() {
        return this.f177048i;
    }
}
