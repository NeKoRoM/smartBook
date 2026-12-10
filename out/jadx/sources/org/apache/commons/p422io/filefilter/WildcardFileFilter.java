package org.apache.commons.p422io.filefilter;

import java.io.File;
import java.io.Serializable;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.stream.Stream;
import org.apache.commons.p422io.FilenameUtils;
import org.apache.commons.p422io.IOCase;
import org.apache.commons.p422io.build.AbstractSupplier;

/* JADX INFO: loaded from: classes13.dex */
public class WildcardFileFilter extends AbstractFileFilter implements Serializable {

    /* JADX INFO: renamed from: d */
    private final String[] f184807d;

    /* JADX INFO: renamed from: f */
    private final IOCase f184808f;

    /* JADX INFO: loaded from: classes5.dex */
    public static class Builder extends AbstractSupplier<WildcardFileFilter, Builder> {

        /* JADX INFO: renamed from: a */
        private String[] f184809a;

        /* JADX INFO: renamed from: b */
        private IOCase f184810b;

        @Override // org.apache.commons.p422io.function.IOSupplier
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public WildcardFileFilter get() {
            return new WildcardFileFilter(this.f184810b, this.f184809a);
        }
    }

    private WildcardFileFilter(IOCase iOCase, String... strArr) {
        this.f184807d = (String[]) ((String[]) m162492r(strArr)).clone();
        this.f184808f = IOCase.m162233j(iOCase, IOCase.SENSITIVE);
    }

    /* JADX INFO: renamed from: p */
    private boolean m162490p(final String str) {
        return Stream.of((Object[]) this.f184807d).anyMatch(new Predicate() { // from class: org.apache.commons.io.filefilter.a0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return this.f184814a.m162491q(str, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public /* synthetic */ boolean m162491q(String str, String str2) {
        return FilenameUtils.m162231i(str, str2, this.f184808f);
    }

    /* JADX INFO: renamed from: r */
    private static Object m162492r(Object obj) {
        Objects.requireNonNull(obj, "wildcards");
        return obj;
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, org.apache.commons.p422io.file.PathFilter
    /* JADX INFO: renamed from: a */
    public FileVisitResult mo162369a(Path path, BasicFileAttributes basicFileAttributes) {
        return m162444k(m162490p(Objects.toString(path.getFileName(), null)));
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, java.io.FileFilter
    public boolean accept(File file) {
        return m162490p(file.getName());
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return m162490p(str);
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("(");
        m162439d(this.f184807d, sb);
        sb.append(")");
        return sb.toString();
    }
}
