package com.airbnb.lottie.manager;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.airbnb.lottie.FontAssetDelegate;
import com.airbnb.lottie.model.MutablePair;
import com.airbnb.lottie.utils.Logger;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
public class FontAssetManager {

    /* JADX INFO: renamed from: d */
    private final AssetManager f51347d;

    /* JADX INFO: renamed from: e */
    private FontAssetDelegate f51348e;

    /* JADX INFO: renamed from: a */
    private final MutablePair f51344a = new MutablePair();

    /* JADX INFO: renamed from: b */
    private final Map f51345b = new HashMap();

    /* JADX INFO: renamed from: c */
    private final Map f51346c = new HashMap();

    /* JADX INFO: renamed from: f */
    private String f51349f = ".ttf";

    public FontAssetManager(Drawable.Callback callback, FontAssetDelegate fontAssetDelegate) {
        this.f51348e = fontAssetDelegate;
        if (callback instanceof View) {
            this.f51347d = ((View) callback).getContext().getAssets();
        } else {
            Logger.m44309c("LottieDrawable must be inside of a view for images to work.");
            this.f51347d = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private Typeface m43906a(String str) {
        String strM43567b;
        Typeface typeface = (Typeface) this.f51346c.get(str);
        if (typeface != null) {
            return typeface;
        }
        FontAssetDelegate fontAssetDelegate = this.f51348e;
        Typeface typefaceM43566a = fontAssetDelegate != null ? fontAssetDelegate.m43566a(str) : null;
        FontAssetDelegate fontAssetDelegate2 = this.f51348e;
        if (fontAssetDelegate2 != null && typefaceM43566a == null && (strM43567b = fontAssetDelegate2.m43567b(str)) != null) {
            typefaceM43566a = Typeface.createFromAsset(this.f51347d, strM43567b);
        }
        if (typefaceM43566a == null) {
            typefaceM43566a = Typeface.createFromAsset(this.f51347d, "fonts/" + str + this.f51349f);
        }
        this.f51346c.put(str, typefaceM43566a);
        return typefaceM43566a;
    }

    /* JADX INFO: renamed from: d */
    private Typeface m43907d(Typeface typeface, String str) {
        int i3;
        boolean zContains = str.contains("Italic");
        boolean zContains2 = str.contains("Bold");
        if (zContains && zContains2) {
            i3 = 3;
        } else if (zContains) {
            i3 = 2;
        } else {
            i3 = zContains2 ? 1 : 0;
        }
        return typeface.getStyle() == i3 ? typeface : Typeface.create(typeface, i3);
    }

    /* JADX INFO: renamed from: b */
    public Typeface m43908b(String str, String str2) {
        this.f51344a.m43942b(str, str2);
        Typeface typeface = (Typeface) this.f51345b.get(this.f51344a);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceM43907d = m43907d(m43906a(str), str2);
        this.f51345b.put(this.f51344a, typefaceM43907d);
        return typefaceM43907d;
    }

    /* JADX INFO: renamed from: c */
    public void m43909c(FontAssetDelegate fontAssetDelegate) {
        this.f51348e = fontAssetDelegate;
    }
}
