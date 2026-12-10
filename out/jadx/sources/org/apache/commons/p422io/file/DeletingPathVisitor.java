package org.apache.commons.p422io.file;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Arrays;
import java.util.Objects;
import p431r.AbstractC26038b;

/* JADX INFO: loaded from: classes14.dex */
public class DeletingPathVisitor extends CountingPathVisitor {

    /* JADX INFO: renamed from: h */
    private final String[] f184732h;

    /* JADX INFO: renamed from: i */
    private final boolean f184733i;

    /* JADX INFO: renamed from: j */
    private final LinkOption[] f184734j;

    public DeletingPathVisitor(Counters.PathCounters pathCounters, LinkOption[] linkOptionArr, DeleteOption[] deleteOptionArr, String... strArr) {
        super(pathCounters);
        String[] strArr2 = strArr != null ? (String[]) strArr.clone() : CountingPathVisitor.f184728g;
        Arrays.sort(strArr2);
        this.f184732h = strArr2;
        this.f184733i = StandardDeleteOption.m162410d(deleteOptionArr);
        this.f184734j = linkOptionArr == null ? PathUtils.m162397t() : (LinkOption[]) linkOptionArr.clone();
    }

    /* JADX INFO: renamed from: m */
    private boolean m162367m(Path path) {
        return Arrays.binarySearch(this.f184732h, Objects.toString(path.getFileName(), null)) < 0;
    }

    @Override // org.apache.commons.p422io.file.CountingPathVisitor
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj) || getClass() != obj.getClass()) {
            return false;
        }
        DeletingPathVisitor deletingPathVisitor = (DeletingPathVisitor) obj;
        return this.f184733i == deletingPathVisitor.f184733i && Arrays.equals(this.f184732h, deletingPathVisitor.f184732h);
    }

    @Override // org.apache.commons.p422io.file.CountingPathVisitor
    /* JADX INFO: renamed from: g */
    public FileVisitResult mo162366g(Path path, IOException iOException) throws IOException {
        if (PathUtils.m162390m(path)) {
            Files.deleteIfExists(path);
        }
        return super.mo162366g(path, iOException);
    }

    @Override // org.apache.commons.p422io.file.CountingPathVisitor
    /* JADX INFO: renamed from: h */
    public FileVisitResult mo162348h(Path path, BasicFileAttributes basicFileAttributes) {
        super.mo162348h(path, basicFileAttributes);
        return m162367m(path) ? FileVisitResult.CONTINUE : FileVisitResult.SKIP_SUBTREE;
    }

    @Override // org.apache.commons.p422io.file.CountingPathVisitor
    public int hashCode() {
        return (((super.hashCode() * 31) + Arrays.hashCode(this.f184732h)) * 31) + Objects.hash(Boolean.valueOf(this.f184733i));
    }

    @Override // org.apache.commons.p422io.file.CountingPathVisitor
    /* JADX INFO: renamed from: k */
    public FileVisitResult mo162349k(Path path, BasicFileAttributes basicFileAttributes) throws IOException {
        if (m162367m(path)) {
            if (Files.exists(path, this.f184734j)) {
                if (this.f184733i) {
                    PathUtils.m162375F(path, false, this.f184734j);
                }
                Files.deleteIfExists(path);
            }
            if (Files.isSymbolicLink(path)) {
                try {
                    Files.delete(path);
                } catch (NoSuchFileException unused) {
                }
            }
        }
        mo162346j(path, basicFileAttributes);
        return FileVisitResult.CONTINUE;
    }

    @Override // org.apache.commons.p422io.file.CountingPathVisitor, java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult postVisitDirectory(Path path, IOException iOException) {
        return mo162366g(AbstractC26038b.m165422a(path), iOException);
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
