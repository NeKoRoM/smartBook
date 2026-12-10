package com.mbridge.msdk.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.same.p256c.C16404b;
import com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c;
import com.mbridge.msdk.foundation.tools.C16489af;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"AppCompatCustomView"})
public class MBImageView extends ImageView {

    /* JADX INFO: renamed from: a */
    private Bitmap f127264a;

    /* JADX INFO: renamed from: b */
    private String f127265b;

    public MBImageView(Context context) {
        super(context);
        this.f127264a = null;
    }

    public MBImageView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f127264a = null;
    }

    public MBImageView(Context context, @Nullable AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f127264a = null;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        Bitmap bitmap = this.f127264a;
        if (bitmap == null || !bitmap.isRecycled()) {
            super.onDraw(canvas);
            return;
        }
        C16489af.m112967b("mb-widget-imageview", "onDraw bitmap recycled");
        if (getContext() != null) {
            C16404b.m112516a(getContext()).m112518a(this.f127265b, new InterfaceC16405c() { // from class: com.mbridge.msdk.widget.MBImageView.1
                @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
                public final void onFailedLoad(String str, String str2) {
                    C16489af.m112967b("mb-widget-imageview", str2 + " load failed:" + str);
                }

                @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
                public final void onSuccessLoad(Bitmap bitmap2, String str) {
                    MBImageView.this.setImageBitmap(bitmap2);
                }
            });
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.f127264a = bitmap;
        if (bitmap == null || !bitmap.isRecycled()) {
            super.setImageBitmap(bitmap);
            return;
        }
        this.f127264a = null;
        super.setImageBitmap(null);
        C16489af.m112967b("mb-widget-imageview", "setImageBitmap recycled");
    }

    public void setImageUrl(String str) {
        this.f127265b = str;
    }
}
