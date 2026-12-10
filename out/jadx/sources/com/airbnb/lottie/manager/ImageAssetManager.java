package com.airbnb.lottie.manager;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.airbnb.lottie.ImageAssetDelegate;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.Utils;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class ImageAssetManager {

    /* JADX INFO: renamed from: e */
    private static final Object f51350e = new Object();

    /* JADX INFO: renamed from: a */
    private final Context f51351a;

    /* JADX INFO: renamed from: b */
    private final String f51352b;

    /* JADX INFO: renamed from: c */
    private ImageAssetDelegate f51353c;

    /* JADX INFO: renamed from: d */
    private final Map f51354d;

    public ImageAssetManager(Drawable.Callback callback, String str, ImageAssetDelegate imageAssetDelegate, Map map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.f51352b = str;
        } else {
            this.f51352b = str + '/';
        }
        if (callback instanceof View) {
            this.f51351a = ((View) callback).getContext();
            this.f51354d = map;
            m43913d(imageAssetDelegate);
        } else {
            Logger.m44309c("LottieDrawable must be inside of a view for images to work.");
            this.f51354d = new HashMap();
            this.f51351a = null;
        }
    }

    /* JADX INFO: renamed from: c */
    private Bitmap m43910c(String str, Bitmap bitmap) {
        synchronized (f51350e) {
            ((LottieImageAsset) this.f51354d.get(str)).m43766f(bitmap);
        }
        return bitmap;
    }

    /* JADX INFO: renamed from: a */
    public Bitmap m43911a(String str) {
        LottieImageAsset lottieImageAsset = (LottieImageAsset) this.f51354d.get(str);
        if (lottieImageAsset == null) {
            return null;
        }
        Bitmap bitmapM43761a = lottieImageAsset.m43761a();
        if (bitmapM43761a != null) {
            return bitmapM43761a;
        }
        ImageAssetDelegate imageAssetDelegate = this.f51353c;
        if (imageAssetDelegate != null) {
            Bitmap bitmapM43568a = imageAssetDelegate.m43568a(lottieImageAsset);
            if (bitmapM43568a != null) {
                m43910c(str, bitmapM43568a);
            }
            return bitmapM43568a;
        }
        String strM43762b = lottieImageAsset.m43762b();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (strM43762b.startsWith("data:") && strM43762b.indexOf("base64,") > 0) {
            try {
                byte[] bArrDecode = Base64.decode(strM43762b.substring(strM43762b.indexOf(44) + 1), 0);
                return m43910c(str, BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options));
            } catch (IllegalArgumentException e3) {
                Logger.m44310d("data URL did not have correct base64 format.", e3);
                return null;
            }
        }
        try {
            if (TextUtils.isEmpty(this.f51352b)) {
                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
            }
            try {
                return m43910c(str, Utils.m44357l(BitmapFactory.decodeStream(this.f51351a.getAssets().open(this.f51352b + strM43762b), null, options), lottieImageAsset.m43765e(), lottieImageAsset.m43763c()));
            } catch (IllegalArgumentException e4) {
                Logger.m44310d("Unable to decode image.", e4);
                return null;
            }
        } catch (IOException e5) {
            Logger.m44310d("Unable to open asset.", e5);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m43912b(Context context) {
        return (context == null && this.f51351a == null) || this.f51351a.equals(context);
    }

    /* JADX INFO: renamed from: d */
    public void m43913d(ImageAssetDelegate imageAssetDelegate) {
        this.f51353c = imageAssetDelegate;
    }
}
