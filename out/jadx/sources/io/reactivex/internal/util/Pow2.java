package io.reactivex.internal.util;

/* JADX INFO: loaded from: classes2.dex */
public final class Pow2 {
    /* JADX INFO: renamed from: a */
    public static int m150490a(int i3) {
        return 1 << (32 - Integer.numberOfLeadingZeros(i3 - 1));
    }
}
