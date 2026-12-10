package org.apache.commons.p422io.filefilter;

import java.io.File;
import java.io.Serializable;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;

/* JADX INFO: loaded from: classes13.dex */
public class CanWriteFileFilter extends AbstractFileFilter implements Serializable {

    /* JADX INFO: renamed from: d */
    public static final IOFileFilter f184767d;

    /* JADX INFO: renamed from: f */
    public static final IOFileFilter f184768f;

    static {
        CanWriteFileFilter canWriteFileFilter = new CanWriteFileFilter();
        f184767d = canWriteFileFilter;
        f184768f = canWriteFileFilter.negate();
    }

    protected CanWriteFileFilter() {
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, org.apache.commons.p422io.file.PathFilter
    /* JADX INFO: renamed from: a */
    public FileVisitResult mo162369a(Path path, BasicFileAttributes basicFileAttributes) {
        return m162444k(Files.isWritable(path));
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, java.io.FileFilter
    public boolean accept(File file) {
        return file.canWrite();
    }
}
