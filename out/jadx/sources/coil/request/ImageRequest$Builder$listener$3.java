package coil.request;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m150671d2 = {"Lcoil/request/ImageRequest;", "<anonymous parameter 0>", "Lcoil/request/ErrorResult;", "<anonymous parameter 1>", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcoil/request/ImageRequest;Lcoil/request/ErrorResult;)V"}, m150672k = 3, m150673mv = {1, 9, 0})
@SourceDebugExtension
public final class ImageRequest$Builder$listener$3 extends Lambda implements Function2<ImageRequest, ErrorResult, Unit> {

    /* JADX INFO: renamed from: g */
    public static final ImageRequest$Builder$listener$3 f50363g = new ImageRequest$Builder$listener$3();

    public ImageRequest$Builder$listener$3() {
        super(2);
    }

    /* JADX INFO: renamed from: b */
    public final void m43225b(ImageRequest imageRequest, ErrorResult errorResult) {
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        m43225b((ImageRequest) obj, (ErrorResult) obj2);
        return Unit.f175455a;
    }
}
