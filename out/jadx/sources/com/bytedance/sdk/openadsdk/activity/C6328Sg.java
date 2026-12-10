package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.C5500Sg;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.YFl.p154tN.InterfaceC6314Sg;
import com.bytedance.sdk.openadsdk.YoT.qsH;
import com.bytedance.sdk.openadsdk.component.reward.C6576wN;
import com.bytedance.sdk.openadsdk.component.reward.YoT;
import com.bytedance.sdk.openadsdk.component.reward.top.C6564tN;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.model.C6719qO;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.p176wN.C6824tN;
import com.bytedance.sdk.openadsdk.core.pDU;
import com.bytedance.sdk.openadsdk.core.settings.rkt;
import com.bytedance.sdk.openadsdk.p149GA.C6270eT;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.InterfaceC6975eT;
import com.bytedance.sdk.openadsdk.utils.RunnableC6985vc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.activity.Sg */
/* JADX INFO: loaded from: classes13.dex */
public class C6328Sg {

    /* JADX INFO: renamed from: Sg */
    private static com.bytedance.sdk.openadsdk.YFl.p155wN.YFl f65325Sg;

    /* JADX INFO: renamed from: tN */
    private static InterfaceC6314Sg f65326tN;
    private com.bytedance.sdk.openadsdk.YFl.p155wN.YFl DSW;

    /* JADX INFO: renamed from: EH */
    private C6824tN f65327EH;

    /* JADX INFO: renamed from: GA */
    private C6824tN f65328GA;

    /* JADX INFO: renamed from: Ne */
    private boolean f65329Ne;
    private boolean NjR;
    private Runnable UZM;
    private boolean VOe;
    private Bundle Wwa;
    public InterfaceC6975eT YFl;

    /* JADX INFO: renamed from: YI */
    private final qsH f65330YI;
    private int YoT;
    private C6564tN aIu;

    /* JADX INFO: renamed from: bZ */
    private int f65331bZ;

    /* JADX INFO: renamed from: eT */
    private AbstractC6421vc f65332eT;

    /* JADX INFO: renamed from: lG */
    private int f65333lG;

    /* JADX INFO: renamed from: nc */
    private Activity f65334nc;
    private C6420tN pDU;

    /* JADX INFO: renamed from: qO */
    private C6270eT f65335qO;
    private InterfaceC6314Sg qsH;
    private com.bytedance.sdk.openadsdk.core.p176wN.qsH rkt;

    /* JADX INFO: renamed from: wN */
    private final Wwa f65337wN;
    private Sg wXo;
    private final List<AbstractC6421vc> AlY = new ArrayList();

    /* JADX INFO: renamed from: vc */
    private final Bundle f65336vc = new Bundle();

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.activity.Sg$AlY */
    /* JADX INFO: loaded from: classes6.dex */
    static class AlY extends Sg {
        private int DSW;
        private boolean qsH;

        /* JADX INFO: renamed from: vc */
        private final int f65346vc;

        public AlY(C6328Sg c6328Sg, Wwa wwa, C6564tN c6564tN) {
            super(c6328Sg, wwa, c6564tN);
            this.f65346vc = C6707lG.AlY().mo59630Ga(String.valueOf(wwa.mo59319kU())).f66990vc;
        }

        @Override // com.bytedance.sdk.openadsdk.activity.C6328Sg.Sg
        protected int YFl(Wwa wwa) {
            return C6707lG.AlY().mo59654eT(String.valueOf(wwa.mo59319kU()));
        }

