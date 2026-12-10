package com.bytedance.sdk.component.p129vc.YFl.YFl;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.p129vc.YFl.AlY.p130Sg.YFl;
import com.bytedance.sdk.component.p129vc.YFl.YFl.YFl.YFl.AlY;
import com.bytedance.sdk.component.p129vc.YFl.YFl.YFl.YFl.C6161Sg;
import com.bytedance.sdk.component.p129vc.YFl.YFl.YFl.YFl.C6163vc;
import com.bytedance.sdk.component.p129vc.YFl.YFl.YFl.YFl.C6164wN;
import com.bytedance.sdk.component.p129vc.YFl.YFl.YFl.YFl.DSW;
import com.bytedance.sdk.component.p129vc.YFl.p135tN.C6172Sg;
import com.bytedance.sdk.component.p129vc.YFl.qsH;
import com.kursx.smartbook.p211db.model.BaseEntity;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.sdk.component.vc.YFl.YFl.tN */
/* JADX INFO: loaded from: classes8.dex */
public class C6168tN implements AlY {
    private DSW AlY;
    private YFl DSW;
    private YFl NjR;

    /* JADX INFO: renamed from: Sg */
    private com.bytedance.sdk.component.p129vc.YFl.YFl.YFl.YFl.YFl f64754Sg;
    private AlY YFl;
    private YFl YoT;

    /* JADX INFO: renamed from: eT */
    private YFl f64755eT;

    /* JADX INFO: renamed from: nc */
    private YFl f64756nc;
    private YFl qsH;

    /* JADX INFO: renamed from: tN */
    private C6161Sg f64757tN;

    /* JADX INFO: renamed from: vc */
    private C6164wN f64758vc;

    /* JADX INFO: renamed from: wN */
    private C6163vc f64759wN;

    public C6168tN() {
        Context contextM57661vc = qsH.DSW().m57661vc();
        if (com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.YFl()) {
            YFl yFlYoT = qsH.DSW().YoT();
            this.DSW = yFlYoT;
            this.YFl = new AlY(contextM57661vc, yFlYoT);
        }
        if (com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.m57560wN()) {
            if (qsH.DSW().m57658nc() != null) {
                this.NjR = qsH.DSW().m57658nc();
            } else {
                this.NjR = qsH.DSW().m57652GA();
            }
            this.f64757tN = new C6161Sg(contextM57661vc, this.NjR);
        }
        if (com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.m57557Sg()) {
            YFl yFlM57652GA = qsH.DSW().m57652GA();
            this.qsH = yFlM57652GA;
            this.f64754Sg = new com.bytedance.sdk.component.p129vc.YFl.YFl.YFl.YFl.YFl(contextM57661vc, yFlM57652GA);
        }
        if (com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.m57558tN()) {
            YFl yFlM57652GA2 = qsH.DSW().m57652GA();
            this.f64756nc = yFlM57652GA2;
            this.AlY = new DSW(contextM57661vc, yFlM57652GA2);
        }
        if (com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.AlY()) {
            YFl yFlPDU = qsH.DSW().pDU();
            this.f64755eT = yFlPDU;
            this.f64759wN = new C6163vc(contextM57661vc, yFlPDU);
        }
        if (com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.m57559vc()) {
            YFl yFlM57651EH = qsH.DSW().m57651EH();
            this.YoT = yFlM57651EH;
            this.f64758vc = new C6164wN(contextM57661vc, yFlM57651EH);
        }
    }

