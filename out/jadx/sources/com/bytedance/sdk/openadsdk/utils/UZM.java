package com.bytedance.sdk.openadsdk.utils;

import android.graphics.Bitmap;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.p138wN.InterfaceC6197eT;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class UZM implements com.bytedance.sdk.component.p138wN.rkt<Bitmap> {
    private final WeakReference<ImageView> YFl;

    public UZM(ImageView imageView) {
        this.YFl = new WeakReference<>(imageView);
    }

    @Override // com.bytedance.sdk.component.p138wN.rkt
    public void YFl(int i3, String str, @Nullable Throwable th) {
        ImageView imageView = this.YFl.get();
        if (imageView == null) {
            return;
        }
        imageView.setVisibility(8);
    }

    @Override // com.bytedance.sdk.component.p138wN.rkt
    public void YFl(InterfaceC6197eT<Bitmap> interfaceC6197eT) {
        ImageView imageView = this.YFl.get();
        if (imageView == null) {
            return;
        }
        if (interfaceC6197eT != null) {
            try {
                if (interfaceC6197eT.mo57732Sg() != null) {
                    imageView.setImageBitmap(interfaceC6197eT.mo57732Sg());
                    return;
                }
            } catch (Throwable unused) {
                imageView.setVisibility(8);
                return;
            }
        }
        imageView.setVisibility(8);
    }
}
