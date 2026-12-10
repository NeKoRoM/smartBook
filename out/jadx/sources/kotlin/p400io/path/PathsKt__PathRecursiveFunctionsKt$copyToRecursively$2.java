package kotlin.p400io.path;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.nio.file.CopyOption;
import java.nio.file.FileSystemException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SpreadBuilder;
import p431r.AbstractC26038b;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m150671d2 = {"Lkotlin/io/path/CopyActionContext;", "Ljava/nio/file/Path;", "src", "dst", "Lkotlin/io/path/CopyActionResult;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/io/path/CopyActionContext;Ljava/nio/file/Path;Ljava/nio/file/Path;)Lkotlin/io/path/CopyActionResult;"}, m150672k = 3, m150673mv = {1, 9, 0})
final class PathsKt__PathRecursiveFunctionsKt$copyToRecursively$2 extends Lambda implements Function3<CopyActionContext, Path, Path, CopyActionResult> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ boolean f175893g;

    /* JADX INFO: renamed from: b */
    public final CopyActionResult m151624b(CopyActionContext copyToRecursively, Path src, Path dst) throws FileSystemException {
        Intrinsics.m151744j(copyToRecursively, "$this$copyToRecursively");
        Intrinsics.m151744j(src, "src");
        Intrinsics.m151744j(dst, "dst");
        LinkOption[] linkOptionArrM151583a = LinkFollowing.f175851a.m151583a(this.f175893g);
        boolean zIsDirectory = Files.isDirectory(dst, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1));
        LinkOption[] linkOptionArr = (LinkOption[]) Arrays.copyOf(linkOptionArrM151583a, linkOptionArrM151583a.length);
        if (!Files.isDirectory(src, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length)) || !zIsDirectory) {
            if (zIsDirectory) {
                PathsKt__PathRecursiveFunctionsKt.m151614h(dst);
            }
            SpreadBuilder spreadBuilder = new SpreadBuilder(2);
            spreadBuilder.m151794b(linkOptionArrM151583a);
            spreadBuilder.m151793a(StandardCopyOption.REPLACE_EXISTING);
            CopyOption[] copyOptionArr = (CopyOption[]) spreadBuilder.m151796d(new CopyOption[spreadBuilder.m151795c()]);
            Intrinsics.m151743i(Files.copy(src, dst, (CopyOption[]) Arrays.copyOf(copyOptionArr, copyOptionArr.length)), "copy(...)");
        }
        return CopyActionResult.CONTINUE;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m151624b((CopyActionContext) obj, AbstractC26038b.m165422a(obj2), AbstractC26038b.m165422a(obj3));
    }
}
