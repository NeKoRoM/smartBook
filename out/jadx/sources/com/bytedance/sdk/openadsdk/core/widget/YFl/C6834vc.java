package com.bytedance.sdk.openadsdk.core.widget.YFl;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewTreeObserver;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import androidx.annotation.MainThread;
import com.bytedance.sdk.component.utils.HandlerC6128bZ;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.pDU;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.json.C14170v8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.widget.YFl.vc */
/* JADX INFO: loaded from: classes2.dex */
public class C6834vc implements HandlerC6128bZ.YFl {
    WebView AlY;
    private long Cfr;
    boolean DSW;

    /* JADX INFO: renamed from: EH */
    float f67099EH;

    /* JADX INFO: renamed from: GA */
    float f67100GA;
    String NjR;

    /* JADX INFO: renamed from: Sg */
    Wwa f67103Sg;
    boolean Wwa;
    Context YFl;
    float YoT;

    /* JADX INFO: renamed from: eT */
    float f67106eT;

    /* JADX INFO: renamed from: hQ */
    private boolean f67107hQ;

    /* JADX INFO: renamed from: lG */
    boolean f67108lG;

    /* JADX INFO: renamed from: nc */
    int f67109nc;
    float pDU;

    /* JADX INFO: renamed from: qO */
    long f67110qO;
    boolean qsH;
    long rkt;

    /* JADX INFO: renamed from: YI */
    private final Handler f67104YI = new HandlerC6128bZ(pDU.m59522Sg().getLooper(), this);

    /* JADX INFO: renamed from: tN */
    String f67111tN = "landingpage";

    /* JADX INFO: renamed from: vc */
    int f67112vc = 0;

    /* JADX INFO: renamed from: Ga */
    private final String f67101Ga = ".*\\/serp\\?sc=.*&clkt=\\d+$";
    private final String dXO = ".*\\/\\?caf_results=.*&clkt=\\d+$";

