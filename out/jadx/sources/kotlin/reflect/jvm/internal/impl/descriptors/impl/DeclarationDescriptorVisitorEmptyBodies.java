package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;

/* JADX INFO: loaded from: classes4.dex */
public class DeclarationDescriptorVisitorEmptyBodies<R, D> implements DeclarationDescriptorVisitor<R, D> {
    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: a */
    public Object mo152692a(ClassDescriptor classDescriptor, Object obj) {
        return m152927n(classDescriptor, obj);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: b */
    public Object mo152693b(PackageViewDescriptor packageViewDescriptor, Object obj) {
        return m152927n(packageViewDescriptor, obj);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: c */
    public Object mo152014c(PropertyDescriptor propertyDescriptor, Object obj) {
        return m152928o(propertyDescriptor, obj);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: d */
    public Object mo152694d(PropertySetterDescriptor propertySetterDescriptor, Object obj) {
        return mo152015l(propertySetterDescriptor, obj);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: e */
    public Object mo152695e(ValueParameterDescriptor valueParameterDescriptor, Object obj) {
        return m152928o(valueParameterDescriptor, obj);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: f */
    public Object mo152154f(ConstructorDescriptor constructorDescriptor, Object obj) {
        return mo152015l(constructorDescriptor, obj);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: g */
    public Object mo152696g(ReceiverParameterDescriptor receiverParameterDescriptor, Object obj) {
        return m152927n(receiverParameterDescriptor, obj);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: h */
    public Object mo152697h(TypeParameterDescriptor typeParameterDescriptor, Object obj) {
        return m152927n(typeParameterDescriptor, obj);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: i */
    public Object mo152698i(TypeAliasDescriptor typeAliasDescriptor, Object obj) {
        return m152927n(typeAliasDescriptor, obj);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: j */
    public Object mo152699j(PropertyGetterDescriptor propertyGetterDescriptor, Object obj) {
        return mo152015l(propertyGetterDescriptor, obj);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: k */
    public Object mo152700k(PackageFragmentDescriptor packageFragmentDescriptor, Object obj) {
        return m152927n(packageFragmentDescriptor, obj);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: l */
    public Object mo152015l(FunctionDescriptor functionDescriptor, Object obj) {
        return m152927n(functionDescriptor, obj);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    /* JADX INFO: renamed from: m */
    public Object mo152701m(ModuleDescriptor moduleDescriptor, Object obj) {
        return m152927n(moduleDescriptor, obj);
    }

    /* JADX INFO: renamed from: n */
    public Object m152927n(DeclarationDescriptor declarationDescriptor, Object obj) {
        return null;
    }

    /* JADX INFO: renamed from: o */
    public Object m152928o(VariableDescriptor variableDescriptor, Object obj) {
        return m152927n(variableDescriptor, obj);
    }
}
