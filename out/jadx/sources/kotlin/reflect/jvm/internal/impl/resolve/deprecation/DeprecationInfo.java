package kotlin.reflect.jvm.internal.impl.resolve.deprecation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class DeprecationInfo implements Comparable<DeprecationInfo> {
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(DeprecationInfo other) {
        Intrinsics.m151744j(other, "other");
        int iCompareTo = mo153378b().compareTo(other.mo153378b());
        if (iCompareTo == 0 && !mo156609c() && other.mo156609c()) {
            return 1;
        }
        return iCompareTo;
    }

    /* JADX INFO: renamed from: b */
    public abstract DeprecationLevelValue mo153378b();

    /* JADX INFO: renamed from: c */
    public abstract boolean mo156609c();
}
