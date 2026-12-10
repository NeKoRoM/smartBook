package org.apache.commons.p422io.filefilter;

import java.io.File;
import java.io.Serializable;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.List;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes7.dex */
public class OrFileFilter extends AbstractFileFilter implements ConditionalFileFilter, Serializable {

    /* JADX INFO: renamed from: d */
    private final List f184791d;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static /* synthetic */ boolean m162474r(File file, IOFileFilter iOFileFilter) {
        return iOFileFilter.accept(file);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static /* synthetic */ boolean m162475s(File file, String str, IOFileFilter iOFileFilter) {
        return iOFileFilter.accept(file, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static /* synthetic */ boolean m162476t(Path path, BasicFileAttributes basicFileAttributes, IOFileFilter iOFileFilter) {
        return iOFileFilter.mo162369a(path, basicFileAttributes) == FileVisitResult.CONTINUE;
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, org.apache.commons.p422io.file.PathFilter
    /* JADX INFO: renamed from: a */
    public FileVisitResult mo162369a(final Path path, final BasicFileAttributes basicFileAttributes) {
        return AbstractFileFilter.m162436j(this.f184791d.stream().anyMatch(new Predicate() { // from class: org.apache.commons.io.filefilter.u
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return OrFileFilter.m162476t(path, basicFileAttributes, (IOFileFilter) obj);
            }
        }));
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, java.io.FileFilter
    public boolean accept(final File file) {
        return this.f184791d.stream().anyMatch(new Predicate() { // from class: org.apache.commons.io.filefilter.s
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return OrFileFilter.m162474r(file, (IOFileFilter) obj);
            }
        });
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, java.io.FilenameFilter
    public boolean accept(final File file, final String str) {
        return this.f184791d.stream().anyMatch(new Predicate() { // from class: org.apache.commons.io.filefilter.t
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return OrFileFilter.m162475s(file, str, (IOFileFilter) obj);
            }
        });
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("(");
        m162438c(this.f184791d, sb);
        sb.append(")");
        return sb.toString();
    }
}
