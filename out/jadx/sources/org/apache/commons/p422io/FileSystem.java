package org.apache.commons.p422io;

import com.google.android.gms.drive.MetadataChangeSet;
import java.util.Locale;
import java.util.Objects;
import okio.Segment;

/* JADX INFO: loaded from: classes5.dex */
public enum FileSystem {
    GENERIC(4096, false, false, Integer.MAX_VALUE, Integer.MAX_VALUE, new int[]{0}, new String[0], false, false, '/'),
    LINUX(Segment.SIZE, true, true, 255, 4096, new int[]{0, 47}, new String[0], false, false, '/'),
    MAC_OSX(4096, true, true, 255, 1024, new int[]{0, 47, 58}, new String[0], false, false, '/'),
    WINDOWS(4096, false, true, 255, 32000, new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 34, 42, 47, 58, 60, 62, 63, 92, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES}, new String[]{"AUX", "COM1", "COM2", "COM3", "COM4", "COM5", "COM6", "COM7", "COM8", "COM9", "CON", "CONIN$", "CONOUT$", "LPT1", "LPT2", "LPT3", "LPT4", "LPT5", "LPT6", "LPT7", "LPT8", "LPT9", "NUL", "PRN"}, true, true, '\\');


    /* JADX INFO: renamed from: r */
    private static final boolean f184588r = m162197e("Linux");

    /* JADX INFO: renamed from: s */
    private static final boolean f184589s = m162197e("Mac");

    /* JADX INFO: renamed from: t */
    private static final boolean f184590t = m162197e("Windows");

    /* JADX INFO: renamed from: u */
    private static final FileSystem f184591u = m162195b();

    /* JADX INFO: renamed from: b */
    private final int f184593b;

    /* JADX INFO: renamed from: c */
    private final boolean f184594c;

    /* JADX INFO: renamed from: d */
    private final boolean f184595d;

    /* JADX INFO: renamed from: f */
    private final int[] f184596f;

    /* JADX INFO: renamed from: g */
    private final int f184597g;

    /* JADX INFO: renamed from: h */
    private final int f184598h;

    /* JADX INFO: renamed from: i */
    private final String[] f184599i;

    /* JADX INFO: renamed from: j */
    private final boolean f184600j;

    /* JADX INFO: renamed from: k */
    private final boolean f184601k;

    /* JADX INFO: renamed from: l */
    private final char f184602l;

    /* JADX INFO: renamed from: m */
    private final char f184603m;

    FileSystem(int i3, boolean z2, boolean z3, int i4, int i5, int[] iArr, String[] strArr, boolean z4, boolean z5, char c3) {
        this.f184593b = i3;
        this.f184597g = i4;
        this.f184598h = i5;
        Objects.requireNonNull(iArr, "illegalFileNameChars");
        this.f184596f = iArr;
        Objects.requireNonNull(strArr, "reservedFileNames");
        this.f184599i = strArr;
        this.f184600j = z4;
        this.f184595d = z2;
        this.f184594c = z3;
        this.f184601k = z5;
        this.f184602l = c3;
        this.f184603m = FilenameUtils.m162223a(c3);
    }

    /* JADX INFO: renamed from: b */
    private static FileSystem m162195b() {
        if (f184588r) {
            return LINUX;
        }
        if (f184589s) {
            return MAC_OSX;
        }
        return f184590t ? WINDOWS : GENERIC;
    }

    /* JADX INFO: renamed from: d */
    public static FileSystem m162196d() {
        return f184591u;
    }

    /* JADX INFO: renamed from: e */
    private static boolean m162197e(String str) {
        return m162199j(m162198g("os.name"), str);
    }

    /* JADX INFO: renamed from: g */
    private static String m162198g(String str) {
        try {
            return System.getProperty(str);
        } catch (SecurityException unused) {
            System.err.println("Caught a SecurityException reading the system property '" + str + "'; the SystemUtils property value will default to null.");
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    private static boolean m162199j(String str, String str2) {
        if (str == null) {
            return false;
        }
        Locale locale = Locale.ROOT;
        return str.toUpperCase(locale).startsWith(str2.toUpperCase(locale));
    }

    /* JADX INFO: renamed from: c */
    public int m162200c() {
        return this.f184593b;
    }

    /* JADX INFO: renamed from: i */
    public boolean m162201i() {
        return this.f184595d;
    }
}
