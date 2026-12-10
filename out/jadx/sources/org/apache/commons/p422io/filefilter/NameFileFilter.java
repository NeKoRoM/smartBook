package org.apache.commons.p422io.filefilter;

import java.io.File;
import java.io.Serializable;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.stream.Stream;
import org.apache.commons.p422io.IOCase;

/* JADX INFO: loaded from: classes13.dex */
public class NameFileFilter extends AbstractFileFilter implements Serializable {

    /* JADX INFO: renamed from: d */
    private final String[] f184788d;

    /* JADX INFO: renamed from: f */
    private final IOCase f184789f;

    public NameFileFilter(String str) {
        this(str, IOCase.SENSITIVE);
    }

    public NameFileFilter(String str, IOCase iOCase) {
        Objects.requireNonNull(str, "name");
        this.f184788d = new String[]{str};
        this.f184789f = m162469r(iOCase);
    }

    /* JADX INFO: renamed from: p */
    private boolean m162467p(final String str) {
        return Stream.of((Object[]) this.f184788d).anyMatch(new Predicate() { // from class: org.apache.commons.io.filefilter.r
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return this.f184828a.m162468q(str, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public /* synthetic */ boolean m162468q(String str, String str2) {
        return this.f184789f.m162236d(str, str2);
    }

    /* JADX INFO: renamed from: r */
    private IOCase m162469r(IOCase iOCase) {
        return IOCase.m162233j(iOCase, IOCase.SENSITIVE);
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, org.apache.commons.p422io.file.PathFilter
    /* JADX INFO: renamed from: a */
    public FileVisitResult mo162369a(Path path, BasicFileAttributes basicFileAttributes) {
        return m162444k(m162467p(Objects.toString(path.getFileName(), null)));
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, java.io.FileFilter
    public boolean accept(File file) {
        return m162467p(file.getName());
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return m162467p(str);
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("(");
        m162439d(this.f184788d, sb);
        sb.append(")");
        return sb.toString();
    }
}
