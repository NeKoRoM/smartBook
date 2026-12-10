package org.apache.commons.codec;

import java.util.Comparator;

/* JADX INFO: loaded from: classes10.dex */
public class StringEncoderComparator implements Comparator {

    /* JADX INFO: renamed from: b */
    private final StringEncoder f184335b;

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        try {
            return ((Comparable) this.f184335b.mo161972a(obj)).compareTo((Comparable) this.f184335b.mo161972a(obj2));
        } catch (EncoderException unused) {
            return 0;
        }
    }
}
