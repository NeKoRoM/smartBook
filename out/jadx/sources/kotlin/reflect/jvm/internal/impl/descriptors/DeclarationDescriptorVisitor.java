package kotlin.reflect.jvm.internal.impl.descriptors;

/* JADX INFO: loaded from: classes13.dex */
public interface DeclarationDescriptorVisitor<R, D> {
    /* JADX INFO: renamed from: a */
    Object mo152692a(ClassDescriptor classDescriptor, Object obj);

    /* JADX INFO: renamed from: b */
    Object mo152693b(PackageViewDescriptor packageViewDescriptor, Object obj);

    /* JADX INFO: renamed from: c */
    Object mo152014c(PropertyDescriptor propertyDescriptor, Object obj);

    /* JADX INFO: renamed from: d */
    Object mo152694d(PropertySetterDescriptor propertySetterDescriptor, Object obj);

    /* JADX INFO: renamed from: e */
    Object mo152695e(ValueParameterDescriptor valueParameterDescriptor, Object obj);

    /* JADX INFO: renamed from: f */
    Object mo152154f(ConstructorDescriptor constructorDescriptor, Object obj);

    /* JADX INFO: renamed from: g */
    Object mo152696g(ReceiverParameterDescriptor receiverParameterDescriptor, Object obj);

    /* JADX INFO: renamed from: h */
    Object mo152697h(TypeParameterDescriptor typeParameterDescriptor, Object obj);

    /* JADX INFO: renamed from: i */
    Object mo152698i(TypeAliasDescriptor typeAliasDescriptor, Object obj);

    /* JADX INFO: renamed from: j */
    Object mo152699j(PropertyGetterDescriptor propertyGetterDescriptor, Object obj);

    /* JADX INFO: renamed from: k */
    Object mo152700k(PackageFragmentDescriptor packageFragmentDescriptor, Object obj);

    /* JADX INFO: renamed from: l */
    Object mo152015l(FunctionDescriptor functionDescriptor, Object obj);

    /* JADX INFO: renamed from: m */
    Object mo152701m(ModuleDescriptor moduleDescriptor, Object obj);
}
