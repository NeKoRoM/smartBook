package org.apache.commons.p422io.filefilter;

import java.io.File;
import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import org.apache.commons.p422io.file.PathUtils;
import org.apache.commons.p422io.file.PathVisitor;
import org.apache.commons.p422io.function.IOSupplier;
import p431r.AbstractC26038b;

/* JADX INFO: loaded from: classes3.dex */
public class PathVisitorFileFilter extends AbstractFileFilter {

    /* JADX INFO: renamed from: d */
    private final PathVisitor f184794d;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public /* synthetic */ FileVisitResult m162478p(Path path, BasicFileAttributes basicFileAttributes) {
        return Files.isDirectory(path, new LinkOption[0]) ? this.f184794d.postVisitDirectory(path, null) : mo162445m(path, basicFileAttributes);
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, org.apache.commons.p422io.file.PathFilter
    /* JADX INFO: renamed from: a */
    public FileVisitResult mo162369a(final Path path, final BasicFileAttributes basicFileAttributes) {
        return m162440e(new IOSupplier() { // from class: org.apache.commons.io.filefilter.w
            @Override // org.apache.commons.p422io.function.IOSupplier
            public final Object get() {
                return this.f184835a.m162478p(path, basicFileAttributes);
            }
        });
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, java.io.FileFilter
    public boolean accept(File file) {
        try {
            Path path = file.toPath();
            return mo162445m(path, file.exists() ? PathUtils.m162401x(path) : null) == FileVisitResult.CONTINUE;
        } catch (IOException e3) {
            return m162441f(e3) == FileVisitResult.CONTINUE;
        }
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        try {
            Path pathResolve = file.toPath().resolve(str);
            return mo162369a(pathResolve, PathUtils.m162401x(pathResolve)) == FileVisitResult.CONTINUE;
        } catch (IOException e3) {
            return m162441f(e3) == FileVisitResult.CONTINUE;
        }
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter
    /* JADX INFO: renamed from: m */
    public FileVisitResult mo162445m(Path path, BasicFileAttributes basicFileAttributes) {
        return this.f184794d.visitFile(path, basicFileAttributes);
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult visitFile(Path path, BasicFileAttributes basicFileAttributes) {
        return mo162445m(AbstractC26038b.m165422a(path), basicFileAttributes);
    }
}
