package org.apache.commons.p422io.filefilter;

import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.stream.Stream;
import org.apache.commons.p422io.IOUtils;
import org.apache.commons.p422io.function.IOSupplier;

/* JADX INFO: loaded from: classes2.dex */
public class EmptyFileFilter extends AbstractFileFilter implements Serializable {

    /* JADX INFO: renamed from: d */
    public static final IOFileFilter f184773d;

    /* JADX INFO: renamed from: f */
    public static final IOFileFilter f184774f;

    static {
        EmptyFileFilter emptyFileFilter = new EmptyFileFilter();
        f184773d = emptyFileFilter;
        f184774f = emptyFileFilter.negate();
    }

    protected EmptyFileFilter() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public /* synthetic */ FileVisitResult m162458p(Path path) throws IOException {
        if (!Files.isDirectory(path, new LinkOption[0])) {
            return m162444k(Files.size(path) == 0);
        }
        Stream list = Files.list(path);
        try {
            FileVisitResult fileVisitResultM162444k = m162444k(!list.findFirst().isPresent());
            if (list != null) {
                list.close();
            }
            return fileVisitResultM162444k;
        } catch (Throwable th) {
            if (list != null) {
                try {
                    list.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, org.apache.commons.p422io.file.PathFilter
    /* JADX INFO: renamed from: a */
    public FileVisitResult mo162369a(final Path path, BasicFileAttributes basicFileAttributes) {
        return m162440e(new IOSupplier() { // from class: org.apache.commons.io.filefilter.k
            @Override // org.apache.commons.p422io.function.IOSupplier
            public final Object get() {
                return this.f184824a.m162458p(path);
            }
        });
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, java.io.FileFilter
    public boolean accept(File file) {
        if (file.isDirectory()) {
            return IOUtils.m162246A(file.listFiles()) == 0;
        }
        return file.length() == 0;
    }
}
