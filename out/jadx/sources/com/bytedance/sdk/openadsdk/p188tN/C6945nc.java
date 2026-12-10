package com.bytedance.sdk.openadsdk.p188tN;

import android.os.RemoteException;
import android.text.TextUtils;
import com.bytedance.sdk.component.qsH.qsH;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.core.NjR;
import com.bytedance.sdk.openadsdk.multipro.C6863Sg;
import com.bytedance.sdk.openadsdk.multipro.aidl.p180Sg.BinderC6871Sg;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.tN.nc */
/* JADX INFO: loaded from: classes14.dex */
public class C6945nc {

    /* JADX INFO: renamed from: EH */
    private String f67408EH;

    /* JADX INFO: renamed from: GA */
    private String f67409GA;
    private FilterWord Wwa;
    private String YoT;

    /* JADX INFO: renamed from: eT */
    private String f67410eT;

    /* JADX INFO: renamed from: lG */
    private int f67411lG;
    private String pDU;
    private int rkt;

    /* JADX INFO: renamed from: vc */
    protected IListenerManager f67413vc;
    public static FilterWord YFl = new FilterWord("", "");

    /* JADX INFO: renamed from: Sg */
    public static int f67405Sg = 1;

    /* JADX INFO: renamed from: tN */
    public static int f67406tN = 2;
    public static int AlY = 3;

    /* JADX INFO: renamed from: wN */
    public static int f67407wN = 4;
    private final Set<tN> DSW = new HashSet();
    private final Set<Sg> qsH = new HashSet();
    private final Set<AlY> NjR = new HashSet();

    /* JADX INFO: renamed from: nc */
    private final Set<YFl> f67412nc = new HashSet();

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.tN.nc$AlY */
    /* JADX INFO: loaded from: classes3.dex */
    public interface AlY {
        void YFl(String str);
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.tN.nc$Sg */
    public interface Sg {
        void YFl(int i3);
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.tN.nc$YFl */
    /* JADX INFO: loaded from: classes6.dex */
    public interface YFl {
        void YFl(List<FilterWord> list);
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.tN.nc$tN */
    /* JADX INFO: loaded from: classes10.dex */
    public interface tN {
        void YFl(FilterWord filterWord);
    }

    public static void YFl(final int i3, final String str) {
        if (C6863Sg.m59812tN()) {
            C6979mn.m60182tN(new qsH("DislikeClosed_unregisterMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.tN.nc.3
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.multipro.aidl.YFl YFl2 = com.bytedance.sdk.openadsdk.multipro.aidl.YFl.YFl();
                    if (i3 == 6) {
                        try {
                            IListenerManager iListenerManagerAsInterface = IListenerManager.Stub.asInterface(YFl2.YFl(6));
                            if (iListenerManagerAsInterface != null) {
                                iListenerManagerAsInterface.unregisterDisLikeClosedListener(str);
                            }
                        } catch (RemoteException unused) {
                        }
                    }
                }
            }, 5);
        }
    }

    public static void YFl(final int i3, final String str, final com.bytedance.sdk.openadsdk.core.tN.AlY.YFl yFl) {
        if (C6863Sg.m59812tN()) {
            C6979mn.m60182tN(new qsH("DislikeClosed_registerMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.tN.nc.2
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.multipro.aidl.YFl YFl2 = com.bytedance.sdk.openadsdk.multipro.aidl.YFl.YFl();
                    if (i3 != 6 || yFl == null) {
                        return;
                    }
                    try {
                        BinderC6871Sg binderC6871Sg = new BinderC6871Sg(str, yFl);
                        IListenerManager iListenerManagerAsInterface = IListenerManager.Stub.asInterface(YFl2.YFl(6));
                        if (iListenerManagerAsInterface != null) {
                            iListenerManagerAsInterface.registerDisLikeClosedListener(str, binderC6871Sg);
                        }
                    } catch (RemoteException e3) {
                        YoT.YFl("TTDislikeManager", e3.getMessage());
                    }
                }
            }, 5);
        }
    }

    /* JADX INFO: renamed from: nc */
    private void m60028nc() {
        Iterator<tN> it = this.DSW.iterator();
        while (it.hasNext()) {
            it.next().YFl(this.Wwa);
        }
    }

