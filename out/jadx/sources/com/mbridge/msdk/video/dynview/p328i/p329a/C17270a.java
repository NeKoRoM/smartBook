package com.mbridge.msdk.video.dynview.p328i.p329a;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.p259f.C16416a;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16518p;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.video.dynview.C17252c;
import com.mbridge.msdk.video.dynview.p326g.C17266a;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.video.dynview.i.a.a */
/* JADX INFO: loaded from: classes9.dex */
public class C17270a {

    /* JADX INFO: renamed from: a */
    private static volatile C17270a f126124a;

    /* JADX INFO: renamed from: b */
    private View f126125b;

    /* JADX INFO: renamed from: c */
    private Bitmap f126126c;

    /* JADX INFO: renamed from: d */
    private Bitmap f126127d;

    private C17270a() {
    }

    /* JADX INFO: renamed from: a */
    public static C17270a m115222a() {
        C17270a c17270a;
        if (f126124a != null) {
            return f126124a;
        }
        synchronized (C17270a.class) {
            try {
                if (f126124a == null) {
                    f126124a = new C17270a();
                }
                c17270a = f126124a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c17270a;
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m115223a(final int i3, final float f3, final float f4, final Bitmap bitmap, Bitmap bitmap2) {
        try {
            C16416a.m112552a().execute(new Runnable() { // from class: com.mbridge.msdk.video.dynview.i.a.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        Bitmap bitmapM113151a = C16518p.m113151a(bitmap, 10);
                        Bitmap bitmapM113151a2 = C16518p.m113151a(bitmap, 10);
                        final C17266a.a aVarM115185a = C17266a.m115185a();
                        aVarM115185a.m115198a(i3).mo115199a(bitmapM113151a).mo115203b(bitmapM113151a2);
                        if (i3 == 2) {
                            float f5 = f3;
                            float f6 = f4;
                            if (f5 > f6) {
                                aVarM115185a.m115197a(f5).mo115202b(f4);
                            } else {
                                aVarM115185a.m115197a(f6).mo115202b(f3);
                            }
                        } else {
                            aVarM115185a.m115197a(f3).mo115202b(f4);
                        }
                        if (C17270a.this.f126125b != null) {
                            C17270a.this.f126125b.post(new Runnable() { // from class: com.mbridge.msdk.video.dynview.i.a.a.1.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    if (C17270a.this.f126125b == null || aVarM115185a.m115201a() == null) {
                                        return;
                                    }
                                    C17270a.this.f126125b.setBackground(aVarM115185a.m115201a());
                                }
                            });
                        }
                    } catch (Exception e3) {
                        C16489af.m112967b("ChoiceOneDrawBitBg", e3.getMessage());
                    }
                }
            });
        } catch (Exception e3) {
            C16489af.m112964a("ChoiceOneDrawBitBg", e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m115224a(Map<String, Bitmap> map, C17252c c17252c, View view) {
        if (view == null || c17252c == null || map == null || map.size() == 0 || map.size() < 2 || c17252c.m115123g() == null || c17252c.m115123g().size() < 2) {
            return;
        }
        this.f126125b = view;
        int iM115121e = c17252c.m115121e();
        float fM115120d = c17252c.m115120d();
        float fM115119c = c17252c.m115119c();
        try {
            List<CampaignEx> listM115123g = c17252c.m115123g();
            String md5 = listM115123g.get(0) != null ? SameMD5.getMD5(listM115123g.get(0).getImageUrl()) : "";
            String md6 = listM115123g.get(1) != null ? SameMD5.getMD5(listM115123g.get(1).getImageUrl()) : "";
            Bitmap bitmap = (TextUtils.isEmpty(md5) || !map.containsKey(md5)) ? null : map.get(md5);
            Bitmap bitmap2 = (TextUtils.isEmpty(md6) || !map.containsKey(md6)) ? null : map.get(md6);
            if (bitmap == null || bitmap.isRecycled() || bitmap2 == null || bitmap2.isRecycled()) {
                return;
            }
            m115223a(iM115121e, fM115120d, fM115119c, bitmap, bitmap2);
        } catch (Exception e3) {
            C16489af.m112967b("ChoiceOneDrawBitBg", e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m115225b() {
        if (this.f126125b != null) {
            this.f126125b = null;
        }
        Bitmap bitmap = this.f126126c;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f126126c.recycle();
            this.f126126c = null;
        }
        Bitmap bitmap2 = this.f126127d;
        if (bitmap2 == null || bitmap2.isRecycled()) {
            return;
        }
        this.f126127d.recycle();
        this.f126127d = null;
    }
}
