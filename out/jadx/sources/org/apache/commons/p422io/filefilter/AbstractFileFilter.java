package org.apache.commons.p422io.filefilter;

import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.File;
import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.List;
import java.util.Objects;
import kotlin.p400io.path.AbstractC24842n;
import org.apache.commons.p422io.file.PathVisitor;
import org.apache.commons.p422io.function.IOSupplier;
import p431r.AbstractC26038b;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractFileFilter implements IOFileFilter, PathVisitor {

    /* JADX INFO: renamed from: b */
    private final FileVisitResult f184757b;

    /* JADX INFO: renamed from: c */
    private final FileVisitResult f184758c;

    public AbstractFileFilter() {
        this(FileVisitResult.CONTINUE, FileVisitResult.TERMINATE);
    }

    protected AbstractFileFilter(FileVisitResult fileVisitResult, FileVisitResult fileVisitResult2) {
        this.f184757b = fileVisitResult;
        this.f184758c = fileVisitResult2;
    }

    /* JADX INFO: renamed from: j */
    static FileVisitResult m162436j(boolean z2) {
        return z2 ? FileVisitResult.CONTINUE : FileVisitResult.TERMINATE;
    }

    @Override // org.apache.commons.p422io.filefilter.IOFileFilter, org.apache.commons.p422io.file.PathFilter
    /* JADX INFO: renamed from: a */
    public /* synthetic */ FileVisitResult mo162369a(Path path, BasicFileAttributes basicFileAttributes) {
        return AbstractC25511q.m162509a(this, path, basicFileAttributes);
    }

    @Override // org.apache.commons.p422io.filefilter.IOFileFilter, java.io.FileFilter
    public boolean accept(File file) {
        Objects.requireNonNull(file, C14170v8.h.f104164b);
        return accept(file.getParentFile(), file.getName());
    }

    @Override // org.apache.commons.p422io.filefilter.IOFileFilter, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        Objects.requireNonNull(str, "name");
        return accept(new File(file, str));
    }

    @Override // org.apache.commons.p422io.filefilter.IOFileFilter
    /* JADX INFO: renamed from: b */
    public /* synthetic */ IOFileFilter mo162437b(IOFileFilter iOFileFilter) {
        return AbstractC25511q.m162510b(this, iOFileFilter);
    }

    /* JADX INFO: renamed from: c */
    void m162438c(List list, StringBuilder sb) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (i3 > 0) {
                sb.append(StringUtils.COMMA);
            }
            sb.append(list.get(i3));
        }
    }

    /* JADX INFO: renamed from: d */
    void m162439d(Object[] objArr, StringBuilder sb) {
        for (int i3 = 0; i3 < objArr.length; i3++) {
            if (i3 > 0) {
                sb.append(StringUtils.COMMA);
            }
            sb.append(objArr[i3]);
        }
    }

    /* JADX INFO: renamed from: e */
    FileVisitResult m162440e(IOSupplier iOSupplier) {
        try {
            return AbstractC24842n.m151662a(iOSupplier.get());
        } catch (IOException e3) {
            return m162441f(e3);
        }
    }

    /* JADX INFO: renamed from: f */
    protected FileVisitResult m162441f(Throwable th) {
        return FileVisitResult.TERMINATE;
    }

    /* JADX INFO: renamed from: g */
    public FileVisitResult m162442g(Path path, IOException iOException) {
        return FileVisitResult.CONTINUE;
    }

    /* JADX INFO: renamed from: i */
    public FileVisitResult m162443i(Path path, BasicFileAttributes basicFileAttributes) {
        return mo162369a(path, basicFileAttributes);
    }

    /* JADX INFO: renamed from: k */
    FileVisitResult m162444k(boolean z2) {
        return z2 ? this.f184757b : this.f184758c;
    }

    /* JADX INFO: renamed from: m */
    public FileVisitResult mo162445m(Path path, BasicFileAttributes basicFileAttributes) {
        return mo162369a(path, basicFileAttributes);
    }

    @Override // java.nio.file.PathMatcher
    public /* synthetic */ boolean matches(Path path) {
        return AbstractC25511q.m162511c(this, path);
    }

    /* JADX INFO: renamed from: n */
    public FileVisitResult m162446n(Path path, IOException iOException) {
        return FileVisitResult.CONTINUE;
    }

    @Override // org.apache.commons.p422io.filefilter.IOFileFilter
    public /* synthetic */ IOFileFilter negate() {
        return AbstractC25511q.m162512d(this);
    }

    @Override // java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult postVisitDirectory(Path path, IOException iOException) {
        return m162442g(AbstractC26038b.m165422a(path), iOException);
    }

    @Override // java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult preVisitDirectory(Path path, BasicFileAttributes basicFileAttributes) {
        return m162443i(AbstractC26038b.m165422a(path), basicFileAttributes);
    }

    public String toString() {
        return getClass().getSimpleName();
    }

    @Override // java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult visitFile(Path path, BasicFileAttributes basicFileAttributes) {
        return mo162445m(AbstractC26038b.m165422a(path), basicFileAttributes);
    }

    @Override // java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult visitFileFailed(Path path, IOException iOException) {
        return m162446n(AbstractC26038b.m165422a(path), iOException);
    }
}
