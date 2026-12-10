package org.apache.commons.p422io.filefilter;

import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;

/* JADX INFO: renamed from: org.apache.commons.io.filefilter.q */
/* JADX INFO: loaded from: classes9.dex */
public abstract /* synthetic */ class AbstractC25511q {
    /* JADX INFO: renamed from: a */
    public static FileVisitResult m162509a(IOFileFilter iOFileFilter, Path path, BasicFileAttributes basicFileAttributes) {
        return AbstractFileFilter.m162436j(path != null && iOFileFilter.accept(path.toFile()));
    }

    /* JADX INFO: renamed from: b */
    public static IOFileFilter m162510b(IOFileFilter iOFileFilter, IOFileFilter iOFileFilter2) {
        return new AndFileFilter(iOFileFilter, iOFileFilter2);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m162511c(IOFileFilter iOFileFilter, Path path) {
        return iOFileFilter.mo162369a(path, null) != FileVisitResult.TERMINATE;
    }

    /* JADX INFO: renamed from: d */
    public static IOFileFilter m162512d(IOFileFilter iOFileFilter) {
        return new NotFileFilter(iOFileFilter);
    }
}
