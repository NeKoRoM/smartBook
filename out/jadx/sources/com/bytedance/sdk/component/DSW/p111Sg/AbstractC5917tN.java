package com.bytedance.sdk.component.DSW.p111Sg;

import android.text.TextUtils;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5941GA;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5951eT;
import com.bytedance.sdk.component.p114Sg.YFl.AlY;
import com.bytedance.sdk.component.p114Sg.YFl.InterfaceC5942Sg;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: renamed from: com.bytedance.sdk.component.DSW.Sg.tN */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractC5917tN {

    /* JADX INFO: renamed from: tN */
    protected AbstractC5951eT f63865tN;

    /* JADX INFO: renamed from: vc */
    int f63866vc;

    /* JADX INFO: renamed from: wN */
    String f63867wN;
    protected String AlY = null;
    protected final Map<String, String> DSW = new HashMap();
    protected String qsH = null;
    protected boolean NjR = false;

    public AbstractC5917tN(AbstractC5951eT abstractC5951eT) {
        this.f63865tN = abstractC5951eT;
        try {
            m56732tN(UUID.randomUUID().toString());
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void AlY(Map<String, String> map) {
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.DSW.put(entry.getKey(), entry.getValue());
            }
        }
    }

    /* JADX INFO: renamed from: Sg */
    public String m56728Sg() {
        return this.AlY;
    }

    /* JADX INFO: renamed from: Sg */
    public void m56729Sg(String str) {
        this.qsH = str;
    }

    /* JADX INFO: renamed from: Sg */
    public void m56730Sg(String str, String str2) {
        this.DSW.put(str, str2);
    }

    public void YFl(int i3) {
        this.f63866vc = i3;
    }

    protected void YFl(AbstractC5941GA.YFl yFl) {
        if (yFl != null && this.DSW.size() > 0) {
            for (Map.Entry<String, String> entry : this.DSW.entrySet()) {
                String key = entry.getKey();
                if (!TextUtils.isEmpty(key)) {
                    String value = entry.getValue();
                    if (value == null) {
                        value = "";
                    }
                    yFl.m56830Sg(key, value);
                }
            }
        }
    }

    public void YFl(String str) {
        this.f63867wN = str;
    }

    /* JADX INFO: renamed from: tN */
    public void m56731tN() {
        AbstractC5951eT abstractC5951eT;
        if (this.AlY == null || (abstractC5951eT = this.f63865tN) == null) {
            return;
        }
        AlY alYYFl = abstractC5951eT.YFl();
        synchronized (alYYFl) {
            try {
                for (InterfaceC5942Sg interfaceC5942Sg : alYYFl.mo56804tN()) {
                    if (this.AlY.equals(interfaceC5942Sg.YFl().YFl())) {
                        interfaceC5942Sg.mo56833tN();
                    }
                }
                for (InterfaceC5942Sg interfaceC5942Sg2 : alYYFl.AlY()) {
                    if (this.AlY.equals(interfaceC5942Sg2.YFl().YFl())) {
                        interfaceC5942Sg2.mo56833tN();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: tN */
    public void m56732tN(String str) {
        this.AlY = str;
    }
}
