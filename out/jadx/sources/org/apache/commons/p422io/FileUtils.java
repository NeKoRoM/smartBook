package org.apache.commons.p422io;

import com.json.C14170v8;
import java.io.File;
import java.io.FileFilter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileTime;
import java.time.Instant;
import java.util.Objects;
import java.util.function.Consumer;
import org.apache.commons.p422io.file.Counters;
import org.apache.commons.p422io.file.PathUtils;
import org.apache.commons.p422io.file.StandardDeleteOption;
import org.apache.commons.p422io.function.AbstractC25560t;
import org.apache.commons.p422io.function.IOConsumer;
import org.apache.commons.p422io.function.IOFunction;
import org.apache.commons.p422io.function.IOSupplier;
import org.apache.commons.p422io.function.Uncheck;
import p431r.AbstractC26038b;

/* JADX INFO: loaded from: classes.dex */
public class FileUtils {

    /* JADX INFO: renamed from: a */
    public static final BigInteger f184607a;

    /* JADX INFO: renamed from: b */
    public static final BigInteger f184608b;

    /* JADX INFO: renamed from: c */
    public static final BigInteger f184609c;

    /* JADX INFO: renamed from: d */
    public static final BigInteger f184610d;

    /* JADX INFO: renamed from: e */
    public static final BigInteger f184611e;

    /* JADX INFO: renamed from: f */
    public static final BigInteger f184612f;

    /* JADX INFO: renamed from: g */
    public static final BigInteger f184613g;

    /* JADX INFO: renamed from: h */
    public static final BigInteger f184614h;

    /* JADX INFO: renamed from: i */
    public static final File[] f184615i;

    static {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(1024L);
        f184607a = bigIntegerValueOf;
        BigInteger bigIntegerMultiply = bigIntegerValueOf.multiply(bigIntegerValueOf);
        f184608b = bigIntegerMultiply;
        BigInteger bigIntegerMultiply2 = bigIntegerValueOf.multiply(bigIntegerMultiply);
        f184609c = bigIntegerMultiply2;
        BigInteger bigIntegerMultiply3 = bigIntegerValueOf.multiply(bigIntegerMultiply2);
        f184610d = bigIntegerMultiply3;
        BigInteger bigIntegerMultiply4 = bigIntegerValueOf.multiply(bigIntegerMultiply3);
        f184611e = bigIntegerMultiply4;
        f184612f = bigIntegerValueOf.multiply(bigIntegerMultiply4);
        BigInteger bigIntegerMultiply5 = BigInteger.valueOf(1024L).multiply(BigInteger.valueOf(1152921504606846976L));
        f184613g = bigIntegerMultiply5;
        f184614h = bigIntegerValueOf.multiply(bigIntegerMultiply5);
        f184615i = new File[0];
    }

    /* JADX INFO: renamed from: c */
    public static void m162204c(File file) {
        AbstractC25560t.m162604e(new IOConsumer() { // from class: org.apache.commons.io.g
            @Override // org.apache.commons.p422io.function.IOConsumer
            /* JADX INFO: renamed from: a */
            public /* synthetic */ Consumer mo162527a() {
                return AbstractC25560t.m162600a(this);
            }

            @Override // org.apache.commons.p422io.function.IOConsumer
            public final void accept(Object obj) {
                FileUtils.m162207f((File) obj);
            }
        }, m162216o(file, null));
    }

