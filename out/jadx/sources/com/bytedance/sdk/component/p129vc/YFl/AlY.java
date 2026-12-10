package com.bytedance.sdk.component.p129vc.YFl;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.component.p129vc.YFl.YFl.YFl.C6167wN;
import com.bytedance.sdk.component.p129vc.YFl.p131Sg.p132Sg.C6150Sg;
import com.bytedance.sdk.component.p129vc.YFl.p131Sg.p132Sg.YFl;
import com.bytedance.sdk.component.p129vc.YFl.p131Sg.p133tN.HandlerThreadC6153tN;
import com.bytedance.sdk.component.p129vc.YFl.p137wN.AbstractRunnableC6181wN;
import com.bytedance.sdk.component.utils.C6130lG;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class AlY {
    public static final AlY YFl = new AlY();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m57519Sg(int i3) {
        if (i3 == 0) {
            YFl.m57554Sg();
        } else if (i3 == 1) {
            C6150Sg.m57552Sg();
        }
    }

    /* JADX INFO: renamed from: Sg */
    private void m57520Sg(final com.bytedance.sdk.component.p129vc.YFl.AlY.YFl yFl) {
        final InterfaceC6178wN interfaceC6178wNRkt = qsH.DSW().rkt();
        if (yFl == null || interfaceC6178wNRkt == null || qsH.DSW().m57661vc() == null || interfaceC6178wNRkt.AlY() == null) {
            return;
        }
        if (!qsH.DSW().m57655Sg()) {
            qsH.DSW().YFl(yFl);
            return;
        }
        if (YFl(qsH.DSW().m57661vc(), interfaceC6178wNRkt)) {
            qsH.DSW().YFl(yFl);
            return;
        }
        m57523tN();
        if (m57523tN()) {
            interfaceC6178wNRkt.AlY().execute(new AbstractRunnableC6181wN("dispatchEvent") { // from class: com.bytedance.sdk.component.vc.YFl.AlY.4
                @Override // java.lang.Runnable
                public void run() {
                    AlY.this.YFl(yFl, interfaceC6178wNRkt.mo57699vc());
                }
            });
        } else {
            YFl(yFl, interfaceC6178wNRkt.mo57699vc());
        }
    }

    /* JADX INFO: renamed from: Sg */
    private void m57522Sg(YFl yFl, Context context) {
        C6171tN.YFl(context, "context == null");
        C6171tN.YFl(yFl, "AdLogConfig == null");
        C6171tN.YFl(yFl.AlY(), "AdLogDepend ==null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(int i3) {
        if (i3 == 0) {
            YFl.YFl();
        } else if (i3 == 1) {
            C6150Sg.YFl();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(com.bytedance.sdk.component.p129vc.YFl.AlY.YFl yFl, int i3) {
        if (i3 == 0) {
            YFl.YFl(yFl);
        } else if (i3 == 1) {
            C6150Sg.YFl(yFl);
        }
    }

    private void YFl(YFl yFl) {
        Executor executorMo57700wN;
        if (Looper.myLooper() != Looper.getMainLooper() && com.bytedance.sdk.component.p129vc.YFl.p135tN.YFl.m57665Sg()) {
            com.bytedance.sdk.component.p129vc.YFl.p135tN.YFl.YFl();
            return;
        }
        InterfaceC6178wN interfaceC6178wNAlY = yFl.AlY();
        if (interfaceC6178wNAlY == null || !com.bytedance.sdk.component.p129vc.YFl.p135tN.YFl.m57665Sg() || (executorMo57700wN = interfaceC6178wNAlY.mo57700wN()) == null) {
            return;
        }
        executorMo57700wN.execute(new Runnable() { // from class: com.bytedance.sdk.component.vc.YFl.AlY.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.component.p129vc.YFl.p135tN.YFl.YFl();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(String str, int i3, boolean z2) {
        if (i3 == 0) {
            YFl.YFl(str);
        } else if (i3 == 1) {
            C6150Sg.YFl(str, z2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(String str, List<String> list, boolean z2, int i3, int i4, String str2) {
        if (i3 == 0) {
            YFl.YFl(str, list, z2);
        } else if (i3 == 1) {
            C6150Sg.YFl(str, list, z2, i4, str2);
        }
    }

    private boolean YFl(Context context, InterfaceC6178wN interfaceC6178wN) {
        if (context == null || interfaceC6178wN == null) {
            return false;
        }
        if (interfaceC6178wN.mo57699vc() == 2) {
            return true;
        }
        if (interfaceC6178wN.mo57699vc() == 1) {
            return interfaceC6178wN.pDU();
        }
        try {
            return C6130lG.YFl(context);
        } catch (Throwable th) {
            th.getMessage();
            return true;
        }
    }

    /* JADX INFO: renamed from: tN */
    private boolean m57523tN() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }

    /* JADX INFO: renamed from: Sg */
    public void m57524Sg() {
        final InterfaceC6178wN interfaceC6178wNRkt = qsH.DSW().rkt();
        if (interfaceC6178wNRkt == null || qsH.DSW().m57661vc() == null || interfaceC6178wNRkt.AlY() == null) {
            return;
        }
        if (!qsH.DSW().m57655Sg()) {
            qsH.DSW().m57656eT();
            return;
        }
        if (YFl(qsH.DSW().m57661vc(), interfaceC6178wNRkt)) {
            qsH.DSW().m57656eT();
        } else if (m57523tN()) {
            interfaceC6178wNRkt.AlY().execute(new AbstractRunnableC6181wN("stop") { // from class: com.bytedance.sdk.component.vc.YFl.AlY.3
                @Override // java.lang.Runnable
                public void run() {
                    AlY.this.m57519Sg(interfaceC6178wNRkt.mo57699vc());
                }
            });
        } else {
            m57519Sg(interfaceC6178wNRkt.mo57699vc());
        }
    }

    public void YFl() {
        final InterfaceC6178wN interfaceC6178wNRkt = qsH.DSW().rkt();
        if (interfaceC6178wNRkt == null || qsH.DSW().m57661vc() == null || interfaceC6178wNRkt.AlY() == null) {
            return;
        }
        if (!qsH.DSW().m57655Sg()) {
            qsH.DSW().NjR();
            return;
        }
        if (YFl(qsH.DSW().m57661vc(), interfaceC6178wNRkt)) {
            qsH.DSW().NjR();
        } else if (m57523tN()) {
            interfaceC6178wNRkt.AlY().execute(new AbstractRunnableC6181wN("start") { // from class: com.bytedance.sdk.component.vc.YFl.AlY.2
                @Override // java.lang.Runnable
                public void run() {
                    AlY.this.YFl(interfaceC6178wNRkt.mo57699vc());
                }
            });
        } else {
            YFl(interfaceC6178wNRkt.mo57699vc());
        }
    }

    public void YFl(com.bytedance.sdk.component.p129vc.YFl.AlY.YFl yFl) {
        m57520Sg(yFl);
    }

    public void YFl(YFl yFl, Context context) {
        m57522Sg(yFl, context);
        qsH.DSW().YFl(context);
        qsH.DSW().YFl(yFl.m57620nc());
        qsH.DSW().m57653Sg(yFl.DSW());
        qsH.DSW().m57660tN(yFl.qsH());
        qsH.DSW().YFl(yFl.m57618Sg());
        qsH.DSW().AlY(yFl.NjR());
        qsH.DSW().m57662wN(yFl.m57622vc());
        qsH.DSW().YFl(yFl.YFl() == null ? C6167wN.YFl : yFl.YFl());
        qsH.DSW().m57654Sg(yFl.m57619eT());
        qsH.DSW().YFl(yFl.AlY());
        qsH.DSW().YFl(yFl.m57621tN());
        qsH.DSW().YFl(yFl.m57623wN());
        HandlerThreadC6153tN.YFl(yFl.m57617GA());
        HandlerThreadC6153tN.m57603Sg(yFl.YoT());
        YFl(yFl);
    }

    public void YFl(final String str, final List<String> list, final boolean z2, Map<String, String> map, final int i3, final String str2) {
        final InterfaceC6178wN interfaceC6178wNRkt = qsH.DSW().rkt();
        if (interfaceC6178wNRkt == null || qsH.DSW().m57661vc() == null || interfaceC6178wNRkt.AlY() == null) {
            return;
        }
        if (interfaceC6178wNRkt.qsH()) {
            if (interfaceC6178wNRkt.mo57699vc() == 1) {
                if (list == null || list.isEmpty()) {
                    return;
                }
            } else if (interfaceC6178wNRkt.mo57699vc() == 0 && (TextUtils.isEmpty(str) || list == null || list.isEmpty())) {
                return;
            }
            if (qsH.DSW().m57655Sg() && !YFl(qsH.DSW().m57661vc(), interfaceC6178wNRkt)) {
                if (m57523tN()) {
                    interfaceC6178wNRkt.AlY().execute(new AbstractRunnableC6181wN("trackFailed") { // from class: com.bytedance.sdk.component.vc.YFl.AlY.5
                        @Override // java.lang.Runnable
                        public void run() {
                            AlY.this.YFl(str, (List<String>) list, z2, interfaceC6178wNRkt.mo57699vc(), i3, str2);
                        }
                    });
                    return;
                } else {
                    YFl(str, list, z2, interfaceC6178wNRkt.mo57699vc(), i3, str2);
                    return;
                }
            }
            qsH.DSW().YFl(str, list, z2, map, i3, str2);
        }
    }

    public void YFl(final String str, final boolean z2) {
        final InterfaceC6178wN interfaceC6178wNRkt = qsH.DSW().rkt();
        if (interfaceC6178wNRkt == null || qsH.DSW().m57661vc() == null || interfaceC6178wNRkt.AlY() == null || !interfaceC6178wNRkt.qsH()) {
            return;
        }
        if (interfaceC6178wNRkt.mo57699vc() == 0 && TextUtils.isEmpty(str)) {
            return;
        }
        if (!qsH.DSW().m57655Sg() || YFl(qsH.DSW().m57661vc(), interfaceC6178wNRkt)) {
            qsH.DSW().YFl(str, z2);
        } else if (m57523tN()) {
            interfaceC6178wNRkt.AlY().execute(new AbstractRunnableC6181wN("trackFailed") { // from class: com.bytedance.sdk.component.vc.YFl.AlY.6
                @Override // java.lang.Runnable
                public void run() {
                    AlY.this.YFl(str, interfaceC6178wNRkt.mo57699vc(), z2);
                }
            });
        } else {
            YFl(str, interfaceC6178wNRkt.mo57699vc(), z2);
        }
    }

    public void YFl(boolean z2) {
        qsH.DSW().YFl(z2);
    }
}
