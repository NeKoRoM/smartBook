package kotlin.reflect.jvm.internal.impl.builtins.functions;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.BuiltInsPackageFragment;
import kotlin.reflect.jvm.internal.impl.builtins.FunctionInterfacePackageFragment;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes14.dex */
@SourceDebugExtension
public final class BuiltInFictitiousFunctionClassFactory implements ClassDescriptorFactory {

    /* JADX INFO: renamed from: a */
    private final StorageManager f176610a;

    /* JADX INFO: renamed from: b */
    private final ModuleDescriptor f176611b;

    public BuiltInFictitiousFunctionClassFactory(StorageManager storageManager, ModuleDescriptor module) {
        Intrinsics.m151744j(storageManager, "storageManager");
        Intrinsics.m151744j(module, "module");
        this.f176610a = storageManager;
        this.f176611b = module;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory
    /* JADX INFO: renamed from: a */
    public boolean mo152501a(FqName packageFqName, Name name) {
        Intrinsics.m151744j(packageFqName, "packageFqName");
        Intrinsics.m151744j(name, "name");
        String strM155666b = name.m155666b();
        Intrinsics.m151743i(strM155666b, "name.asString()");
        return (StringsKt.m157971R(strM155666b, "Function", false, 2, null) || StringsKt.m157971R(strM155666b, "KFunction", false, 2, null) || StringsKt.m157971R(strM155666b, "SuspendFunction", false, 2, null) || StringsKt.m157971R(strM155666b, "KSuspendFunction", false, 2, null)) && FunctionClassKind.f176624g.m152551c(strM155666b, packageFqName) != null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory
    /* JADX INFO: renamed from: b */
    public ClassDescriptor mo152502b(ClassId classId) {
        Intrinsics.m151744j(classId, "classId");
        if (classId.m155627k() || classId.m155628l()) {
            return null;
        }
        String strM155631b = classId.m155625i().m155631b();
        Intrinsics.m151743i(strM155631b, "classId.relativeClassName.asString()");
        if (!StringsKt.m158007W(strM155631b, "Function", false, 2, null)) {
            return null;
        }
        FqName fqNameM155624h = classId.m155624h();
        Intrinsics.m151743i(fqNameM155624h, "classId.packageFqName");
        FunctionClassKind.Companion.KindWithArity kindWithArityM152551c = FunctionClassKind.f176624g.m152551c(strM155631b, fqNameM155624h);
        if (kindWithArityM152551c == null) {
            return null;
        }
        FunctionClassKind functionClassKindM152552a = kindWithArityM152551c.m152552a();
        int iM152553b = kindWithArityM152551c.m152553b();
        List listMo152801K = this.f176611b.mo152772L(fqNameM155624h).mo152801K();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMo152801K) {
            if (obj instanceof BuiltInsPackageFragment) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (obj2 instanceof FunctionInterfacePackageFragment) {
                arrayList2.add(obj2);
            }
        }
        PackageFragmentDescriptor packageFragmentDescriptor = (FunctionInterfacePackageFragment) CollectionsKt.m151152w0(arrayList2);
        if (packageFragmentDescriptor == null) {
            packageFragmentDescriptor = (BuiltInsPackageFragment) CollectionsKt.m151148u0(arrayList);
        }
        return new FunctionClassDescriptor(this.f176610a, packageFragmentDescriptor, functionClassKindM152552a, iM152553b);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory
    /* JADX INFO: renamed from: c */
    public Collection mo152503c(FqName packageFqName) {
        Intrinsics.m151744j(packageFqName, "packageFqName");
        return SetsKt.m151242e();
    }
}
