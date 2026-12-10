package com.bytedance.sdk.openadsdk.core.p168eT;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ImageDecoder;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.bytedance.adsdk.ugeno.NjR.AlY.AbstractC5848a;
import com.bytedance.adsdk.ugeno.NjR.AlY.AbstractC5849b;
import com.bytedance.sdk.component.adexpress.AlY.C5978vc;
import com.bytedance.sdk.component.p138wN.InterfaceC6197eT;
import com.bytedance.sdk.component.p138wN.InterfaceC6199nc;
import com.bytedance.sdk.component.p138wN.rkt;
import com.bytedance.sdk.component.qsH.qsH;
import com.bytedance.sdk.component.utils.C6135vc;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.NjR.AlY;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.widget.C6845wN;
import com.bytedance.sdk.openadsdk.multipro.C6863Sg;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.bytedance.sdk.openadsdk.utils.pDU;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class YFl implements com.bytedance.adsdk.ugeno.YFl {

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.eT.YFl$Sg */
    /* JADX INFO: loaded from: classes3.dex */
    private static class C6695Sg implements rkt {
        private WeakReference<C6845wN> YFl;

        public C6695Sg(C6845wN c6845wN) {
            this.YFl = new WeakReference<>(c6845wN);
        }

        @Override // com.bytedance.sdk.component.p138wN.rkt
        public void YFl(int i3, String str, Throwable th) {
        }

        @Override // com.bytedance.sdk.component.p138wN.rkt
        public void YFl(InterfaceC6197eT interfaceC6197eT) {
            try {
                C6845wN c6845wN = this.YFl.get();
                if (c6845wN == null) {
                    return;
                }
                Object objMo57732Sg = interfaceC6197eT.mo57732Sg();
                if (!(objMo57732Sg instanceof byte[])) {
                    if (objMo57732Sg instanceof Bitmap) {
                        c6845wN.setImageBitmap((Bitmap) objMo57732Sg);
                    }
                } else {
                    if (!interfaceC6197eT.mo57735wN()) {
                        c6845wN.setImageDrawable(pDU.YFl((byte[]) objMo57732Sg, 0));
                        return;
                    }
                    c6845wN.YFl((byte[]) objMo57732Sg, false);
                    c6845wN.setRepeatConfig(true);
                    c6845wN.m59792Sg();
                }
            } catch (Throwable th) {
                YFl(1002, "", th);
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.eT.YFl$YFl, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes5.dex */
    public interface InterfaceC28307YFl {
        void YFl(Drawable drawable);
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.eT.YFl$tN */
    /* JADX INFO: loaded from: classes9.dex */
    private static class C6696tN implements rkt {
        private final int AlY;

        /* JADX INFO: renamed from: Sg */
        private final YFl f66521Sg;
        private final WeakReference<ImageView> YFl;

        /* JADX INFO: renamed from: tN */
        private final int f66522tN;

        public C6696tN(ImageView imageView, YFl yFl, int i3, int i4) {
            this.YFl = new WeakReference<>(imageView);
            this.f66521Sg = yFl;
            this.f66522tN = i3;
            this.AlY = i4;
        }

        @Override // com.bytedance.sdk.component.p138wN.rkt
        public void YFl(int i3, String str, Throwable th) {
        }

        @Override // com.bytedance.sdk.component.p138wN.rkt
        public void YFl(InterfaceC6197eT interfaceC6197eT) {
            try {
                final ImageView imageView = this.YFl.get();
                if (imageView == null) {
                    return;
                }
                final Object objMo57732Sg = interfaceC6197eT.mo57732Sg();
                if (!(objMo57732Sg instanceof byte[])) {
                    if (objMo57732Sg instanceof Bitmap) {
                        C6979mn.YFl((Runnable) new qsH("ug_load_bitmap") { // from class: com.bytedance.sdk.openadsdk.core.eT.YFl.tN.2
                            @Override // java.lang.Runnable
                            public void run() {
                                imageView.setImageBitmap((Bitmap) objMo57732Sg);
                            }
                        });
                    }
                } else {
                    if (interfaceC6197eT.mo57735wN()) {
                        if (Build.VERSION.SDK_INT <= 30) {
                            this.f66521Sg.YFl((byte[]) objMo57732Sg, imageView);
                            return;
                        } else {
                            this.f66521Sg.YFl(imageView, (byte[]) objMo57732Sg, this.f66522tN, this.AlY);
                            return;
                        }
                    }
                    if (this.f66521Sg.YFl((byte[]) objMo57732Sg)) {
                        this.f66521Sg.YFl(imageView, (byte[]) objMo57732Sg, this.f66522tN, this.AlY);
                        return;
                    }
                    final Bitmap bitmapYFl = new com.bytedance.sdk.component.p138wN.p140tN.p141Sg.YFl(this.f66522tN, this.AlY, imageView.getScaleType(), Bitmap.Config.RGB_565, this.f66522tN, this.AlY).YFl((byte[]) objMo57732Sg);
                    if (bitmapYFl != null) {
                        C6979mn.YFl((Runnable) new qsH("load_static_img") { // from class: com.bytedance.sdk.openadsdk.core.eT.YFl.tN.1
                            @Override // java.lang.Runnable
                            public void run() {
                                imageView.setImageBitmap(bitmapYFl);
                            }
                        });
                    }
                }
            } catch (Throwable th) {
                YoT.YFl("ImageLoaderProvider", th.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public Drawable m59119Sg(byte[] bArr) {
        FileOutputStream fileOutputStream;
        try {
            boolean zM59812tN = C6863Sg.m59812tN();
            File fileYFl = C6135vc.YFl(C6707lG.YFl(), zM59812tN, zM59812tN ? "UGEN_GIF_AD_CACHE/" : "/UGEN_GIF_CACHE/", "TT_UGEN_GIF_FILE");
            fileOutputStream = new FileOutputStream(fileYFl);
            try {
                fileOutputStream.write(bArr, 0, bArr.length);
                if (Build.VERSION.SDK_INT >= 28) {
                    Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(ImageDecoder.createSource(fileYFl));
                    try {
                        fileOutputStream.close();
                    } catch (Throwable unused) {
                    }
                    return drawableDecodeDrawable;
                }
                BitmapDrawable bitmapDrawable = new BitmapDrawable(C6707lG.YFl().getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
                try {
                    fileOutputStream.close();
                } catch (Throwable unused2) {
                }
                return bitmapDrawable;
            } catch (Throwable th) {
                th = th;
                try {
                    YoT.YFl("ImageLoaderProvider", "GifView  getSourceByFile fail : ", th);
                    return null;
                } finally {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable unused3) {
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = null;
        }
    }

    /* JADX INFO: renamed from: Sg */
    private void m59120Sg(final ImageView imageView, byte[] bArr, int i3, int i4) {
        final Bitmap bitmapYFl = new com.bytedance.sdk.component.p138wN.p140tN.p141Sg.YFl(i3, i4, imageView.getScaleType(), Bitmap.Config.ARGB_4444, i3, i4).YFl(bArr);
        if (bitmapYFl != null) {
            C6979mn.YFl((Runnable) new qsH("loadStaticImage") { // from class: com.bytedance.sdk.openadsdk.core.eT.YFl.2
                @Override // java.lang.Runnable
                public void run() {
                    imageView.setImageBitmap(bitmapYFl);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(final ImageView imageView, byte[] bArr, int i3, int i4) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        if (Build.VERSION.SDK_INT < 28) {
            m59120Sg(imageView, bArr, i3, i4);
            return;
        }
        try {
            final Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(ImageDecoder.createSource(byteBufferWrap));
            if (drawableDecodeDrawable != null) {
                C6979mn.YFl((Runnable) new qsH("loadAnimatedDrawable") { // from class: com.bytedance.sdk.openadsdk.core.eT.YFl.1
                    @Override // java.lang.Runnable
                    public void run() {
                        imageView.setImageDrawable(drawableDecodeDrawable);
                    }
                });
            }
        } catch (IOException e3) {
            YoT.YFl("ImageLoaderProvider", e3.getMessage());
        }
    }

    private void YFl(com.bytedance.adsdk.ugeno.core.qsH qsh, @NonNull InterfaceC6199nc interfaceC6199nc, String str) {
        Map<String, Object> mapM56599Sg;
        if (qsh == null || (mapM56599Sg = qsh.m56599Sg()) == null) {
            return;
        }
        Object obj = mapM56599Sg.get("image_info");
        if (obj instanceof Map) {
            interfaceC6199nc.YFl((String) ((Map) obj).get(str));
        }
        String str2 = (String) mapM56599Sg.get("cache_dir");
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        interfaceC6199nc.mo57737Sg(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(byte[] bArr, final ImageView imageView) {
        try {
            YoT.YFl("ImageLoaderProvider", "load animation image");
            YFl(bArr, new InterfaceC28307YFl() { // from class: com.bytedance.sdk.openadsdk.core.eT.YFl.3
                @Override // com.bytedance.sdk.openadsdk.core.p168eT.YFl.InterfaceC28307YFl
                public void YFl(final Drawable drawable) {
                    C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.eT.YFl.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (Build.VERSION.SDK_INT >= 28 && AbstractC5848a.m56489a(drawable)) {
                                AbstractC5849b.m56490a(drawable).start();
                            }
                            imageView.setImageDrawable(drawable);
                        }
                    });
                }
            });
        } catch (Exception e3) {
            YoT.YFl("ImageLoaderProvider", e3.getMessage());
        }
    }

    private void YFl(final byte[] bArr, final InterfaceC28307YFl interfaceC28307YFl) {
        C6979mn.m60174Sg(new qsH("pag_animation_drawable") { // from class: com.bytedance.sdk.openadsdk.core.eT.YFl.4
            @Override // java.lang.Runnable
            public void run() {
                Drawable drawableM59119Sg = YFl.this.m59119Sg(bArr);
                InterfaceC28307YFl interfaceC28307YFl2 = interfaceC28307YFl;
                if (interfaceC28307YFl2 != null) {
                    interfaceC28307YFl2.YFl(drawableM59119Sg);
                }
            }
        });
    }

    /* JADX INFO: renamed from: Sg */
    public void m59121Sg(com.bytedance.adsdk.ugeno.core.qsH qsh, String str, final com.bytedance.adsdk.ugeno.YFl.InterfaceC28264YFl interfaceC28264YFl) {
        InterfaceC6199nc interfaceC6199ncMo57738tN = AlY.YFl(str).mo57738tN(1);
        YFl(qsh, interfaceC6199ncMo57738tN, str);
        interfaceC6199ncMo57738tN.YFl(new rkt() { // from class: com.bytedance.sdk.openadsdk.core.eT.YFl.5
            @Override // com.bytedance.sdk.component.p138wN.rkt
            public void YFl(int i3, String str2, Throwable th) {
                com.bytedance.adsdk.ugeno.YFl.InterfaceC28264YFl interfaceC28264YFl2 = interfaceC28264YFl;
                if (interfaceC28264YFl2 != null) {
                    interfaceC28264YFl2.YFl(null);
                }
            }

            @Override // com.bytedance.sdk.component.p138wN.rkt
            public void YFl(InterfaceC6197eT interfaceC6197eT) {
                if (interfaceC6197eT == null) {
                    interfaceC28264YFl.YFl(null);
                    return;
                }
                if (interfaceC28264YFl != null) {
                    Object objMo57732Sg = interfaceC6197eT.mo57732Sg();
                    if (objMo57732Sg instanceof Bitmap) {
                        interfaceC28264YFl.YFl((Bitmap) objMo57732Sg);
                        return;
                    }
                    if (interfaceC6197eT.mo57732Sg() instanceof byte[]) {
                        try {
                            interfaceC28264YFl.YFl(BitmapFactory.decodeByteArray((byte[]) interfaceC6197eT.mo57732Sg(), 0, ((byte[]) interfaceC6197eT.mo57732Sg()).length));
                            return;
                        } catch (Throwable unused) {
                        }
                    }
                    interfaceC28264YFl.YFl(null);
                }
            }
        }, 4);
    }

    @Override // com.bytedance.adsdk.ugeno.YFl
    public void YFl(com.bytedance.adsdk.ugeno.core.qsH qsh, String str, ImageView imageView) {
        if (!(imageView instanceof C6845wN)) {
            InterfaceC6199nc interfaceC6199ncYFl = AlY.YFl(str);
            YFl(qsh, interfaceC6199ncYFl, str);
            interfaceC6199ncYFl.YFl(imageView);
        } else {
            C6845wN c6845wN = (C6845wN) imageView;
            c6845wN.setAdjustViewBounds(true);
            c6845wN.setBackgroundColor(0);
            AlY.YFl(str).mo57738tN(3).YFl(Bitmap.Config.RGB_565).YFl(new C6695Sg(c6845wN));
        }
    }

    @Override // com.bytedance.adsdk.ugeno.YFl
    public void YFl(com.bytedance.adsdk.ugeno.core.qsH qsh, String str, ImageView imageView, int i3, int i4) {
        InterfaceC6199nc interfaceC6199ncMo57738tN = AlY.YFl(str).mo57738tN(3);
        YFl(qsh, interfaceC6199ncMo57738tN, str);
        interfaceC6199ncMo57738tN.YFl(new C6696tN(imageView, this, i3, i4), 4);
    }

    @Override // com.bytedance.adsdk.ugeno.YFl
    public void YFl(com.bytedance.adsdk.ugeno.core.qsH qsh, String str, com.bytedance.adsdk.ugeno.YFl.InterfaceC28264YFl interfaceC28264YFl) {
        m59121Sg(qsh, str, interfaceC28264YFl);
    }

    public boolean YFl(byte[] bArr) {
        return C5978vc.YFl(bArr, 0);
    }
}