        @Override // com.bytedance.sdk.openadsdk.activity.C6328Sg.Sg
        public void YFl(int i3) {
            boolean z2 = this.f65351wN == 0;
            int i4 = this.AlY;
            super.YFl(i3);
            if (!z2) {
                if (this.f65349tN < i4) {
                    this.DSW = (int) ((1.0f - (this.f65346vc / 100.0f)) * this.AlY);
                }
            } else if (this.f65351wN == 1) {
                this.DSW = 3;
            } else {
                this.DSW = (int) ((1.0f - (this.f65346vc / 100.0f)) * this.f65349tN);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.activity.C6328Sg.Sg, android.os.Handler.Callback
        public boolean handleMessage(@NonNull Message message) {
            if (!this.qsH && this.AlY <= this.DSW) {
                this.qsH = true;
                AbstractC6421vc abstractC6421vcWwa = this.YFl.Wwa();
                if (abstractC6421vcWwa instanceof C6422wN) {
                    ((C6422wN) abstractC6421vcWwa).m58215Ne();
                }
            }
            super.handleMessage(message);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.activity.Sg$Sg */
    /* JADX INFO: loaded from: classes14.dex */
    static abstract class Sg implements Handler.Callback {
        protected int AlY;
        private final C6564tN DSW;
        private boolean NjR;

        /* JADX INFO: renamed from: Sg */
        protected final Wwa f65347Sg;
        protected final C6328Sg YFl;

        /* JADX INFO: renamed from: nc */
        private boolean f65348nc;
        private final Context qsH;

        /* JADX INFO: renamed from: tN */
        protected float f65349tN;

        /* JADX INFO: renamed from: vc */
        private final Handler f65350vc = new Handler(Looper.getMainLooper(), this);

        /* JADX INFO: renamed from: wN */
        protected int f65351wN;

        public Sg(C6328Sg c6328Sg, Wwa wwa, C6564tN c6564tN) {
            this.YFl = c6328Sg;
            this.f65347Sg = wwa;
            this.DSW = c6564tN;
            this.qsH = c6564tN.getContext();
            this.AlY = YFl(wwa);
        }

        private void AlY() {
            if (this.YFl.m58063qO()) {
                this.DSW.showSkipButton();
                this.NjR = true;
            } else {
                this.f65348nc = true;
                this.DSW.showCloseButton();
            }
        }

        /* JADX INFO: renamed from: Sg */
        public void m58078Sg() {
            if (this.AlY < 0 || this.NjR || this.f65348nc) {
                return;
            }
            this.f65350vc.removeMessages(this.f65351wN);
            this.f65350vc.sendEmptyMessage(this.f65351wN);
        }

        protected abstract int YFl(Wwa wwa);

        public void YFl() {
            this.f65350vc.removeMessages(this.f65351wN);
        }

        public void YFl(int i3) {
            if (this.NjR || this.f65348nc) {
                return;
            }
            float f3 = i3;
            this.f65349tN = f3;
            if (f3 <= this.AlY) {
                this.f65351wN = 2;
                this.AlY = (int) f3;
            } else if (this.f65351wN == 0) {
                this.f65351wN = 2;
            }
            this.f65350vc.removeCallbacksAndMessages(null);
            this.f65350vc.sendEmptyMessage(this.f65351wN);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(@NonNull Message message) {
            int i3 = message.what;
            if (i3 == 1) {
                if (this.AlY > 0) {
                    C6564tN c6564tN = this.DSW;
                    Context context = this.qsH;
                    int iM57502Sg = C6133qO.m57502Sg(context, "tt_reward_full_skip");
                    int i4 = this.AlY;
                    this.AlY = i4 - 1;
                    c6564tN.setSkipText(context.getString(iM57502Sg, Integer.valueOf(i4)));
                    if (this.AlY >= 0) {
                        this.f65350vc.removeMessages(message.what);
                        this.f65350vc.sendEmptyMessageDelayed(message.what, 1000L);
                    }
                } else {
                    AlY();
                }
            } else if (i3 == 2) {
                if (this.AlY > 0) {
                    C6564tN c6564tN2 = this.DSW;
                    StringBuilder sb = new StringBuilder();
                    int i5 = this.AlY;
                    this.AlY = i5 - 1;
                    sb.append(i5);
                    sb.append("s");
                    c6564tN2.setSkipText(sb.toString());
                    if (this.AlY >= 0) {
                        this.f65350vc.removeMessages(message.what);
                        this.f65350vc.sendEmptyMessageDelayed(message.what, 1000L);
                    }
                } else {
                    AlY();
                }
            }
            return true;
        }

        /* JADX INFO: renamed from: tN */
        public void m58079tN() {
            this.f65350vc.removeMessages(this.f65351wN);
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.activity.Sg$YFl */
    /* JADX INFO: loaded from: classes9.dex */
    static class YFl extends Sg {
        public YFl(C6328Sg c6328Sg, Wwa wwa, C6564tN c6564tN) {
            super(c6328Sg, wwa, c6564tN);
        }

        @Override // com.bytedance.sdk.openadsdk.activity.C6328Sg.Sg
        protected int YFl(Wwa wwa) {
            return C6707lG.AlY().mo59674qO(String.valueOf(wwa.mo59319kU()));
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.activity.Sg$tN */
    /* JADX INFO: loaded from: classes8.dex */
    private static class tN implements Runnable {
        private final Wwa YFl;

        public tN(Wwa wwa) {
            this.YFl = wwa;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.YFl.TMt()) {
                YoT.YFl(C6707lG.YFl()).YFl(this.YFl.mo59342pq());
            } else {
                C6576wN.YFl(C6707lG.YFl()).YFl(this.YFl.mo59342pq());
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.activity.Sg$wN */
    /* JADX INFO: loaded from: classes11.dex */
    public static class wN {
        public boolean AlY;

        /* JADX INFO: renamed from: Sg */
        public final int f65352Sg;
        public final Bundle YFl = new Bundle();

        /* JADX INFO: renamed from: tN */
        public boolean f65353tN;

        public wN(int i3) {
            this.f65352Sg = i3;
        }
    }

    public C6328Sg(Activity activity, Wwa wwa) {
        com.bytedance.sdk.openadsdk.core.model.YFl yFlM59471rQ;
        List<Wwa> listM59407tN;
        this.f65337wN = wwa;
        this.f65334nc = activity;
        this.f65330YI = new qsH(activity.getApplicationContext());
        int i3 = 0;
        if ((wwa instanceof C6719qO) && (yFlM59471rQ = ((C6719qO) wwa).m59471rQ()) != null) {
            boolean zM59405eT = yFlM59471rQ.m59405eT();
            this.NjR = zM59405eT;
            if (zM59405eT) {
                if (!rkt.JwO().IXB()) {
                    this.NjR = false;
                }
                if (this.NjR && (listM59407tN = yFlM59471rQ.m59407tN()) != null) {
                    Iterator<Wwa> it = listM59407tN.iterator();
                    while (it.hasNext()) {
                        this.AlY.add(YFl(this, it.next(), i3));
                        this.f65331bZ++;
                        i3++;
                    }
                }
            }
        }
        if (this.AlY.isEmpty() && !C6711Ne.m59219tN(wwa)) {
            this.AlY.add(YFl(this, wwa, i3));
            i3++;
        }
        if (rkt.JwO().pDU(String.valueOf(wwa.mo59319kU())) || C6711Ne.m59219tN(wwa)) {
            this.AlY.add(new C6420tN(this, wwa, i3));
        } else if (YFl()) {
            this.YFl = RunnableC6985vc.YFl(activity, new RunnableC6985vc.YFl() { // from class: com.bytedance.sdk.openadsdk.activity.Sg.1
                @Override // com.bytedance.sdk.openadsdk.utils.RunnableC6985vc.YFl
                /* JADX INFO: renamed from: Sg */
                public void mo58077Sg() {
                    if (C6328Sg.this.aIu != null) {
                        C6328Sg.this.aIu.setSkipInvisiable();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.utils.RunnableC6985vc.YFl
                public View YFl() {
                    if (C6328Sg.this.aIu != null) {
                        return C6328Sg.this.aIu.getCloseButton();
                    }
                    return null;
                }
            });
        }
    }

    /* JADX INFO: renamed from: Sg */
    private void m58062Sg(AbstractC6421vc abstractC6421vc, wN wNVar) {
        if (this.f65334nc == null) {
            return;
        }
        m58067Sg();
        if (abstractC6421vc == null) {
            AbstractC6421vc abstractC6421vc2 = this.f65332eT;
            int i3 = abstractC6421vc2 != null ? abstractC6421vc2.NjR + 1 : 0;
            if (i3 < this.AlY.size()) {
                abstractC6421vc = this.AlY.get(i3);
            }
            if (abstractC6421vc == null) {
                YFl(this.f65332eT);
                return;
            }
        }
        AbstractC6421vc abstractC6421vc3 = this.f65332eT;
        if (abstractC6421vc3 != null) {
            if (abstractC6421vc3 == abstractC6421vc) {
                return;
            }
            abstractC6421vc3.mo58203wN(this.f65334nc);
            this.f65332eT.mo58058tN(this.f65334nc);
            View viewYFl = this.f65332eT.YFl();
            if (viewYFl != null) {
                this.f65327EH.removeView(viewYFl);
            }
            this.f65332eT.mo58196EH();
            this.f65332eT.f65539nc = false;
        }
        abstractC6421vc.f65539nc = true;
        abstractC6421vc.YFl(this.f65334nc, wNVar);
        View viewYFl2 = abstractC6421vc.YFl();
        if (viewYFl2 != null) {
            ViewParent parent = viewYFl2.getParent();
            if (parent != null) {
                if (parent == this.f65327EH) {
                    viewYFl2.setVisibility(0);
                } else if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(viewYFl2);
                }
            }
            if (viewYFl2.getParent() == null) {
                this.f65327EH.addView(viewYFl2, new ViewGroup.LayoutParams(-1, -1));
            }
            if (this.f65334nc.getWindow().getContainer() == null) {
                this.f65334nc.setContentView(this.f65328GA);
            }
        }
        AbstractC6421vc abstractC6421vc4 = this.f65332eT;
        this.f65332eT = abstractC6421vc;
        YFl(abstractC6421vc4, abstractC6421vc, wNVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AbstractC6421vc Wwa() {
        return this.f65332eT;
    }

    private static AbstractC6421vc YFl(C6328Sg c6328Sg, Wwa wwa, int i3) {
        boolean zTMt = wwa.TMt();
        AdSlot adSlotMo59342pq = wwa.mo59342pq();
        if (adSlotMo59342pq != null) {
            zTMt = adSlotMo59342pq.getDurationSlotType() == 7;
        }
        return zTMt ? new C6422wN(c6328Sg, wwa, i3) : new com.bytedance.sdk.openadsdk.activity.AlY(c6328Sg, wwa, i3);
    }

    private void YFl(AbstractC6421vc abstractC6421vc, AbstractC6421vc abstractC6421vc2, wN wNVar) {
        if (this.NjR) {
            boolean z2 = abstractC6421vc2 instanceof com.bytedance.sdk.openadsdk.activity.YFl;
            if (z2) {
                this.YoT++;
                YFl(0.0f);
                if (this.wXo == null) {
                    if (abstractC6421vc2 instanceof com.bytedance.sdk.openadsdk.activity.AlY) {
                        this.wXo = new YFl(this, this.f65337wN, this.aIu);
                    } else {
                        this.wXo = new AlY(this, this.f65337wN, this.aIu);
                    }
                }
                int iM55713H = 0;
                for (int i3 = abstractC6421vc2.NjR; i3 < this.AlY.size(); i3++) {
                    AbstractC6421vc abstractC6421vc3 = this.AlY.get(i3);
                    if (abstractC6421vc3 instanceof C6420tN) {
                        break;
                    }
                    C5500Sg c5500SgBPI = abstractC6421vc3.qsH.BPI();
                    iM55713H = c5500SgBPI != null ? (int) (((double) iM55713H) + c5500SgBPI.m55713H()) : (int) (((long) iM55713H) + 10);
                }
                this.wXo.YFl(iM55713H);
                InterfaceC6975eT interfaceC6975eT = this.YFl;
                if (interfaceC6975eT != null && abstractC6421vc == null) {
                    interfaceC6975eT.YFl(iM55713H * 1000);
                }
            } else if (abstractC6421vc2 instanceof C6420tN) {
                C6270eT c6270eT = this.f65335qO;
                if (c6270eT != null) {
                    C6957GS.DSW(c6270eT);
                    this.f65335qO = null;
                }
                C6564tN c6564tN = this.aIu;
                if (c6564tN != null) {
                    C6957GS.DSW(c6564tN);
                    C6957GS.DSW(this.aIu.getITopLayout());
                    this.aIu = null;
                }
                Sg sg = this.wXo;
                if (sg != null) {
                    sg.m58079tN();
                }
                if (abstractC6421vc instanceof C6422wN) {
                    ((C6422wN) abstractC6421vc).m58215Ne();
                }
                InterfaceC6975eT interfaceC6975eT2 = this.YFl;
                if (interfaceC6975eT2 != null) {
                    interfaceC6975eT2.mo60168tN();
                }
            }
            if (z2) {
                this.rkt.setText(this.f65334nc.getString(C6133qO.m57502Sg(C6707lG.YFl(), "tt_multiple_ad_indicator"), Integer.valueOf(abstractC6421vc2.NjR + 1), Integer.valueOf(this.f65331bZ)));
            } else {
                this.rkt.setVisibility(8);
            }
        }
        for (int i4 = abstractC6421vc != null ? abstractC6421vc.NjR : 0; i4 < this.AlY.size(); i4++) {
            this.AlY.get(i4).YFl(abstractC6421vc, abstractC6421vc2, wNVar);
        }
        abstractC6421vc2.YFl(this.f65334nc, this.Wwa);
        int i5 = this.f65333lG;
        if (i5 == 2) {
            abstractC6421vc2.AlY(this.f65334nc);
            return;
        }
        if (i5 == 3) {
            abstractC6421vc2.AlY(this.f65334nc);
            abstractC6421vc2.mo58199Sg(this.f65334nc);
        } else if (i5 == 4) {
            abstractC6421vc2.mo58203wN(this.f65334nc);
        } else {
            if (i5 != 5) {
                return;
            }
            abstractC6421vc2.mo58058tN(this.f65334nc);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: qO */
    public boolean m58063qO() {
        if (this.AlY.isEmpty()) {
            return false;
        }
        List<AbstractC6421vc> list = this.AlY;
        return list.get(list.size() - 1) instanceof C6420tN;
    }

    public void AlY() {
        AbstractC6421vc abstractC6421vc = this.f65332eT;
        if (abstractC6421vc != null) {
            abstractC6421vc.mo58200lG();
        }
    }

    public void AlY(TTAdActivity tTAdActivity) {
        this.f65333lG = 5;
        AbstractC6421vc abstractC6421vc = this.f65332eT;
        if (abstractC6421vc != null) {
            abstractC6421vc.mo58058tN(tTAdActivity);
        }
    }

    public C6564tN DSW() {
        return this.aIu;
    }

    /* JADX INFO: renamed from: EH */
    public boolean m58065EH() {
        return this.f65329Ne;
    }

    /* JADX INFO: renamed from: GA */
    public boolean m58066GA() {
        return this.VOe;
    }

    public Bundle NjR() {
        return this.f65336vc;
    }

    /* JADX INFO: renamed from: Sg */
    public int m58067Sg() {
        AbstractC6421vc abstractC6421vc = this.f65332eT;
        if (abstractC6421vc != null) {
            return abstractC6421vc.NjR;
        }
        return -1;
    }

    /* JADX INFO: renamed from: Sg */
    public void m58068Sg(TTAdActivity tTAdActivity) {
        this.f65333lG = 3;
        AbstractC6421vc abstractC6421vc = this.f65332eT;
        if (abstractC6421vc != null) {
            abstractC6421vc.mo58199Sg(tTAdActivity);
        }
        Sg sg = this.wXo;
        if (sg != null) {
            sg.m58078Sg();
        }
        InterfaceC6975eT interfaceC6975eT = this.YFl;
        if (interfaceC6975eT != null) {
            interfaceC6975eT.YFl();
        }
    }

    public void YFl(float f3) {
        C6270eT c6270eT = this.f65335qO;
        if (c6270eT == null) {
            return;
        }
        c6270eT.setProgress(f3);
        if (f3 == 0.0f && this.f65335qO.getVisibility() == 0) {
            this.f65335qO.setVisibility(4);
        } else {
            if (f3 <= 0.0f || this.f65335qO.getVisibility() == 0) {
                return;
            }
            this.f65335qO.setVisibility(0);
        }
    }

    public void YFl(int i3) {
        Sg sg = this.wXo;
        if (sg == null) {
            return;
        }
        if (i3 == 2) {
            sg.YFl();
            InterfaceC6975eT interfaceC6975eT = this.YFl;
            if (interfaceC6975eT != null) {
                interfaceC6975eT.mo60167Sg();
                return;
            }
            return;
        }
        if (i3 == 1) {
            sg.m58078Sg();
            InterfaceC6975eT interfaceC6975eT2 = this.YFl;
            if (interfaceC6975eT2 != null) {
                interfaceC6975eT2.YFl();
            }
        }
    }

    public void YFl(Activity activity) {
        AbstractC6421vc abstractC6421vc = this.f65332eT;
        if (abstractC6421vc != null) {
            abstractC6421vc.YFl(activity);
        }
    }

    public void YFl(View view) {
        if (view.getParent() != null) {
            return;
        }
        view.setVisibility(4);
        this.f65327EH.addView(view, 0);
    }

    public void YFl(TTAdActivity tTAdActivity) {
        this.f65333lG = 2;
        AbstractC6421vc abstractC6421vc = this.f65332eT;
        if (abstractC6421vc != null) {
            abstractC6421vc.AlY(tTAdActivity);
        }
    }

    public void YFl(TTAdActivity tTAdActivity, Bundle bundle) {
        com.bytedance.sdk.openadsdk.YFl.p155wN.YFl yFl = this.DSW;
        if (yFl != null) {
            f65325Sg = yFl;
            return;
        }
        InterfaceC6314Sg interfaceC6314Sg = this.qsH;
        if (interfaceC6314Sg != null) {
            f65326tN = interfaceC6314Sg;
        }
    }

    public void YFl(TTAdActivity tTAdActivity, Bundle bundle, com.bytedance.sdk.openadsdk.YFl.p155wN.YFl yFl, InterfaceC6314Sg interfaceC6314Sg) {
        this.Wwa = bundle;
        this.f65333lG = 1;
        C6824tN c6824tN = new C6824tN(tTAdActivity);
        this.f65328GA = c6824tN;
        c6824tN.setFitsSystemWindows(true);
        C6824tN c6824tN2 = new C6824tN(tTAdActivity);
        this.f65327EH = c6824tN2;
        this.f65328GA.addView(c6824tN2, new FrameLayout.LayoutParams(-1, -1));
        if (this.NjR) {
            this.f65335qO = new C6270eT(tTAdActivity);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, C6957GS.m60090tN(tTAdActivity, 2.0f));
            layoutParams.gravity = 80;
            this.f65328GA.addView(this.f65335qO, layoutParams);
            com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(tTAdActivity);
            this.rkt = qsh;
            qsh.setTextColor(-1);
            this.rkt.setTextSize(15.0f);
            this.rkt.setShadowLayer(1.0f, 0.0f, 1.0f, -16777216);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams2.topMargin = C6957GS.m60090tN(tTAdActivity, 60.0f);
            layoutParams2.rightMargin = C6957GS.m60090tN(tTAdActivity, 16.0f);
            layoutParams2.gravity = 8388661;
            this.f65328GA.addView(this.rkt, layoutParams2);
            C6564tN c6564tN = new C6564tN(tTAdActivity);
            this.aIu = c6564tN;
            this.f65328GA.addView(c6564tN, new FrameLayout.LayoutParams(-1, -2));
            this.aIu.YFl(this.f65337wN);
            this.aIu.setShowDislike(true);
        }
        this.DSW = yFl;
        this.qsH = interfaceC6314Sg;
        if (yFl == null && bundle != null) {
            this.DSW = f65325Sg;
            f65325Sg = null;
        }
        if (interfaceC6314Sg == null && bundle != null) {
            this.qsH = f65326tN;
            f65326tN = null;
        }
        m58062Sg(null, new wN(1));
    }

    public void YFl(AbstractC6421vc abstractC6421vc) {
        if (abstractC6421vc instanceof C6422wN) {
            ((C6422wN) abstractC6421vc).m58215Ne();
        }
        Activity activity = this.f65334nc;
        if (activity != null) {
            activity.finish();
        }
    }

    public void YFl(AbstractC6421vc abstractC6421vc, wN wNVar) {
        AbstractC6421vc abstractC6421vc2 = this.f65332eT;
        if (abstractC6421vc2 == null || abstractC6421vc2 == abstractC6421vc) {
            m58062Sg(null, wNVar);
        }
    }

    public void YFl(final AbstractC6421vc abstractC6421vc, final boolean z2, final int i3, final String str, final int i4, final String str2) {
        Activity activity;
        if (!this.f65329Ne) {
            this.UZM = new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.Sg.2
                @Override // java.lang.Runnable
                public void run() {
                    C6328Sg.this.YFl(abstractC6421vc, z2, i3, str, i4, str2);
                }
            };
            return;
        }
        if (m58066GA()) {
            return;
        }
        pDU();
        if (this.DSW == null || (activity = this.f65334nc) == null) {
            return;
        }
        activity.runOnUiThread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.Sg.3
            @Override // java.lang.Runnable
            public void run() {
                C6328Sg.this.DSW.YFl(z2, i3, str, i4, str2);
            }
        });
        if (YFl()) {
            C6247tN.YFl(System.currentTimeMillis(), abstractC6421vc.qsH, abstractC6421vc.mo58055b_(), z2 ? "reward_success" : "reward_fail");
        }
    }

    public void YFl(AbstractC6421vc abstractC6421vc, boolean z2, boolean z3, boolean z4, int i3) {
        C6420tN c6420tNM58075wN;
        AbstractC6421vc abstractC6421vc2 = this.f65332eT;
        if ((abstractC6421vc2 == null || abstractC6421vc2 == abstractC6421vc) && (c6420tNM58075wN = m58075wN()) != null) {
            wN wNVar = new wN(i3);
            wNVar.YFl.putBoolean("isSkip", z2);
            wNVar.YFl.putBoolean("force", z3);
            wNVar.YFl.putBoolean("isFromLandingPage", z4);
            m58062Sg(c6420tNM58075wN, wNVar);
        }
    }

    public boolean YFl() {
        return this.NjR;
    }

    public void YoT() {
        if (m58065EH()) {
            return;
        }
        rkt();
        com.bytedance.sdk.openadsdk.YFl.p155wN.YFl yFl = this.DSW;
        if (yFl != null) {
            yFl.YFl();
        } else {
            InterfaceC6314Sg interfaceC6314Sg = this.qsH;
            if (interfaceC6314Sg != null) {
                interfaceC6314Sg.YFl();
            }
        }
        Runnable runnable = this.UZM;
        if (runnable != null) {
            runnable.run();
            this.UZM = null;
        }
    }

    /* JADX INFO: renamed from: eT */
    public void m58069eT() {
        com.bytedance.sdk.openadsdk.YFl.p155wN.YFl yFl = this.DSW;
        if (yFl != null) {
            yFl.mo58040Sg();
            return;
        }
        InterfaceC6314Sg interfaceC6314Sg = this.qsH;
        if (interfaceC6314Sg != null) {
            interfaceC6314Sg.mo58039Sg();
        }
    }

    /* JADX INFO: renamed from: lG */
    public qsH m58070lG() {
        return this.f65330YI;
    }

    /* JADX INFO: renamed from: nc */
    public void m58071nc() {
        com.bytedance.sdk.openadsdk.YFl.p155wN.YFl yFl = this.DSW;
        if (yFl != null) {
            yFl.onAdClicked();
            return;
        }
        InterfaceC6314Sg interfaceC6314Sg = this.qsH;
        if (interfaceC6314Sg != null) {
            interfaceC6314Sg.onAdClicked();
        }
    }

    public void pDU() {
        this.VOe = true;
    }

    @Nullable
    public AbstractC6421vc qsH() {
        int i3;
        AbstractC6421vc abstractC6421vc = this.f65332eT;
        if (abstractC6421vc != null && (i3 = abstractC6421vc.NjR + 1) >= 0 && i3 < this.AlY.size()) {
            return this.AlY.get(i3);
        }
        return null;
    }

    public void rkt() {
        this.f65329Ne = true;
    }

    /* JADX INFO: renamed from: tN */
    public Activity m58072tN() {
        return this.f65334nc;
    }

    /* JADX INFO: renamed from: tN */
    public void m58073tN(TTAdActivity tTAdActivity) {
        this.f65333lG = 4;
        AbstractC6421vc abstractC6421vc = this.f65332eT;
        if (abstractC6421vc != null) {
            abstractC6421vc.mo58203wN(tTAdActivity);
        }
        Sg sg = this.wXo;
        if (sg != null) {
            sg.YFl();
        }
        InterfaceC6975eT interfaceC6975eT = this.YFl;
        if (interfaceC6975eT != null) {
            interfaceC6975eT.mo60167Sg();
        }
    }

    /* JADX INFO: renamed from: vc */
    public int m58074vc() {
        return this.YoT;
    }

    /* JADX INFO: renamed from: wN */
    public C6420tN m58075wN() {
        C6420tN c6420tN = this.pDU;
        if (c6420tN != null) {
            return c6420tN;
        }
        AbstractC6421vc abstractC6421vc = this.f65332eT;
        int i3 = abstractC6421vc != null ? abstractC6421vc.NjR : -1;
        for (int size = this.AlY.size() - 1; size > i3; size--) {
            AbstractC6421vc abstractC6421vc2 = this.AlY.get(size);
            if (abstractC6421vc2 instanceof C6420tN) {
                this.pDU = (C6420tN) abstractC6421vc2;
                break;
            }
        }
        return this.pDU;
    }

    /* JADX INFO: renamed from: wN */
    public void m58076wN(TTAdActivity tTAdActivity) {
        this.f65333lG = 6;
        int iM58067Sg = m58067Sg();
        for (AbstractC6421vc abstractC6421vc : this.AlY) {
            if (abstractC6421vc.NjR >= iM58067Sg) {
                abstractC6421vc.mo58196EH();
            }
        }
        AbstractC6421vc abstractC6421vc2 = this.f65332eT;
        if (abstractC6421vc2 != null) {
            abstractC6421vc2.m58211YI();
        }
        AbstractC6421vc abstractC6421vc3 = this.f65332eT;
        if (abstractC6421vc3 != null && !abstractC6421vc3.mo58201qO()) {
            pDU.m59522Sg().post(new tN(this.f65337wN));
        }
        Sg sg = this.wXo;
        if (sg != null) {
            sg.m58079tN();
        }
        InterfaceC6975eT interfaceC6975eT = this.YFl;
        if (interfaceC6975eT != null) {
            interfaceC6975eT.mo60168tN();
        }
        this.f65332eT = null;
        this.f65334nc = null;
    }
}
