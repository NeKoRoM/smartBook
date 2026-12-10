package org.apache.commons.p422io.comparator;

import com.json.C14170v8;
import java.io.File;
import java.io.Serializable;
import java.util.Comparator;
import java.util.Objects;

/* JADX INFO: loaded from: classes10.dex */
final class ReverseFileComparator extends AbstractFileComparator implements Serializable {

    /* JADX INFO: renamed from: b */
    private final Comparator f184703b;

    public ReverseFileComparator(Comparator comparator) {
        Objects.requireNonNull(comparator, "delegate");
        this.f184703b = comparator;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(File file, File file2) {
        return this.f184703b.compare(file2, file);
    }

    @Override // org.apache.commons.p422io.comparator.AbstractFileComparator
    public String toString() {
        return super.toString() + C14170v8.i.f104246d + this.f184703b.toString() + C14170v8.i.f104248e;
    }
}
