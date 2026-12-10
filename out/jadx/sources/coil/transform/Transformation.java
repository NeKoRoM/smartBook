package coil.transform;

import android.graphics.Bitmap;
import coil.p512size.Size;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H¦@¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, m150671d2 = {"Lcoil/transform/Transformation;", "", "Landroid/graphics/Bitmap;", "input", "Lcoil/size/Size;", "size", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/graphics/Bitmap;Lcoil/size/Size;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "()Ljava/lang/String;", "cacheKey", "coil-base_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public interface Transformation {
    /* JADX INFO: renamed from: a */
    String mo43308a();

    /* JADX INFO: renamed from: b */
    Object mo43309b(Bitmap bitmap, Size size, Continuation continuation);
}
