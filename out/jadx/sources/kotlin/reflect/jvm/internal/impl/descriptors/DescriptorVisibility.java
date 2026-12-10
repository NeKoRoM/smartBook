package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;

/* JADX INFO: loaded from: classes10.dex */
public abstract class DescriptorVisibility {
    protected DescriptorVisibility() {
    }

    /* JADX INFO: renamed from: a */
    public final Integer m152731a(DescriptorVisibility visibility) {
        Intrinsics.m151744j(visibility, "visibility");
        return mo152702b().mo152845a(visibility.mo152702b());
    }

    /* JADX INFO: renamed from: b */
    public abstract Visibility mo152702b();

    /* JADX INFO: renamed from: c */
    public abstract String mo152703c();

    /* JADX INFO: renamed from: d */
    public final boolean m152732d() {
        return mo152702b().m152846c();
    }

    /* JADX INFO: renamed from: e */
    public abstract boolean mo152721e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z2);

    /* JADX INFO: renamed from: f */
    public abstract DescriptorVisibility mo152704f();

    public final String toString() {
        return mo152702b().toString();
    }
}
