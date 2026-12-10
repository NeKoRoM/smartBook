package com.applovin.impl;

import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Base64;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.da */
/* JADX INFO: loaded from: classes4.dex */
public class C4282da {

    /* JADX INFO: renamed from: a */
    private final Map f53937a;

    /* JADX INFO: renamed from: b */
    private final C5018j f53938b;

    public C4282da(Map map, C5018j c5018j) {
        this.f53937a = map == null ? Collections.emptyMap() : map;
        this.f53938b = c5018j;
    }

    /* JADX INFO: renamed from: a */
    private boolean m47256a(Object obj) {
        return (obj instanceof String) && StringUtils.isValidString((String) obj);
    }

    /* JADX INFO: renamed from: a */
    public Drawable m47257a() {
        Object obj = this.f53937a.get("google_watermark");
        if (!m47256a(obj)) {
            this.f53938b.m52003I();
            if (C5030n.m52216a()) {
                this.f53938b.m52003I().m52230b("GoogleWatermarkGenerator", "Unable to render invalid watermark: " + obj);
            }
            return null;
        }
        try {
            byte[] bArrDecode = Base64.decode((String) obj, 0);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(C5018j.m51984m().getResources(), BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length));
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            bitmapDrawable.setTileModeXY(tileMode, tileMode);
            return bitmapDrawable;
        } catch (Throwable th) {
            this.f53938b.m52003I();
            if (C5030n.m52216a()) {
                this.f53938b.m52003I().m52228a("GoogleWatermarkGenerator", "Failed to render watermark", th);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public String m47258b() {
        return "google watermark";
    }

    /* JADX INFO: renamed from: c */
    public boolean m47259c() {
        return m47256a(this.f53937a.get("google_watermark"));
    }
}