    private boolean YFl(List<com.bytedance.sdk.component.p129vc.YFl.AlY.YFl> list, List<String> list2) {
        if (list != null && !list.isEmpty() && list2 != null && !list2.isEmpty()) {
            try {
                Iterator<com.bytedance.sdk.component.p129vc.YFl.AlY.YFl> it = list.iterator();
                while (it.hasNext()) {
                    com.bytedance.sdk.component.p129vc.YFl.AlY.YFl next = it.next();
                    if (next != null) {
                        String strMo57532tN = next.mo57532tN();
                        if (!TextUtils.isEmpty(strMo57532tN) && list2.contains(strMo57532tN)) {
                            it.remove();
                        }
                    }
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return (list == null || list.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: Sg */
    public List<com.bytedance.sdk.component.p129vc.YFl.AlY.YFl> m57649Sg(com.bytedance.sdk.component.p129vc.YFl.AlY.YFl yFl, int i3) {
        if (yFl.AlY() == 0 && yFl.mo57535wN() == 1 && com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.YFl()) {
            if (this.DSW.m57538Sg() <= i3) {
                return null;
            }
            List<com.bytedance.sdk.component.p129vc.YFl.AlY.YFl> listYFl = this.YFl.YFl(this.DSW.m57538Sg() - i3, BaseEntity.f107935ID);
            if (listYFl != null && listYFl.size() != 0) {
                C6172Sg.YFl(com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.AlY.m57566Ga(), 1);
            }
            return listYFl;
        }
        if (yFl.AlY() == 3 && yFl.mo57535wN() == 2 && com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.m57560wN()) {
            if (this.NjR.m57538Sg() > i3) {
                return this.f64757tN.YFl(this.NjR.m57538Sg() - i3, BaseEntity.f107935ID);
            }
        } else if (yFl.AlY() == 0 && yFl.mo57535wN() == 2 && com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.m57557Sg()) {
            if (this.qsH.m57538Sg() > i3) {
                List<com.bytedance.sdk.component.p129vc.YFl.AlY.YFl> listYFl2 = this.f64754Sg.YFl(this.qsH.m57538Sg() - i3, BaseEntity.f107935ID);
                if (listYFl2 != null && listYFl2.size() != 0) {
                    C6172Sg.YFl(com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.AlY.dXO(), 1);
                }
                return listYFl2;
            }
        } else if (yFl.AlY() == 1 && yFl.mo57535wN() == 2 && com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.m57558tN()) {
            if (this.f64756nc.m57538Sg() > i3) {
                List<com.bytedance.sdk.component.p129vc.YFl.AlY.YFl> listYFl3 = this.AlY.YFl(this.f64756nc.m57538Sg() - i3, BaseEntity.f107935ID);
                if (listYFl3 != null && listYFl3.size() != 0) {
                    C6172Sg.YFl(com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.AlY.Cfr(), 1);
                }
                return listYFl3;
            }
        } else if (yFl.AlY() == 1 && yFl.mo57535wN() == 3 && com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.AlY()) {
            if (this.f64755eT.m57538Sg() > i3) {
                List<com.bytedance.sdk.component.p129vc.YFl.AlY.YFl> listYFl4 = this.f64759wN.YFl(this.f64755eT.m57538Sg() - i3, BaseEntity.f107935ID);
                if (listYFl4 != null && listYFl4.size() != 0) {
                    C6172Sg.YFl(com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.AlY.m57580hQ(), 1);
                }
                return listYFl4;
            }
        } else if (yFl.AlY() == 2 && yFl.mo57535wN() == 3 && com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.m57559vc() && this.YoT.m57538Sg() > i3) {
            return this.f64758vc.YFl(this.YoT.m57538Sg() - i3, BaseEntity.f107935ID);
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.YFl.AlY
    public List<com.bytedance.sdk.component.p129vc.YFl.AlY.YFl> YFl(int i3, int i4, List<String> list) {
        if (com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.YFl()) {
            List<com.bytedance.sdk.component.p129vc.YFl.AlY.YFl> listYFl = this.YFl.YFl(BaseEntity.f107935ID);
            if (YFl(listYFl, list)) {
                listYFl.size();
                C6172Sg.YFl(com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.AlY.VOe(), 1);
                return listYFl;
            }
        }
        if (com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.m57560wN()) {
            List<com.bytedance.sdk.component.p129vc.YFl.AlY.YFl> listYFl2 = this.f64757tN.YFl(BaseEntity.f107935ID);
            if (YFl(listYFl2, list)) {
                listYFl2.size();
                return listYFl2;
            }
        }
        if (com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.m57557Sg()) {
            List<com.bytedance.sdk.component.p129vc.YFl.AlY.YFl> listYFl3 = this.f64754Sg.YFl(BaseEntity.f107935ID);
            if (YFl(listYFl3, list)) {
                listYFl3.size();
                C6172Sg.YFl(com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.AlY.m57577bZ(), 1);
                return listYFl3;
            }
        }
        if (com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.m57558tN()) {
            List<com.bytedance.sdk.component.p129vc.YFl.AlY.YFl> listM57636Sg = this.AlY.m57636Sg(BaseEntity.f107935ID);
            if (YFl(listM57636Sg, list)) {
                listM57636Sg.size();
                C6172Sg.YFl(com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.AlY.UZM(), 1);
                return listM57636Sg;
            }
        }
        if (com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.AlY()) {
            List<com.bytedance.sdk.component.p129vc.YFl.AlY.YFl> listM57636Sg2 = this.f64759wN.m57636Sg(BaseEntity.f107935ID);
            if (YFl(listM57636Sg2, list)) {
                listM57636Sg2.size();
                C6172Sg.YFl(com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.AlY.m57575YI(), 1);
                return listM57636Sg2;
            }
        }
        if (!com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.m57559vc()) {
            return null;
        }
        List<com.bytedance.sdk.component.p129vc.YFl.AlY.YFl> listM57636Sg3 = this.f64758vc.m57636Sg(BaseEntity.f107935ID);
        if (!YFl(listM57636Sg3, list)) {
            return null;
        }
        listM57636Sg3.size();
        return listM57636Sg3;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.YFl.AlY
    public void YFl(int i3, long j3) {
        AlY alY = this.YFl;
        if (alY != null) {
            alY.YFl(i3, j3);
        }
        C6161Sg c6161Sg = this.f64757tN;
        if (c6161Sg != null) {
            c6161Sg.YFl(i3, j3);
        }
        com.bytedance.sdk.component.p129vc.YFl.YFl.YFl.YFl.YFl yFl = this.f64754Sg;
        if (yFl != null) {
            yFl.YFl(i3, j3);
        }
        DSW dsw = this.AlY;
        if (dsw != null) {
            dsw.YFl(i3, j3);
        }
        C6163vc c6163vc = this.f64759wN;
        if (c6163vc != null) {
            c6163vc.YFl(i3, j3);
        }
        C6164wN c6164wN = this.f64758vc;
        if (c6164wN != null) {
            c6164wN.YFl(i3, j3);
        }
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.YFl.AlY
    public void YFl(int i3, List<com.bytedance.sdk.component.p129vc.YFl.AlY.YFl> list) {
        if (list == null || list.size() == 0 || list.get(0) == null) {
            return;
        }
        com.bytedance.sdk.component.p129vc.YFl.AlY.YFl yFl = list.get(0);
        if (i3 == 200 || i3 == -1) {
            com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.YFl yFl2 = com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.AlY;
            C6172Sg.YFl(yFl2.m57567Jc(), list.size());
            if (i3 != 200) {
                C6172Sg.YFl(yFl2.m57594tQ(), list.size());
            }
            if (yFl.AlY() == 0 && yFl.mo57535wN() == 1) {
                if (com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.YFl()) {
                    this.YFl.m57641Sg(list);
                    return;
                }
                return;
            }
            if (yFl.AlY() == 3 && yFl.mo57535wN() == 2) {
                if (com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.m57560wN()) {
                    this.f64757tN.m57641Sg(list);
                    return;
                }
                return;
            }
            if (yFl.AlY() == 0 && yFl.mo57535wN() == 2) {
                if (com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.m57557Sg()) {
                    this.f64754Sg.m57641Sg(list);
                    return;
                }
                return;
            }
            if (yFl.AlY() == 1 && yFl.mo57535wN() == 2) {
                if (com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.m57558tN()) {
                    this.AlY.m57637Sg(list);
                }
            } else if (yFl.AlY() == 1 && yFl.mo57535wN() == 3) {
                if (com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.AlY()) {
                    this.f64759wN.m57637Sg(list);
                }
            } else if (yFl.AlY() == 2 && yFl.mo57535wN() == 3 && com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.m57559vc()) {
                this.f64758vc.m57637Sg(list);
            }
        }
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.YFl.AlY
    public void YFl(com.bytedance.sdk.component.p129vc.YFl.AlY.YFl yFl, int i3) {
        if (yFl == null) {
            return;
        }
        try {
            yFl.mo57528Sg(System.currentTimeMillis());
            if (yFl.AlY() == 0 && yFl.mo57535wN() == 1) {
                if (com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.YFl()) {
                    this.YFl.YFl(yFl);
                    return;
                }
                return;
            }
            if (yFl.AlY() == 3 && yFl.mo57535wN() == 2) {
                if (com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.m57560wN()) {
                    this.f64757tN.YFl(yFl);
                    return;
                }
                return;
            }
            if (yFl.AlY() == 0 && yFl.mo57535wN() == 2) {
                if (com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.m57557Sg()) {
                    this.f64754Sg.YFl(yFl);
                    return;
                }
                return;
            }
            if (yFl.AlY() == 1 && yFl.mo57535wN() == 2) {
                if (com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.m57558tN()) {
                    this.AlY.YFl(yFl);
                }
            } else if (yFl.AlY() == 1 && yFl.mo57535wN() == 3) {
                if (com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.AlY()) {
                    this.f64759wN.YFl(yFl);
                }
            } else if (yFl.AlY() == 2 && yFl.mo57535wN() == 3 && com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.m57559vc()) {
                this.f64758vc.YFl(yFl);
            }
        } catch (Throwable unused) {
            C6172Sg.YFl(com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.AlY.m57597zB(), 1);
        }
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.YFl.AlY
    public boolean YFl(int i3, boolean z2) {
        C6164wN c6164wN;
        C6163vc c6163vc;
        DSW dsw;
        com.bytedance.sdk.component.p129vc.YFl.YFl.YFl.YFl.YFl yFl;
        C6161Sg c6161Sg;
        AlY alY;
        if (com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.YFl() && (alY = this.YFl) != null && alY.YFl(i3)) {
            C6172Sg.YFl(com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.AlY.pDU(), 1);
            return true;
        }
        if (com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.m57560wN() && (c6161Sg = this.f64757tN) != null && c6161Sg.YFl(i3)) {
            return true;
        }
        if (com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.m57557Sg() && (yFl = this.f64754Sg) != null && yFl.YFl(i3)) {
            C6172Sg.YFl(com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.AlY.m57563EH(), 1);
            return true;
        }
        if (com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.m57558tN() && (dsw = this.AlY) != null && dsw.YFl(i3)) {
            C6172Sg.YFl(com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.AlY.rkt(), 1);
            return true;
        }
        if (!com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.AlY() || (c6163vc = this.f64759wN) == null || !c6163vc.YFl(i3)) {
            return com.bytedance.sdk.component.p129vc.YFl.p131Sg.YFl.m57559vc() && (c6164wN = this.f64758vc) != null && c6164wN.YFl(i3);
        }
        C6172Sg.YFl(com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY.AlY.m57585lG(), 1);
        return true;
    }
}
