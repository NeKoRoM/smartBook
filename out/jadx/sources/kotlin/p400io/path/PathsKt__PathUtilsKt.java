package kotlin.p400io.path;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p400io.CloseableKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\b\u001a\u001b\u0010\u0002\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a#\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\u0006*\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\"\u001e\u0010\r\u001a\u00020\u0004*\u00020\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, m150671d2 = {"Ljava/nio/file/Path;", "base", "t", "(Ljava/nio/file/Path;Ljava/nio/file/Path;)Ljava/nio/file/Path;", "", "glob", "", "r", "(Ljava/nio/file/Path;Ljava/lang/String;)Ljava/util/List;", CampaignEx.JSON_KEY_AD_Q, "(Ljava/nio/file/Path;)Ljava/lang/String;", "getName$annotations", "(Ljava/nio/file/Path;)V", "name", "kotlin-stdlib-jdk7"}, m150672k = 5, m150673mv = {1, 9, 0}, m150675xi = 49, m150676xs = "kotlin/io/path/PathsKt")
@SourceDebugExtension
public class PathsKt__PathUtilsKt extends PathsKt__PathRecursiveFunctionsKt {
    /* JADX INFO: renamed from: q */
    public static final String m151632q(Path path) {
        Intrinsics.m151744j(path, "<this>");
        Path fileName = path.getFileName();
        String string = fileName != null ? fileName.toString() : null;
        return string == null ? "" : string;
    }

    /* JADX INFO: renamed from: r */
    public static final List m151633r(Path path, String glob) throws IOException {
        Intrinsics.m151744j(path, "<this>");
        Intrinsics.m151744j(glob, "glob");
        DirectoryStream directoryStreamNewDirectoryStream = Files.newDirectoryStream(path, glob);
        try {
            DirectoryStream directoryStreamM151673a = AbstractC24853s0.m151673a(directoryStreamNewDirectoryStream);
            Intrinsics.m151741g(directoryStreamM151673a);
            List listO1 = CollectionsKt.m151137o1(directoryStreamM151673a);
            CloseableKt.m151481a(directoryStreamNewDirectoryStream, null);
            return listO1;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.m151481a(directoryStreamNewDirectoryStream, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ List m151634s(Path path, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = "*";
        }
        return m151633r(path, str);
    }

    /* JADX INFO: renamed from: t */
    public static final Path m151635t(Path path, Path base) {
        Intrinsics.m151744j(path, "<this>");
        Intrinsics.m151744j(base, "base");
        try {
            return PathRelativizer.f175864a.m151591a(path, base);
        } catch (IllegalArgumentException e3) {
            throw new IllegalArgumentException(e3.getMessage() + "\nthis path: " + path + "\nbase path: " + base, e3);
        }
    }
}
