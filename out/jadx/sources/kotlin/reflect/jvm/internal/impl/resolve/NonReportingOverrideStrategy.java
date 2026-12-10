package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

/* JADX INFO: loaded from: classes.dex */
public abstract class NonReportingOverrideStrategy extends OverridingStrategy {
    @Override // kotlin.reflect.jvm.internal.impl.resolve.OverridingStrategy
    /* JADX INFO: renamed from: b */
    public void mo156392b(CallableMemberDescriptor first, CallableMemberDescriptor second) {
        Intrinsics.m151744j(first, "first");
        Intrinsics.m151744j(second, "second");
        mo152953e(first, second);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.OverridingStrategy
    /* JADX INFO: renamed from: c */
    public void mo156393c(CallableMemberDescriptor fromSuper, CallableMemberDescriptor fromCurrent) {
        Intrinsics.m151744j(fromSuper, "fromSuper");
        Intrinsics.m151744j(fromCurrent, "fromCurrent");
        mo152953e(fromSuper, fromCurrent);
    }

    /* JADX INFO: renamed from: e */
    protected abstract void mo152953e(CallableMemberDescriptor callableMemberDescriptor, CallableMemberDescriptor callableMemberDescriptor2);
}
