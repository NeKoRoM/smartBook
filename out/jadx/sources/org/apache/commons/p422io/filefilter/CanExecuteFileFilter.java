package org.apache.commons.p422io.filefilter;

import java.io.File;
import java.io.Serializable;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;

/* JADX INFO: loaded from: classes3.dex */
public class CanExecuteFileFilter extends AbstractFileFilter implements Serializable {

    /* JADX INFO: renamed from: d */
    public static final IOFileFilter f184762d;

    /* JADX INFO: renamed from: f */
    public static final IOFileFilter f184763f;

    static {
        CanExecuteFileFilter canExecuteFileFilter = new CanExecuteFileFilter();
        f184762d = canExecuteFileFilter;
        f184763f = canExecuteFileFilter.negate();
    }

    protected CanExecuteFileFilter() {
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, org.apache.commons.p422io.file.PathFilter
    /* JADX INFO: renamed from: a */
    public FileVisitResult mo162369a(Path path, BasicFileAttributes basicFileAttributes) {
        return m162444k(Files.isExecutable(path));
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, java.io.FileFilter
    public boolean accept(File file) {
        return file.canExecute();
    }
}
