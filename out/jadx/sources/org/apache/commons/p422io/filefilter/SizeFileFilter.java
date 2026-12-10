package org.apache.commons.p422io.filefilter;

import java.io.File;
import java.io.Serializable;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import org.apache.commons.p422io.function.IOSupplier;
import p431r.AbstractC26038b;

/* JADX INFO: loaded from: classes10.dex */
public class SizeFileFilter extends AbstractFileFilter implements Serializable {

    /* JADX INFO: renamed from: d */
    private final boolean f184799d;

    /* JADX INFO: renamed from: f */
    private final long f184800f;

    /* JADX INFO: renamed from: p */
    private boolean m162483p(long j3) {
        return this.f184799d != ((j3 > this.f184800f ? 1 : (j3 == this.f184800f ? 0 : -1)) < 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public /* synthetic */ FileVisitResult m162484q(Path path) {
        return m162444k(m162483p(Files.size(path)));
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, org.apache.commons.p422io.file.PathFilter
    /* JADX INFO: renamed from: a */
    public FileVisitResult mo162369a(final Path path, BasicFileAttributes basicFileAttributes) {
        return m162440e(new IOSupplier() { // from class: org.apache.commons.io.filefilter.y
            @Override // org.apache.commons.p422io.function.IOSupplier
            public final Object get() {
                return this.f184840a.m162484q(path);
            }
        });
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, java.io.FileFilter
    public boolean accept(File file) {
        return m162483p(file.length());
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter
    /* JADX INFO: renamed from: m */
    public FileVisitResult mo162445m(Path path, BasicFileAttributes basicFileAttributes) {
        return m162444k(m162483p(Files.size(path)));
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter
    public String toString() {
        return super.toString() + "(" + (this.f184799d ? ">=" : "<") + this.f184800f + ")";
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult visitFile(Path path, BasicFileAttributes basicFileAttributes) {
        return mo162445m(AbstractC26038b.m165422a(path), basicFileAttributes);
    }
}