    /* JADX INFO: renamed from: wN */
    private void m60029wN(final String str) {
        C6979mn.m60182tN(new qsH("Reward_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.tN.nc.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (TextUtils.isEmpty(C6945nc.this.f67409GA)) {
                        return;
                    }
                    C6945nc.this.YFl(6).executeDisLikeClosedCallback(C6945nc.this.f67409GA, str);
                } catch (Throwable th) {
                    YoT.YFl("TTDislikeManager", "executeRewardVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    public void AlY() {
        if (!m60033tN() && !TextUtils.isEmpty(this.pDU)) {
            this.Wwa = new FilterWord("0:00", this.pDU);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.Wwa);
        if (!TextUtils.isEmpty(this.f67410eT)) {
            if (TextUtils.isEmpty(this.pDU)) {
                C6938Sg.YFl().YFl(this.f67410eT, arrayList, this.YoT);
            } else {
                C6938Sg.YFl().YFl(this.f67410eT, arrayList, this.f67408EH, this.pDU, this.YoT);
            }
        }
        if (!TextUtils.isEmpty(this.f67409GA)) {
            if (C6863Sg.m59812tN()) {
                m60029wN("onItemClickClosed");
            } else {
                com.bytedance.sdk.openadsdk.core.tN.AlY.YFl yFlM58926wN = NjR.m58904Sg().m58926wN(this.f67409GA);
                if (yFlM58926wN != null) {
                    yFlM58926wN.YFl();
                    NjR.m58904Sg().m58925vc(this.f67409GA);
                }
            }
        }
        Iterator<Sg> it = this.qsH.iterator();
        while (it.hasNext()) {
            it.next().YFl(f67405Sg);
        }
        YFl(YFl);
        m60032tN("");
    }

    public void AlY(String str) {
        this.f67408EH = str;
    }

    public String DSW() {
        return this.pDU;
    }

    public boolean NjR() {
        return this.rkt < this.f67411lG;
    }

    /* JADX INFO: renamed from: Sg */
    public FilterWord m60030Sg() {
        return this.Wwa;
    }

    /* JADX INFO: renamed from: Sg */
    public void m60031Sg(String str) {
        this.YoT = str;
    }

    protected IListenerManager YFl(int i3) {
        if (this.f67413vc == null) {
            this.f67413vc = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.YFl.YFl().YFl(i3));
        }
        return this.f67413vc;
    }

    public void YFl() {
        this.DSW.clear();
        this.qsH.clear();
        this.NjR.clear();
        this.f67412nc.clear();
    }

    public void YFl(int i3, int i4) {
        this.rkt = i3;
        this.f67411lG = i4;
    }

    public void YFl(FilterWord filterWord) {
        this.Wwa = filterWord;
        m60028nc();
    }

    public void YFl(AlY alY) {
        this.NjR.add(alY);
    }

    public void YFl(Sg sg) {
        this.qsH.add(sg);
    }

    public void YFl(YFl yFl) {
        this.f67412nc.add(yFl);
    }

    public void YFl(tN tNVar) {
        this.DSW.add(tNVar);
    }

    public void YFl(String str) {
        this.f67410eT = str;
    }

    public void YFl(List<FilterWord> list) {
        Iterator<YFl> it = this.f67412nc.iterator();
        while (it.hasNext()) {
            it.next().YFl(list);
        }
    }

    public int qsH() {
        return this.rkt;
    }

    /* JADX INFO: renamed from: tN */
    public void m60032tN(String str) {
        this.pDU = str;
        Iterator<AlY> it = this.NjR.iterator();
        while (it.hasNext()) {
            it.next().YFl(this.pDU);
        }
    }

    /* JADX INFO: renamed from: tN */
    public boolean m60033tN() {
        FilterWord filterWord = this.Wwa;
        return (filterWord == null || filterWord.equals(YFl)) ? false : true;
    }

    /* JADX INFO: renamed from: vc */
    public void m60034vc() {
        Iterator<Sg> it = this.qsH.iterator();
        while (it.hasNext()) {
            it.next().YFl(f67407wN);
        }
    }

    /* JADX INFO: renamed from: wN */
    public void m60035wN() {
        Iterator<Sg> it = this.qsH.iterator();
        while (it.hasNext()) {
            it.next().YFl(f67406tN);
        }
    }
}
