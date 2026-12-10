package com.p346my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.my.target.u1 */
/* JADX INFO: loaded from: classes11.dex */
public class C18053u1 extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public final ImageView f129254a;

    public C18053u1(Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.f129254a = imageView;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        addView(imageView, layoutParams);
    }

    public void setImageBitmap(@Nullable Bitmap bitmap) {
        this.f129254a.setImageBitmap(bitmap);
    }
}
