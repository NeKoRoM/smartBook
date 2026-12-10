package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.network.C5052a;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.v3 */
/* JADX INFO: loaded from: classes2.dex */
public class C5192v3 extends AbstractRunnableC5321yl {

    /* JADX INFO: renamed from: h */
    private final String f59789h;

    /* JADX INFO: renamed from: i */
    private final C5052a f59790i;

    /* JADX INFO: renamed from: com.applovin.impl.v3$a */
    /* JADX INFO: loaded from: classes13.dex */
    class a extends AbstractC4295dn {
        a(C5052a c5052a, C5018j c5018j, boolean z2) {
            super(c5052a, c5018j, z2);
        }

        @Override // com.applovin.impl.AbstractC4295dn, com.applovin.impl.C4276d4.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo47088a(String str, int i3, String str2, JSONObject jSONObject) {
            this.f60696a.m52079q().m51922a(C5192v3.this.f59789h, C5192v3.this.f59790i.m52268f(), i3, jSONObject, str2, false);
        }

        @Override // com.applovin.impl.AbstractC4295dn, com.applovin.impl.C4276d4.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo47089a(String str, JSONObject jSONObject, int i3) {
            this.f60696a.m52079q().m51922a(C5192v3.this.f59789h, C5192v3.this.f59790i.m52268f(), i3, jSONObject, null, true);
        }
    }

    public C5192v3(String str, C5052a c5052a, C5018j c5018j) {
        super("CommunicatorRequestTask", c5018j, str);
        this.f59789h = str;
        this.f59790i = c5052a;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f60696a.m52066i0().m52697a(new a(this.f59790i, this.f60696a, m54190d()));
    }
}
