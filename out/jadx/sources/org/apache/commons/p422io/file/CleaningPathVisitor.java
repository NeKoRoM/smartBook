package org.apache.commons.p422io.file;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Arrays;
import java.util.Objects;
import p431r.AbstractC26038b;

/* JADX INFO: loaded from: classes13.dex */
public class CleaningPathVisitor extends CountingPathVisitor {

    /* JADX INFO: renamed from: h */
    private final String[] f184716h;

    /* JADX INFO: renamed from: i */
    private final boolean f184717i;

    /* JADX INFO: renamed from: m */
    private boolean m162347m(Path path) {
        return Arrays.binarySearch(this.f184716h, Objects.toString(path.getFileName(), null)) < 0;
    }

    @Override // org.apache.commons.p422io.file.CountingPathVisitor
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj) || getClass() != obj.getClass()) {
            return false;
        }
        CleaningPathVisitor cleaningPathVisitor = (CleaningPathVisitor) obj;
        return this.f184717i == cleaningPathVisitor.f184717i && Arrays.equals(this.f184716h, cleaningPathVisitor.f184716h);
    }

    @Override // org.apache.commons.p422io.file.CountingPathVisitor
    /* JADX INFO: renamed from: h */
    public FileVisitResult mo162348h(Path path, BasicFileAttributes basicFileAttributes) {
        super.mo162348h(path, basicFileAttributes);
        return m162347m(path) ? FileVisitResult.CONTINUE : FileVisitResult.SKIP_SUBTREE;
    }

    @Override // org.apache.commons.p422io.file.CountingPathVisitor
    public int hashCode() {
        return (((super.hashCode() * 31) + Arrays.hashCode(this.f184716h)) * 31) + Objects.hash(Boolean.valueOf(this.f184717i));
    }

    @Override // org.apache.commons.p422io.file.CountingPathVisitor
    /* JADX INFO: renamed from: k */
    public FileVisitResult mo162349k(Path path, BasicFileAttributes basicFileAttributes) throws IOException {
        if (m162347m(path) && Files.exists(path, LinkOption.NOFOLLOW_LINKS)) {
            if (this.f184717i) {
                PathUtils.m162375F(path, false, LinkOption.NOFOLLOW_LINKS);
            }
            Files.deleteIfExists(path);
        }
        mo162346j(path, basicFileAttributes);
        return FileVisitResult.CONTINUE;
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
