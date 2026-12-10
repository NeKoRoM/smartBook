package com.bytedance.adsdk.p085Sg.p086Sg;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bytedance.adsdk.p085Sg.C5734tN;
import com.bytedance.adsdk.p085Sg.p088tN.C5755tN;
import com.bytedance.adsdk.p085Sg.p088tN.DSW;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class YFl {
    private final AssetManager AlY;

    /* JADX INFO: renamed from: wN */
    private C5734tN f63029wN;
    private final DSW<String> YFl = new DSW<>();

    /* JADX INFO: renamed from: Sg */
    private final Map<DSW<String>, Typeface> f63026Sg = new HashMap();

    /* JADX INFO: renamed from: tN */
    private final Map<String, Typeface> f63027tN = new HashMap();

    /* JADX INFO: renamed from: vc */
    private String f63028vc = ".ttf";

    public YFl(Drawable.Callback callback, C5734tN c5734tN) {
        this.f63029wN = c5734tN;
        if (callback instanceof View) {
            this.AlY = ((View) callback).getContext().getAssets();
        } else {
            this.AlY = null;
        }
    }

    /* JADX INFO: renamed from: Sg */
    private Typeface m56202Sg(C5755tN c5755tN) {
        Typeface typefaceCreateFromAsset;
        String strYFl = c5755tN.YFl();
        Typeface typeface = this.f63027tN.get(strYFl);
        if (typeface != null) {
            return typeface;
        }
        String strM56343tN = c5755tN.m56343tN();
        String strM56342Sg = c5755tN.m56342Sg();
        C5734tN c5734tN = this.f63029wN;
        if (c5734tN != null) {
            typefaceCreateFromAsset = c5734tN.YFl(strYFl, strM56343tN, strM56342Sg);
            if (typefaceCreateFromAsset == null) {
                typefaceCreateFromAsset = this.f63029wN.YFl(strYFl);
            }
        } else {
            typefaceCreateFromAsset = null;
        }
        C5734tN c5734tN2 = this.f63029wN;
        if (c5734tN2 != null && typefaceCreateFromAsset == null) {
            String strM56277Sg = c5734tN2.m56277Sg(strYFl, strM56343tN, strM56342Sg);
            if (strM56277Sg == null) {
                strM56277Sg = this.f63029wN.m56276Sg(strYFl);
            }
            if (strM56277Sg != null) {
                try {
                    typefaceCreateFromAsset = Typeface.createFromAsset(this.AlY, strM56277Sg);
                } catch (Throwable unused) {
                    typefaceCreateFromAsset = Typeface.DEFAULT;
                }
            }
        }
        if (c5755tN.AlY() != null) {
            return c5755tN.AlY();
        }
        if (typefaceCreateFromAsset == null) {
            try {
                typefaceCreateFromAsset = Typeface.createFromAsset(this.AlY, "fonts/" + strYFl + this.f63028vc);
            } catch (Throwable unused2) {
                typefaceCreateFromAsset = Typeface.DEFAULT;
            }
        }
        this.f63027tN.put(strYFl, typefaceCreateFromAsset);
        return typefaceCreateFromAsset;
    }

    private Typeface YFl(Typeface typeface, String str) {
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

    public Typeface YFl(C5755tN c5755tN) {
        this.YFl.YFl(c5755tN.YFl(), c5755tN.m56343tN());
        Typeface typeface = this.f63026Sg.get(this.YFl);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceYFl = YFl(m56202Sg(c5755tN), c5755tN.m56343tN());
        this.f63026Sg.put(this.YFl, typefaceYFl);
        return typefaceYFl;
    }

    public void YFl(C5734tN c5734tN) {
        this.f63029wN = c5734tN;
    }

    public void YFl(String str) {
        this.f63028vc = str;
    }
}
