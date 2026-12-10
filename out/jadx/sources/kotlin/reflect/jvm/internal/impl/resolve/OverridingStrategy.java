package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

/* JADX INFO: loaded from: classes5.dex */
public abstract class OverridingStrategy {
    /* JADX INFO: renamed from: a */
    public abstract void mo152952a(CallableMemberDescriptor callableMemberDescriptor);

    /* JADX INFO: renamed from: b */
    public abstract void mo156392b(CallableMemberDescriptor callableMemberDescriptor, CallableMemberDescriptor callableMemberDescriptor2);

    /* JADX INFO: renamed from: c */
    public abstract void mo156393c(CallableMemberDescriptor callableMemberDescriptor, CallableMemberDescriptor callableMemberDescriptor2);

    /* JADX INFO: renamed from: d */
    public void mo153521d(CallableMemberDescriptor member, Collection overridden) {
        Intrinsics.m151744j(member, "member");
        Intrinsics.m151744j(overridden, "overridden");
        member.mo152671Q(overridden);
    }
}
