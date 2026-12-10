package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.ImageView;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes3.dex */
public class ImageViewCompat {

    /* JADX INFO: loaded from: classes14.dex */
    @RequiresApi
    static class Api21Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static ColorStateList m28684a(ImageView imageView) {
            return imageView.getImageTintList();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static PorterDuff.Mode m28685b(ImageView imageView) {
            return imageView.getImageTintMode();
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static void m28686c(ImageView imageView, ColorStateList colorStateList) {
            imageView.setImageTintList(colorStateList);
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static void m28687d(ImageView imageView, PorterDuff.Mode mode) {
            imageView.setImageTintMode(mode);
        }
    }

    /* JADX INFO: renamed from: a */
    public static ColorStateList m28680a(ImageView imageView) {
        return Api21Impl.m28684a(imageView);
    }

    /* JADX INFO: renamed from: b */
    public static PorterDuff.Mode m28681b(ImageView imageView) {
        return Api21Impl.m28685b(imageView);
    }

    /* JADX INFO: renamed from: c */
    public static void m28682c(ImageView imageView, ColorStateList colorStateList) {
        Drawable drawable;
        int i3 = Build.VERSION.SDK_INT;
        Api21Impl.m28686c(imageView, colorStateList);
        if (i3 != 21 || (drawable = imageView.getDrawable()) == null || Api21Impl.m28684a(imageView) == null) {
            return;
        }
        if (drawable.isStateful()) {
            drawable.setState(imageView.getDrawableState());
        }
        imageView.setImageDrawable(drawable);
    }

    /* JADX INFO: renamed from: d */
    public static void m28683d(ImageView imageView, PorterDuff.Mode mode) {
        Drawable drawable;
        int i3 = Build.VERSION.SDK_INT;
        Api21Impl.m28687d(imageView, mode);
        if (i3 != 21 || (drawable = imageView.getDrawable()) == null || Api21Impl.m28684a(imageView) == null) {
            return;
        }
        if (drawable.isStateful()) {
            drawable.setState(imageView.getDrawableState());
        }
        imageView.setImageDrawable(drawable);
    }
}
