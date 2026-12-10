package com.bytedance.adsdk.p085Sg.YFl.YFl;

import android.graphics.Path;
import com.bytedance.adsdk.p085Sg.NjR;
import com.bytedance.adsdk.p085Sg.YFl.p087Sg.C5698GA;
import com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.C5742lG;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.C5744qO;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Wwa implements YFl.InterfaceC28255YFl, InterfaceC5711GA {
    private final NjR AlY;

    /* JADX INFO: renamed from: Sg */
    private final String f63089Sg;

    /* JADX INFO: renamed from: tN */
    private final boolean f63090tN;

    /* JADX INFO: renamed from: vc */
    private boolean f63091vc;

    /* JADX INFO: renamed from: wN */
    private final C5698GA f63092wN;
    private final Path YFl = new Path();
    private final C5712Sg DSW = new C5712Sg();

    public Wwa(NjR njR, com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl yFl, C5742lG c5742lG) {
        this.f63089Sg = c5742lG.YFl();
        this.f63090tN = c5742lG.m56303tN();
        this.AlY = njR;
        C5698GA c5698gaYFl = c5742lG.m56302Sg().YFl();
        this.f63092wN = c5698gaYFl;
        yFl.YFl(c5698gaYFl);
        c5698gaYFl.YFl(this);
    }

    /* JADX INFO: renamed from: Sg */
    private void m56241Sg() {
        this.f63091vc = false;
        this.AlY.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5711GA
    public Path AlY() {
        if (this.f63091vc) {
            return this.YFl;
        }
        this.YFl.reset();
        if (this.f63090tN) {
            this.f63091vc = true;
            return this.YFl;
        }
        Path pathDSW = this.f63092wN.DSW();
        if (pathDSW == null) {
            return this.YFl;
        }
        this.YFl.set(pathDSW);
        this.YFl.setFillType(Path.FillType.EVEN_ODD);
        this.DSW.YFl(this.YFl);
        this.f63091vc = true;
        return this.YFl;
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl.InterfaceC28255YFl
    public void YFl() {
        m56241Sg();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:12:0x002a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0036 A[SYNTHETIC] */
    @Override // com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5720tN
    public void YFl(List<InterfaceC5720tN> list, List<InterfaceC5720tN> list2) {
        ArrayList arrayList = null;
        for (int i3 = 0; i3 < list.size(); i3++) {
            InterfaceC5720tN interfaceC5720tN = list.get(i3);
            if (interfaceC5720tN instanceof wXo) {
                wXo wxo = (wXo) interfaceC5720tN;
                if (wxo.m56252Sg() == C5744qO.YFl.SIMULTANEOUSLY) {
                    this.DSW.YFl(wxo);
                    wxo.YFl(this);
                } else if (!(interfaceC5720tN instanceof InterfaceC5719qO)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((InterfaceC5719qO) interfaceC5720tN);
                }
            } else if (!(interfaceC5720tN instanceof InterfaceC5719qO)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add((InterfaceC5719qO) interfaceC5720tN);
            }
        }
        this.f63092wN.YFl((List<InterfaceC5719qO>) arrayList);
    }
}
