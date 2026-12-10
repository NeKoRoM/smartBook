package org.apache.commons.p422io.comparator;

import java.io.File;
import java.io.Serializable;
import java.util.Comparator;
import org.apache.commons.p422io.FileUtils;

/* JADX INFO: loaded from: classes7.dex */
public class LastModifiedFileComparator extends AbstractFileComparator implements Serializable {

    /* JADX INFO: renamed from: b */
    public static final Comparator f184687b;

    /* JADX INFO: renamed from: c */
    public static final Comparator f184688c;

    static {
        LastModifiedFileComparator lastModifiedFileComparator = new LastModifiedFileComparator();
        f184687b = lastModifiedFileComparator;
        f184688c = new ReverseFileComparator(lastModifiedFileComparator);
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(File file, File file2) {
        long jM162215n = FileUtils.m162215n(file) - FileUtils.m162215n(file2);
        if (jM162215n < 0) {
            return -1;
        }
        return jM162215n > 0 ? 1 : 0;
    }

    @Override // org.apache.commons.p422io.comparator.AbstractFileComparator
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
