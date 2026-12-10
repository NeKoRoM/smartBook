package com.applovin.impl.sdk.nativeAd;

import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.AbstractRunnableC5321yl;
import com.applovin.impl.C5154u2;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;

/* JADX INFO: renamed from: com.applovin.impl.sdk.nativeAd.a */
/* JADX INFO: loaded from: classes7.dex */
public class C5042a extends AbstractRunnableC5321yl {

    /* JADX INFO: renamed from: h */
    private final C5154u2 f58439h;

    /* JADX INFO: renamed from: i */
    private final AppLovinNativeAdImpl f58440i;

    /* JADX INFO: renamed from: j */
    private final a f58441j;

    /* JADX INFO: renamed from: com.applovin.impl.sdk.nativeAd.a$a */
    /* JADX INFO: loaded from: classes12.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo52250a(AppLovinNativeAdImpl appLovinNativeAdImpl);
    }

    public C5042a(AppLovinNativeAdImpl appLovinNativeAdImpl, C5018j c5018j, a aVar) {
        super("TaskCacheNativeAd", c5018j);
        this.f58439h = new C5154u2();
        this.f58440i = appLovinNativeAdImpl;
        this.f58441j = aVar;
    }

    /* JADX INFO: renamed from: a */
    private float m52248a(Uri uri) {
        File file = new File(uri.getPath());
        if (!file.exists()) {
            return -1.0f;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeStream(fileInputStream, null, options);
                int i3 = options.outWidth;
                int i4 = options.outHeight;
                if (i3 <= 0 || i4 <= 0) {
                    fileInputStream.close();
                    return -1.0f;
                }
                float f3 = i3 / i4;
                fileInputStream.close();
                return f3;
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e3) {
            if (C5030n.m52216a()) {
                this.f60698c.m52228a(this.f60697b, "Failed to calculate aspect ratio", e3);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private Uri m52249b(Uri uri) {
        if (uri == null) {
            return null;
        }
        if (C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "Attempting to cache resource: " + uri);
        }
        String strM52181a = this.f60696a.m51994A().m52181a(m54183a(), uri.toString(), this.f58440i.getCachePrefix(), Collections.emptyList(), false, false, this.f58439h, 1);
        if (TextUtils.isEmpty(strM52181a)) {
            if (C5030n.m52216a()) {
                this.f60698c.m52230b(this.f60697b, "Unable to cache resource for uri: " + uri);
            }
            return null;
        }
        File fileM52178a = this.f60696a.m51994A().m52178a(strM52181a, m54183a());
        if (fileM52178a != null) {
            Uri uriFromFile = Uri.fromFile(fileM52178a);
            if (uriFromFile != null) {
                return uriFromFile;
            }
            if (C5030n.m52216a()) {
                this.f60698c.m52230b(this.f60697b, "Unable to extract Uri from image file");
            }
            return null;
        }
        if (C5030n.m52216a()) {
            this.f60698c.m52230b(this.f60697b, "Unable to retrieve File from cached image filename = " + strM52181a);
        }
        return null;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "Begin caching ad #" + this.f58440i.getAdIdNumber() + "...");
        }
        Uri uriM52249b = m52249b(this.f58440i.getIconUri());
        if (uriM52249b != null) {
            this.f58440i.setIconUri(uriM52249b);
        }
        Uri uriM52249b2 = m52249b(this.f58440i.getMainImageUri());
        if (uriM52249b2 != null) {
            this.f58440i.setMainImageUri(uriM52249b2);
            float fM52248a = m52248a(uriM52249b2);
            if (fM52248a > 0.0f) {
                this.f58440i.setMainImageAspectRatio(fM52248a);
            }
        }
        Uri uriM52249b3 = m52249b(this.f58440i.getPrivacyIconUri());
        if (uriM52249b3 != null) {
            this.f58440i.setPrivacyIconUri(uriM52249b3);
        }
        if (C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "Finished caching ad #" + this.f58440i.getAdIdNumber());
        }
        this.f58441j.mo52250a(this.f58440i);
    }
}
