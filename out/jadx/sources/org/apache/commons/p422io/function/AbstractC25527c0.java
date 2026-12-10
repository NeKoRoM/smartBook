package org.apache.commons.p422io.function;

import java.util.Objects;
import java.util.Spliterator;

/* JADX INFO: renamed from: org.apache.commons.io.function.c0 */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC25527c0 {
    /* JADX INFO: renamed from: a */
    public static int m162561a(IOSpliterator iOSpliterator) {
        return iOSpliterator.mo162530C().characteristics();
    }

    /* JADX INFO: renamed from: b */
    public static long m162562b(IOSpliterator iOSpliterator) {
        return iOSpliterator.mo162530C().estimateSize();
    }

    /* JADX INFO: renamed from: c */
    public static void m162563c(IOSpliterator iOSpliterator, IOConsumer iOConsumer) {
        while (iOSpliterator.mo162532b(iOConsumer)) {
        }
    }

    /* JADX INFO: renamed from: d */
    public static IOComparator m162564d(IOSpliterator iOSpliterator) {
        return (IOComparator) iOSpliterator.mo162530C().getComparator();
    }

    /* JADX INFO: renamed from: e */
    public static long m162565e(IOSpliterator iOSpliterator) {
        return iOSpliterator.mo162530C().getExactSizeIfKnown();
    }

    /* JADX INFO: renamed from: f */
    public static boolean m162566f(IOSpliterator iOSpliterator, int i3) {
        return iOSpliterator.mo162530C().hasCharacteristics(i3);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m162567g(IOSpliterator iOSpliterator, IOConsumer iOConsumer) {
        Spliterator spliteratorMo162530C = iOSpliterator.mo162530C();
        Objects.requireNonNull(iOConsumer, "action");
        return spliteratorMo162530C.tryAdvance(iOConsumer.mo162527a());
    }

    /* JADX INFO: renamed from: h */
    public static IOSpliterator m162568h(IOSpliterator iOSpliterator) {
        return m162569i(iOSpliterator.mo162530C().trySplit());
    }

    /* JADX INFO: renamed from: i */
    public static IOSpliterator m162569i(Spliterator spliterator) {
        return IOSpliteratorAdapter.m162533c(spliterator);
    }
}
