package com.bytedance.sdk.component.DSW.p112tN;

import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5940EH;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5941GA;
import com.bytedance.sdk.component.p114Sg.YFl.qsH;
import java.io.IOException;

/* JADX INFO: loaded from: classes12.dex */
public class DSW implements qsH {
    private int YFl;

    @Override // com.bytedance.sdk.component.p114Sg.YFl.qsH
    public AbstractC5940EH YFl(qsH.YFl yFl) throws IOException {
        AbstractC5940EH abstractC5940EHYFl;
        Exception e3;
        AbstractC5941GA abstractC5941GAYFl = yFl.YFl();
        if (qsH.YFl().YFl(this.YFl).m56757Sg() != null) {
            qsH.YFl().YFl(this.YFl).m56757Sg().m56751wN();
        }
        String string = abstractC5941GAYFl.mo56825Sg().toString();
        String strYFl = qsH.YFl().YFl(this.YFl).YFl(string);
        if (!string.equals(strYFl)) {
            abstractC5941GAYFl = abstractC5941GAYFl.NjR().m56829Sg(strYFl).m56831Sg();
        }
        IOException iOException = null;
        try {
            abstractC5940EHYFl = yFl.YFl(abstractC5941GAYFl);
            try {
                if (abstractC5940EHYFl.mo56822tN() == -1) {
                    qsH.YFl().YFl(this.YFl).YFl(abstractC5941GAYFl, new IOException());
                }
            } catch (Exception e4) {
                e3 = e4;
                IOException iOException2 = new IOException(e3.getMessage());
                qsH.YFl().YFl(this.YFl).YFl(abstractC5941GAYFl, e3);
                iOException = iOException2;
            }
        } catch (Exception e5) {
            abstractC5940EHYFl = null;
            e3 = e5;
        }
        qsH.YFl().YFl(this.YFl).YFl(abstractC5941GAYFl, abstractC5940EHYFl);
        if (iOException == null) {
            return abstractC5940EHYFl == null ? yFl.YFl(abstractC5941GAYFl) : abstractC5940EHYFl;
        }
        throw iOException;
    }

    public void YFl(int i3) {
        this.YFl = i3;
    }
}
