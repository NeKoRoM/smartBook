package com.p346my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.p346my.target.common.models.ImageData;

/* JADX INFO: renamed from: com.my.target.q9 */
/* JADX INFO: loaded from: classes2.dex */
public class C17995q9 extends ImageView {

    @Nullable
    private Bitmap bitmap;

    @Nullable
    private Drawable drawable;
    private int maxHeight;
    private int maxWidth;
    private int placeholderHeight;
    private int placeholderWidth;

    public C17995q9(Context context) {
        super(context);
        m117691a();
    }

    public C17995q9(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        m117691a();
    }

    /* JADX INFO: renamed from: a */
    public final void m117691a() {
        setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        setAdjustViewBounds(true);
    }

    public boolean hasImage() {
        return (this.bitmap == null && this.drawable == null) ? false : true;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i3, int i4) {
        int intrinsicWidth;
        int size = View.MeasureSpec.getSize(i3);
        int size2 = View.MeasureSpec.getSize(i4);
        int mode = View.MeasureSpec.getMode(i3);
        int mode2 = View.MeasureSpec.getMode(i4);
        int intrinsicHeight = this.placeholderHeight;
        if (intrinsicHeight == 0 || (intrinsicWidth = this.placeholderWidth) == 0) {
            Bitmap bitmap = this.bitmap;
            if (bitmap != null) {
                intrinsicWidth = bitmap.getWidth();
                intrinsicHeight = this.bitmap.getHeight();
            } else {
                Drawable drawable = this.drawable;
                if (drawable == null) {
                    setMeasuredDimension(0, 0);
                    return;
                } else {
                    intrinsicWidth = drawable.getIntrinsicWidth();
                    intrinsicHeight = this.drawable.getIntrinsicHeight();
                }
            }
        }
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            super.onMeasure(i3, i4);
            return;
        }
        float f3 = intrinsicWidth;
        float f4 = intrinsicHeight;
        float f5 = f3 / f4;
        int i5 = this.maxHeight;
        if (i5 > 0) {
            size2 = Math.min(i5, size2);
        }
        int i6 = this.maxWidth;
        if (i6 > 0) {
            size = Math.min(i6, size);
        }
        if (mode == 1073741824 && mode2 == 1073741824) {
            setMeasuredDimension(size, size2);
            return;
        }
        if (mode != 0 || mode2 != 0) {
            if (mode == 0) {
                intrinsicWidth = (int) (size2 * f5);
            } else {
                if (mode2 == 0) {
                    intrinsicHeight = (int) (size / f5);
                } else {
                    float f6 = size;
                    float f7 = f6 / f3;
                    float f8 = size2;
                    if (Math.min(f7, f8 / f4) != f7 || f5 <= 0.0f) {
                        intrinsicWidth = (int) (f8 * f5);
                    } else {
                        intrinsicHeight = (int) (f6 / f5);
                    }
                }
                intrinsicWidth = size;
            }
            intrinsicHeight = size2;
        }
        setMeasuredDimension(intrinsicWidth, intrinsicHeight);
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(@Nullable Bitmap bitmap) {
        this.bitmap = bitmap;
        super.setImageBitmap(bitmap);
    }

    public void setImageBitmap(@Nullable Bitmap bitmap, boolean z2) {
        if (!z2) {
            setImageBitmap(bitmap);
            return;
        }
        setAlpha(0.0f);
        setImageBitmap(bitmap);
        animate().alpha(1.0f).setDuration(300L);
    }

    public void setImageData(@Nullable ImageData imageData) {
        Bitmap bitmap;
        if (imageData == null) {
            this.placeholderHeight = 0;
            this.placeholderWidth = 0;
            bitmap = null;
        } else {
            this.placeholderHeight = imageData.getHeight();
            this.placeholderWidth = imageData.getWidth();
            bitmap = imageData.getBitmap();
        }
        setImageBitmap(bitmap);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(@Nullable Drawable drawable) {
        this.drawable = drawable;
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    public void setMaxHeight(int i3) {
        this.maxHeight = i3;
    }

    @Override // android.widget.ImageView
    public void setMaxWidth(int i3) {
        this.maxWidth = i3;
    }

    public void setPlaceholderDimensions(int i3, int i4) {
        this.placeholderWidth = i3;
        this.placeholderHeight = i4;
    }
}
