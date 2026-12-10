package org.apache.commons.lang3.builder;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DiffResult<T> implements Iterable<Diff<?>> {

    /* JADX INFO: renamed from: b */
    private final List f185563b;

    /* JADX INFO: renamed from: c */
    private final Object f185564c;

    /* JADX INFO: renamed from: d */
    private final Object f185565d;

    /* JADX INFO: renamed from: f */
    private final ToStringStyle f185566f;

    /* JADX INFO: renamed from: a */
    public String m163187a(ToStringStyle toStringStyle) {
        if (this.f185563b.isEmpty()) {
            return "";
        }
        ToStringBuilder toStringBuilder = new ToStringBuilder(this.f185564c, toStringStyle);
        ToStringBuilder toStringBuilder2 = new ToStringBuilder(this.f185565d, toStringStyle);
        for (Diff diff : this.f185563b) {
            toStringBuilder.m163219a(diff.m163150d(), diff.mo163151b());
            toStringBuilder2.m163219a(diff.m163150d(), diff.mo163152c());
        }
        return String.format("%s %s %s", toStringBuilder.m163221c(), "differs from", toStringBuilder2.m163221c());
    }

    @Override // java.lang.Iterable
    public Iterator<Diff<?>> iterator() {
        return this.f185563b.iterator();
    }

    public String toString() {
        return m163187a(this.f185566f);
    }
}
