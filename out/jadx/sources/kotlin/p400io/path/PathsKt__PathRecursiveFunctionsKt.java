package kotlin.p400io.path;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.nio.file.DirectoryStream;
import java.nio.file.FileSystemException;
import java.nio.file.FileSystemLoopException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.SecureDirectoryStream;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p400io.CloseableKt;
import p431r.AbstractC26038b;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0003¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0001*\u00020\u0004H\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u001d\u0010\u000e\u001a\f\u0012\b\u0012\u00060\fj\u0002`\r0\u000b*\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a3\u0010\u0015\u001a\u00020\b*\b\u0012\u0004\u0012\u00020\u00070\u00102\u0006\u0010\u0011\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a)\u0010\u0017\u001a\u00020\b*\b\u0012\u0004\u0012\u00020\u00070\u00102\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a5\u0010\u001e\u001a\u00020\u001d*\b\u0012\u0004\u0012\u00020\u00070\u00102\u0006\u0010\u0019\u001a\u00020\u00072\u0012\u0010\u001c\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001b0\u001a\"\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a)\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b!\u0010\"\u001a\u001f\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b$\u0010%\u001a\u0013\u0010&\u001a\u00020\b*\u00020\u0007H\u0000¢\u0006\u0004\b&\u0010\n\u001a\u001b\u0010'\u001a\u00020\b*\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b'\u0010(¨\u0006)"}, m150671d2 = {"Lkotlin/io/path/CopyActionResult;", "Ljava/nio/file/FileVisitResult;", "o", "(Lkotlin/io/path/CopyActionResult;)Ljava/nio/file/FileVisitResult;", "Lkotlin/io/path/OnErrorResult;", TtmlNode.TAG_P, "(Lkotlin/io/path/OnErrorResult;)Ljava/nio/file/FileVisitResult;", "Ljava/nio/file/Path;", "", "h", "(Ljava/nio/file/Path;)V", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "i", "(Ljava/nio/file/Path;)Ljava/util/List;", "Ljava/nio/file/SecureDirectoryStream;", "name", "parent", "Lkotlin/io/path/ExceptionsCollector;", "collector", CampaignEx.JSON_KEY_AD_K, "(Ljava/nio/file/SecureDirectoryStream;Ljava/nio/file/Path;Ljava/nio/file/Path;Lkotlin/io/path/ExceptionsCollector;)V", "j", "(Ljava/nio/file/SecureDirectoryStream;Ljava/nio/file/Path;Lkotlin/io/path/ExceptionsCollector;)V", "entryName", "", "Ljava/nio/file/LinkOption;", "options", "", C13832nb.f102296q, "(Ljava/nio/file/SecureDirectoryStream;Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z", "entry", "m", "(Ljava/nio/file/Path;Ljava/nio/file/Path;Lkotlin/io/path/ExceptionsCollector;)V", "path", "l", "(Ljava/nio/file/Path;Lkotlin/io/path/ExceptionsCollector;)V", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/nio/file/Path;Ljava/nio/file/Path;)V", "kotlin-stdlib-jdk7"}, m150672k = 5, m150673mv = {1, 9, 0}, m150675xi = 49, m150676xs = "kotlin/io/path/PathsKt")
@SourceDebugExtension
class PathsKt__PathRecursiveFunctionsKt extends PathsKt__PathReadWriteKt {

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f175890a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f175891b;

        static {
            int[] iArr = new int[CopyActionResult.values().length];
            try {
                iArr[CopyActionResult.CONTINUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CopyActionResult.TERMINATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CopyActionResult.SKIP_SUBTREE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f175890a = iArr;
            int[] iArr2 = new int[OnErrorResult.values().length];
            try {
                iArr2[OnErrorResult.TERMINATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[OnErrorResult.SKIP_SUBTREE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f175891b = iArr2;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m151609c(Path path) throws IllegalFileNameException {
        Intrinsics.m151744j(path, "<this>");
        String strM151632q = PathsKt__PathUtilsKt.m151632q(path);
        int iHashCode = strM151632q.hashCode();
        if (iHashCode != 46) {
            if (iHashCode != 1518) {
                if (iHashCode != 45679) {
                    if (iHashCode != 45724) {
                        if (iHashCode != 1472) {
                            if (iHashCode != 1473 || !strM151632q.equals("./")) {
                                return;
                            }
                        } else if (!strM151632q.equals("..")) {
                            return;
                        }
                    } else if (!strM151632q.equals("..\\")) {
                        return;
                    }
                } else if (!strM151632q.equals("../")) {
                    return;
                }
            } else if (!strM151632q.equals(".\\")) {
                return;
            }
        } else if (!strM151632q.equals(".")) {
            return;
        }
        throw new IllegalFileNameException(path);
    }

    /* JADX INFO: renamed from: d */
    private static final void m151610d(Path path, Path path2) throws FileSystemLoopException {
        if (Files.isSymbolicLink(path) || !Files.isSameFile(path, path2)) {
            return;
        }
        AbstractC24864y.m151684a();
        throw AbstractC24862x.m151682a(path.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final FileVisitResult m151611e(ArrayList arrayList, Function3 function3, Path path, Path path2, Path path3, Function3 function4, Path path4, BasicFileAttributes basicFileAttributes) {
        try {
            if (!arrayList.isEmpty()) {
                m151609c(path4);
                m151610d(path4, AbstractC26038b.m165422a(CollectionsKt.m151093G0(arrayList)));
            }
            return m151621o((CopyActionResult) function3.invoke(DefaultCopyActionContext.f175834a, path4, m151612f(path, path2, path3, path4)));
        } catch (Exception e3) {
            return m151613g(function4, path, path2, path3, path4, e3);
        }
    }

    /* JADX INFO: renamed from: f */
    private static final Path m151612f(Path path, Path path2, Path path3, Path path4) throws IllegalFileNameException {
        Path pathResolve = path2.resolve(PathsKt__PathUtilsKt.m151635t(path4, path).toString());
        if (!pathResolve.normalize().startsWith(path3)) {
            throw new IllegalFileNameException(path4, pathResolve, "Copying files to outside the specified target directory is prohibited. The directory being recursively copied might contain an entry with an illegal name.");
        }
        Intrinsics.m151741g(pathResolve);
        return pathResolve;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final FileVisitResult m151613g(Function3 function3, Path path, Path path2, Path path3, Path path4, Exception exc) {
        return m151622p((OnErrorResult) function3.invoke(path4, m151612f(path, path2, path3, path4), exc));
    }

    /* JADX INFO: renamed from: h */
    public static final void m151614h(Path path) throws FileSystemException {
        Intrinsics.m151744j(path, "<this>");
        List listM151615i = m151615i(path);
        if (listM151615i.isEmpty()) {
            return;
        }
        FileSystemException fileSystemExceptionM151648a = AbstractC24828g.m151648a("Failed to delete one or more files. See suppressed exceptions for details.");
        Iterator it = listM151615i.iterator();
        while (it.hasNext()) {
            ExceptionsKt.m150662a(fileSystemExceptionM151648a, (Exception) it.next());
        }
        throw fileSystemExceptionM151648a;
    }

    /* JADX INFO: renamed from: i */
    private static final List m151615i(Path path) {
        DirectoryStream directoryStreamNewDirectoryStream;
        boolean z2 = false;
        boolean z3 = true;
        ExceptionsCollector exceptionsCollector = new ExceptionsCollector(0, 1, null);
        Path parent = path.getParent();
        if (parent != null) {
            try {
                directoryStreamNewDirectoryStream = Files.newDirectoryStream(parent);
            } catch (Throwable unused) {
                directoryStreamNewDirectoryStream = null;
            }
            if (directoryStreamNewDirectoryStream != null) {
                try {
                    DirectoryStream directoryStreamM151673a = AbstractC24853s0.m151673a(directoryStreamNewDirectoryStream);
                    if (AbstractC24855t0.m151675a(directoryStreamM151673a)) {
                        exceptionsCollector.m151572g(parent);
                        SecureDirectoryStream secureDirectoryStreamM151677a = AbstractC24857u0.m151677a(directoryStreamM151673a);
                        Path fileName = path.getFileName();
                        Intrinsics.m151743i(fileName, "getFileName(...)");
                        m151617k(secureDirectoryStreamM151677a, fileName, null, exceptionsCollector);
                    } else {
                        z2 = true;
                    }
                    Unit unit = Unit.f175455a;
                    CloseableKt.m151481a(directoryStreamNewDirectoryStream, null);
                    z3 = z2;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.m151481a(directoryStreamNewDirectoryStream, th);
                        throw th2;
                    }
                }
            }
        }
        if (z3) {
            m151619m(path, null, exceptionsCollector);
        }
        return exceptionsCollector.getCollectedExceptions();
    }

    /* JADX INFO: renamed from: j */
    private static final void m151616j(SecureDirectoryStream secureDirectoryStream, Path path, ExceptionsCollector exceptionsCollector) {
        SecureDirectoryStream secureDirectoryStreamNewDirectoryStream;
        try {
            try {
                secureDirectoryStreamNewDirectoryStream = secureDirectoryStream.newDirectoryStream(path, LinkOption.NOFOLLOW_LINKS);
            } catch (Exception e3) {
                exceptionsCollector.m151566a(e3);
                return;
            }
        } catch (NoSuchFileException unused) {
            secureDirectoryStreamNewDirectoryStream = null;
        }
        if (secureDirectoryStreamNewDirectoryStream != null) {
            try {
                SecureDirectoryStream secureDirectoryStreamM151677a = AbstractC24857u0.m151677a(secureDirectoryStreamNewDirectoryStream);
                Iterator it = secureDirectoryStreamM151677a.iterator();
                while (it.hasNext()) {
                    Path fileName = AbstractC26038b.m165422a(it.next()).getFileName();
                    Intrinsics.m151743i(fileName, "getFileName(...)");
                    m151617k(secureDirectoryStreamM151677a, fileName, exceptionsCollector.getPath(), exceptionsCollector);
                }
                Unit unit = Unit.f175455a;
                CloseableKt.m151481a(secureDirectoryStreamNewDirectoryStream, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.m151481a(secureDirectoryStreamNewDirectoryStream, th);
                    throw th2;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0032 A[Catch: Exception -> 0x0013, NoSuchFileException -> 0x0041, TRY_ENTER, TryCatch #0 {NoSuchFileException -> 0x0041, blocks: (B:11:0x0032, B:12:0x0038), top: B:19:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:12:0x0038 A[Catch: Exception -> 0x0013, NoSuchFileException -> 0x0041, TRY_LEAVE, TryCatch #0 {NoSuchFileException -> 0x0041, blocks: (B:11:0x0032, B:12:0x0038), top: B:19:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:9:0x0025 A[Catch: Exception -> 0x0013, TRY_LEAVE, TryCatch #1 {Exception -> 0x0013, blocks: (B:4:0x0005, B:7:0x0015, B:9:0x0025, B:11:0x0032, B:12:0x0038), top: B:21:0x0005 }] */
    /* JADX INFO: renamed from: k */
    private static final void m151617k(SecureDirectoryStream secureDirectoryStream, Path path, Path path2, ExceptionsCollector exceptionsCollector) {
        int totalExceptions;
        exceptionsCollector.m151567b(path);
        if (path2 != null) {
            try {
                Path path3 = exceptionsCollector.getPath();
                Intrinsics.m151741g(path3);
                m151609c(path3);
                m151610d(path3, path2);
                try {
                    if (m151620n(secureDirectoryStream, path, LinkOption.NOFOLLOW_LINKS)) {
                        totalExceptions = exceptionsCollector.getTotalExceptions();
                        m151616j(secureDirectoryStream, path, exceptionsCollector);
                        if (totalExceptions == exceptionsCollector.getTotalExceptions()) {
                            secureDirectoryStream.deleteDirectory(path);
                            Unit unit = Unit.f175455a;
                        }
                    } else {
                        secureDirectoryStream.deleteFile(path);
                        Unit unit2 = Unit.f175455a;
                    }
                } catch (NoSuchFileException unused) {
                }
            } catch (Exception e3) {
                exceptionsCollector.m151566a(e3);
            }
        } else if (m151620n(secureDirectoryStream, path, LinkOption.NOFOLLOW_LINKS)) {
            totalExceptions = exceptionsCollector.getTotalExceptions();
            m151616j(secureDirectoryStream, path, exceptionsCollector);
            if (totalExceptions == exceptionsCollector.getTotalExceptions()) {
                secureDirectoryStream.deleteDirectory(path);
                Unit unit3 = Unit.f175455a;
            }
        } else {
            secureDirectoryStream.deleteFile(path);
            Unit unit4 = Unit.f175455a;
        }
        exceptionsCollector.m151568c(path);
    }

    /* JADX INFO: renamed from: l */
    private static final void m151618l(Path path, ExceptionsCollector exceptionsCollector) {
        DirectoryStream directoryStreamNewDirectoryStream;
        try {
            try {
                directoryStreamNewDirectoryStream = Files.newDirectoryStream(path);
            } catch (Exception e3) {
                exceptionsCollector.m151566a(e3);
                return;
            }
        } catch (NoSuchFileException unused) {
            directoryStreamNewDirectoryStream = null;
        }
        if (directoryStreamNewDirectoryStream != null) {
            try {
                Iterator it = AbstractC24853s0.m151673a(directoryStreamNewDirectoryStream).iterator();
                while (it.hasNext()) {
                    Path pathM165422a = AbstractC26038b.m165422a(it.next());
                    Intrinsics.m151741g(pathM165422a);
                    m151619m(pathM165422a, path, exceptionsCollector);
                }
                Unit unit = Unit.f175455a;
                CloseableKt.m151481a(directoryStreamNewDirectoryStream, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.m151481a(directoryStreamNewDirectoryStream, th);
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: m */
    private static final void m151619m(Path path, Path path2, ExceptionsCollector exceptionsCollector) {
        if (path2 != null) {
            try {
                m151609c(path);
                m151610d(path, path2);
            } catch (Exception e3) {
                exceptionsCollector.m151566a(e3);
                return;
            }
        }
        if (!Files.isDirectory(path, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1))) {
            Files.deleteIfExists(path);
            return;
        }
        int totalExceptions = exceptionsCollector.getTotalExceptions();
        m151618l(path, exceptionsCollector);
        if (totalExceptions == exceptionsCollector.getTotalExceptions()) {
            Files.deleteIfExists(path);
        }
    }

    /* JADX INFO: renamed from: n */
    private static final boolean m151620n(SecureDirectoryStream secureDirectoryStream, Path path, LinkOption... linkOptionArr) {
        Boolean boolValueOf;
        try {
            boolValueOf = Boolean.valueOf(AbstractC24833i0.m151653a(secureDirectoryStream.getFileAttributeView(path, AbstractC24829g0.m151649a(), (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length))).readAttributes().isDirectory());
        } catch (NoSuchFileException unused) {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: o */
    private static final FileVisitResult m151621o(CopyActionResult copyActionResult) {
        int i3 = WhenMappings.f175890a[copyActionResult.ordinal()];
        if (i3 == 1) {
            return FileVisitResult.CONTINUE;
        }
        if (i3 == 2) {
            return FileVisitResult.TERMINATE;
        }
        if (i3 == 3) {
            return FileVisitResult.SKIP_SUBTREE;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: p */
    private static final FileVisitResult m151622p(OnErrorResult onErrorResult) {
        int i3 = WhenMappings.f175891b[onErrorResult.ordinal()];
        if (i3 == 1) {
            return FileVisitResult.TERMINATE;
        }
        if (i3 == 2) {
            return FileVisitResult.SKIP_SUBTREE;
        }
        throw new NoWhenBranchMatchedException();
    }
}
