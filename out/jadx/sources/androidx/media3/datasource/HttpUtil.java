package androidx.media3.datasource;

import android.text.TextUtils;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import com.json.C14170v8;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
@UnstableApi
public final class HttpUtil {

    /* JADX INFO: renamed from: a */
    private static final Pattern f40151a = Pattern.compile("bytes (\\d+)-(\\d+)/(?:\\d+|\\*)");

    /* JADX INFO: renamed from: b */
    private static final Pattern f40152b = Pattern.compile("bytes (?:(?:\\d+-\\d+)|\\*)/(\\d+)");

    /* JADX INFO: renamed from: a */
    public static String m33178a(long j3, long j4) {
        if (j3 == 0 && j4 == -1) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("bytes=");
        sb.append(j3);
        sb.append("-");
        if (j4 != -1) {
            sb.append((j3 + j4) - 1);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    public static long m33179b(String str, String str2) {
        long j3;
        if (TextUtils.isEmpty(str)) {
            j3 = -1;
        } else {
            try {
                j3 = Long.parseLong(str);
            } catch (NumberFormatException unused) {
                Log.m32761c("HttpUtil", "Unexpected Content-Length [" + str + C14170v8.i.f104248e);
                j3 = -1;
            }
        }
        if (TextUtils.isEmpty(str2)) {
            return j3;
        }
        Matcher matcher = f40151a.matcher(str2);
        if (!matcher.matches()) {
            return j3;
        }
        try {
            long j4 = (Long.parseLong((String) Assertions.m32644e(matcher.group(2))) - Long.parseLong((String) Assertions.m32644e(matcher.group(1)))) + 1;
            if (j3 < 0) {
                return j4;
            }
            if (j3 == j4) {
                return j3;
            }
            Log.m32767i("HttpUtil", "Inconsistent headers [" + str + "] [" + str2 + C14170v8.i.f104248e);
            return Math.max(j3, j4);
        } catch (NumberFormatException unused2) {
            Log.m32761c("HttpUtil", "Unexpected Content-Range [" + str2 + C14170v8.i.f104248e);
            return j3;
        }
    }

    /* JADX INFO: renamed from: c */
    public static long m33180c(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        Matcher matcher = f40152b.matcher(str);
        if (matcher.matches()) {
            return Long.parseLong((String) Assertions.m32644e(matcher.group(1)));
        }
        return -1L;
    }
}