    /* JADX INFO: renamed from: bZ */
    YFl f67105bZ = new YFl() { // from class: com.bytedance.sdk.openadsdk.core.widget.YFl.vc.1
        @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6834vc.YFl
        public void YFl() {
            C6834vc c6834vc = C6834vc.this;
            c6834vc.qsH = true;
            c6834vc.m59767vc();
            C6834vc c6834vc2 = C6834vc.this;
            c6834vc2.YFl(2, c6834vc2.NjR, c6834vc2.f67109nc);
        }
    };
    GestureDetector UZM = new GestureDetector(C6707lG.YFl(), new GestureDetector.SimpleOnGestureListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.YFl.vc.2
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f3, float f4) {
            C6834vc.this.f67108lG = true;
            return false;
        }
    });

    /* JADX INFO: renamed from: wN */
    int f67113wN = C6707lG.AlY().mo59660kA();
    Map<Integer, Long> aIu = new HashMap();
    Map<Integer, Float> wXo = new HashMap();

    /* JADX INFO: renamed from: Ne */
    Map<Integer, Long> f67102Ne = new HashMap();
    List<Integer> VOe = new ArrayList();

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.widget.YFl.vc$YFl */
    /* JADX INFO: loaded from: classes6.dex */
    public interface YFl {
        void YFl();
    }

    public C6834vc(WebView webView, Wwa wwa, Context context) {
        this.f67103Sg = wwa;
        this.AlY = webView;
        this.YFl = context;
    }

    private void AlY() {
        if (DSW()) {
            return;
        }
        com.bytedance.sdk.openadsdk.pDU.YFl.YFl YFl2 = new com.bytedance.sdk.openadsdk.pDU.YFl.YFl.C28314YFl().YFl(this.NjR).YFl(this.f67109nc).AlY(this.f67106eT).m59887wN(this.YoT).m59886vc(this.f67099EH).DSW(this.f67110qO).YFl();
        Message messageObtain = Message.obtain();
        messageObtain.what = 100;
        messageObtain.obj = YFl2;
        this.f67104YI.sendMessageDelayed(messageObtain, 20L);
    }

    private void AlY(String str) {
        if (DSW()) {
            return;
        }
        C6247tN.YFl(this.f67103Sg, new com.bytedance.sdk.openadsdk.pDU.YFl.YFl.C28314YFl().YFl(this.NjR).m59882Sg(Uri.decode(str)).YFl(), this.f67111tN);
    }

    private boolean DSW() {
        int i3 = this.f67112vc + 1;
        this.f67112vc = i3;
        if (i3 > this.f67113wN) {
            return true;
        }
        return ("landingpage".equals(this.f67111tN) || "landingpage_endcard".equals(this.f67111tN) || "landingpage_split_screen".equals(this.f67111tN) || "landingpage_direct".equals(this.f67111tN)) ? false : true;
    }

    /* JADX INFO: renamed from: Sg */
    private void m59763Sg(int i3) {
        if (DSW() || this.VOe.contains(Integer.valueOf(i3))) {
            return;
        }
        this.VOe.add(Integer.valueOf(i3));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Long l2 = this.f67102Ne.get(Integer.valueOf(i3));
        C6247tN.m57904Sg(this.f67103Sg, new com.bytedance.sdk.openadsdk.pDU.YFl.YFl.C28314YFl().YFl(this.NjR).YFl(this.f67109nc).m59883nc(jElapsedRealtime - (l2 != null ? l2.longValue() : jElapsedRealtime)).YFl(), this.f67111tN);
    }

    /* JADX INFO: renamed from: Sg */
    private boolean m59764Sg(MotionEvent motionEvent) {
        this.f67100GA = motionEvent.getX();
        float y2 = motionEvent.getY();
        this.pDU = y2;
        float f3 = this.YoT;
        if (y2 - f3 == 0.0f) {
            return false;
        }
        this.f67099EH = y2 - f3;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(int i3, String str, int i4) {
        if (DSW()) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Long l2 = this.aIu.get(Integer.valueOf(i4));
        long jLongValue = l2 != null ? l2.longValue() : jElapsedRealtime;
        Float f3 = this.wXo.get(Integer.valueOf(i4));
        C6247tN.m57912tN(this.f67103Sg, new com.bytedance.sdk.openadsdk.pDU.YFl.YFl.C28314YFl().YFl(str).YFl(i4).qsH(jElapsedRealtime - jLongValue).NjR(f3 == null ? 0.0f : f3.floatValue()).m59881Sg(i3).YFl(), this.f67111tN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qsH() {
        WebBackForwardList webBackForwardListCopyBackForwardList = this.AlY.copyBackForwardList();
        if (webBackForwardListCopyBackForwardList != null) {
            this.f67109nc = webBackForwardListCopyBackForwardList.getCurrentIndex() + 1;
        }
    }

    /* JADX INFO: renamed from: tN */
    private void m59765tN(int i3) {
        if (DSW()) {
            return;
        }
        m59767vc();
        this.DSW = true;
        com.bytedance.sdk.openadsdk.pDU.YFl.YFl YFl2 = new com.bytedance.sdk.openadsdk.pDU.YFl.YFl.C28314YFl().YFl(this.NjR).YFl(this.f67109nc).YFl(this.f67106eT).m59880Sg(this.YoT).m59884tN(this.f67110qO).m59885tN(i3).YFl();
        try {
            if (this.f67107hQ) {
                WebView.HitTestResult hitTestResult = this.AlY.getHitTestResult();
                YFl2.YFl(hitTestResult.getExtra());
                YFl2.YFl(hitTestResult.getType());
            }
        } catch (Throwable unused) {
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 200;
        messageObtain.obj = YFl2;
        this.f67104YI.sendMessageDelayed(messageObtain, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @MainThread
    /* JADX INFO: renamed from: vc */
    public void m59767vc() {
        if (this.wXo.get(Integer.valueOf(this.f67109nc)) != null) {
            return;
        }
        float height = this.AlY.getHeight() / C6957GS.m60090tN(this.YFl, this.AlY.getContentHeight());
        if (height < 0.0f || height > 1.0f) {
            height = 0.0f;
        }
        this.wXo.put(Integer.valueOf(this.f67109nc), Float.valueOf(height));
    }

    /* JADX INFO: renamed from: wN */
    private boolean m59768wN() {
        try {
            int i3 = this.f67109nc;
            if (i3 == 2 || i3 == 3) {
                return Pattern.matches(".*\\/serp\\?sc=.*&clkt=\\d+$", this.NjR) || Pattern.matches(".*\\/\\?caf_results=.*&clkt=\\d+$", this.NjR);
            }
            return false;
        } catch (Throwable th) {
            YoT.YFl("WebArbitrageBehavior", th.toString());
            return false;
        }
    }

    /* JADX INFO: renamed from: Sg */
    public void m59769Sg() {
        this.AlY.getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.YFl.vc.3
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public void onWindowFocusChanged(boolean z2) {
                if (!z2) {
                    C6834vc c6834vc = C6834vc.this;
                    if (!c6834vc.qsH) {
                        c6834vc.m59767vc();
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        if (jElapsedRealtime - C6834vc.this.Cfr >= 50) {
                            C6834vc c6834vc2 = C6834vc.this;
                            c6834vc2.YFl(3, c6834vc2.NjR, c6834vc2.f67109nc);
                            C6834vc.this.Cfr = jElapsedRealtime;
                            return;
                        }
                        return;
                    }
                    c6834vc.qsH = false;
                }
                if (z2) {
                    C6834vc.this.qsH();
                    C6834vc c6834vc3 = C6834vc.this;
                    c6834vc3.aIu.put(Integer.valueOf(c6834vc3.f67109nc), Long.valueOf(SystemClock.elapsedRealtime()));
                }
            }
        });
    }

    /* JADX INFO: renamed from: Sg */
    public void m59770Sg(String str) {
        this.NjR = str;
        qsH();
        this.aIu.put(Integer.valueOf(this.f67109nc), Long.valueOf(SystemClock.elapsedRealtime()));
        this.f67102Ne.put(Integer.valueOf(this.f67109nc), Long.valueOf(SystemClock.elapsedRealtime()));
        this.f67107hQ = m59768wN();
    }

    public void YFl() {
        m59763Sg(this.f67109nc);
    }

    public void YFl(int i3) {
        float height = (i3 + this.AlY.getHeight()) / C6957GS.m60090tN(this.YFl, this.AlY.getContentHeight());
        Float f3 = this.wXo.get(Integer.valueOf(this.f67109nc));
        if (height > (f3 == null ? 0.0f : f3.floatValue())) {
            this.wXo.put(Integer.valueOf(this.f67109nc), Float.valueOf(height));
        }
    }

    @Override // com.bytedance.sdk.component.utils.HandlerC6128bZ.YFl
    public void YFl(Message message) {
        int i3 = message.what;
        com.bytedance.sdk.openadsdk.pDU.YFl.YFl yFl = (com.bytedance.sdk.openadsdk.pDU.YFl.YFl) message.obj;
        if (i3 == 100) {
            yFl.AlY(this.f67108lG ? 2 : 1);
            C6247tN.AlY(this.f67103Sg, yFl, this.f67111tN);
            this.f67108lG = false;
        } else if (i3 == 200) {
            if (this.Wwa) {
                YFl(1, yFl.m59870tN(), yFl.AlY());
            }
            yFl.m59872tN(this.Wwa ? 1 : 0);
            C6247tN.m57917wN(this.f67103Sg, yFl, this.f67111tN);
            this.DSW = false;
            this.Wwa = false;
        }
    }

    public void YFl(MotionEvent motionEvent) {
        this.UZM.onTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f67106eT = motionEvent.getX();
            this.YoT = motionEvent.getY();
            this.rkt = SystemClock.elapsedRealtime();
        } else if (action != 1) {
            if (action != 3) {
                return;
            }
            m59765tN(2);
        } else {
            this.f67110qO = SystemClock.elapsedRealtime() - this.rkt;
            if (m59764Sg(motionEvent)) {
                AlY();
            } else {
                m59765tN(1);
            }
        }
    }

    public void YFl(String str) {
        this.f67111tN = str;
    }

    /* JADX INFO: renamed from: tN */
    public YFl m59771tN() {
        return this.f67105bZ;
    }

    /* JADX INFO: renamed from: tN */
    public void m59772tN(String str) {
        if (this.DSW) {
            this.Wwa = true;
        }
        if (this.f67109nc == 1 && !TextUtils.isEmpty(str) && str.contains("query=")) {
            int iIndexOf = str.indexOf("query=") + 6;
            int iIndexOf2 = str.indexOf(C14170v8.i.f104244c, iIndexOf);
            if (iIndexOf < 0 || iIndexOf2 >= str.length() || iIndexOf2 <= iIndexOf) {
                return;
            }
            AlY(str.substring(iIndexOf, iIndexOf2));
        }
    }
}
