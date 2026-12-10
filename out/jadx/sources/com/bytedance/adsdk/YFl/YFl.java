package com.bytedance.adsdk.YFl;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class YFl implements com.bytedance.adsdk.ugeno.p106tN.YFl {

    /* JADX INFO: renamed from: com.bytedance.adsdk.YFl.YFl$YFl, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes2.dex */
    static class C28257YFl implements com.bytedance.adsdk.ugeno.p106tN.YFl.InterfaceC28268YFl {

        /* JADX INFO: renamed from: Sg */
        private String f63413Sg;
        private com.bytedance.adsdk.YFl.p093Sg.YFl YFl;

        private C28257YFl(String str) {
            this.f63413Sg = str;
            this.YFl = com.bytedance.adsdk.YFl.p093Sg.YFl.YFl(str);
        }

        public static C28257YFl YFl(String str) {
            return new C28257YFl(str);
        }

        @Override // com.bytedance.adsdk.ugeno.p106tN.YFl.InterfaceC28268YFl
        public Object YFl(JSONObject jSONObject) {
            com.bytedance.adsdk.YFl.p093Sg.YFl yFl = this.YFl;
            if (yFl == null) {
                return this.f63413Sg;
            }
            Object objYFl = yFl.YFl(jSONObject);
            if (objYFl instanceof String) {
                return objYFl;
            }
            return objYFl instanceof com.bytedance.adsdk.YFl.p093Sg.YFl.YFl ? String.valueOf(DSW.YFl((com.bytedance.adsdk.YFl.p093Sg.YFl.YFl) objYFl)) : String.valueOf(objYFl);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.p106tN.YFl
    public com.bytedance.adsdk.ugeno.p106tN.YFl.InterfaceC28268YFl YFl(String str) {
        return C28257YFl.YFl(str);
    }
}
