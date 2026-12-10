package com.bytedance.sdk.component.adexpress.YFl.p117Sg;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.AlY.AlY;
import com.bytedance.sdk.component.adexpress.YFl.YFl.YFl;
import com.bytedance.sdk.component.adexpress.p125wN.C6105wN;
import com.bytedance.sdk.component.qsH.qsH;
import com.bytedance.sdk.component.utils.C6130lG;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.json.C14170v8;
import com.json.InterfaceC13347c3;
import java.io.File;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.YFl.Sg.wN */
/* JADX INFO: loaded from: classes2.dex */
public class C5994wN extends AbstractC5992tN {

    /* JADX INFO: renamed from: Sg */
    private static volatile C5994wN f64144Sg;
    private static File YFl;

    /* JADX INFO: renamed from: tN */
    private AtomicBoolean f64145tN = new AtomicBoolean(true);
    private AtomicBoolean AlY = new AtomicBoolean(false);

    /* JADX INFO: renamed from: wN */
    private boolean f64147wN = false;

    /* JADX INFO: renamed from: vc */
    private AtomicBoolean f64146vc = new AtomicBoolean(false);
    private AtomicInteger DSW = new AtomicInteger(0);
    private AtomicLong qsH = new AtomicLong();

    private C5994wN() {
        m57042nc();
    }

    /* JADX INFO: renamed from: Sg */
    public static C5994wN m57040Sg() {
        if (f64144Sg == null) {
            synchronized (C5994wN.class) {
                try {
                    if (f64144Sg == null) {
                        f64144Sg = new C5994wN();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f64144Sg;
    }

    /* JADX INFO: renamed from: eT */
    private void m57041eT() {
        if (this.DSW.getAndSet(0) <= 0 || System.currentTimeMillis() - this.qsH.get() <= TTAdConstant.AD_MAX_EVENT_TIME) {
            return;
        }
        DSW();
    }

    /* JADX INFO: renamed from: nc */
    private void m57042nc() {
        AlY.m56891Sg(new qsH(C14170v8.a.f103990e) { // from class: com.bytedance.sdk.component.adexpress.YFl.Sg.wN.1
            @Override // java.lang.Runnable
            public void run() {
                qsH.YFl();
                C5994wN.this.f64145tN.set(false);
                C5994wN.this.AlY();
                C5994wN.this.DSW();
                if (YFl.YFl().m57048tN() == null || !C6130lG.YFl(YFl.YFl().m57048tN().mo57053Sg())) {
                    return;
                }
                YFl.YFl().m57048tN().mo57056tN().post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.YFl.Sg.wN.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (YFl.YFl().m57048tN() != null) {
                            YFl.YFl().m57048tN().AlY();
                        }
                    }
                });
            }
        }, 10);
    }

    public static File qsH() {
        if (YFl == null) {
            try {
                File file = new File(new File(AlY.YFl(), "tt_tmpl_pkg"), "template");
                file.mkdirs();
                YFl = file;
            } catch (Throwable th) {
                YoT.YFl("TemplateManager", "getTemplateDir error", th);
            }
        }
        return YFl;
    }

    public void AlY() {
        com.bytedance.sdk.component.adexpress.YFl.p118tN.YFl yFlM57028Sg = qsH.m57028Sg();
        if (yFlM57028Sg == null || !yFlM57028Sg.DSW()) {
            return;
        }
        boolean zYFl = YFl(yFlM57028Sg);
        if (!zYFl) {
            qsH.AlY();
        }
        this.f64147wN = zYFl;
    }

    public void DSW() {
        YFl(false);
    }

    public void NjR() {
        this.f64146vc.set(true);
        this.f64147wN = false;
        this.AlY.set(false);
    }

    /* JADX INFO: renamed from: Sg */
    public void m57043Sg(boolean z2) {
        this.f64146vc.set(z2);
    }

    @Override // com.bytedance.sdk.component.adexpress.YFl.p117Sg.AbstractC5992tN
    public File YFl() {
        return qsH();
    }

    public void YFl(boolean z2) {
        List<com.bytedance.sdk.component.adexpress.YFl.p118tN.YFl.C28277YFl> listYFl;
        boolean z3;
        if (this.f64145tN.get()) {
            return;
        }
        try {
            if (this.AlY.get()) {
                if (z2) {
                    this.DSW.getAndIncrement();
                    return;
                }
                return;
            }
            boolean z4 = true;
            this.AlY.set(true);
            com.bytedance.sdk.component.adexpress.YFl.p118tN.YFl yFlMo57058wN = YFl.YFl().m57048tN().mo57058wN();
            com.bytedance.sdk.component.adexpress.YFl.p118tN.YFl yFlM57028Sg = qsH.m57028Sg();
            if (yFlMo57058wN != null && yFlMo57058wN.DSW()) {
                if (!qsH.m57029Sg(yFlMo57058wN)) {
                    this.AlY.set(false);
                    this.qsH.set(System.currentTimeMillis());
                    return;
                }
                if (YFl.YFl().m57048tN() != null) {
                    YFl.YFl().m57048tN().mo57056tN().post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.YFl.Sg.wN.2
                        @Override // java.lang.Runnable
                        public void run() {
                            C6105wN.YFl().m57406Sg();
                        }
                    });
                }
                qsH.YFl(yFlMo57058wN);
                boolean zYFl = (yFlMo57058wN.m57076wN() == null || TextUtils.isEmpty(yFlMo57058wN.m57076wN().YFl())) ? false : YFl(yFlMo57058wN.m57076wN().YFl());
                if (yFlMo57058wN.YFl().size() != 0) {
                    listYFl = YFl(yFlMo57058wN, yFlM57028Sg);
                    z3 = listYFl != null;
                } else {
                    listYFl = null;
                    z3 = zYFl;
                }
                if (!zYFl) {
                    List<com.bytedance.sdk.component.adexpress.YFl.p118tN.YFl.C28277YFl> listM57033Sg = m57033Sg(yFlMo57058wN, yFlM57028Sg);
                    if (listYFl == null || listM57033Sg == null) {
                        listYFl = listM57033Sg;
                    } else {
                        listYFl.addAll(listM57033Sg);
                    }
                    if (listM57033Sg == null) {
                        z4 = false;
                    }
                    if (listM57033Sg == null) {
                        this.AlY.set(false);
                    }
                    z3 = z4;
                }
                if (z3 && YFl(yFlMo57058wN)) {
                    qsH.YFl(yFlMo57058wN);
                    qsH.m57030tN();
                    m57034Sg(listYFl);
                }
                AlY();
                this.AlY.set(false);
                this.qsH.set(System.currentTimeMillis());
                m57041eT();
                return;
            }
            this.AlY.set(false);
            YFl(InterfaceC13347c3.d.b.f99516g);
        } catch (Throwable unused) {
        }
    }

    public boolean YFl(com.bytedance.sdk.component.adexpress.YFl.p118tN.YFl yFl) {
        if (yFl == null) {
            return false;
        }
        return YFl(yFl.YFl()) || YFl(yFl.m57076wN()) || YFl(yFl.m57075vc());
    }

    /* JADX INFO: renamed from: tN */
    public void m57044tN() {
        m57042nc();
    }

    /* JADX INFO: renamed from: vc */
    public com.bytedance.sdk.component.adexpress.YFl.p118tN.YFl m57045vc() {
        return qsH.m57028Sg();
    }

    /* JADX INFO: renamed from: wN */
    public boolean m57046wN() {
        return this.f64147wN;
    }
}
