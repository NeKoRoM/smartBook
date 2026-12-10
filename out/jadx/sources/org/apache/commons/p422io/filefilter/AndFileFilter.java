package org.apache.commons.p422io.filefilter;

import java.io.File;
import java.io.Serializable;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes9.dex */
public class AndFileFilter extends AbstractFileFilter implements ConditionalFileFilter, Serializable {

    /* JADX INFO: renamed from: d */
    private final List f184761d;

    private AndFileFilter(int i3) {
        this(new ArrayList(i3));
    }

    private AndFileFilter(ArrayList arrayList) {
        Objects.requireNonNull(arrayList, "initialList");
        this.f184761d = arrayList;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AndFileFilter(List list) {
        this(new ArrayList(list));
        Objects.requireNonNull(list, "fileFilters");
    }

    public AndFileFilter(IOFileFilter iOFileFilter, IOFileFilter iOFileFilter2) {
        this(2);
        m162456r(iOFileFilter);
        m162456r(iOFileFilter2);
    }

    /* JADX INFO: renamed from: s */
    private boolean m162452s() {
        return this.f184761d.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static /* synthetic */ boolean m162453t(File file, IOFileFilter iOFileFilter) {
        return iOFileFilter.accept(file);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static /* synthetic */ boolean m162454u(File file, String str, IOFileFilter iOFileFilter) {
        return iOFileFilter.accept(file, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static /* synthetic */ boolean m162455v(Path path, BasicFileAttributes basicFileAttributes, IOFileFilter iOFileFilter) {
        return iOFileFilter.mo162369a(path, basicFileAttributes) == FileVisitResult.CONTINUE;
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, org.apache.commons.p422io.file.PathFilter
    /* JADX INFO: renamed from: a */
    public FileVisitResult mo162369a(final Path path, final BasicFileAttributes basicFileAttributes) {
        return m162452s() ? FileVisitResult.TERMINATE : AbstractFileFilter.m162436j(this.f184761d.stream().allMatch(new Predicate() { // from class: org.apache.commons.io.filefilter.e
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return AndFileFilter.m162455v(path, basicFileAttributes, (IOFileFilter) obj);
            }
        }));
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, java.io.FileFilter
    public boolean accept(final File file) {
        return !m162452s() && this.f184761d.stream().allMatch(new Predicate() { // from class: org.apache.commons.io.filefilter.c
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return AndFileFilter.m162453t(file, (IOFileFilter) obj);
            }
        });
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, java.io.FilenameFilter
    public boolean accept(final File file, final String str) {
        return !m162452s() && this.f184761d.stream().allMatch(new Predicate() { // from class: org.apache.commons.io.filefilter.d
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return AndFileFilter.m162454u(file, str, (IOFileFilter) obj);
            }
        });
    }

    /* JADX INFO: renamed from: r */
    public void m162456r(IOFileFilter iOFileFilter) {
        List list = this.f184761d;
        Objects.requireNonNull(iOFileFilter, "fileFilter");
        list.add(iOFileFilter);
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("(");
        m162438c(this.f184761d, sb);
        sb.append(")");
        return sb.toString();
    }
}
