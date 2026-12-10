package org.apache.commons.p422io.comparator;

import java.io.File;
import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes5.dex */
public class DirectoryFileComparator extends AbstractFileComparator implements Serializable {

    /* JADX INFO: renamed from: b */
    public static final Comparator f184678b;

    /* JADX INFO: renamed from: c */
    public static final Comparator f184679c;

    static {
        DirectoryFileComparator directoryFileComparator = new DirectoryFileComparator();
        f184678b = directoryFileComparator;
        f184679c = new ReverseFileComparator(directoryFileComparator);
    }

    /* JADX INFO: renamed from: b */
    private int m162334b(File file) {
        return file.isDirectory() ? 1 : 2;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(File file, File file2) {
        return m162334b(file) - m162334b(file2);
    }

    @Override // org.apache.commons.p422io.comparator.AbstractFileComparator
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
