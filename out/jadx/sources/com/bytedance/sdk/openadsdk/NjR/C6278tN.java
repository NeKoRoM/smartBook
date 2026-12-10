package com.bytedance.sdk.openadsdk.NjR;

import android.graphics.Bitmap;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.p138wN.InterfaceC6197eT;
import com.bytedance.sdk.component.p138wN.rkt;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.pDU;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.NjR.tN */
/* JADX INFO: loaded from: classes5.dex */
public class C6278tN implements rkt<Bitmap> {

    /* JADX INFO: renamed from: Sg */
    private final String f65241Sg = "ImageLoaderToViewWrapper";
    private final WeakReference<ImageView> YFl;

    private C6278tN(ImageView imageView) {
        this.YFl = new WeakReference<>(imageView);
    }

    public static rkt YFl(Wwa wwa, String str, ImageView imageView) {
        return new C6277Sg(wwa, str, new C6278tN(imageView));
    }

    @Override // com.bytedance.sdk.component.p138wN.rkt
    public void YFl(int i3, String str, @Nullable Throwable th) {
    }

    @Override // com.bytedance.sdk.component.p138wN.rkt
    public void YFl(InterfaceC6197eT<Bitmap> interfaceC6197eT) {
        final ImageView imageView = this.YFl.get();
        if (imageView == null || !(interfaceC6197eT.mo57732Sg() instanceof Bitmap)) {
            return;
        }
        final Bitmap bitmapMo57732Sg = interfaceC6197eT.mo57732Sg();
        if (C6979mn.m60185wN()) {
            imageView.setImageBitmap(bitmapMo57732Sg);
        } else {
            pDU.m59523tN().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.NjR.tN.1
                @Override // java.lang.Runnable
                public void run() {
                    imageView.setImageBitmap(bitmapMo57732Sg);
                }
            });
        }
    }
}
