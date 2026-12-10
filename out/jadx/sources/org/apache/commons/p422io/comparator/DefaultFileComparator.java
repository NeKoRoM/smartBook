package org.apache.commons.p422io.comparator;

import java.io.File;
import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
public class DefaultFileComparator extends AbstractFileComparator implements Serializable {

    /* JADX INFO: renamed from: b */
    public static final Comparator f184676b;

    /* JADX INFO: renamed from: c */
    public static final Comparator f184677c;

    static {
        DefaultFileComparator defaultFileComparator = new DefaultFileComparator();
        f184676b = defaultFileComparator;
        f184677c = new ReverseFileComparator(defaultFileComparator);
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(File file, File file2) {
        return file.compareTo(file2);
    }

    @Override // org.apache.commons.p422io.comparator.AbstractFileComparator
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
