package com.mbridge.msdk.video.module.p334a.p335a;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.C16488ae;

/* JADX INFO: renamed from: com.mbridge.msdk.video.module.a.a.j */
/* JADX INFO: loaded from: classes8.dex */
public final class C17376j extends C17371e {

    /* JADX INFO: renamed from: a */
    private int f126634a;

    public C17376j(ImageView imageView, int i3) {
        super(imageView);
        this.f126634a = i3;
    }

    @Override // com.mbridge.msdk.video.module.p334a.p335a.C17371e, com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
    public final void onSuccessLoad(Bitmap bitmap, String str) {
        Bitmap bitmapM112962a;
        if (bitmap == null) {
            return;
        }
        try {
            if (this.f126628b == null || bitmap.isRecycled() || (bitmapM112962a = C16488ae.m112962a(bitmap, 1, this.f126634a)) == null) {
                return;
            }
            this.f126628b.setImageBitmap(bitmapM112962a);
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                th.printStackTrace();
            }
        }
    }
}
