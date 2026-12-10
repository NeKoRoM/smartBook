package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public abstract class DelegatedDescriptorVisibility extends DescriptorVisibility {

    /* JADX INFO: renamed from: a */
    private final Visibility f176741a;

    public DelegatedDescriptorVisibility(Visibility delegate) {
        Intrinsics.m151744j(delegate, "delegate");
        this.f176741a = delegate;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
    /* JADX INFO: renamed from: b */
    public Visibility mo152702b() {
        return this.f176741a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
    /* JADX INFO: renamed from: c */
    public String mo152703c() {
        return mo152702b().mo152844b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
    /* JADX INFO: renamed from: f */
    public DescriptorVisibility mo152704f() {
        DescriptorVisibility descriptorVisibilityM152718j = DescriptorVisibilities.m152718j(mo152702b().mo152847d());
        Intrinsics.m151743i(descriptorVisibilityM152718j, "toDescriptorVisibility(delegate.normalize())");
        return descriptorVisibilityM152718j;
    }
}
