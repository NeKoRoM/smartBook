package org.apache.commons.p422io.filefilter;

import java.io.File;
import java.io.Serializable;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import org.apache.commons.p422io.function.IOSupplier;

/* JADX INFO: loaded from: classes10.dex */
public class HiddenFileFilter extends AbstractFileFilter implements Serializable {

    /* JADX INFO: renamed from: d */
    public static final IOFileFilter f184784d;

    /* JADX INFO: renamed from: f */
    public static final IOFileFilter f184785f;

    static {
        HiddenFileFilter hiddenFileFilter = new HiddenFileFilter();
        f184784d = hiddenFileFilter;
        f184785f = hiddenFileFilter.negate();
    }

    protected HiddenFileFilter() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public /* synthetic */ FileVisitResult m162465p(Path path) {
        return m162444k(Files.isHidden(path));
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, org.apache.commons.p422io.file.PathFilter
    /* JADX INFO: renamed from: a */
    public FileVisitResult mo162369a(final Path path, BasicFileAttributes basicFileAttributes) {
        return m162440e(new IOSupplier() { // from class: org.apache.commons.io.filefilter.p
            @Override // org.apache.commons.p422io.function.IOSupplier
            public final Object get() {
                return this.f184826a.m162465p(path);
            }
        });
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, java.io.FileFilter
    public boolean accept(File file) {
        return file.isHidden();
    }
}
