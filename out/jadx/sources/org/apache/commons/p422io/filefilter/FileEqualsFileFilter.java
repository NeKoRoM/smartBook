package org.apache.commons.p422io.filefilter;

import java.io.File;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Objects;

/* JADX INFO: loaded from: classes13.dex */
public class FileEqualsFileFilter extends AbstractFileFilter {

    /* JADX INFO: renamed from: d */
    private final File f184778d;

    /* JADX INFO: renamed from: f */
    private final Path f184779f;

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, org.apache.commons.p422io.file.PathFilter
    /* JADX INFO: renamed from: a */
    public FileVisitResult mo162369a(Path path, BasicFileAttributes basicFileAttributes) {
        return m162444k(Objects.equals(this.f184779f, path));
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, java.io.FileFilter
    public boolean accept(File file) {
        return Objects.equals(this.f184778d, file);
    }
}
