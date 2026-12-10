package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.deprecation.DeprecationLevelValue;
import kotlin.reflect.jvm.internal.impl.resolve.deprecation.DescriptorBasedDeprecationInfo;

/* JADX INFO: loaded from: classes11.dex */
public final class DeprecationCausedByFunctionNInfo extends DescriptorBasedDeprecationInfo {

    /* JADX INFO: renamed from: b */
    private final DeclarationDescriptor f177313b;

    public DeprecationCausedByFunctionNInfo(DeclarationDescriptor target) {
        Intrinsics.m151744j(target, "target");
        this.f177313b = target;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.deprecation.DeprecationInfo
    /* JADX INFO: renamed from: b */
    public DeprecationLevelValue mo153378b() {
        return DeprecationLevelValue.ERROR;
    }
}
