package org.apache.commons.p422io.filefilter;

import java.io.File;
import java.io.Serializable;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.function.Predicate;
import java.util.stream.Stream;
import org.apache.commons.p422io.IOCase;

/* JADX INFO: loaded from: classes8.dex */
public class PrefixFileFilter extends AbstractFileFilter implements Serializable {

    /* JADX INFO: renamed from: d */
    private final String[] f184795d;

    /* JADX INFO: renamed from: f */
    private final IOCase f184796f;

    /* JADX INFO: renamed from: p */
    private boolean m162480p(final String str) {
        return Stream.of((Object[]) this.f184795d).anyMatch(new Predicate() { // from class: org.apache.commons.io.filefilter.x
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return this.f184838a.m162481q(str, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public /* synthetic */ boolean m162481q(String str, String str2) {
        return this.f184796f.m162239i(str, str2);
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, org.apache.commons.p422io.file.PathFilter
    /* JADX INFO: renamed from: a */
    public FileVisitResult mo162369a(Path path, BasicFileAttributes basicFileAttributes) {
        Path fileName = path.getFileName();
        return m162444k(accept(fileName == null ? null : fileName.toFile()));
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, java.io.FileFilter
    public boolean accept(File file) {
        return m162480p(file == null ? null : file.getName());
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return m162480p(str);
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("(");
        m162439d(this.f184795d, sb);
        sb.append(")");
        return sb.toString();
    }
}
