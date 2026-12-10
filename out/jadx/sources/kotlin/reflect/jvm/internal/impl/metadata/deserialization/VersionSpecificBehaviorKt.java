package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class VersionSpecificBehaviorKt {
    /* JADX INFO: renamed from: a */
    public static final boolean m155420a(BinaryVersion version) {
        Intrinsics.m151744j(version, "version");
        return (version.m155371a() == 1 && version.m155372b() >= 4) || version.m155371a() > 1;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m155421b(BinaryVersion version) {
        Intrinsics.m151744j(version, "version");
        return m155420a(version);
    }
}
