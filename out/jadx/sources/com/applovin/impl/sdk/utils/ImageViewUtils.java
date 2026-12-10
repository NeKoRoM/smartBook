package com.applovin.impl.sdk.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.StrictMode;
import android.webkit.URLUtil;
import android.widget.ImageView;
import com.applovin.impl.AbstractC5325yp;
import com.applovin.impl.AbstractC5340z3;
import com.applovin.impl.C5097sj;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.sdk.AppLovinSdkUtils;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.InputStream;
import java.net.URL;

/* JADX INFO: loaded from: classes10.dex */
public class ImageViewUtils {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m52435a(Uri uri, final ImageView imageView) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i3 = 1;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(uri.getPath(), options);
        int height = imageView.getHeight();
        int width = imageView.getWidth();
        if (height <= 0 || width <= 0) {
            Point pointM54346b = AbstractC5340z3.m54346b(imageView.getContext());
            height = Math.min(pointM54346b.x, pointM54346b.y);
            width = height;
        }
        int i4 = options.outHeight;
        int i5 = options.outWidth;
        if (i4 > height || i5 > width) {
            while (true) {
                int i6 = i3 * 2;
                if (i4 / i6 < height && i5 / i6 < width) {
                    break;
                } else {
                    i3 = i6;
                }
            }
        }
        options.inSampleSize = i3;
        options.inJustDecodeBounds = false;
        C5018j.f58287u0.m52003I();
        if (C5030n.m52216a()) {
            C5018j.f58287u0.m52003I().m52227a("ImageViewUtils", "Loading image: " + uri.getLastPathSegment() + "...");
        }
        final Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(uri.getPath(), options);
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.utils.d
            @Override // java.lang.Runnable
            public final void run() {
                imageView.setImageBitmap(bitmapDecodeFile);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m52438a(C5018j c5018j, Bitmap bitmap, ImageView imageView) {
        c5018j.m52003I();
        if (C5030n.m52216a()) {
            c5018j.m52003I().m52227a("ImageViewUtils", "Image fetched");
        }
        imageView.setImageDrawable(new BitmapDrawable(C5018j.m51984m().getResources(), bitmap));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m52439a(final C5018j c5018j, String str, final ImageView imageView, Uri uri) {
        if (!((Boolean) c5018j.m52027a(C5097sj.f59102z)).booleanValue()) {
            InputStream inputStreamOpenStream = null;
            try {
                inputStreamOpenStream = FirebasePerfUrlConnection.openStream(new URL(str));
                final Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenStream);
                AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.utils.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        ImageViewUtils.m52442b(c5018j, bitmapDecodeStream, imageView);
                    }
                });
                AbstractC5325yp.m54223a(inputStreamOpenStream, c5018j);
                return;
            } catch (Throwable th) {
                try {
                    c5018j.m52003I();
                    if (C5030n.m52216a()) {
                        c5018j.m52003I().m52228a("ImageViewUtils", "Failed to fetch image: " + uri, th);
                    }
                    return;
                } finally {
                    AbstractC5325yp.m54223a(inputStreamOpenStream, c5018j);
                }
            }
        }
        try {
            InputStream inputStreamOpenStream2 = FirebasePerfUrlConnection.openStream(new URL(str));
            try {
                final Bitmap bitmapDecodeStream2 = BitmapFactory.decodeStream(inputStreamOpenStream2);
                AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.utils.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        ImageViewUtils.m52438a(c5018j, bitmapDecodeStream2, imageView);
                    }
                });
                if (inputStreamOpenStream2 != null) {
                    inputStreamOpenStream2.close();
                }
            } catch (Throwable th2) {
                if (inputStreamOpenStream2 != null) {
                    try {
                        inputStreamOpenStream2.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        } catch (Throwable th4) {
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52228a("ImageViewUtils", "Failed to fetch image: " + uri, th4);
            }
            c5018j.m52003I().m52229a("ImageViewUtils", th4);
            c5018j.m51997D().m49517a("ImageViewUtils", "setImageUri", th4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m52441b(ImageView imageView, Uri uri) {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        imageView.setImageURI(uri);
        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m52442b(C5018j c5018j, Bitmap bitmap, ImageView imageView) {
        c5018j.m52003I();
        if (C5030n.m52216a()) {
            c5018j.m52003I().m52227a("ImageViewUtils", "Image fetched");
        }
        imageView.setImageDrawable(new BitmapDrawable(C5018j.m51984m().getResources(), bitmap));
    }

    public static void setAndDownscaleBitmap(final ImageView imageView, final Uri uri) {
        if (uri == null || imageView == null) {
            return;
        }
        C5018j c5018j = C5018j.f58287u0;
        if (c5018j == null) {
            C5030n.m52223h("ImageViewUtils", "SDK has not been initialized");
        } else {
            c5018j.m52066i0().m52703b().execute(new Runnable() { // from class: com.applovin.impl.sdk.utils.a
                @Override // java.lang.Runnable
                public final void run() {
                    ImageViewUtils.m52435a(uri, imageView);
                }
            });
        }
    }

    public static void setAndDownscaleImageUri(final ImageView imageView, final Uri uri) {
        if (uri == null || imageView == null) {
            return;
        }
        if (imageView.getHeight() <= 0 || imageView.getWidth() <= 0) {
            imageView.post(new Runnable() { // from class: com.applovin.impl.sdk.utils.e
                @Override // java.lang.Runnable
                public final void run() {
                    ImageViewUtils.setAndDownscaleBitmap(imageView, uri);
                }
            });
        } else {
            setAndDownscaleBitmap(imageView, uri);
        }
    }

    public static void setImageUri(final ImageView imageView, final Uri uri, final C5018j c5018j) {
        if (imageView == null || uri == null) {
            return;
        }
        final String string = uri.toString();
        if (URLUtil.isFileUrl(string) || URLUtil.isContentUrl(string)) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.utils.g
                @Override // java.lang.Runnable
                public final void run() {
                    ImageViewUtils.m52441b(imageView, uri);
                }
            });
            return;
        }
        if (c5018j == null) {
            return;
        }
        c5018j.m52003I();
        if (C5030n.m52216a()) {
            c5018j.m52003I().m52227a("ImageViewUtils", "Fetching image: " + uri);
        }
        c5018j.m52066i0().m52703b().execute(new Runnable() { // from class: com.applovin.impl.sdk.utils.f
            @Override // java.lang.Runnable
            public final void run() {
                ImageViewUtils.m52439a(c5018j, string, imageView, uri);
            }
        });
    }
}
