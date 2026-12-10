package org.apache.commons.p422io.file;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.AccessDeniedException;
import java.nio.file.CopyOption;
import java.nio.file.DirectoryStream;
import java.nio.file.FileVisitOption;
import java.nio.file.FileVisitor;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.DosFileAttributeView;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.FileTime;
import java.nio.file.attribute.PosixFileAttributes;
import java.nio.file.attribute.PosixFilePermission;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Stream;
import kotlin.p400io.path.AbstractC24866z;
import org.apache.commons.p422io.FileUtils;
import p431r.AbstractC26038b;

/* JADX INFO: loaded from: classes.dex */
public final class PathUtils {

    /* JADX INFO: renamed from: a */
    private static final OpenOption[] f184737a = {StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING};

    /* JADX INFO: renamed from: b */
    private static final OpenOption[] f184738b = {StandardOpenOption.CREATE, StandardOpenOption.APPEND};

    /* JADX INFO: renamed from: c */
    public static final CopyOption[] f184739c = new CopyOption[0];

    /* JADX INFO: renamed from: d */
    public static final DeleteOption[] f184740d = new DeleteOption[0];

    /* JADX INFO: renamed from: e */
    public static final FileAttribute[] f184741e = new FileAttribute[0];

    /* JADX INFO: renamed from: f */
    public static final FileVisitOption[] f184742f = new FileVisitOption[0];

    /* JADX INFO: renamed from: g */
    public static final LinkOption[] f184743g = new LinkOption[0];

    /* JADX INFO: renamed from: h */
    public static final LinkOption[] f184744h = {LinkOption.NOFOLLOW_LINKS};

    /* JADX INFO: renamed from: i */
    static final LinkOption f184745i = null;

    /* JADX INFO: renamed from: j */
    public static final OpenOption[] f184746j = new OpenOption[0];

    /* JADX INFO: renamed from: k */
    public static final Path[] f184747k = new Path[0];

    /* JADX INFO: loaded from: classes7.dex */
    private static final class RelativeSortedPaths {
    }

    /* JADX INFO: renamed from: A */
    public static PosixFileAttributes m162370A(Path path, LinkOption... linkOptionArr) {
        return AbstractC25469g.m162417a(m162400w(path, AbstractC25468f.m162416a(), linkOptionArr));
    }

    /* JADX INFO: renamed from: B */
    private static boolean m162371B(Path path, boolean z2, LinkOption... linkOptionArr) throws IOException {
        DosFileAttributeView dosFileAttributeViewM162386i = m162386i(path, linkOptionArr);
        if (dosFileAttributeViewM162386i == null) {
            return false;
        }
        dosFileAttributeViewM162386i.setReadOnly(z2);
        return true;
    }

    /* JADX INFO: renamed from: C */
    private static boolean m162372C(Path path, boolean z2, LinkOption... linkOptionArr) {
        return m162373D(path, z2, Arrays.asList(PosixFilePermission.OWNER_WRITE, PosixFilePermission.OWNER_EXECUTE), linkOptionArr);
    }

    /* JADX INFO: renamed from: D */
    private static boolean m162373D(Path path, boolean z2, List list, LinkOption... linkOptionArr) throws IOException {
        if (path == null) {
            return false;
        }
        Set posixFilePermissions = Files.getPosixFilePermissions(path, linkOptionArr);
        if (z2) {
            posixFilePermissions.addAll(list);
        } else {
            posixFilePermissions.removeAll(list);
        }
        Files.setPosixFilePermissions(path, posixFilePermissions);
        return true;
    }

    /* JADX INFO: renamed from: E */
    private static void m162374E(Path path, boolean z2, LinkOption... linkOptionArr) throws IOException {
        Set posixFilePermissions = Files.getPosixFilePermissions(path, linkOptionArr);
        List listAsList = Arrays.asList(PosixFilePermission.OWNER_READ);
        List listAsList2 = Arrays.asList(PosixFilePermission.OWNER_WRITE);
        if (z2) {
            posixFilePermissions.addAll(listAsList);
            posixFilePermissions.removeAll(listAsList2);
        } else {
            posixFilePermissions.addAll(listAsList);
            posixFilePermissions.addAll(listAsList2);
        }
        Files.setPosixFilePermissions(path, posixFilePermissions);
    }

    /* JADX INFO: renamed from: F */
    public static Path m162375F(Path path, boolean z2, LinkOption... linkOptionArr) throws IOException {
        try {
            if (m162371B(path, z2, linkOptionArr)) {
                return path;
            }
        } catch (IOException unused) {
        }
        Path pathM162388k = m162388k(path);
        if (!m162393p(pathM162388k, linkOptionArr)) {
            throw new IOException(String.format("DOS or POSIX file operations not available for '%s' %s", path, Arrays.toString(linkOptionArr)));
        }
        if (z2) {
            m162374E(path, z2, linkOptionArr);
            m162372C(pathM162388k, false, linkOptionArr);
        } else {
            m162372C(pathM162388k, true, linkOptionArr);
        }
        return path;
    }

