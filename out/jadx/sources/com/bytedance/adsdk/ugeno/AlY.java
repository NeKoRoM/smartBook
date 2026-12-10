package com.bytedance.adsdk.ugeno;

import android.content.Context;
import com.bytedance.adsdk.ugeno.AlY.C5840vc;
import com.bytedance.adsdk.ugeno.core.C5872Sg;
import com.bytedance.adsdk.ugeno.core.InterfaceC5880tN;
import com.bytedance.adsdk.ugeno.core.p105Sg.InterfaceC5874tN;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class AlY {
    private static volatile AlY YFl;
    private YFl AlY;

    /* JADX INFO: renamed from: Sg */
    private List<C5872Sg> f63420Sg;

    /* JADX INFO: renamed from: tN */
    private InterfaceC5880tN f63421tN;

    /* JADX INFO: renamed from: vc */
    private InterfaceC5874tN f63422vc;

    /* JADX INFO: renamed from: wN */
    private com.bytedance.adsdk.ugeno.p106tN.YFl f63423wN;

    private AlY() {
    }

    public static AlY YFl() {
        if (YFl == null) {
            synchronized (AlY.class) {
                try {
                    if (YFl == null) {
                        YFl = new AlY();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return YFl;
    }

    /* JADX INFO: renamed from: wN */
    private void m56468wN() {
        ArrayList arrayList = new ArrayList();
        this.f63420Sg = arrayList;
        InterfaceC5880tN interfaceC5880tN = this.f63421tN;
        if (interfaceC5880tN != null) {
            arrayList.addAll(interfaceC5880tN.YFl());
        }
        com.bytedance.adsdk.ugeno.core.AlY.YFl(this.f63420Sg);
    }

    public InterfaceC5874tN AlY() {
        return this.f63422vc;
    }

    /* JADX INFO: renamed from: Sg */
    public YFl m56469Sg() {
        return this.AlY;
    }

    public void YFl(Context context, InterfaceC5880tN interfaceC5880tN, YFl yFl) {
        this.f63421tN = interfaceC5880tN;
        this.AlY = yFl;
        m56468wN();
    }

    public void YFl(com.bytedance.adsdk.ugeno.AlY.AlY alY) {
        ArrayList arrayList = new ArrayList(new com.bytedance.adsdk.ugeno.AlY.YFl().YFl());
        if (alY != null) {
            arrayList.addAll(alY.YFl());
        }
        C5840vc.YFl(arrayList);
    }

    public void YFl(com.bytedance.adsdk.ugeno.p106tN.YFl yFl) {
        this.f63423wN = yFl;
    }

    /* JADX INFO: renamed from: tN */
    public com.bytedance.adsdk.ugeno.p106tN.YFl m56470tN() {
        return this.f63423wN;
    }
}
