package com.p346my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.my.target.i */
/* JADX INFO: loaded from: classes10.dex */
public class C17836i extends C17995q9 {
    public static final int DEFAULT_HEIGHT = 20;
    private int fixedHeight;

    public C17836i(Context context) {
        this(context, null);
    }

    public C17836i(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C17836i(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.fixedHeight = -1;
        this.fixedHeight = C17881ka.m117156a(20, context);
    }

    @Override // com.p346my.target.C17995q9, android.widget.ImageView, android.view.View
    public void onMeasure(int i3, int i4) {
        if (this.fixedHeight >= 0) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
        } else {
            super.onMeasure(i3, i4);
        }
    }

    public void setFixedHeight(int i3) {
        this.fixedHeight = i3;
    }

    @Override // com.p346my.target.C17995q9, android.widget.ImageView
    public void setImageBitmap(@Nullable Bitmap bitmap) {
        int paddingTop;
        int width;
        int i3 = this.fixedHeight;
        int height = 0;
        if (i3 >= 0) {
            paddingTop = (i3 - getPaddingTop()) - getPaddingBottom();
            if (paddingTop < 0) {
                paddingTop = 0;
            }
        } else {
            paddingTop = -1;
        }
        if (paddingTop >= 0) {
            if (bitmap != null) {
                width = bitmap.getWidth();
                height = bitmap.getHeight();
            } else {
                width = 0;
            }
            setMeasuredDimension(((int) (paddingTop * (height > 0 ? width / height : 0.0f))) + getPaddingLeft() + getPaddingRight(), this.fixedHeight);
        }
        super.setImageBitmap(bitmap);
    }

    @Override // com.p346my.target.C17995q9, android.widget.ImageView
    public void setImageDrawable(@Nullable Drawable drawable) {
        int paddingTop;
        int intrinsicWidth;
        int i3 = this.fixedHeight;
        int intrinsicHeight = 0;
        if (i3 >= 0) {
            paddingTop = (i3 - getPaddingTop()) - getPaddingBottom();
            if (paddingTop < 0) {
                paddingTop = 0;
            }
        } else {
            paddingTop = -1;
        }
        if (paddingTop >= 0) {
            if (drawable != null) {
                intrinsicWidth = drawable.getIntrinsicWidth();
                intrinsicHeight = drawable.getIntrinsicHeight();
            } else {
                intrinsicWidth = 0;
            }
            setMeasuredDimension(((int) (paddingTop * (intrinsicHeight > 0 ? intrinsicWidth / intrinsicHeight : 0.0f))) + getPaddingLeft() + getPaddingRight(), this.fixedHeight);
        }
        super.setImageDrawable(drawable);
    }
}
