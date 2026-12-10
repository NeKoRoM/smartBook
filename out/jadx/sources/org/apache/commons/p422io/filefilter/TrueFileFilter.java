package org.apache.commons.p422io.filefilter;

import java.io.File;
import java.io.Serializable;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;

/* JADX INFO: loaded from: classes2.dex */
public class TrueFileFilter implements IOFileFilter, Serializable {

    /* JADX INFO: renamed from: b */
    private static final String f184804b = Boolean.TRUE.toString();

    /* JADX INFO: renamed from: c */
    public static final IOFileFilter f184805c;

    /* JADX INFO: renamed from: d */
    public static final IOFileFilter f184806d;

    static {
        TrueFileFilter trueFileFilter = new TrueFileFilter();
        f184805c = trueFileFilter;
        f184806d = trueFileFilter;
    }

    protected TrueFileFilter() {
    }

    @Override // org.apache.commons.p422io.filefilter.IOFileFilter, org.apache.commons.p422io.file.PathFilter
    /* JADX INFO: renamed from: a */
    public FileVisitResult mo162369a(Path path, BasicFileAttributes basicFileAttributes) {
        return FileVisitResult.CONTINUE;
    }

    @Override // org.apache.commons.p422io.filefilter.IOFileFilter, java.io.FileFilter
    public boolean accept(File file) {
        return true;
    }

    @Override // org.apache.commons.p422io.filefilter.IOFileFilter, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return true;
    }

    @Override // org.apache.commons.p422io.filefilter.IOFileFilter
    /* JADX INFO: renamed from: b */
    public IOFileFilter mo162437b(IOFileFilter iOFileFilter) {
        return iOFileFilter;
    }

    @Override // java.nio.file.PathMatcher
    public /* synthetic */ boolean matches(Path path) {
        return AbstractC25511q.m162511c(this, path);
    }

    @Override // org.apache.commons.p422io.filefilter.IOFileFilter
    public IOFileFilter negate() {
        return FalseFileFilter.f184777d;
    }

    public String toString() {
        return f184804b;
    }
}
