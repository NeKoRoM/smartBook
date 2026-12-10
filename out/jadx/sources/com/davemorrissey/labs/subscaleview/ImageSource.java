package com.davemorrissey.labs.subscaleview;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

/* JADX INFO: loaded from: classes2.dex */
public final class ImageSource {

    /* JADX INFO: renamed from: a */
    private final Uri f68182a;

    /* JADX INFO: renamed from: b */
    private final Bitmap f68183b;

    /* JADX INFO: renamed from: c */
    private final Integer f68184c;

    /* JADX INFO: renamed from: d */
    private boolean f68185d;

    /* JADX INFO: renamed from: e */
    private int f68186e;

    /* JADX INFO: renamed from: f */
    private int f68187f;

    /* JADX INFO: renamed from: g */
    private Rect f68188g;

    /* JADX INFO: renamed from: h */
    private boolean f68189h;

    private ImageSource(int i3) {
        this.f68183b = null;
        this.f68182a = null;
        this.f68184c = Integer.valueOf(i3);
        this.f68185d = true;
    }

    private ImageSource(Bitmap bitmap, boolean z2) {
        this.f68183b = bitmap;
        this.f68182a = null;
        this.f68184c = null;
        this.f68185d = false;
        this.f68186e = bitmap.getWidth();
        this.f68187f = bitmap.getHeight();
        this.f68189h = z2;
    }

    private ImageSource(Uri uri) {
        String string = uri.toString();
        if (string.startsWith("file:///") && !new File(string.substring(7)).exists()) {
            try {
                uri = Uri.parse(URLDecoder.decode(string, C16907C.UTF8_NAME));
            } catch (UnsupportedEncodingException unused) {
            }
        }
        this.f68183b = null;
        this.f68182a = uri;
        this.f68184c = null;
        this.f68185d = true;
    }

    /* JADX INFO: renamed from: a */
    public static ImageSource m60640a(String str) {
        if (str == null) {
            throw new NullPointerException("Asset name must not be null");
        }
        return m60643n("file:///android_asset/" + str);
    }

    /* JADX INFO: renamed from: b */
    public static ImageSource m60641b(Bitmap bitmap) {
        if (bitmap != null) {
            return new ImageSource(bitmap, false);
        }
        throw new NullPointerException("Bitmap must not be null");
    }

    /* JADX INFO: renamed from: k */
    public static ImageSource m60642k(int i3) {
        return new ImageSource(i3);
    }

    /* JADX INFO: renamed from: n */
    public static ImageSource m60643n(String str) {
        if (str == null) {
            throw new NullPointerException("Uri must not be null");
        }
        if (!str.contains("://")) {
            if (str.startsWith(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH)) {
                str = str.substring(1);
            }
            str = "file:///" + str;
        }
        return new ImageSource(Uri.parse(str));
    }

    /* JADX INFO: renamed from: c */
    protected final Bitmap m60644c() {
        return this.f68183b;
    }

    /* JADX INFO: renamed from: d */
    protected final Integer m60645d() {
        return this.f68184c;
    }

    /* JADX INFO: renamed from: e */
    protected final int m60646e() {
        return this.f68187f;
    }

    /* JADX INFO: renamed from: f */
    protected final Rect m60647f() {
        return this.f68188g;
    }

    /* JADX INFO: renamed from: g */
    protected final int m60648g() {
        return this.f68186e;
    }

    /* JADX INFO: renamed from: h */
    protected final boolean m60649h() {
        return this.f68185d;
    }

    /* JADX INFO: renamed from: i */
    protected final Uri m60650i() {
        return this.f68182a;
    }

    /* JADX INFO: renamed from: j */
    protected final boolean m60651j() {
        return this.f68189h;
    }

    /* JADX INFO: renamed from: l */
    public ImageSource m60652l(boolean z2) {
        this.f68185d = z2;
        return this;
    }

    /* JADX INFO: renamed from: m */
    public ImageSource m60653m() {
        return m60652l(true);
    }
}
