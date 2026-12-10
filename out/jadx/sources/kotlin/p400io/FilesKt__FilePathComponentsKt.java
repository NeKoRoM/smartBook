package kotlin.p400io;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\"\u0015\u0010\b\u001a\u00020\u0005*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m150671d2 = {"", "", "a", "(Ljava/lang/String;)I", "Ljava/io/File;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/io/File;)Z", "isRooted", "kotlin-stdlib"}, m150672k = 5, m150673mv = {1, 9, 0}, m150675xi = 49, m150676xs = "kotlin/io/FilesKt")
@SourceDebugExtension
class FilesKt__FilePathComponentsKt {
    /* JADX INFO: renamed from: a */
    private static final int m151495a(String str) {
        int iJ0;
        char c3 = File.separatorChar;
        int iJ1 = StringsKt.m158033j0(str, c3, 0, false, 4, null);
        if (iJ1 == 0) {
            if (str.length() <= 1 || str.charAt(1) != c3 || (iJ0 = StringsKt.m158033j0(str, c3, 2, false, 4, null)) < 0) {
                return 1;
            }
            int iJ2 = StringsKt.m158033j0(str, c3, iJ0 + 1, false, 4, null);
            return iJ2 >= 0 ? iJ2 + 1 : str.length();
        }
        if (iJ1 > 0 && str.charAt(iJ1 - 1) == ':') {
            return iJ1 + 1;
        }
        if (iJ1 == -1 && StringsKt.m158015a0(str, ':', false, 2, null)) {
            return str.length();
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m151496b(File file) {
        Intrinsics.m151744j(file, "<this>");
        String path = file.getPath();
        Intrinsics.m151743i(path, "getPath(...)");
        return m151495a(path) > 0;
    }
}
