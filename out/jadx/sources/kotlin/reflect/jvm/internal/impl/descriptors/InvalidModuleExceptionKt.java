package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
public final class InvalidModuleExceptionKt {

    /* JADX INFO: renamed from: a */
    private static final ModuleCapability f176764a = new ModuleCapability("InvalidModuleNotifier");

    /* JADX INFO: renamed from: a */
    public static final void m152766a(ModuleDescriptor moduleDescriptor) {
        Unit unit;
        Intrinsics.m151744j(moduleDescriptor, "<this>");
        InvalidModuleNotifier invalidModuleNotifier = (InvalidModuleNotifier) moduleDescriptor.mo152774T(f176764a);
        if (invalidModuleNotifier != null) {
            invalidModuleNotifier.m152767a(moduleDescriptor);
            unit = Unit.f175455a;
        } else {
            unit = null;
        }
        if (unit != null) {
            return;
        }
        throw new InvalidModuleException("Accessing invalid module descriptor " + moduleDescriptor);
    }
}
