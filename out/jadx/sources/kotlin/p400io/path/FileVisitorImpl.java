package kotlin.p400io.path;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p431r.AbstractC26038b;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u000eR(\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011R(\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0011R(\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011R*\u0010\u0016\u001a\u0018\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011¨\u0006\u0017"}, m150671d2 = {"Lkotlin/io/path/FileVisitorImpl;", "Ljava/nio/file/SimpleFileVisitor;", "Ljava/nio/file/Path;", "dir", "Ljava/nio/file/attribute/BasicFileAttributes;", "attrs", "Ljava/nio/file/FileVisitResult;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/nio/file/Path;Ljava/nio/file/attribute/BasicFileAttributes;)Ljava/nio/file/FileVisitResult;", C14170v8.h.f104164b, "c", "Ljava/io/IOException;", "exc", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/nio/file/Path;Ljava/io/IOException;)Ljava/nio/file/FileVisitResult;", "a", "Lkotlin/Function2;", "Lkotlin/jvm/functions/Function2;", "onPreVisitDirectory", "onVisitFile", "onVisitFileFailed", "f", "onPostVisitDirectory", "kotlin-stdlib-jdk7"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
final class FileVisitorImpl extends SimpleFileVisitor<Path> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function2 onPreVisitDirectory;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Function2 onVisitFile;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Function2 onVisitFileFailed;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Function2 onPostVisitDirectory;

    /* JADX INFO: renamed from: a */
    public FileVisitResult m151579a(Path dir, IOException exc) throws IOException {
        FileVisitResult fileVisitResultM151662a;
        Intrinsics.m151744j(dir, "dir");
        Function2 function2 = this.onPostVisitDirectory;
        if (function2 != null && (fileVisitResultM151662a = AbstractC24842n.m151662a(function2.invoke(dir, exc))) != null) {
            return fileVisitResultM151662a;
        }
        FileVisitResult fileVisitResultPostVisitDirectory = super.postVisitDirectory(dir, exc);
        Intrinsics.m151743i(fileVisitResultPostVisitDirectory, "postVisitDirectory(...)");
        return fileVisitResultPostVisitDirectory;
    }

    /* JADX INFO: renamed from: b */
    public FileVisitResult m151580b(Path dir, BasicFileAttributes attrs) throws IOException {
        FileVisitResult fileVisitResultM151662a;
        Intrinsics.m151744j(dir, "dir");
        Intrinsics.m151744j(attrs, "attrs");
        Function2 function2 = this.onPreVisitDirectory;
        if (function2 != null && (fileVisitResultM151662a = AbstractC24842n.m151662a(function2.invoke(dir, attrs))) != null) {
            return fileVisitResultM151662a;
        }
        FileVisitResult fileVisitResultPreVisitDirectory = super.preVisitDirectory(dir, attrs);
        Intrinsics.m151743i(fileVisitResultPreVisitDirectory, "preVisitDirectory(...)");
        return fileVisitResultPreVisitDirectory;
    }

    /* JADX INFO: renamed from: c */
    public FileVisitResult m151581c(Path file, BasicFileAttributes attrs) throws IOException {
        FileVisitResult fileVisitResultM151662a;
        Intrinsics.m151744j(file, "file");
        Intrinsics.m151744j(attrs, "attrs");
        Function2 function2 = this.onVisitFile;
        if (function2 != null && (fileVisitResultM151662a = AbstractC24842n.m151662a(function2.invoke(file, attrs))) != null) {
            return fileVisitResultM151662a;
        }
        FileVisitResult fileVisitResultVisitFile = super.visitFile(file, attrs);
        Intrinsics.m151743i(fileVisitResultVisitFile, "visitFile(...)");
        return fileVisitResultVisitFile;
    }

    /* JADX INFO: renamed from: d */
    public FileVisitResult m151582d(Path file, IOException exc) throws IOException {
        FileVisitResult fileVisitResultM151662a;
        Intrinsics.m151744j(file, "file");
        Intrinsics.m151744j(exc, "exc");
        Function2 function2 = this.onVisitFileFailed;
        if (function2 != null && (fileVisitResultM151662a = AbstractC24842n.m151662a(function2.invoke(file, exc))) != null) {
            return fileVisitResultM151662a;
        }
        FileVisitResult fileVisitResultVisitFileFailed = super.visitFileFailed(file, exc);
        Intrinsics.m151743i(fileVisitResultVisitFileFailed, "visitFileFailed(...)");
        return fileVisitResultVisitFileFailed;
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult postVisitDirectory(Object obj, IOException iOException) {
        return m151579a(AbstractC26038b.m165422a(obj), iOException);
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult preVisitDirectory(Object obj, BasicFileAttributes basicFileAttributes) {
        return m151580b(AbstractC26038b.m165422a(obj), basicFileAttributes);
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult visitFile(Object obj, BasicFileAttributes basicFileAttributes) {
        return m151581c(AbstractC26038b.m165422a(obj), basicFileAttributes);
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult visitFileFailed(Object obj, IOException iOException) {
        return m151582d(AbstractC26038b.m165422a(obj), iOException);
    }
}
