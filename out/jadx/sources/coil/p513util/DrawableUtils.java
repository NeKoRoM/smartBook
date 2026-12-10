package coil.p513util;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import coil.decode.DecodeUtils;
import coil.p512size.Scale;
import coil.p512size.Size;
import coil.p512size.Sizes;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J7\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m150671d2 = {"Lcoil/util/DrawableUtils;", "", "<init>", "()V", "Landroid/graphics/Bitmap;", "bitmap", "Landroid/graphics/Bitmap$Config;", "config", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap$Config;)Z", "allowInexactSize", "Lcoil/size/Size;", "size", "Lcoil/size/Scale;", "scale", "c", "(ZLandroid/graphics/Bitmap;Lcoil/size/Size;Lcoil/size/Scale;)Z", "Landroid/graphics/drawable/Drawable;", "drawable", "a", "(Landroid/graphics/drawable/Drawable;Landroid/graphics/Bitmap$Config;Lcoil/size/Size;Lcoil/size/Scale;Z)Landroid/graphics/Bitmap;", "coil-base_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DrawableUtils {

    /* JADX INFO: renamed from: a */
    public static final DrawableUtils f50489a = new DrawableUtils();

    private DrawableUtils() {
    }

    /* JADX INFO: renamed from: b */
    private final boolean m43370b(Bitmap bitmap, Bitmap.Config config) {
        return bitmap.getConfig() == Bitmaps.m43317e(config);
    }

    /* JADX INFO: renamed from: c */
    private final boolean m43371c(boolean allowInexactSize, Bitmap bitmap, Size size, Scale scale) {
        if (allowInexactSize) {
            return true;
        }
        return DecodeUtils.m42879c(bitmap.getWidth(), bitmap.getHeight(), Sizes.m43282a(size) ? bitmap.getWidth() : Utils.m43340B(size.m43290d(), scale), Sizes.m43282a(size) ? bitmap.getHeight() : Utils.m43340B(size.m43289c(), scale), scale) == 1.0d;
    }

    /* JADX INFO: renamed from: a */
    public final Bitmap m43372a(Drawable drawable, Bitmap.Config config, Size size, Scale scale, boolean allowInexactSize) {
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            if (m43370b(bitmap, config) && m43371c(allowInexactSize, bitmap, size, scale)) {
                return bitmap;
            }
        }
        Drawable drawableMutate = drawable.mutate();
        int iM43357q = Utils.m43357q(drawableMutate);
        if (iM43357q <= 0) {
            iM43357q = 512;
        }
        int iM43350j = Utils.m43350j(drawableMutate);
        int i3 = iM43350j > 0 ? iM43350j : 512;
        double dM42879c = DecodeUtils.m42879c(iM43357q, i3, Sizes.m43282a(size) ? iM43357q : Utils.m43340B(size.m43290d(), scale), Sizes.m43282a(size) ? i3 : Utils.m43340B(size.m43289c(), scale), scale);
        int iC = MathKt.m151830c(((double) iM43357q) * dM42879c);
        int iC2 = MathKt.m151830c(dM42879c * ((double) i3));
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iC, iC2, Bitmaps.m43317e(config));
        Rect bounds = drawableMutate.getBounds();
        int i4 = bounds.left;
        int i5 = bounds.top;
        int i6 = bounds.right;
        int i7 = bounds.bottom;
        drawableMutate.setBounds(0, 0, iC, iC2);
        drawableMutate.draw(new Canvas(bitmapCreateBitmap));
        drawableMutate.setBounds(i4, i5, i6, i7);
        return bitmapCreateBitmap;
    }
}
