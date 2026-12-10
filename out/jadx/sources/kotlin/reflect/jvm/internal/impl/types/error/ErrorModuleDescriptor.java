package kotlin.reflect.jvm.internal.impl.types.error;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.DefaultBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleCapability;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes.dex */
public final class ErrorModuleDescriptor implements ModuleDescriptor {

    /* JADX INFO: renamed from: b */
    public static final ErrorModuleDescriptor f179960b = new ErrorModuleDescriptor();

    /* JADX INFO: renamed from: c */
    private static final Name f179961c;

    /* JADX INFO: renamed from: d */
    private static final List f179962d;

    /* JADX INFO: renamed from: f */
    private static final List f179963f;

    /* JADX INFO: renamed from: g */
    private static final Set f179964g;

    /* JADX INFO: renamed from: h */
    private static final KotlinBuiltIns f179965h;

    static {
        Name nameM155665j = Name.m155665j(ErrorEntity.ERROR_MODULE.m157558b());
        Intrinsics.m151743i(nameM155665j, "special(ErrorEntity.ERROR_MODULE.debugText)");
        f179961c = nameM155665j;
        f179962d = CollectionsKt.m151042n();
        f179963f = CollectionsKt.m151042n();
        f179964g = SetsKt.m151242e();
        f179965h = DefaultBuiltIns.f176421h.m152355a();
    }

    private ErrorModuleDescriptor() {
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor
    /* JADX INFO: renamed from: A */
    public boolean mo152771A(ModuleDescriptor targetModule) {
        Intrinsics.m151744j(targetModule, "targetModule");
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor
    /* JADX INFO: renamed from: L */
    public PackageViewDescriptor mo152772L(FqName fqName) {
        Intrinsics.m151744j(fqName, "fqName");
        throw new IllegalStateException("Should not be called!");
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor
    /* JADX INFO: renamed from: O */
    public List mo152773O() {
        return f179963f;
    }

    /* JADX INFO: renamed from: S */
    public Name m157560S() {
        return f179961c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor
    /* JADX INFO: renamed from: T */
    public Object mo152774T(ModuleCapability capability) {
        Intrinsics.m151744j(capability, "capability");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: V */
    public Object mo152675V(DeclarationDescriptorVisitor visitor, Object obj) {
        Intrinsics.m151744j(visitor, "visitor");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    public DeclarationDescriptor mo152665a() {
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    public DeclarationDescriptor mo152520b() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated
    public Annotations getAnnotations() {
        return Annotations.f176841A8.m152862b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.Named
    public Name getName() {
        return m157560S();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor
    /* JADX INFO: renamed from: o */
    public KotlinBuiltIns mo152775o() {
        return f179965h;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor
    /* JADX INFO: renamed from: p */
    public Collection mo152776p(FqName fqName, Function1 nameFilter) {
        Intrinsics.m151744j(fqName, "fqName");
        Intrinsics.m151744j(nameFilter, "nameFilter");
        return CollectionsKt.m151042n();
    }
}
