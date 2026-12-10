package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;

/* JADX INFO: loaded from: classes9.dex */
public final class VisibilityUtilKt {
    /* JADX INFO: renamed from: a */
    public static final CallableMemberDescriptor m156536a(Collection descriptors) {
        Integer numM152712d;
        Intrinsics.m151744j(descriptors, "descriptors");
        descriptors.isEmpty();
        Iterator it = descriptors.iterator();
        CallableMemberDescriptor callableMemberDescriptor = null;
        while (it.hasNext()) {
            CallableMemberDescriptor callableMemberDescriptor2 = (CallableMemberDescriptor) it.next();
            if (callableMemberDescriptor == null || ((numM152712d = DescriptorVisibilities.m152712d(callableMemberDescriptor.getVisibility(), callableMemberDescriptor2.getVisibility())) != null && numM152712d.intValue() < 0)) {
                callableMemberDescriptor = callableMemberDescriptor2;
            }
        }
        Intrinsics.m151741g(callableMemberDescriptor);
        return callableMemberDescriptor;
    }
}
