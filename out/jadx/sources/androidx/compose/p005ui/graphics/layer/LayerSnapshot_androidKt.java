package androidx.compose.p005ui.graphics.layer;

import android.graphics.Bitmap;
import android.media.Image;
import androidx.compose.p005ui.graphics.ColorKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Landroid/media/Image;", "Landroid/graphics/Bitmap;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/media/Image;)Landroid/graphics/Bitmap;", "ui-graphics_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class LayerSnapshot_androidKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final Bitmap m18670b(Image image) {
        Image.Plane[] planes = image.getPlanes();
        Intrinsics.m151741g(planes);
        Image.Plane plane = planes[0];
        int width = image.getWidth() * image.getHeight();
        int[] iArr = new int[width];
        plane.getBuffer().asIntBuffer().get(iArr);
        for (int i3 = 0; i3 < width; i3++) {
            int i4 = iArr[i3];
            iArr[i3] = ColorKt.m17856j(ColorKt.m17849c(i4 & 255, (i4 >> 8) & 255, (i4 >> 16) & 255, (i4 >> 24) & 255));
        }
        return Bitmap.createBitmap(iArr, image.getWidth(), image.getHeight(), Bitmap.Config.ARGB_8888);
    }
}
