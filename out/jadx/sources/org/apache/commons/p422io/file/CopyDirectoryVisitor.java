package org.apache.commons.p422io.file;

import java.io.IOException;
import java.nio.file.CopyOption;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileAttribute;
import java.util.Arrays;
import java.util.Objects;
import p431r.AbstractC26038b;

/* JADX INFO: loaded from: classes9.dex */
public class CopyDirectoryVisitor extends CountingPathVisitor {

    /* JADX INFO: renamed from: h */
    private final CopyOption[] f184718h;

    /* JADX INFO: renamed from: i */
    private final Path f184719i;

    /* JADX INFO: renamed from: j */
    private final Path f184720j;

    /* JADX INFO: renamed from: n */
    private Path m162350n(Path path) {
        return this.f184720j.resolve(this.f184719i.relativize(path).toString());
    }

    @Override // org.apache.commons.p422io.file.CountingPathVisitor
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj) || getClass() != obj.getClass()) {
            return false;
        }
        CopyDirectoryVisitor copyDirectoryVisitor = (CopyDirectoryVisitor) obj;
        return Arrays.equals(this.f184718h, copyDirectoryVisitor.f184718h) && Objects.equals(this.f184719i, copyDirectoryVisitor.f184719i) && Objects.equals(this.f184720j, copyDirectoryVisitor.f184720j);
    }

    @Override // org.apache.commons.p422io.file.CountingPathVisitor
    /* JADX INFO: renamed from: h */
    public FileVisitResult mo162348h(Path path, BasicFileAttributes basicFileAttributes) throws IOException {
        Path pathM162350n = m162350n(path);
        if (Files.notExists(pathM162350n, new LinkOption[0])) {
            Files.createDirectory(pathM162350n, new FileAttribute[0]);
        }
        return super.mo162348h(path, basicFileAttributes);
    }

    @Override // org.apache.commons.p422io.file.CountingPathVisitor
    public int hashCode() {
        return (((super.hashCode() * 31) + Arrays.hashCode(this.f184718h)) * 31) + Objects.hash(this.f184719i, this.f184720j);
    }

    @Override // org.apache.commons.p422io.file.CountingPathVisitor
    /* JADX INFO: renamed from: k */
    public FileVisitResult mo162349k(Path path, BasicFileAttributes basicFileAttributes) throws IOException {
        Path pathM162350n = m162350n(path);
        m162351m(path, pathM162350n);
        return super.mo162349k(pathM162350n, basicFileAttributes);
    }

    /* JADX INFO: renamed from: m */
    protected void m162351m(Path path, Path path2) throws IOException {
        Files.copy(path, path2, this.f184718h);
    }

    @Override // org.apache.commons.p422io.file.CountingPathVisitor, java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult preVisitDirectory(Path path, BasicFileAttributes basicFileAttributes) {
        return mo162348h(AbstractC26038b.m165422a(path), basicFileAttributes);
    }

    @Override // org.apache.commons.p422io.file.CountingPathVisitor, java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult visitFile(Path path, BasicFileAttributes basicFileAttributes) {
        return mo162349k(AbstractC26038b.m165422a(path), basicFileAttributes);
    }
}
