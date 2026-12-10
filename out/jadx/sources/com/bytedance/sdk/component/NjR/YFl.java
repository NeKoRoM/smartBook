package com.bytedance.sdk.component.NjR;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.DSW;
import com.bytedance.sdk.component.utils.HandlerC6128bZ;
import com.bytedance.sdk.component.utils.UZM;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class YFl implements View.OnTouchListener, HandlerC6128bZ.YFl {
    private final List<Integer> AlY;
    private volatile float DSW;

    /* JADX INFO: renamed from: GA */
    private int f63925GA;

    /* JADX INFO: renamed from: Sg */
    private final int f63927Sg;
    private float Wwa;
    private long YoT;
    private View.OnTouchListener aIu;

    /* JADX INFO: renamed from: eT */
    private long f63928eT;

    /* JADX INFO: renamed from: lG */
    private float f63929lG;

    /* JADX INFO: renamed from: qO */
    private String f63931qO;
    private volatile float qsH;
    private boolean rkt;

    /* JADX INFO: renamed from: tN */
    private final int f63932tN;

    /* JADX INFO: renamed from: vc */
    private final Context f63933vc;

    /* JADX INFO: renamed from: wN */
    private final int f63934wN;
    private ViewConfiguration wXo;
    private float NjR = -1.0f;

    /* JADX INFO: renamed from: nc */
    private float f63930nc = -1.0f;

    /* JADX INFO: renamed from: EH */
    private final Handler f63924EH = new HandlerC6128bZ(DSW.YFl().getLooper(), this);
    InterfaceC28273YFl YFl = new InterfaceC28273YFl() { // from class: com.bytedance.sdk.component.NjR.YFl.1
        @Override // com.bytedance.sdk.component.NjR.YFl.InterfaceC28273YFl
        public void YFl() {
            if (YFl.this.NjR == -1.0f && YFl.this.f63930nc == -1.0f && YFl.this.YoT == -1) {
                float unused = YFl.this.NjR;
                float unused2 = YFl.this.f63930nc;
                YFl yFl = YFl.this;
                yFl.NjR = yFl.DSW;
                YFl yFl2 = YFl.this;
                yFl2.f63930nc = yFl2.qsH;
                YFl yFl3 = YFl.this;
                yFl3.YoT = yFl3.f63928eT;
                YFl.this.rkt = true;
            }
            float unused3 = YFl.this.NjR;
            float unused4 = YFl.this.f63930nc;
        }

        @Override // com.bytedance.sdk.component.NjR.YFl.InterfaceC28273YFl
        public void YFl(int i3) {
            YFl.this.f63925GA = i3;
            YFl.this.m56785Sg();
        }
    };

    /* JADX INFO: renamed from: Ne */
    private int f63926Ne = -1;
    private final List<Integer> pDU = new ArrayList();

    /* JADX INFO: renamed from: com.bytedance.sdk.component.NjR.YFl$YFl, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes8.dex */
    public interface InterfaceC28273YFl {
        void YFl();

        void YFl(int i3);
    }

    public YFl(Context context, int i3, int i4, List<Integer> list, int i5) {
        this.f63933vc = context;
        if (i3 == -1) {
            this.f63927Sg = UZM.YFl(context);
        } else {
            this.f63927Sg = UZM.YFl(context, i3);
        }
        this.f63932tN = UZM.YFl(context, i4);
        this.AlY = list;
        this.f63934wN = i5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m56785Sg() {
        this.NjR = -1.0f;
        this.f63930nc = -1.0f;
        this.YoT = -1L;
    }

    private int YFl(float f3, float f4, long j3) {
        if (this.NjR == -1.0f && this.f63930nc == -1.0f && this.YoT == -1) {
            return 1;
        }
        if (!this.AlY.contains(Integer.valueOf(this.f63925GA))) {
            return 2;
        }
        if (j3 - this.YoT > this.f63934wN) {
            m56785Sg();
            return 3;
        }
        float fAbs = Math.abs(f3 - this.NjR);
        float fAbs2 = Math.abs(f4 - this.f63930nc);
        if (fAbs <= this.f63927Sg / 2.0f && fAbs2 <= this.f63932tN / 2.0f) {
            return 0;
        }
        m56785Sg();
        return 4;
    }

    private void YFl(View view, MotionEvent motionEvent, int i3, boolean z2) {
        String url;
        JSONObject jSONObject = new JSONObject();
        WebView webView = view instanceof WebView ? (WebView) view : null;
        if (webView != null) {
            try {
                url = webView.getUrl();
            } catch (Throwable unused) {
            }
        } else {
            url = "";
        }
        jSONObject.put("arbi_current_url", url);
        jSONObject.put("click_x", motionEvent.getX());
        jSONObject.put("click_y", motionEvent.getY());
        jSONObject.put("is_interceptor", i3 == 0 ? 1 : 0);
        jSONObject.put("is_first_click", z2 ? 1 : 0);
        jSONObject.put("click_timestamp", System.currentTimeMillis());
        jSONObject.put("arbi_interceptor_type", i3);
        jSONObject.put("current_url_index", this.f63925GA);
        Message messageObtain = Message.obtain();
        messageObtain.what = 100;
        messageObtain.obj = jSONObject;
        this.f63924EH.sendMessageDelayed(messageObtain, 200L);
    }

    private boolean YFl(float f3, float f4) {
        if (this.wXo == null) {
            this.wXo = ViewConfiguration.get(this.f63933vc);
        }
        if (this.f63926Ne == -1) {
            this.f63926Ne = this.wXo.getScaledTouchSlop();
        }
        return Math.abs(f3 - this.f63929lG) <= ((float) this.f63926Ne) && Math.abs(f4 - this.Wwa) <= ((float) this.f63926Ne);
    }

    public InterfaceC28273YFl YFl() {
        return this.YFl;
    }

    @Override // com.bytedance.sdk.component.utils.HandlerC6128bZ.YFl
    public void YFl(Message message) {
        int i3 = message.what;
        Object obj = message.obj;
        JSONObject jSONObject = new JSONObject();
        if (i3 == 100) {
            if (obj instanceof JSONObject) {
                jSONObject = (JSONObject) obj;
                try {
                    jSONObject.put("is_trigger_jump", this.rkt ? 1 : 0);
                    this.rkt = false;
                } catch (Throwable unused) {
                }
            }
            if (com.bytedance.sdk.component.NjR.YFl.YFl.YFl().m56789Sg() != null) {
                com.bytedance.sdk.component.NjR.YFl.YFl.YFl().m56789Sg().YFl(this.f63931qO, "arbitrage_click_event", jSONObject);
            }
        }
    }

    public void YFl(View.OnTouchListener onTouchListener) {
        this.aIu = onTouchListener;
    }

    public void YFl(String str) {
        this.f63931qO = str;
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        motionEvent.getX();
        motionEvent.getY();
        float x2 = motionEvent.getX();
        float y2 = motionEvent.getY();
        this.f63928eT = SystemClock.elapsedRealtime();
        this.DSW = x2;
        this.qsH = y2;
        if (action == 0) {
            this.f63929lG = x2;
            this.Wwa = y2;
        } else if (action == 1 && YFl(x2, y2)) {
            int iYFl = YFl(this.DSW, this.qsH, this.f63928eT);
            boolean zContains = this.pDU.contains(Integer.valueOf(this.f63925GA));
            YFl(view, motionEvent, iYFl, !zContains);
            if (!zContains) {
                this.pDU.add(Integer.valueOf(this.f63925GA));
            }
            if (iYFl == 0) {
                motionEvent.setAction(3);
            }
        }
        View.OnTouchListener onTouchListener = this.aIu;
        if (onTouchListener != null) {
            return onTouchListener.onTouch(view, motionEvent);
        }
        return false;
    }
}
