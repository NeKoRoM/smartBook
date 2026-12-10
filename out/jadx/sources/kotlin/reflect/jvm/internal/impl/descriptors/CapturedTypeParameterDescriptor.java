package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.Variance;

/* JADX INFO: loaded from: classes2.dex */
final class CapturedTypeParameterDescriptor implements TypeParameterDescriptor {

    /* JADX INFO: renamed from: b */
    private final TypeParameterDescriptor f176729b;

    /* JADX INFO: renamed from: c */
    private final DeclarationDescriptor f176730c;

    /* JADX INFO: renamed from: d */
    private final int f176731d;

    public CapturedTypeParameterDescriptor(TypeParameterDescriptor originalDescriptor, DeclarationDescriptor declarationDescriptor, int i3) {
        Intrinsics.m151744j(originalDescriptor, "originalDescriptor");
        Intrinsics.m151744j(declarationDescriptor, "declarationDescriptor");
        this.f176729b = originalDescriptor;
        this.f176730c = declarationDescriptor;
        this.f176731d = i3;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor
    /* JADX INFO: renamed from: D */
    public boolean mo152674D() {
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: V */
    public Object mo152675V(DeclarationDescriptorVisitor declarationDescriptorVisitor, Object obj) {
        return this.f176729b.mo152675V(declarationDescriptorVisitor, obj);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    public TypeParameterDescriptor mo152665a() {
        TypeParameterDescriptor typeParameterDescriptorMo152665a = this.f176729b.mo152665a();
        Intrinsics.m151743i(typeParameterDescriptorMo152665a, "originalDescriptor.original");
        return typeParameterDescriptorMo152665a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    public DeclarationDescriptor mo152520b() {
        return this.f176730c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor
    /* JADX INFO: renamed from: c0 */
    public StorageManager mo152676c0() {
        return this.f176729b.mo152676c0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource
    /* JADX INFO: renamed from: f */
    public SourceElement mo152521f() {
        return this.f176729b.mo152521f();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated
    public Annotations getAnnotations() {
        return this.f176729b.getAnnotations();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor
    public int getIndex() {
        return this.f176731d + this.f176729b.getIndex();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.Named
    public Name getName() {
        return this.f176729b.getName();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor
    public List getUpperBounds() {
        return this.f176729b.getUpperBounds();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor
    /* JADX INFO: renamed from: j */
    public Variance mo152677j() {
        return this.f176729b.mo152677j();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
    /* JADX INFO: renamed from: m */
    public TypeConstructor mo152527m() {
        return this.f176729b.mo152527m();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
    /* JADX INFO: renamed from: r */
    public SimpleType mo152678r() {
        return this.f176729b.mo152678r();
    }

    public String toString() {
        return this.f176729b + "[inner-copy]";
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor
    /* JADX INFO: renamed from: v */
    public boolean mo152679v() {
        return this.f176729b.mo152679v();
    }
}
