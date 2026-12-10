package kotlin.p400io.path;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.nio.file.Path;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import p431r.AbstractC26038b;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m150671d2 = {"Lkotlin/io/path/CopyActionContext;", "Ljava/nio/file/Path;", "src", "dst", "Lkotlin/io/path/CopyActionResult;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/io/path/CopyActionContext;Ljava/nio/file/Path;Ljava/nio/file/Path;)Lkotlin/io/path/CopyActionResult;"}, m150672k = 3, m150673mv = {1, 9, 0})
final class PathsKt__PathRecursiveFunctionsKt$copyToRecursively$4 extends Lambda implements Function3<CopyActionContext, Path, Path, CopyActionResult> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ boolean f175895g;

    /* JADX INFO: renamed from: b */
    public final CopyActionResult m151626b(CopyActionContext copyActionContext, Path src, Path dst) {
        Intrinsics.m151744j(copyActionContext, "$this$null");
        Intrinsics.m151744j(src, "src");
        Intrinsics.m151744j(dst, "dst");
        return copyActionContext.mo151561a(src, dst, this.f175895g);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m151626b((CopyActionContext) obj, AbstractC26038b.m165422a(obj2), AbstractC26038b.m165422a(obj3));
    }
}
