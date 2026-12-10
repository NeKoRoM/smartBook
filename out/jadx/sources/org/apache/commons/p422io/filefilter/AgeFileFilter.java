package org.apache.commons.p422io.filefilter;

import java.io.File;
import java.io.Serializable;
import java.nio.file.FileVisitResult;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.time.Instant;
import org.apache.commons.p422io.FileUtils;
import org.apache.commons.p422io.file.PathUtils;
import org.apache.commons.p422io.function.IOSupplier;

/* JADX INFO: loaded from: classes7.dex */
public class AgeFileFilter extends AbstractFileFilter implements Serializable {

    /* JADX INFO: renamed from: d */
    private final boolean f184759d;

    /* JADX INFO: renamed from: f */
    private final Instant f184760f;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public /* synthetic */ FileVisitResult m162448p(Path path) {
        return m162444k(this.f184759d != PathUtils.m162392o(path, this.f184760f, new LinkOption[0]));
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, org.apache.commons.p422io.file.PathFilter
    /* JADX INFO: renamed from: a */
    public FileVisitResult mo162369a(final Path path, BasicFileAttributes basicFileAttributes) {
        return m162440e(new IOSupplier() { // from class: org.apache.commons.io.filefilter.a
            @Override // org.apache.commons.p422io.function.IOSupplier
            public final Object get() {
                return this.f184812a.m162448p(path);
            }
        });
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, java.io.FileFilter
    public boolean accept(File file) {
        return this.f184759d != FileUtils.m162210i(file, this.f184760f);
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter
    public String toString() {
        return super.toString() + "(" + (this.f184759d ? "<=" : ">") + this.f184760f + ")";
    }
}
