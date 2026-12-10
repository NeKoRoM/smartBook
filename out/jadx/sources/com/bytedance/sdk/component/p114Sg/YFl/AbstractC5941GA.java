package com.bytedance.sdk.component.p114Sg.YFl;

import com.json.C13293am;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.bytedance.sdk.component.Sg.YFl.GA */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractC5941GA {

    /* JADX INFO: renamed from: Sg */
    public com.bytedance.sdk.component.p128tN.YFl.YFl f63969Sg = new com.bytedance.sdk.component.p128tN.YFl.YFl();
    public AbstractC5951eT YFl;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.Sg.YFl.GA$YFl */
    public static class YFl {
        String AlY;
        int DSW;

        /* JADX INFO: renamed from: Sg */
        Map<String, List<String>> f63970Sg;
        com.bytedance.sdk.component.p114Sg.YFl.YFl YFl;
        String qsH;

        /* JADX INFO: renamed from: tN */
        DSW f63971tN;

        /* JADX INFO: renamed from: vc */
        pDU f63972vc;

        /* JADX INFO: renamed from: wN */
        Object f63973wN;

        public YFl() {
            this.f63970Sg = new HashMap();
        }

        YFl(AbstractC5941GA abstractC5941GA) {
            this.f63971tN = abstractC5941GA.mo56825Sg();
            this.AlY = abstractC5941GA.mo56826tN();
            this.f63970Sg = abstractC5941GA.AlY();
            this.f63973wN = abstractC5941GA.YFl();
            this.f63972vc = abstractC5941GA.qsH();
            this.YFl = abstractC5941GA.mo56828wN();
            this.DSW = abstractC5941GA.DSW();
            this.qsH = abstractC5941GA.mo56827vc();
        }

        private YFl YFl(String str, pDU pdu) {
            this.AlY = str;
            this.f63972vc = pdu;
            return this;
        }

        /* JADX INFO: renamed from: Sg */
        public YFl m56829Sg(String str) {
            return YFl(DSW.m56807tN(str));
        }

        /* JADX INFO: renamed from: Sg */
        public YFl m56830Sg(String str, String str2) {
            if (!this.f63970Sg.containsKey(str)) {
                this.f63970Sg.put(str, new ArrayList());
            }
            this.f63970Sg.get(str).add(str2);
            return this;
        }

        /* JADX INFO: renamed from: Sg */
        public AbstractC5941GA m56831Sg() {
            return new AbstractC5941GA() { // from class: com.bytedance.sdk.component.Sg.YFl.GA.YFl.1
                @Override // com.bytedance.sdk.component.p114Sg.YFl.AbstractC5941GA
                public Map AlY() {
                    return YFl.this.f63970Sg;
                }

                @Override // com.bytedance.sdk.component.p114Sg.YFl.AbstractC5941GA
                public int DSW() {
                    return YFl.this.DSW;
                }

                @Override // com.bytedance.sdk.component.p114Sg.YFl.AbstractC5941GA
                /* JADX INFO: renamed from: Sg */
                public DSW mo56825Sg() {
                    return YFl.this.f63971tN;
                }

                @Override // com.bytedance.sdk.component.p114Sg.YFl.AbstractC5941GA
                public Object YFl() {
                    return YFl.this.f63973wN;
                }

                @Override // com.bytedance.sdk.component.p114Sg.YFl.AbstractC5941GA
                public pDU qsH() {
                    return YFl.this.f63972vc;
                }

                @Override // com.bytedance.sdk.component.p114Sg.YFl.AbstractC5941GA
                /* JADX INFO: renamed from: tN */
                public String mo56826tN() {
                    return YFl.this.AlY;
                }

                public String toString() {
                    return "";
                }

                @Override // com.bytedance.sdk.component.p114Sg.YFl.AbstractC5941GA
                /* JADX INFO: renamed from: vc */
                public String mo56827vc() {
                    return YFl.this.qsH;
                }

                @Override // com.bytedance.sdk.component.p114Sg.YFl.AbstractC5941GA
                /* JADX INFO: renamed from: wN */
                public com.bytedance.sdk.component.p114Sg.YFl.YFl mo56828wN() {
                    return YFl.this.YFl;
                }
            };
        }

        public YFl YFl() {
            return YFl(C13293am.f99294a, (pDU) null);
        }

        public YFl YFl(int i3) {
            this.DSW = i3;
            return this;
        }

        public YFl YFl(DSW dsw) {
            this.f63971tN = dsw;
            return this;
        }

        public YFl YFl(com.bytedance.sdk.component.p114Sg.YFl.YFl yFl) {
            this.YFl = yFl;
            return this;
        }

        public YFl YFl(pDU pdu) {
            return YFl(C13293am.f99295b, pdu);
        }

        public YFl YFl(Object obj) {
            this.f63973wN = obj;
            return this;
        }

        public YFl YFl(String str) {
            this.qsH = str;
            return this;
        }

        public YFl YFl(String str, String str2) {
            return m56830Sg(str, str2);
        }
    }

    public abstract Map<String, List<String>> AlY();

    public abstract int DSW();

    public YFl NjR() {
        return new YFl(this);
    }

    /* JADX INFO: renamed from: Sg */
    public abstract DSW mo56825Sg();

    public abstract Object YFl();

    public void YFl(AbstractC5951eT abstractC5951eT) {
        this.YFl = abstractC5951eT;
    }

    public pDU qsH() {
        return null;
    }

    /* JADX INFO: renamed from: tN */
    public abstract String mo56826tN();

    /* JADX INFO: renamed from: vc */
    public abstract String mo56827vc();

    /* JADX INFO: renamed from: wN */
    public abstract com.bytedance.sdk.component.p114Sg.YFl.YFl mo56828wN();
}
