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

/* JADX INFO: loaded from: classes11.dex */
public class SuffixFileFilter extends AbstractFileFilter implements Serializable {

    /* JADX INFO: renamed from: d */
    private final String[] f184801d;

    /* JADX INFO: renamed from: f */
    private final IOCase f184802f;

    /* JADX INFO: renamed from: p */
    private boolean m162486p(final String str) {
        return Stream.of((Object[]) this.f184801d).anyMatch(new Predicate() { // from class: org.apache.commons.io.filefilter.z
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return this.f184842a.m162487q(str, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public /* synthetic */ boolean m162487q(String str, String str2) {
        return this.f184802f.m162235c(str, str2);
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, org.apache.commons.p422io.file.PathFilter
    /* JADX INFO: renamed from: a */
    public FileVisitResult mo162369a(Path path, BasicFileAttributes basicFileAttributes) {
        return m162444k(m162486p(Objects.toString(path.getFileName(), null)));
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, java.io.FileFilter
    public boolean accept(File file) {
        return m162486p(file.getName());
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return m162486p(str);
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("(");
        m162439d(this.f184801d, sb);
        sb.append(")");
        return sb.toString();
    }
}
