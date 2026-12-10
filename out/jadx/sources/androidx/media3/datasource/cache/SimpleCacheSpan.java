package androidx.media3.datasource.cache;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
final class SimpleCacheSpan extends CacheSpan {

    /* JADX INFO: renamed from: i */
    private static final Pattern f40307i = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);

    /* JADX INFO: renamed from: j */
    private static final Pattern f40308j = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);

    /* JADX INFO: renamed from: k */
    private static final Pattern f40309k = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);

    private SimpleCacheSpan(String str, long j3, long j4, long j5, File file) {
        super(str, j3, j4, j5, file);
    }

    /* JADX INFO: renamed from: e */
    public static SimpleCacheSpan m33339e(File file, long j3, long j4, CachedContentIndex cachedContentIndex) {
        File file2;
        String strM33279i;
        String name = file.getName();
        if (name.endsWith(".v3.exo")) {
            file2 = file;
        } else {
            File fileM33344k = m33344k(file, cachedContentIndex);
            if (fileM33344k == null) {
                return null;
            }
            file2 = fileM33344k;
            name = fileM33344k.getName();
        }
        Matcher matcher = f40309k.matcher(name);
        if (!matcher.matches() || (strM33279i = cachedContentIndex.m33279i(Integer.parseInt((String) Assertions.m32644e(matcher.group(1))))) == null) {
            return null;
        }
        long length = j3 == -1 ? file2.length() : j3;
        if (length == 0) {
            return null;
        }
        return new SimpleCacheSpan(strM33279i, Long.parseLong((String) Assertions.m32644e(matcher.group(2))), length, j4 == C16907C.TIME_UNSET ? Long.parseLong((String) Assertions.m32644e(matcher.group(3))) : j4, file2);
    }

    /* JADX INFO: renamed from: g */
    public static SimpleCacheSpan m33340g(File file, long j3, CachedContentIndex cachedContentIndex) {
        return m33339e(file, j3, C16907C.TIME_UNSET, cachedContentIndex);
    }

    /* JADX INFO: renamed from: h */
    public static SimpleCacheSpan m33341h(String str, long j3, long j4) {
        return new SimpleCacheSpan(str, j3, j4, C16907C.TIME_UNSET, null);
    }

    /* JADX INFO: renamed from: i */
    public static SimpleCacheSpan m33342i(String str, long j3) {
        return new SimpleCacheSpan(str, j3, -1L, C16907C.TIME_UNSET, null);
    }

    /* JADX INFO: renamed from: j */
    public static File m33343j(File file, int i3, long j3, long j4) {
        return new File(file, i3 + "." + j3 + "." + j4 + ".v3.exo");
    }

    /* JADX INFO: renamed from: k */
    private static File m33344k(File file, CachedContentIndex cachedContentIndex) {
        String strM33013m1;
        String name = file.getName();
        Matcher matcher = f40308j.matcher(name);
        if (matcher.matches()) {
            strM33013m1 = Util.m33013m1((String) Assertions.m32644e(matcher.group(1)));
        } else {
            matcher = f40307i.matcher(name);
            strM33013m1 = matcher.matches() ? (String) Assertions.m32644e(matcher.group(1)) : null;
        }
        if (strM33013m1 == null) {
            return null;
        }
        File fileM33343j = m33343j((File) Assertions.m32648i(file.getParentFile()), cachedContentIndex.m33275e(strM33013m1), Long.parseLong((String) Assertions.m32644e(matcher.group(2))), Long.parseLong((String) Assertions.m32644e(matcher.group(3))));
        if (file.renameTo(fileM33343j)) {
            return fileM33343j;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public SimpleCacheSpan m33345d(File file, long j3) {
        Assertions.m32646g(this.f40246f);
        return new SimpleCacheSpan(this.f40243b, this.f40244c, this.f40245d, j3, file);
    }
}
