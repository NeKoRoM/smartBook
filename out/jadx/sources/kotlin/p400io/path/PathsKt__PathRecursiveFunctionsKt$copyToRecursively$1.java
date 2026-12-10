package kotlin.p400io.path;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.nio.file.Path;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import p431r.AbstractC26038b;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m150671d2 = {"Ljava/nio/file/Path;", "<anonymous parameter 0>", "<anonymous parameter 1>", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/lang/Exception;)Ljava/lang/Void;"}, m150672k = 3, m150673mv = {1, 9, 0})
final class PathsKt__PathRecursiveFunctionsKt$copyToRecursively$1 extends Lambda implements Function3 {

    /* JADX INFO: renamed from: g */
    public static final PathsKt__PathRecursiveFunctionsKt$copyToRecursively$1 f175892g = new PathsKt__PathRecursiveFunctionsKt$copyToRecursively$1();

    PathsKt__PathRecursiveFunctionsKt$copyToRecursively$1() {
        super(3);
    }

    /* JADX INFO: renamed from: b */
    public final Void m151623b(Path path, Path path2, Exception exception) throws Exception {
        Intrinsics.m151744j(path, "<anonymous parameter 0>");
        Intrinsics.m151744j(path2, "<anonymous parameter 1>");
        Intrinsics.m151744j(exception, "exception");
        throw exception;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m151623b(AbstractC26038b.m165422a(obj), AbstractC26038b.m165422a(obj2), (Exception) obj3);
    }
}
