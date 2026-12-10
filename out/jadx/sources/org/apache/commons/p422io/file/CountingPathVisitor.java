package org.apache.commons.p422io.file;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Objects;
import org.apache.commons.p422io.filefilter.IOFileFilter;
import org.apache.commons.p422io.filefilter.SymbolicLinkFileFilter;
import org.apache.commons.p422io.filefilter.TrueFileFilter;
import p431r.AbstractC26038b;

/* JADX INFO: loaded from: classes5.dex */
public class CountingPathVisitor extends SimplePathVisitor {

    /* JADX INFO: renamed from: g */
    static final String[] f184728g = new String[0];

    /* JADX INFO: renamed from: c */
    private final Counters.PathCounters f184729c;

    /* JADX INFO: renamed from: d */
    private final PathFilter f184730d;

    /* JADX INFO: renamed from: f */
    private final PathFilter f184731f;

    public CountingPathVisitor(Counters.PathCounters pathCounters) {
        this(pathCounters, m162363e(), m162362d());
    }

    public CountingPathVisitor(Counters.PathCounters pathCounters, PathFilter pathFilter, PathFilter pathFilter2) {
        Objects.requireNonNull(pathCounters, "pathCounter");
        this.f184729c = pathCounters;
        Objects.requireNonNull(pathFilter, "fileFilter");
        this.f184730d = pathFilter;
        Objects.requireNonNull(pathFilter2, "dirFilter");
        this.f184731f = pathFilter2;
    }

    /* JADX INFO: renamed from: d */
    static IOFileFilter m162362d() {
        return TrueFileFilter.f184806d;
    }

    /* JADX INFO: renamed from: e */
    static IOFileFilter m162363e() {
        return new SymbolicLinkFileFilter(FileVisitResult.TERMINATE, FileVisitResult.CONTINUE);
    }

    /* JADX INFO: renamed from: l */
    public static CountingPathVisitor m162364l() {
        return new CountingPathVisitor(Counters.m162353b());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CountingPathVisitor) {
            return Objects.equals(this.f184729c, ((CountingPathVisitor) obj).f184729c);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public Counters.PathCounters m162365f() {
        return this.f184729c;
    }

    /* JADX INFO: renamed from: g */
    public FileVisitResult mo162366g(Path path, IOException iOException) {
        mo162345i(path, iOException);
        return FileVisitResult.CONTINUE;
    }

    /* JADX INFO: renamed from: h */
    public FileVisitResult mo162348h(Path path, BasicFileAttributes basicFileAttributes) {
        return this.f184731f.mo162369a(path, basicFileAttributes) != FileVisitResult.CONTINUE ? FileVisitResult.SKIP_SUBTREE : FileVisitResult.CONTINUE;
    }

    public int hashCode() {
        return Objects.hash(this.f184729c);
    }

    /* JADX INFO: renamed from: i */
    protected void mo162345i(Path path, IOException iOException) {
        this.f184729c.mo162357c().mo162359b();
    }

    /* JADX INFO: renamed from: j */
    protected void mo162346j(Path path, BasicFileAttributes basicFileAttributes) {
        this.f184729c.mo162355a().mo162359b();
        this.f184729c.mo162356b().mo162358a(basicFileAttributes.size());
    }

    /* JADX INFO: renamed from: k */
    public FileVisitResult mo162349k(Path path, BasicFileAttributes basicFileAttributes) {
        if (Files.exists(path, new LinkOption[0]) && this.f184730d.mo162369a(path, basicFileAttributes) == FileVisitResult.CONTINUE) {
            mo162346j(path, basicFileAttributes);
        }
        return FileVisitResult.CONTINUE;
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult postVisitDirectory(Path path, IOException iOException) {
        return mo162366g(AbstractC26038b.m165422a(path), iOException);
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult preVisitDirectory(Path path, BasicFileAttributes basicFileAttributes) {
        return mo162348h(AbstractC26038b.m165422a(path), basicFileAttributes);
    }

    public String toString() {
        return this.f184729c.toString();
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult visitFile(Path path, BasicFileAttributes basicFileAttributes) {
        return mo162349k(AbstractC26038b.m165422a(path), basicFileAttributes);
    }
}
