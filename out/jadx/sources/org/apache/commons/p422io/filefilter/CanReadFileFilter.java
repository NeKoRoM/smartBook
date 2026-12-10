package org.apache.commons.p422io.filefilter;

import java.io.File;
import java.io.Serializable;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;

/* JADX INFO: loaded from: classes10.dex */
public class CanReadFileFilter extends AbstractFileFilter implements Serializable {

    /* JADX INFO: renamed from: d */
    public static final IOFileFilter f184764d;

    /* JADX INFO: renamed from: f */
    public static final IOFileFilter f184765f;

    /* JADX INFO: renamed from: g */
    public static final IOFileFilter f184766g;

    static {
        CanReadFileFilter canReadFileFilter = new CanReadFileFilter();
        f184764d = canReadFileFilter;
        f184765f = canReadFileFilter.negate();
        f184766g = canReadFileFilter.mo162437b(CanWriteFileFilter.f184768f);
    }

    protected CanReadFileFilter() {
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, org.apache.commons.p422io.file.PathFilter
    /* JADX INFO: renamed from: a */
    public FileVisitResult mo162369a(Path path, BasicFileAttributes basicFileAttributes) {
        return m162444k(Files.isReadable(path));
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, java.io.FileFilter
    public boolean accept(File file) {
        return file.canRead();
    }
}
