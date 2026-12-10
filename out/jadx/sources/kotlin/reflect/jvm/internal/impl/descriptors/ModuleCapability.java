package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ModuleCapability<T> {

    /* JADX INFO: renamed from: a */
    private final String f176771a;

    public ModuleCapability(String name) {
        Intrinsics.m151744j(name, "name");
        this.f176771a = name;
    }

    public String toString() {
        return this.f176771a;
    }
}
