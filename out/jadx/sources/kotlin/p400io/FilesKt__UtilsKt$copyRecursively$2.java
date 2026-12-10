package kotlin.p400io;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m150671d2 = {"Ljava/io/File;", "f", "Ljava/io/IOException;", "e", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/io/File;Ljava/io/IOException;)V"}, m150672k = 3, m150673mv = {1, 9, 0})
final class FilesKt__UtilsKt$copyRecursively$2 extends Lambda implements Function2<File, IOException, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function2 f175780g;

    /* JADX INFO: renamed from: b */
    public final void m151515b(File f3, IOException e3) throws TerminateException {
        Intrinsics.m151744j(f3, "f");
        Intrinsics.m151744j(e3, "e");
        if (this.f175780g.invoke(f3, e3) == OnErrorAction.TERMINATE) {
            throw new TerminateException(f3);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws TerminateException {
        m151515b((File) obj, (IOException) obj2);
        return Unit.f175455a;
    }
}
