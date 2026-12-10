package androidx.core.graphics;

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes12.dex */
public final class BitmapCompat {

    /* JADX INFO: loaded from: classes10.dex */
    @RequiresApi
    static class Api27Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Bitmap m27064a(Bitmap bitmap) {
            if (bitmap.getConfig() != Bitmap.Config.HARDWARE) {
                return bitmap;
            }
            Bitmap.Config configM27068a = Bitmap.Config.ARGB_8888;
            if (Build.VERSION.SDK_INT >= 31) {
                configM27068a = Api31Impl.m27068a(bitmap);
            }
            return bitmap.copy(configM27068a, true);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static Bitmap m27065b(int i3, int i4, Bitmap bitmap, boolean z2) {
            Bitmap.Config config = bitmap.getConfig();
            ColorSpace colorSpace = bitmap.getColorSpace();
            ColorSpace colorSpace2 = ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
            if (z2 && !bitmap.getColorSpace().equals(colorSpace2)) {
                config = Bitmap.Config.RGBA_F16;
                colorSpace = colorSpace2;
            } else if (bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                config = Bitmap.Config.ARGB_8888;
                if (Build.VERSION.SDK_INT >= 31) {
                    config = Api31Impl.m27068a(bitmap);
                }
            }
            return Bitmap.createBitmap(i3, i4, config, bitmap.hasAlpha(), colorSpace);
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static boolean m27066c(Bitmap bitmap) {
            return bitmap.getConfig() == Bitmap.Config.RGBA_F16 && bitmap.getColorSpace().equals(ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB));
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @RequiresApi
    static class Api29Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m27067a(Paint paint) {
            paint.setBlendMode(BlendMode.SRC);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @RequiresApi
    static class Api31Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Bitmap.Config m27068a(Bitmap bitmap) {
            return bitmap.getHardwareBuffer().getFormat() == 22 ? Bitmap.Config.RGBA_F16 : Bitmap.Config.ARGB_8888;
        }
    }
}
