package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.InvalidModuleExceptionKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleCapability;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.platform.TargetPlatform;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ModuleDescriptorImpl extends DeclarationDescriptorImpl implements ModuleDescriptor {

    /* JADX INFO: renamed from: d */
    private final StorageManager f177065d;

    /* JADX INFO: renamed from: f */
    private final KotlinBuiltIns f177066f;

    /* JADX INFO: renamed from: g */
    private final TargetPlatform f177067g;

    /* JADX INFO: renamed from: h */
    private final Name f177068h;

    /* JADX INFO: renamed from: i */
    private final Map f177069i;

    /* JADX INFO: renamed from: j */
    private final PackageViewDescriptorFactory f177070j;

    /* JADX INFO: renamed from: k */
    private ModuleDependencies f177071k;

    /* JADX INFO: renamed from: l */
    private PackageFragmentProvider f177072l;

    /* JADX INFO: renamed from: m */
    private boolean f177073m;

    /* JADX INFO: renamed from: n */
    private final MemoizedFunctionToNotNull f177074n;

    /* JADX INFO: renamed from: o */
    private final Lazy f177075o;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ModuleDescriptorImpl(Name moduleName, StorageManager storageManager, KotlinBuiltIns builtIns, TargetPlatform targetPlatform) {
        this(moduleName, storageManager, builtIns, targetPlatform, null, null, 48, null);
        Intrinsics.m151744j(moduleName, "moduleName");
        Intrinsics.m151744j(storageManager, "storageManager");
        Intrinsics.m151744j(builtIns, "builtIns");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModuleDescriptorImpl(Name moduleName, StorageManager storageManager, KotlinBuiltIns builtIns, TargetPlatform targetPlatform, Map capabilities, Name name) {
        super(Annotations.f176841A8.m152862b(), moduleName);
        Intrinsics.m151744j(moduleName, "moduleName");
        Intrinsics.m151744j(storageManager, "storageManager");
        Intrinsics.m151744j(builtIns, "builtIns");
        Intrinsics.m151744j(capabilities, "capabilities");
        this.f177065d = storageManager;
        this.f177066f = builtIns;
        this.f177067g = targetPlatform;
        this.f177068h = name;
        if (!moduleName.m155669h()) {
            throw new IllegalArgumentException("Module name must be special: " + moduleName);
        }
        this.f177069i = capabilities;
        PackageViewDescriptorFactory packageViewDescriptorFactory = (PackageViewDescriptorFactory) mo152774T(PackageViewDescriptorFactory.f177088a.m153054a());
        this.f177070j = packageViewDescriptorFactory == null ? PackageViewDescriptorFactory.Default.f177091b : packageViewDescriptorFactory;
        this.f177073m = true;
        this.f177074n = storageManager.mo157062i(new Function1<FqName, PackageViewDescriptor>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDescriptorImpl$packages$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final PackageViewDescriptor invoke(FqName fqName) {
                Intrinsics.m151744j(fqName, "fqName");
                PackageViewDescriptorFactory packageViewDescriptorFactory2 = this.f177077g.f177070j;
                ModuleDescriptorImpl moduleDescriptorImpl = this.f177077g;
                return packageViewDescriptorFactory2.mo153053a(moduleDescriptorImpl, fqName, moduleDescriptorImpl.f177065d);
            }
        });
        this.f177075o = LazyKt.m150666b(new Function0<CompositePackageFragmentProvider>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDescriptorImpl$packageFragmentProviderForWholeModuleWithDependencies$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CompositePackageFragmentProvider invoke() {
                ModuleDependencies moduleDependencies = this.f177076g.f177071k;
                ModuleDescriptorImpl moduleDescriptorImpl = this.f177076g;
                if (moduleDependencies == null) {
                    throw new AssertionError("Dependencies of module " + moduleDescriptorImpl.m153033L0() + " were not set before querying module content");
                }
                List listMo153027c = moduleDependencies.mo153027c();
                this.f177076g.m153037K0();
                listMo153027c.contains(this.f177076g);
                List list = listMo153027c;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((ModuleDescriptorImpl) it.next()).m153035P0();
                }
                ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    PackageFragmentProvider packageFragmentProvider = ((ModuleDescriptorImpl) it2.next()).f177072l;
                    Intrinsics.m151741g(packageFragmentProvider);
                    arrayList.add(packageFragmentProvider);
                }
                return new CompositePackageFragmentProvider(arrayList, "CompositeProvider@ModuleDescriptor for " + this.f177076g.getName());
            }
        });
    }

    public /* synthetic */ ModuleDescriptorImpl(Name name, StorageManager storageManager, KotlinBuiltIns kotlinBuiltIns, TargetPlatform targetPlatform, Map map, Name name2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(name, storageManager, kotlinBuiltIns, (i3 & 8) != 0 ? null : targetPlatform, (i3 & 16) != 0 ? MapsKt.m151206k() : map, (i3 & 32) != 0 ? null : name2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L0 */
    public final String m153033L0() {
        String string = getName().toString();
        Intrinsics.m151743i(string, "name.toString()");
        return string;
    }

    /* JADX INFO: renamed from: N0 */
    private final CompositePackageFragmentProvider m153034N0() {
        return (CompositePackageFragmentProvider) this.f177075o.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P0 */
    public final boolean m153035P0() {
        return this.f177072l != null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor
    /* JADX INFO: renamed from: A */
    public boolean mo152771A(ModuleDescriptor targetModule) {
        Intrinsics.m151744j(targetModule, "targetModule");
        if (Intrinsics.m151739e(this, targetModule)) {
            return true;
        }
        ModuleDependencies moduleDependencies = this.f177071k;
        Intrinsics.m151741g(moduleDependencies);
        return CollectionsKt.m151126j0(moduleDependencies.mo153026b(), targetModule) || mo152773O().contains(targetModule) || targetModule.mo152773O().contains(this);
    }

    /* JADX INFO: renamed from: K0 */
    public void m153037K0() {
        if (m153040Q0()) {
            return;
        }
        InvalidModuleExceptionKt.m152766a(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor
    /* JADX INFO: renamed from: L */
    public PackageViewDescriptor mo152772L(FqName fqName) {
        Intrinsics.m151744j(fqName, "fqName");
        m153037K0();
        return (PackageViewDescriptor) this.f177074n.invoke(fqName);
    }

    /* JADX INFO: renamed from: M0 */
    public final PackageFragmentProvider m153038M0() {
        m153037K0();
        return m153034N0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor
    /* JADX INFO: renamed from: O */
    public List mo152773O() {
        ModuleDependencies moduleDependencies = this.f177071k;
        if (moduleDependencies != null) {
            return moduleDependencies.mo153025a();
        }
        throw new AssertionError("Dependencies of module " + m153033L0() + " were not set");
    }

    /* JADX INFO: renamed from: O0 */
    public final void m153039O0(PackageFragmentProvider providerForModuleContent) {
        Intrinsics.m151744j(providerForModuleContent, "providerForModuleContent");
        m153035P0();
        this.f177072l = providerForModuleContent;
    }

    /* JADX INFO: renamed from: Q0 */
    public boolean m153040Q0() {
        return this.f177073m;
    }

    /* JADX INFO: renamed from: R0 */
    public final void m153041R0(List descriptors) {
        Intrinsics.m151744j(descriptors, "descriptors");
        m153042S0(descriptors, SetsKt.m151242e());
    }

    /* JADX INFO: renamed from: S0 */
    public final void m153042S0(List descriptors, Set friends) {
        Intrinsics.m151744j(descriptors, "descriptors");
        Intrinsics.m151744j(friends, "friends");
        m153043T0(new ModuleDependenciesImpl(descriptors, friends, CollectionsKt.m151042n(), SetsKt.m151242e()));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor
    /* JADX INFO: renamed from: T */
    public Object mo152774T(ModuleCapability capability) {
        Intrinsics.m151744j(capability, "capability");
        Object obj = this.f177069i.get(capability);
        if (obj == null) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: T0 */
    public final void m153043T0(ModuleDependencies dependencies) {
        Intrinsics.m151744j(dependencies, "dependencies");
        this.f177071k = dependencies;
    }

    /* JADX INFO: renamed from: U0 */
    public final void m153044U0(ModuleDescriptorImpl... descriptors) {
        Intrinsics.m151744j(descriptors, "descriptors");
        m153041R0(ArraysKt.m151013y1(descriptors));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: V */
    public Object mo152675V(DeclarationDescriptorVisitor declarationDescriptorVisitor, Object obj) {
        return ModuleDescriptor.DefaultImpls.m152777a(this, declarationDescriptorVisitor, obj);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    public DeclarationDescriptor mo152520b() {
        return ModuleDescriptor.DefaultImpls.m152778b(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor
    /* JADX INFO: renamed from: o */
    public KotlinBuiltIns mo152775o() {
        return this.f177066f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor
    /* JADX INFO: renamed from: p */
    public Collection mo152776p(FqName fqName, Function1 nameFilter) {
        Intrinsics.m151744j(fqName, "fqName");
        Intrinsics.m151744j(nameFilter, "nameFilter");
        m153037K0();
        return m153038M0().mo152792p(fqName, nameFilter);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorImpl
    public String toString() {
        String string = super.toString();
        Intrinsics.m151743i(string, "super.toString()");
        if (m153040Q0()) {
            return string;
        }
        return string + " !isValid";
    }
}
