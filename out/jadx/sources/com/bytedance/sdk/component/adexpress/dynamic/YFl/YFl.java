package com.bytedance.sdk.component.adexpress.dynamic.YFl;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.InterfaceC6075tN;
import com.bytedance.sdk.component.adexpress.YFl.p117Sg.C5991Sg;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.C6004vc;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.InterfaceC6029GS;
import com.bytedance.sdk.component.adexpress.dynamic.p121vc.InterfaceC6066Sg;
import com.bytedance.sdk.component.adexpress.dynamic.p122wN.qsH;
import com.bytedance.sdk.component.adexpress.p116Sg.AlY;
import com.bytedance.sdk.component.adexpress.p116Sg.C5982GA;
import com.bytedance.sdk.component.adexpress.p116Sg.DSW;
import com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5984eT;
import com.bytedance.sdk.component.adexpress.p116Sg.pDU;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class YFl implements AlY<DynamicRootView>, InterfaceC5984eT {
    private DSW AlY;
    private ScheduledFuture<?> DSW;

    /* JADX INFO: renamed from: Sg */
    private qsH f64283Sg;
    private DynamicRootView YFl;
    private AtomicBoolean qsH = new AtomicBoolean(false);

    /* JADX INFO: renamed from: tN */
    private Context f64284tN;

    /* JADX INFO: renamed from: vc */
    private C5982GA f64285vc;

    /* JADX INFO: renamed from: wN */
    private com.bytedance.sdk.component.adexpress.p116Sg.qsH f64286wN;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.YFl.YFl$YFl, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes11.dex */
    private class RunnableC28278YFl implements Runnable {

        /* JADX INFO: renamed from: Sg */
        private int f64288Sg;

        public RunnableC28278YFl(int i3) {
            this.f64288Sg = i3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f64288Sg == 2) {
                YFl.this.YFl.callBackRenderFail(YFl.this.f64283Sg instanceof com.bytedance.sdk.component.adexpress.dynamic.p122wN.DSW ? 127 : 117, null);
            }
        }
    }

    public YFl(Context context, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z2, qsH qsh, C5982GA c5982ga, com.bytedance.sdk.component.adexpress.dynamic.p121vc.YFl yFl) {
        this.f64284tN = context;
        DynamicRootView dynamicRootView = new DynamicRootView(context, themeStatusBroadcastReceiver, z2, c5982ga, yFl);
        this.YFl = dynamicRootView;
        this.f64283Sg = qsh;
        this.f64285vc = c5982ga;
        dynamicRootView.setRenderListener(this);
        this.f64285vc = c5982ga;
    }

    private boolean DSW() {
        DynamicRootView dynamicRootView = this.YFl;
        return (dynamicRootView == null || dynamicRootView.getChildCount() == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m57295Sg(com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh) {
        float fDSW;
        float fM57293vc;
        List<com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH> listM57165eT;
        if (qsh == null) {
            return;
        }
        List<com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH> listM57165eT2 = qsh.m57165eT();
        if (listM57165eT2 == null || listM57165eT2.size() <= 0) {
            fDSW = 0.0f;
        } else {
            fDSW = 0.0f;
            for (com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh2 : listM57165eT2) {
                if (qsh2.DSW() > qsh.DSW() - qsh2.NjR() || (listM57165eT = qsh2.m57165eT()) == null || listM57165eT.size() <= 0) {
                    fM57293vc = 0.0f;
                } else {
                    fM57293vc = 0.0f;
                    for (com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh3 : listM57165eT) {
                        if (qsh3.m57167nc().m57288Sg().equals("logo-union")) {
                            fM57293vc = qsh3.m57167nc().m57293vc();
                            fDSW = (((-fM57293vc) + qsh.DSW()) - qsh2.DSW()) + qsh2.m57167nc().m57294wN().m57201PT();
                        }
                    }
                }
                m57295Sg(qsh2);
                if (fM57293vc <= -15.0f) {
                    qsh2.m57173vc(qsh2.NjR() - fM57293vc);
                    qsh2.AlY(qsh2.DSW() + fM57293vc);
                    for (com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh4 : qsh2.m57165eT()) {
                        qsh4.AlY(qsh4.DSW() - fM57293vc);
                    }
                }
            }
        }
        com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qshYoT = qsh.YoT();
        if (qshYoT == null) {
            return;
        }
        float fM57172vc = qsh.m57172vc() - qshYoT.m57172vc();
        float fDSW2 = qsh.DSW() - qshYoT.DSW();
        qsh.m57170tN(fM57172vc);
        qsh.AlY(fDSW2);
        if (fDSW > 0.0f) {
            qsh.AlY(qsh.DSW() - fDSW);
            qsh.m57173vc(qsh.NjR() + fDSW);
            for (com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh5 : qsh.m57165eT()) {
                qsh5.AlY(qsh5.DSW() + fDSW);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void YFl(View view) {
        if (view == 0) {
            return;
        }
        if (view instanceof ViewGroup) {
            int i3 = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i3 >= viewGroup.getChildCount()) {
                    break;
                }
                YFl(viewGroup.getChildAt(i3));
                i3++;
            }
        }
        if (view instanceof InterfaceC6029GS) {
            ((InterfaceC6029GS) view).mo57304Sg();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh) {
        List<com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH> listM57165eT;
        if (qsh == null || (listM57165eT = qsh.m57165eT()) == null || listM57165eT.size() <= 0) {
            return;
        }
        Collections.sort(listM57165eT, new Comparator<com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH>() { // from class: com.bytedance.sdk.component.adexpress.dynamic.YFl.YFl.3
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
            public int compare(com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh2, com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh3) {
                C6004vc c6004vcM57294wN = qsh2.m57167nc().m57294wN();
                C6004vc c6004vcM57294wN2 = qsh3.m57167nc().m57294wN();
                if (c6004vcM57294wN == null || c6004vcM57294wN2 == null) {
                    return 0;
                }
                return c6004vcM57294wN.qjy() >= c6004vcM57294wN2.qjy() ? 1 : -1;
            }
        });
        for (com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh2 : listM57165eT) {
            if (qsh2 != null) {
                YFl(qsh2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qsH() {
        try {
            ScheduledFuture<?> scheduledFuture = this.DSW;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.DSW.cancel(false);
            this.DSW = null;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tN */
    public void m57299tN(com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh) {
        if (qsh == null) {
            this.YFl.callBackRenderFail(this.f64283Sg instanceof com.bytedance.sdk.component.adexpress.dynamic.p122wN.DSW ? 123 : 113, "layoutUnit is null");
            return;
        }
        this.f64285vc.m56952wN().AlY(mo56938tN());
        try {
            this.YFl.render(qsh, mo56938tN());
        } catch (Exception e3) {
            int i3 = this.f64283Sg instanceof com.bytedance.sdk.component.adexpress.dynamic.p122wN.DSW ? 128 : 118;
            this.YFl.callBackRenderFail(i3, "exception is " + e3.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vc */
    public void m57301vc() {
        this.f64285vc.m56952wN().mo56980Sg(mo56938tN());
        JSONObject jSONObjectM56950tN = this.f64285vc.m56950tN();
        if (C5991Sg.YFl(jSONObjectM56950tN)) {
            this.f64283Sg.YFl(new InterfaceC6066Sg() { // from class: com.bytedance.sdk.component.adexpress.dynamic.YFl.YFl.2
                @Override // com.bytedance.sdk.component.adexpress.dynamic.p121vc.InterfaceC6066Sg
                public void YFl(final com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh) {
                    YFl.this.qsH();
                    YFl.this.f64285vc.m56952wN().mo56982tN(YFl.this.mo56938tN());
                    YFl.this.YFl(qsh);
                    YFl.this.m57295Sg(qsh);
                    if (Looper.getMainLooper() == Looper.myLooper()) {
                        YFl.this.m57299tN(qsh);
                    } else {
                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.YFl.YFl.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                YFl.this.m57299tN(qsh);
                            }
                        });
                    }
                    if (YFl.this.YFl == null || qsh == null) {
                        return;
                    }
                    YFl.this.YFl.setBgColor(qsh.YFl());
                    YFl.this.YFl.setBgMaterialCenterCalcColor(qsh.m57160Sg());
                }
            });
            this.f64283Sg.YFl(this.f64285vc);
            return;
        }
        int i3 = this.f64283Sg instanceof com.bytedance.sdk.component.adexpress.dynamic.p122wN.DSW ? 123 : 113;
        DynamicRootView dynamicRootView = this.YFl;
        StringBuilder sb = new StringBuilder("data null is ");
        sb.append(jSONObjectM56950tN == null);
        dynamicRootView.callBackRenderFail(i3, sb.toString());
    }

    public DynamicRootView AlY() {
        return this.YFl;
    }

    /* JADX INFO: renamed from: Sg */
    public void mo57303Sg() {
        YFl(mo56939wN());
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.AlY
    /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
    public DynamicRootView mo56939wN() {
        return AlY();
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5984eT
    public void YFl(View view, int i3, InterfaceC6075tN interfaceC6075tN) {
        com.bytedance.sdk.component.adexpress.p116Sg.qsH qsh = this.f64286wN;
        if (qsh != null) {
            qsh.YFl(view, i3, interfaceC6075tN);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.AlY
    public void YFl(DSW dsw) {
        this.AlY = dsw;
        int iM56951vc = this.f64285vc.m56951vc();
        if (iM56951vc < 0) {
            this.YFl.callBackRenderFail(this.f64283Sg instanceof com.bytedance.sdk.component.adexpress.dynamic.p122wN.DSW ? 127 : 117, "time is ".concat(String.valueOf(iM56951vc)));
            return;
        }
        this.DSW = com.bytedance.sdk.component.adexpress.AlY.AlY.YFl(new RunnableC28278YFl(2), iM56951vc, TimeUnit.MILLISECONDS);
        if (Looper.getMainLooper() != Looper.myLooper() || this.f64285vc.NjR() > 0) {
            com.bytedance.sdk.component.utils.DSW.m57468Sg().postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.YFl.YFl.1
                @Override // java.lang.Runnable
                public void run() {
                    YFl.this.m57301vc();
                }
            }, this.f64285vc.NjR());
        } else {
            m57301vc();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5984eT
    public void YFl(pDU pdu) {
        if (this.qsH.get()) {
            return;
        }
        this.qsH.set(true);
        if (!pdu.m57004tN() || !DSW()) {
            this.AlY.YFl(pdu.m57000eT(), pdu.m57001nc());
            return;
        }
        this.YFl.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.AlY.YFl(mo56939wN(), pdu);
    }

    public void YFl(com.bytedance.sdk.component.adexpress.p116Sg.qsH qsh) {
        this.f64286wN = qsh;
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.AlY
    /* JADX INFO: renamed from: tN */
    public int mo56938tN() {
        return this.f64283Sg instanceof com.bytedance.sdk.component.adexpress.dynamic.p122wN.DSW ? 3 : 2;
    }
}
