package com.bytedance.sdk.openadsdk.NjR;

import com.bytedance.sdk.component.p138wN.NjR;
import com.bytedance.sdk.component.p138wN.aIu;
import com.bytedance.sdk.component.p138wN.p140tN.C6214tN;
import com.json.C14170v8;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.NjR.wN */
/* JADX INFO: loaded from: classes13.dex */
public class C6279wN implements aIu {
    private static int YFl;
    private boolean AlY;

    /* JADX INFO: renamed from: Sg */
    private long f65244Sg = 0;

    /* JADX INFO: renamed from: tN */
    private long f65245tN;

    /* JADX INFO: renamed from: wN */
    private final String f65246wN;

    public C6279wN() {
        YFl++;
        this.f65246wN = "image_request_" + YFl;
    }

    /* JADX INFO: renamed from: tN */
    private String m57986tN(String str, NjR njR) {
        com.bytedance.sdk.component.p138wN.p140tN.YFl yFlWwa;
        if (str != null) {
            switch (str) {
                case "success":
                    return "success";
                case "raw_cache":
                    return "raw cache";
                case "image_type":
                    return "image type：";
                case "disk_cache":
                    return "disk cache";
                case "decode":
                    return "decode";
                case "failed":
                    if (!(njR instanceof C6214tN) || (yFlWwa = ((C6214tN) njR).Wwa()) == null) {
                        return C14170v8.f.f104067e;
                    }
                    Throwable thM57742tN = yFlWwa.m57742tN();
                    StringBuilder sb = new StringBuilder("fail：code:");
                    sb.append(yFlWwa.YFl());
                    sb.append(", msg:");
                    sb.append(yFlWwa.m57741Sg());
                    sb.append(", exception:");
                    sb.append(thM57742tN != null ? thM57742tN.getMessage() : "null \r\n");
                    return sb.toString();
                case "check_duplicate":
                    return "duplicate request";
                case "memory_cache":
                    return "memory cache";
                case "net_request":
                    return "net request";
                case "generate_key":
                    return "generate key:" + njR.mo57716wN();
                case "cache_policy":
                    return "cache policy";
            }
        }
        return str;
    }

    @Override // com.bytedance.sdk.component.p138wN.aIu
    /* JADX INFO: renamed from: Sg */
    public void mo57731Sg(String str, NjR njR) {
        this.f65245tN += System.currentTimeMillis() - this.f65244Sg;
        m57986tN(str, njR);
    }

    @Override // com.bytedance.sdk.component.p138wN.aIu
    public void YFl(String str, NjR njR) {
        if (!this.AlY) {
            njR.YFl();
            njR.mo57713Sg();
            njR.mo57714tN();
            this.AlY = true;
        }
        this.f65244Sg = System.currentTimeMillis();
        m57986tN(str, njR);
    }
}
