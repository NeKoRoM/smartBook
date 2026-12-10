package androidx.transition;

import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.ImageView;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes7.dex */
class ImageViewUtils {

    /* JADX INFO: renamed from: a */
    private static boolean f47745a = true;

    /* JADX INFO: loaded from: classes11.dex */
    @RequiresApi
    static class Api29Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m40945a(ImageView imageView, Matrix matrix) {
            imageView.animateTransform(matrix);
        }
    }

    /* JADX INFO: renamed from: a */
    static void m40943a(ImageView imageView, Matrix matrix) {
        if (Build.VERSION.SDK_INT >= 29) {
            Api29Impl.m40945a(imageView, matrix);
            return;
        }
        if (matrix != null) {
            m40944b(imageView, matrix);
            return;
        }
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            drawable.setBounds(0, 0, (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight(), (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom());
            imageView.invalidate();
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m40944b(ImageView imageView, Matrix matrix) {
        if (f47745a) {
            try {
                Api29Impl.m40945a(imageView, matrix);
            } catch (NoSuchMethodError unused) {
                f47745a = false;
            }
        }
    }
}