    /* JADX INFO: renamed from: G */
    public static long m162376G(Path path) {
        return m162380c(path).mo162356b().mo162360c().longValue();
    }

    /* JADX INFO: renamed from: H */
    public static FileVisitor m162377H(FileVisitor fileVisitor, Path path) throws IOException {
        Files.walkFileTree(path, fileVisitor);
        return fileVisitor;
    }

    /* JADX INFO: renamed from: b */
    private static int m162379b(Path path, FileTime fileTime, LinkOption... linkOptionArr) {
        return m162387j(path, linkOptionArr).compareTo(fileTime);
    }

    /* JADX INFO: renamed from: c */
    public static Counters.PathCounters m162380c(Path path) {
        return ((CountingPathVisitor) m162377H(CountingPathVisitor.m162364l(), path)).m162365f();
    }

    /* JADX INFO: renamed from: d */
    public static Path m162381d(Path path, LinkOption linkOption, FileAttribute... fileAttributeArr) {
        Path pathM162388k = m162388k(path);
        if (linkOption != LinkOption.NOFOLLOW_LINKS) {
            pathM162388k = m162403z(pathM162388k);
        }
        if (pathM162388k == null) {
            return null;
        }
        return linkOption == null ? Files.exists(pathM162388k, new LinkOption[0]) : Files.exists(pathM162388k, linkOption) ? pathM162388k : Files.createDirectories(pathM162388k, fileAttributeArr);
    }

    /* JADX INFO: renamed from: e */
    public static Counters.PathCounters m162382e(Path path, LinkOption[] linkOptionArr, DeleteOption... deleteOptionArr) {
        return Files.isDirectory(path, linkOptionArr) ? m162383f(path, linkOptionArr, deleteOptionArr) : m162384g(path, linkOptionArr, deleteOptionArr);
    }

    /* JADX INFO: renamed from: f */
    public static Counters.PathCounters m162383f(Path path, LinkOption[] linkOptionArr, DeleteOption... deleteOptionArr) {
        return ((DeletingPathVisitor) m162377H(new DeletingPathVisitor(Counters.m162353b(), linkOptionArr, deleteOptionArr, new String[0]), path)).m162365f();
    }

