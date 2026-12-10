package com.p346my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.my.target.v1 */
/* JADX INFO: loaded from: classes11.dex */
public class C18069v1 extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public final ImageView f129319a;

    public C18069v1(Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.f129319a = imageView;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        addView(imageView, layoutParams);
    }

    public void setImageBitmap(@Nullable Bitmap bitmap) {
        this.f129319a.setImageBitmap(bitmap);
    }
}
