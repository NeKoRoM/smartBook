package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
final class SimpleCacheSpan extends CacheSpan {

    /* JADX INFO: renamed from: i */
    private static final Pattern f80344i = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);

    /* JADX INFO: renamed from: j */
    private static final Pattern f80345j = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);

    /* JADX INFO: renamed from: k */
    private static final Pattern f80346k = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);

    private SimpleCacheSpan(String str, long j3, long j4, long j5, File file) {
        super(str, j3, j4, j5, file);
    }

    /* JADX INFO: renamed from: e */
    public static SimpleCacheSpan m73550e(File file, long j3, long j4, CachedContentIndex cachedContentIndex) {
        File file2;
        String strM73490i;
        String name = file.getName();
        if (name.endsWith(".v3.exo")) {
            file2 = file;
        } else {
            File fileM73555k = m73555k(file, cachedContentIndex);
            if (fileM73555k == null) {
                return null;
            }
            file2 = fileM73555k;
            name = fileM73555k.getName();
        }
        Matcher matcher = f80346k.matcher(name);
        if (!matcher.matches() || (strM73490i = cachedContentIndex.m73490i(Integer.parseInt((String) Assertions.m73586e(matcher.group(1))))) == null) {
            return null;
        }
        long length = j3 == -1 ? file2.length() : j3;
        if (length == 0) {
            return null;
        }
        return new SimpleCacheSpan(strM73490i, Long.parseLong((String) Assertions.m73586e(matcher.group(2))), length, j4 == C16907C.TIME_UNSET ? Long.parseLong((String) Assertions.m73586e(matcher.group(3))) : j4, file2);
    }

    /* JADX INFO: renamed from: g */
    public static SimpleCacheSpan m73551g(File file, long j3, CachedContentIndex cachedContentIndex) {
        return m73550e(file, j3, C16907C.TIME_UNSET, cachedContentIndex);
    }

    /* JADX INFO: renamed from: h */
    public static SimpleCacheSpan m73552h(String str, long j3, long j4) {
        return new SimpleCacheSpan(str, j3, j4, C16907C.TIME_UNSET, null);
    }

    /* JADX INFO: renamed from: i */
    public static SimpleCacheSpan m73553i(String str, long j3) {
        return new SimpleCacheSpan(str, j3, -1L, C16907C.TIME_UNSET, null);
    }

    /* JADX INFO: renamed from: j */
    public static File m73554j(File file, int i3, long j3, long j4) {
        return new File(file, i3 + "." + j3 + "." + j4 + ".v3.exo");
    }

    /* JADX INFO: renamed from: k */
    private static File m73555k(File file, CachedContentIndex cachedContentIndex) {
        String strM74029g1;
        String name = file.getName();
        Matcher matcher = f80345j.matcher(name);
        if (matcher.matches()) {
            strM74029g1 = Util.m74029g1((String) Assertions.m73586e(matcher.group(1)));
        } else {
            matcher = f80344i.matcher(name);
            strM74029g1 = matcher.matches() ? (String) Assertions.m73586e(matcher.group(1)) : null;
        }
        if (strM74029g1 == null) {
            return null;
        }
        File fileM73554j = m73554j((File) Assertions.m73590i(file.getParentFile()), cachedContentIndex.m73486e(strM74029g1), Long.parseLong((String) Assertions.m73586e(matcher.group(2))), Long.parseLong((String) Assertions.m73586e(matcher.group(3))));
        if (file.renameTo(fileM73554j)) {
            return fileM73554j;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public SimpleCacheSpan m73556d(File file, long j3) {
        Assertions.m73588g(this.f80283f);
        return new SimpleCacheSpan(this.f80280b, this.f80281c, this.f80282d, j3, file);
    }
}
