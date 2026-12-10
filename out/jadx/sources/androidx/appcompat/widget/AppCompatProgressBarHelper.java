package androidx.appcompat.widget;

import android.R;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.graphics.drawable.shapes.Shape;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import androidx.annotation.RequiresApi;
import androidx.core.graphics.drawable.WrappedDrawable;

/* JADX INFO: loaded from: classes5.dex */
class AppCompatProgressBarHelper {

    /* JADX INFO: renamed from: c */
    private static final int[] f3129c = {R.attr.indeterminateDrawable, R.attr.progressDrawable};

    /* JADX INFO: renamed from: a */
    private final ProgressBar f3130a;

    /* JADX INFO: renamed from: b */
    private Bitmap f3131b;

    /* JADX INFO: loaded from: classes3.dex */
    @RequiresApi
    private static class Api23Impl {
        /* JADX INFO: renamed from: a */
        public static void m1416a(LayerDrawable layerDrawable, LayerDrawable layerDrawable2, int i3) {
            layerDrawable2.setLayerGravity(i3, layerDrawable.getLayerGravity(i3));
            layerDrawable2.setLayerWidth(i3, layerDrawable.getLayerWidth(i3));
            layerDrawable2.setLayerHeight(i3, layerDrawable.getLayerHeight(i3));
            layerDrawable2.setLayerInsetLeft(i3, layerDrawable.getLayerInsetLeft(i3));
            layerDrawable2.setLayerInsetRight(i3, layerDrawable.getLayerInsetRight(i3));
            layerDrawable2.setLayerInsetTop(i3, layerDrawable.getLayerInsetTop(i3));
            layerDrawable2.setLayerInsetBottom(i3, layerDrawable.getLayerInsetBottom(i3));
            layerDrawable2.setLayerInsetStart(i3, layerDrawable.getLayerInsetStart(i3));
            layerDrawable2.setLayerInsetEnd(i3, layerDrawable.getLayerInsetEnd(i3));
        }
    }

    AppCompatProgressBarHelper(ProgressBar progressBar) {
        this.f3130a = progressBar;
    }

    /* JADX INFO: renamed from: a */
    private Shape m1411a() {
        return new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null);
    }

    /* JADX INFO: renamed from: e */
    private Drawable m1412e(Drawable drawable) {
        if (!(drawable instanceof AnimationDrawable)) {
            return drawable;
        }
        AnimationDrawable animationDrawable = (AnimationDrawable) drawable;
        int numberOfFrames = animationDrawable.getNumberOfFrames();
        AnimationDrawable animationDrawable2 = new AnimationDrawable();
        animationDrawable2.setOneShot(animationDrawable.isOneShot());
        for (int i3 = 0; i3 < numberOfFrames; i3++) {
            Drawable drawableM1415d = m1415d(animationDrawable.getFrame(i3), true);
            drawableM1415d.setLevel(10000);
            animationDrawable2.addFrame(drawableM1415d, animationDrawable.getDuration(i3));
        }
        animationDrawable2.setLevel(10000);
        return animationDrawable2;
    }

    /* JADX INFO: renamed from: b */
    Bitmap m1413b() {
        return this.f3131b;
    }

    /* JADX INFO: renamed from: c */
    void mo1414c(AttributeSet attributeSet, int i3) {
        TintTypedArray tintTypedArrayM1830v = TintTypedArray.m1830v(this.f3130a.getContext(), attributeSet, f3129c, i3, 0);
        Drawable drawableM1838h = tintTypedArrayM1830v.m1838h(0);
        if (drawableM1838h != null) {
            this.f3130a.setIndeterminateDrawable(m1412e(drawableM1838h));
        }
        Drawable drawableM1838h2 = tintTypedArrayM1830v.m1838h(1);
        if (drawableM1838h2 != null) {
            this.f3130a.setProgressDrawable(m1415d(drawableM1838h2, false));
        }
        tintTypedArrayM1830v.m1850w();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    Drawable m1415d(Drawable drawable, boolean z2) {
        if (drawable instanceof WrappedDrawable) {
            WrappedDrawable wrappedDrawable = (WrappedDrawable) drawable;
            Drawable drawableMo27259b = wrappedDrawable.mo27259b();
            if (drawableMo27259b != null) {
                wrappedDrawable.mo27258a(m1415d(drawableMo27259b, z2));
            }
        } else {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                Drawable[] drawableArr = new Drawable[numberOfLayers];
                for (int i3 = 0; i3 < numberOfLayers; i3++) {
                    int id = layerDrawable.getId(i3);
                    drawableArr[i3] = m1415d(layerDrawable.getDrawable(i3), id == 16908301 || id == 16908303);
                }
                LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
                for (int i4 = 0; i4 < numberOfLayers; i4++) {
                    layerDrawable2.setId(i4, layerDrawable.getId(i4));
                    if (Build.VERSION.SDK_INT >= 23) {
                        Api23Impl.m1416a(layerDrawable, layerDrawable2, i4);
                    }
                }
                return layerDrawable2;
            }
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                Bitmap bitmap = bitmapDrawable.getBitmap();
                if (this.f3131b == null) {
                    this.f3131b = bitmap;
                }
                ShapeDrawable shapeDrawable = new ShapeDrawable(m1411a());
                shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
                shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
                return z2 ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
            }
        }
        return drawable;
    }
}
