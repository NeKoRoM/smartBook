package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleCapability;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;

/* JADX INFO: loaded from: classes3.dex */
public final class ResolutionAnchorProviderKt {

    /* JADX INFO: renamed from: a */
    private static final ModuleCapability f179225a = new ModuleCapability("ResolutionAnchorProvider");

    /* JADX INFO: renamed from: a */
    public static final ModuleDescriptor m156535a(ModuleDescriptor moduleDescriptor) {
        Intrinsics.m151744j(moduleDescriptor, "<this>");
        ResolutionAnchorProvider resolutionAnchorProvider = (ResolutionAnchorProvider) moduleDescriptor.mo152774T(f179225a);
        if (resolutionAnchorProvider != null) {
            return resolutionAnchorProvider.m156534a(moduleDescriptor);
        }
        return null;
    }
}
