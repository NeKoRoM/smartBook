package com.bytedance.adsdk.p085Sg.p086Sg;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.bytedance.adsdk.p085Sg.AlY;
import com.bytedance.adsdk.p085Sg.C5725nc;
import com.bytedance.adsdk.p085Sg.p091vc.C5770vc;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.Sg.Sg */
/* JADX INFO: loaded from: classes9.dex */
public class C5694Sg {
    private static final Object YFl = new Object();
    private AlY AlY;

    /* JADX INFO: renamed from: Sg */
    private final Context f63023Sg;

    /* JADX INFO: renamed from: tN */
    private final String f63024tN;

    /* JADX INFO: renamed from: wN */
    private final Map<String, C5725nc> f63025wN;

    public C5694Sg(Drawable.Callback callback, String str, AlY alY, Map<String, C5725nc> map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.f63024tN = str;
        } else {
            this.f63024tN = str + '/';
        }
        this.f63025wN = map;
        YFl(alY);
        if (callback instanceof View) {
            this.f63023Sg = ((View) callback).getContext().getApplicationContext();
        } else {
            this.f63023Sg = null;
        }
    }

    /* JADX INFO: renamed from: Sg */
    private Bitmap m56201Sg(String str, Bitmap bitmap) {
        synchronized (YFl) {
            this.f63025wN.get(str).YFl(bitmap);
        }
        return bitmap;
    }

    public Bitmap YFl(String str) {
        C5725nc c5725nc = this.f63025wN.get(str);
        if (c5725nc == null) {
            return null;
        }
        Bitmap bitmapM56259nc = c5725nc.m56259nc();
        if (bitmapM56259nc != null) {
            return bitmapM56259nc;
        }
        AlY alY = this.AlY;
        if (alY != null) {
            return alY.YFl(c5725nc);
        }
        Context context = this.f63023Sg;
        if (context == null) {
            return null;
        }
        String strQsH = c5725nc.qsH();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (strQsH.startsWith("data:") && strQsH.indexOf("base64,") > 0) {
            try {
                byte[] bArrDecode = Base64.decode(strQsH.substring(strQsH.indexOf(44) + 1), 0);
                return m56201Sg(str, BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options));
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        try {
            if (TextUtils.isEmpty(this.f63024tN)) {
                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
            }
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(context.getAssets().open(this.f63024tN + strQsH), null, options);
                if (bitmapDecodeStream == null) {
                    return null;
                }
                return m56201Sg(str, C5770vc.YFl(bitmapDecodeStream, c5725nc.YFl(), c5725nc.m56258Sg()));
            } catch (IllegalArgumentException unused2) {
                return null;
            }
        } catch (IOException unused3) {
            return null;
        }
    }

    public Bitmap YFl(String str, Bitmap bitmap) {
        if (bitmap != null) {
            Bitmap bitmapM56259nc = this.f63025wN.get(str).m56259nc();
            m56201Sg(str, bitmap);
            return bitmapM56259nc;
        }
        C5725nc c5725nc = this.f63025wN.get(str);
        Bitmap bitmapM56259nc2 = c5725nc.m56259nc();
        c5725nc.YFl(null);
        return bitmapM56259nc2;
    }

    public void YFl(AlY alY) {
        this.AlY = alY;
    }

    public boolean YFl(Context context) {
        return (context == null && this.f63023Sg == null) || this.f63023Sg.equals(context);
    }
}
