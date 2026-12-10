package org.apache.commons.p422io.comparator;

import java.io.File;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractFileComparator implements Comparator<File> {
    AbstractFileComparator() {
    }

    public String toString() {
        return getClass().getSimpleName();
    }
}
