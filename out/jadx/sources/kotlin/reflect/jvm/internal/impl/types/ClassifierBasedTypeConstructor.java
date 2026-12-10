package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public abstract class ClassifierBasedTypeConstructor implements TypeConstructor {

    /* JADX INFO: renamed from: a */
    private int f179768a;

    /* JADX INFO: renamed from: g */
    private final boolean m157170g(ClassifierDescriptor classifierDescriptor) {
        return (ErrorUtils.m157578m(classifierDescriptor) || DescriptorUtils.m156344E(classifierDescriptor)) ? false : true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* JADX INFO: renamed from: d */
    public abstract ClassifierDescriptor mo152538d();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TypeConstructor) || obj.hashCode() != hashCode()) {
            return false;
        }
        TypeConstructor typeConstructor = (TypeConstructor) obj;
        if (typeConstructor.getParameters().size() != getParameters().size()) {
            return false;
        }
        ClassifierDescriptor classifierDescriptorMo152538d = mo152538d();
        ClassifierDescriptor classifierDescriptorMo152538d2 = typeConstructor.mo152538d();
        if (classifierDescriptorMo152538d2 != null && m157170g(classifierDescriptorMo152538d) && m157170g(classifierDescriptorMo152538d2)) {
            return mo152907h(classifierDescriptorMo152538d2);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    protected final boolean m157171f(ClassifierDescriptor first, ClassifierDescriptor second) {
        Intrinsics.m151744j(first, "first");
        Intrinsics.m151744j(second, "second");
        if (!Intrinsics.m151739e(first.getName(), second.getName())) {
            return false;
        }
        DeclarationDescriptor declarationDescriptorMo152520b = first.mo152520b();
        for (DeclarationDescriptor declarationDescriptorMo152520b2 = second.mo152520b(); declarationDescriptorMo152520b != null && declarationDescriptorMo152520b2 != null; declarationDescriptorMo152520b2 = declarationDescriptorMo152520b2.mo152520b()) {
            if (declarationDescriptorMo152520b instanceof ModuleDescriptor) {
                return declarationDescriptorMo152520b2 instanceof ModuleDescriptor;
            }
            if (declarationDescriptorMo152520b2 instanceof ModuleDescriptor) {
                return false;
            }
            if (declarationDescriptorMo152520b instanceof PackageFragmentDescriptor) {
                return (declarationDescriptorMo152520b2 instanceof PackageFragmentDescriptor) && Intrinsics.m151739e(((PackageFragmentDescriptor) declarationDescriptorMo152520b).mo152790d(), ((PackageFragmentDescriptor) declarationDescriptorMo152520b2).mo152790d());
            }
            if ((declarationDescriptorMo152520b2 instanceof PackageFragmentDescriptor) || !Intrinsics.m151739e(declarationDescriptorMo152520b.getName(), declarationDescriptorMo152520b2.getName())) {
                return false;
            }
            declarationDescriptorMo152520b = declarationDescriptorMo152520b.mo152520b();
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    protected abstract boolean mo152907h(ClassifierDescriptor classifierDescriptor);

    public int hashCode() {
        int i3 = this.f179768a;
        if (i3 != 0) {
            return i3;
        }
        ClassifierDescriptor classifierDescriptorMo152538d = mo152538d();
        int iHashCode = m157170g(classifierDescriptorMo152538d) ? DescriptorUtils.m156365m(classifierDescriptorMo152538d).hashCode() : System.identityHashCode(this);
        this.f179768a = iHashCode;
        return iHashCode;
    }
}
