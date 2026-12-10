package org.apache.commons.p422io.filefilter;

import java.io.File;
import java.io.Serializable;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;

/* JADX INFO: loaded from: classes14.dex */
public class SymbolicLinkFileFilter extends AbstractFileFilter implements Serializable {

    /* JADX INFO: renamed from: d */
    public static final SymbolicLinkFileFilter f184803d = new SymbolicLinkFileFilter();

    protected SymbolicLinkFileFilter() {
    }

    public SymbolicLinkFileFilter(FileVisitResult fileVisitResult, FileVisitResult fileVisitResult2) {
        super(fileVisitResult, fileVisitResult2);
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, org.apache.commons.p422io.file.PathFilter
    /* JADX INFO: renamed from: a */
    public FileVisitResult mo162369a(Path path, BasicFileAttributes basicFileAttributes) {
        return m162444k(m162488o(path));
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, java.io.FileFilter
    public boolean accept(File file) {
        return m162488o(file.toPath());
    }

    /* JADX INFO: renamed from: o */
    boolean m162488o(Path path) {
        return Files.isSymbolicLink(path);
    }
}