    /* JADX INFO: renamed from: d */
    public static File m162205d(File file) {
        Objects.requireNonNull(file, C14170v8.h.f104164b);
        Files.delete(file.toPath());
        return file;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m162206e(File file) {
        if (file == null) {
            return false;
        }
        try {
            if (file.isDirectory()) {
                m162204c(file);
            }
        } catch (Exception unused) {
        }
        try {
            return file.delete();
        } catch (Exception unused2) {
            return false;
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m162207f(File file) {
        Objects.requireNonNull(file, C14170v8.h.f104164b);
        try {
            Counters.PathCounters pathCountersM162382e = PathUtils.m162382e(file.toPath(), PathUtils.f184743g, StandardDeleteOption.OVERRIDE_READ_ONLY);
            if (pathCountersM162382e.mo162355a().get() >= 1 || pathCountersM162382e.mo162357c().get() >= 1) {
                return;
            }
            throw new FileNotFoundException("File does not exist: " + file);
        } catch (IOException e3) {
            throw new IOException("Cannot delete file: " + file, e3);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m162208g(File file) throws IOException {
        m162217p(file);
    }

    /* JADX INFO: renamed from: h */
    public static String m162209h() {
        return System.getProperty("java.io.tmpdir");
    }

    /* JADX INFO: renamed from: i */
    public static boolean m162210i(final File file, final Instant instant) {
        Objects.requireNonNull(instant, "instant");
        return ((Boolean) Uncheck.m162554e(new IOSupplier() { // from class: org.apache.commons.io.f
            @Override // org.apache.commons.p422io.function.IOSupplier
            public final Object get() {
                return FileUtils.m162211j(file, instant);
            }
        })).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static /* synthetic */ Boolean m162211j(File file, Instant instant) {
        return Boolean.valueOf(PathUtils.m162392o(file.toPath(), instant, new LinkOption[0]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static /* synthetic */ Long m162212k(File file) {
        return Long.valueOf(PathUtils.m162376G(file.toPath()));
    }

    /* JADX INFO: renamed from: l */
    public static long m162213l(File file) {
        return m162214m(file).toMillis();
    }

    /* JADX INFO: renamed from: m */
    public static FileTime m162214m(File file) {
        Path path = file.toPath();
        Objects.requireNonNull(path, C14170v8.h.f104164b);
        return Files.getLastModifiedTime(AbstractC26038b.m165422a(path), new LinkOption[0]);
    }

    /* JADX INFO: renamed from: n */
    public static long m162215n(File file) {
        return ((Long) Uncheck.m162552c(new IOFunction() { // from class: org.apache.commons.io.e
            @Override // org.apache.commons.p422io.function.IOFunction
            public final Object apply(Object obj) {
                return Long.valueOf(FileUtils.m162213l((File) obj));
            }
        }, file)).longValue();
    }

    /* JADX INFO: renamed from: o */
    private static File[] m162216o(File file, FileFilter fileFilter) throws IOException {
        m162220s(file, "directory");
        File[] fileArrListFiles = fileFilter == null ? file.listFiles() : file.listFiles(fileFilter);
        if (fileArrListFiles != null) {
            return fileArrListFiles;
        }
        throw new IOException("Unknown I/O error listing contents of directory: " + file);
    }

    /* JADX INFO: renamed from: p */
    private static File m162217p(File file) throws IOException {
        if (file == null || file.mkdirs() || file.isDirectory()) {
            return file;
        }
        throw new IOException("Cannot create directory '" + file + "'.");
    }

    /* JADX INFO: renamed from: q */
    public static OutputStream m162218q(File file, boolean z2) {
        Objects.requireNonNull(file, C14170v8.h.f104164b);
        return PathUtils.m162395r(file.toPath(), z2);
    }

    /* JADX INFO: renamed from: r */
    private static File m162219r(File file, String str) {
        Objects.requireNonNull(file, str);
        if (file.isDirectory()) {
            return file;
        }
        throw new IllegalArgumentException("Parameter '" + str + "' is not a directory: '" + file + "'");
    }

    /* JADX INFO: renamed from: s */
    private static File m162220s(File file, String str) {
        m162221t(file, str);
        m162219r(file, str);
        return file;
    }

    /* JADX INFO: renamed from: t */
    private static File m162221t(File file, String str) {
        Objects.requireNonNull(file, str);
        if (file.exists()) {
            return file;
        }
        throw new IllegalArgumentException("File system element for parameter '" + str + "' does not exist: '" + file + "'");
    }

    /* JADX INFO: renamed from: u */
    public static long m162222u(final File file) {
        m162220s(file, "directory");
        return ((Long) Uncheck.m162554e(new IOSupplier() { // from class: org.apache.commons.io.d
            @Override // org.apache.commons.p422io.function.IOSupplier
            public final Object get() {
                return FileUtils.m162212k(file);
            }
        })).longValue();
    }
}
