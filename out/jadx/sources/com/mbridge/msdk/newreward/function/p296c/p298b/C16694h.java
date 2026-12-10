package com.mbridge.msdk.newreward.function.p296c.p298b;

import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.tracker.network.AbstractC17144ad;
import com.mbridge.msdk.tracker.network.AbstractC17179u;
import com.mbridge.msdk.tracker.network.C17143ac;
import com.mbridge.msdk.tracker.network.C17150f;
import com.mbridge.msdk.tracker.network.C17162r;
import com.mbridge.msdk.tracker.network.C17181w;
import com.mbridge.msdk.tracker.network.C17183y;
import com.mbridge.msdk.tracker.network.toolbox.C17170f;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.c.b.h */
/* JADX INFO: loaded from: classes12.dex */
public final class C16694h extends AbstractC17179u<JSONObject> implements C17181w.a {

    /* JADX INFO: renamed from: a */
    public static int f124558a = 0;

    /* JADX INFO: renamed from: b */
    public static int f124559b = 1;

    /* JADX INFO: renamed from: c */
    private InterfaceC16691e f124560c;

    /* JADX INFO: renamed from: d */
    private HashMap<String, String> f124561d;

    /* JADX INFO: renamed from: e */
    private Map<String, String> f124562e;

    public C16694h(String str) {
        super(0, str, 0, "setting");
    }

    @Override // com.mbridge.msdk.tracker.network.AbstractC17179u
    /* JADX INFO: renamed from: a */
    protected final C17181w<JSONObject> mo113922a(C17162r c17162r) {
        if (c17162r != null) {
            try {
                byte[] bArr = c17162r.f125640b;
                if (bArr != null && bArr.length != 0) {
                    return C17181w.m114807a(new JSONObject(new String(bArr, C17170f.m114739a(c17162r.f125641c))), C17170f.m114737a(c17162r));
                }
            } catch (UnsupportedEncodingException e3) {
                C16489af.m112968b("RewardSettingRequest", "parseNetworkResponse UnsupportedEncodingException: ", e3);
                return C17181w.m114806a(new C17150f(e3));
            } catch (Exception e4) {
                C16489af.m112968b("RewardSettingRequest", "parseNetworkResponse Exception: ", e4);
                return C17181w.m114806a(new C17143ac(e4));
            }
        }
        return C17181w.m114806a(new C17183y());
    }

    @Override // com.mbridge.msdk.tracker.network.AbstractC17179u
    /* JADX INFO: renamed from: a */
    protected final Map<String, String> mo113923a() {
        if (this.f124561d == null) {
            this.f124561d = new HashMap<>();
        }
        return this.f124561d;
    }

    /* JADX INFO: renamed from: a */
    public final void m113952a(InterfaceC16691e interfaceC16691e) {
        this.f124560c = interfaceC16691e;
    }

    @Override // com.mbridge.msdk.tracker.network.C17181w.a
    /* JADX INFO: renamed from: a */
    public final void mo113925a(AbstractC17144ad abstractC17144ad) {
        this.f124560c.mo113618a(this, new C16690d(-1, abstractC17144ad.getMessage()));
    }

    @Override // com.mbridge.msdk.tracker.network.AbstractC17179u
    /* JADX INFO: renamed from: a */
    protected final /* synthetic */ void mo113926a(JSONObject jSONObject) {
        JSONObject jSONObject2 = jSONObject;
        InterfaceC16691e interfaceC16691e = this.f124560c;
        if (interfaceC16691e == null) {
            return;
        }
        try {
            if (jSONObject2 == null) {
                interfaceC16691e.mo113618a(this, new C16690d(-1));
            } else {
                interfaceC16691e.mo113619a(jSONObject2, this);
            }
        } catch (Exception e3) {
            C16489af.m112968b("RewardSettingRequest", "onError Exception: ", e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m113953a(String str, String str2) {
        if (this.f124562e == null) {
            this.f124562e = new HashMap();
        }
        this.f124562e.put(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public final void m113954a(Map<String, String> map) {
        if (this.f124561d == null) {
            this.f124561d = new HashMap<>();
        }
        if (map == null || map.isEmpty()) {
            return;
        }
        this.f124561d.putAll(map);
    }

    @Override // com.mbridge.msdk.tracker.network.AbstractC17179u
    /* JADX INFO: renamed from: c */
    public final Map<String, String> mo113933c() {
        Map<String, String> map = this.f124562e;
        if (map != null) {
            map.put("Charset", C16907C.UTF8_NAME);
            return this.f124562e;
        }
        HashMap map2 = new HashMap();
        this.f124562e = map2;
        return map2;
    }

    @Override // com.mbridge.msdk.tracker.network.AbstractC17179u
    /* JADX INFO: renamed from: d */
    public final boolean mo113934d() {
        return true;
    }
}