    /* JADX INFO: renamed from: g */
    public static Counters.PathCounters m162384g(Path path, LinkOption[] linkOptionArr, DeleteOption... deleteOptionArr) throws IOException {
        if (Files.isDirectory(path, linkOptionArr)) {
            AbstractC25480r.m162428a();
            throw AbstractC25479q.m162427a(path.toString());
        }
        Counters.PathCounters pathCountersM162353b = Counters.m162353b();
        long size = 0;
        long size2 = (!m162385h(path, linkOptionArr) || Files.isSymbolicLink(path)) ? 0L : Files.size(path);
        try {
            if (Files.deleteIfExists(path)) {
                pathCountersM162353b.mo162355a().mo162359b();
                pathCountersM162353b.mo162356b().mo162358a(size2);
                return pathCountersM162353b;
            }
        } catch (AccessDeniedException unused) {
        }
        Path pathM162388k = m162388k(path);
        PosixFileAttributes posixFileAttributesM162370A = null;
        try {
            if (m162399v(deleteOptionArr)) {
                posixFileAttributesM162370A = m162370A(pathM162388k, linkOptionArr);
                m162375F(path, false, linkOptionArr);
            }
            if (m162385h(path, linkOptionArr) && !Files.isSymbolicLink(path)) {
                size = Files.size(path);
            }
            if (Files.deleteIfExists(path)) {
                pathCountersM162353b.mo162355a().mo162359b();
                pathCountersM162353b.mo162356b().mo162358a(size);
            }
            return pathCountersM162353b;
        } finally {
            if (posixFileAttributesM162370A != null) {
                Files.setPosixFilePermissions(pathM162388k, posixFileAttributesM162370A.permissions());
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private static boolean m162385h(Path path, LinkOption... linkOptionArr) {
        Objects.requireNonNull(path, "path");
        return linkOptionArr != null ? Files.exists(path, linkOptionArr) : Files.exists(path, new LinkOption[0]);
    }

    /* JADX INFO: renamed from: i */
    public static DosFileAttributeView m162386i(Path path, LinkOption... linkOptionArr) {
        return AbstractC25478p.m162426a(Files.getFileAttributeView(path, AbstractC25475m.m162423a(), linkOptionArr));
    }

    /* JADX INFO: renamed from: j */
    private static FileTime m162387j(Path path, LinkOption... linkOptionArr) {
        Objects.requireNonNull(path, "path");
        return Files.getLastModifiedTime(AbstractC26038b.m165422a(path), linkOptionArr);
    }

    /* JADX INFO: renamed from: k */
    private static Path m162388k(Path path) {
        if (path == null) {
            return null;
        }
        return path.getParent();
    }

    /* JADX INFO: renamed from: l */
    public static Path m162389l() {
        return Paths.get(FileUtils.m162209h(), new String[0]);
    }

    /* JADX INFO: renamed from: m */
    public static boolean m162390m(Path path) throws IOException {
        DirectoryStream directoryStreamNewDirectoryStream = Files.newDirectoryStream(path);
        try {
            boolean z2 = !directoryStreamNewDirectoryStream.iterator().hasNext();
            if (directoryStreamNewDirectoryStream != null) {
                directoryStreamNewDirectoryStream.close();
            }
            return z2;
        } catch (Throwable th) {
            if (directoryStreamNewDirectoryStream != null) {
                try {
                    directoryStreamNewDirectoryStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: n */
    public static boolean m162391n(Path path, FileTime fileTime, LinkOption... linkOptionArr) {
        return !m162398u(path, new LinkOption[0]) && m162379b(path, fileTime, linkOptionArr) > 0;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m162392o(Path path, Instant instant, LinkOption... linkOptionArr) {
        return m162391n(path, FileTime.from(instant), linkOptionArr);
    }

    /* JADX INFO: renamed from: p */
    public static boolean m162393p(Path path, LinkOption... linkOptionArr) {
        return m162385h(path, linkOptionArr) && m162370A(path, linkOptionArr) != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static /* synthetic */ boolean m162394q(DeleteOption deleteOption) {
        return deleteOption == StandardDeleteOption.OVERRIDE_READ_ONLY;
    }

    /* JADX INFO: renamed from: r */
    public static OutputStream m162395r(Path path, boolean z2) {
        return m162396s(path, f184743g, z2 ? f184738b : f184737a);
    }

    /* JADX INFO: renamed from: s */
    static OutputStream m162396s(Path path, LinkOption[] linkOptionArr, OpenOption... openOptionArr) {
        if (!m162385h(path, linkOptionArr)) {
            m162381d(path, (linkOptionArr == null || linkOptionArr.length <= 0) ? f184745i : linkOptionArr[0], new FileAttribute[0]);
        }
        if (openOptionArr == null) {
            openOptionArr = f184746j;
        }
        ArrayList arrayList = new ArrayList(Arrays.asList(openOptionArr));
        if (linkOptionArr == null) {
            linkOptionArr = f184743g;
        }
        arrayList.addAll(Arrays.asList(linkOptionArr));
        return Files.newOutputStream(path, (OpenOption[]) arrayList.toArray(f184746j));
    }

    /* JADX INFO: renamed from: t */
    public static LinkOption[] m162397t() {
        return (LinkOption[]) f184744h.clone();
    }

    /* JADX INFO: renamed from: u */
    private static boolean m162398u(Path path, LinkOption... linkOptionArr) {
        Objects.requireNonNull(path, "path");
        return Files.notExists(AbstractC26038b.m165422a(path), linkOptionArr);
    }

    /* JADX INFO: renamed from: v */
    private static boolean m162399v(DeleteOption... deleteOptionArr) {
        if (deleteOptionArr == null) {
            return false;
        }
        return Stream.of((Object[]) deleteOptionArr).anyMatch(new Predicate() { // from class: org.apache.commons.io.file.y
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return PathUtils.m162394q((DeleteOption) obj);
            }
        });
    }

    /* JADX INFO: renamed from: w */
    public static BasicFileAttributes m162400w(Path path, Class cls, LinkOption... linkOptionArr) {
        if (path == null) {
            return null;
        }
        try {
            return Files.readAttributes(path, cls, linkOptionArr);
        } catch (IOException | UnsupportedOperationException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: x */
    public static BasicFileAttributes m162401x(Path path) {
        return Files.readAttributes(path, AbstractC24866z.m151686a(), new LinkOption[0]);
    }

    /* JADX INFO: renamed from: y */
    public static BasicFileAttributes m162402y(Path path, LinkOption... linkOptionArr) {
        return m162400w(path, AbstractC24866z.m151686a(), linkOptionArr);
    }

    /* JADX INFO: renamed from: z */
    private static Path m162403z(Path path) {
        if (path != null) {
            return Files.isSymbolicLink(path) ? Files.readSymbolicLink(path) : path;
        }
        return null;
    }
}
