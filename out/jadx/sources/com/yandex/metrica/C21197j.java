package com.yandex.metrica;

import android.app.Application;
import android.content.Context;
import android.webkit.WebView;
import com.yandex.metrica.impl.p356ob.C20046I2;
import com.yandex.metrica.impl.p356ob.C20420X2;
import com.yandex.metrica.impl.p356ob.C20442Y;
import com.yandex.metrica.impl.p356ob.C20712i0;
import com.yandex.metrica.impl.p356ob.C20796l3;
import com.yandex.metrica.impl.p356ob.C21025tg;
import com.yandex.metrica.impl.p356ob.C21079vg;
import com.yandex.metrica.impl.p356ob.C21143y;

/* JADX INFO: renamed from: com.yandex.metrica.j */
/* JADX INFO: loaded from: classes8.dex */
public class C21197j {

    /* JADX INFO: renamed from: a */
    private final C21025tg f149424a;

    /* JADX INFO: renamed from: b */
    private final C20420X2 f149425b;

    /* JADX INFO: renamed from: c */
    private final C21143y f149426c;

    /* JADX INFO: renamed from: d */
    private final C20046I2 f149427d;

    /* JADX INFO: renamed from: e */
    private final C20712i0 f149428e;

    public C21197j(C21025tg c21025tg, C20420X2 c20420x2) {
        this(c21025tg, c20420x2, C20442Y.m131616g().m131618b(), C20442Y.m131616g().m131626k(), C20442Y.m131616g().m131621e());
    }

    public C21197j(C21025tg c21025tg, C20420X2 c20420x2, C21143y c21143y, C20046I2 c20046i2, C20712i0 c20712i0) {
        this.f149424a = c21025tg;
        this.f149425b = c20420x2;
        this.f149426c = c21143y;
        this.f149427d = c20046i2;
        this.f149428e = c20712i0;
    }

    /* JADX INFO: renamed from: a */
    public C21143y.c m133574a(Application application) {
        this.f149426c.m133400a(application);
        return this.f149427d.m130452a(false);
    }

    /* JADX INFO: renamed from: b */
    public void m133575b(Context context) {
        this.f149428e.m132259a(context);
    }

    /* JADX INFO: renamed from: c */
    public void m133576c(Context context, YandexMetricaConfig yandexMetricaConfig) {
        C21199l c21199l = (C21199l) yandexMetricaConfig;
        this.f149428e.m132259a(context);
        Boolean bool = c21199l.sessionsAutoTrackingEnabled;
        Boolean bool2 = Boolean.TRUE;
        if (bool == null) {
            bool = bool2;
        }
        if (bool.booleanValue()) {
            this.f149427d.m130452a(true);
        }
        this.f149424a.getClass();
        C20796l3.m132537a(context).m132560b(c21199l);
    }

    /* JADX INFO: renamed from: d */
    public void m133577d(WebView webView, C21079vg c21079vg) {
        this.f149425b.m131585a(webView, c21079vg);
    }

    /* JADX INFO: renamed from: e */
    public void m133578e(Context context) {
        this.f149428e.m132259a(context);
    }

    /* JADX INFO: renamed from: f */
    public void m133579f(Context context) {
        this.f149428e.m132259a(context);
    }
}
