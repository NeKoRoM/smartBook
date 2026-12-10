package org.apache.commons.p422io.function;

import java.util.Iterator;

/* JADX INFO: renamed from: org.apache.commons.io.function.u */
/* JADX INFO: loaded from: classes14.dex */
public abstract /* synthetic */ class AbstractC25562u {
    /* JADX INFO: renamed from: a */
    public static Iterator m162608a(IOIterator iOIterator) {
        return new UncheckedIOIterator(iOIterator);
    }

    /* JADX INFO: renamed from: b */
    public static void m162609b(IOIterator iOIterator) {
        iOIterator.mo162528C().remove();
    }
}
