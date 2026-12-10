package org.apache.commons.p422io.filefilter;

import java.io.File;
import java.io.Serializable;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;

/* JADX INFO: loaded from: classes3.dex */
public class FileFileFilter extends AbstractFileFilter implements Serializable {

    /* JADX INFO: renamed from: d */
    public static final IOFileFilter f184780d;

    /* JADX INFO: renamed from: f */
    public static final IOFileFilter f184781f;

    static {
        FileFileFilter fileFileFilter = new FileFileFilter();
        f184780d = fileFileFilter;
        f184781f = fileFileFilter;
    }

    protected FileFileFilter() {
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, org.apache.commons.p422io.file.PathFilter
    /* JADX INFO: renamed from: a */
    public FileVisitResult mo162369a(Path path, BasicFileAttributes basicFileAttributes) {
        return m162444k(Files.isRegularFile(path, new LinkOption[0]));
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, java.io.FileFilter
    public boolean accept(File file) {
        return file.isFile();
    }
}
