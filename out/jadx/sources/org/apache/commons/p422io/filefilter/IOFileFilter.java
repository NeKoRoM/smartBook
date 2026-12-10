package org.apache.commons.p422io.filefilter;

import java.io.File;
import java.io.FileFilter;
import java.io.FilenameFilter;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.PathMatcher;
import java.nio.file.attribute.BasicFileAttributes;
import org.apache.commons.p422io.file.PathFilter;

/* JADX INFO: loaded from: classes12.dex */
public interface IOFileFilter extends FileFilter, FilenameFilter, PathFilter, PathMatcher {
    /* JADX INFO: renamed from: a */
    FileVisitResult mo162369a(Path path, BasicFileAttributes basicFileAttributes);

    @Override // java.io.FileFilter
    boolean accept(File file);

    boolean accept(File file, String str);

    /* JADX INFO: renamed from: b */
    IOFileFilter mo162437b(IOFileFilter iOFileFilter);

    IOFileFilter negate();
}
