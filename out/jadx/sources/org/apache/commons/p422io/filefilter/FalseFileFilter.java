package org.apache.commons.p422io.filefilter;

import java.io.File;
import java.io.Serializable;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;

/* JADX INFO: loaded from: classes12.dex */
public class FalseFileFilter implements IOFileFilter, Serializable {

    /* JADX INFO: renamed from: b */
    private static final String f184775b = Boolean.FALSE.toString();

    /* JADX INFO: renamed from: c */
    public static final IOFileFilter f184776c;

    /* JADX INFO: renamed from: d */
    public static final IOFileFilter f184777d;

    static {
        FalseFileFilter falseFileFilter = new FalseFileFilter();
        f184776c = falseFileFilter;
        f184777d = falseFileFilter;
    }

    protected FalseFileFilter() {
    }

    @Override // org.apache.commons.p422io.filefilter.IOFileFilter, org.apache.commons.p422io.file.PathFilter
    /* JADX INFO: renamed from: a */
    public FileVisitResult mo162369a(Path path, BasicFileAttributes basicFileAttributes) {
        return FileVisitResult.TERMINATE;
    }

    @Override // org.apache.commons.p422io.filefilter.IOFileFilter, java.io.FileFilter
    public boolean accept(File file) {
        return false;
    }

    @Override // org.apache.commons.p422io.filefilter.IOFileFilter, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return false;
    }

    @Override // org.apache.commons.p422io.filefilter.IOFileFilter
    /* JADX INFO: renamed from: b */
    public IOFileFilter mo162437b(IOFileFilter iOFileFilter) {
        return f184777d;
    }

    @Override // java.nio.file.PathMatcher
    public /* synthetic */ boolean matches(Path path) {
        return AbstractC25511q.m162511c(this, path);
    }

    @Override // org.apache.commons.p422io.filefilter.IOFileFilter
    public IOFileFilter negate() {
        return TrueFileFilter.f184806d;
    }

    public String toString() {
        return f184775b;
    }
}
