package com.json;

import com.json.mediationsdk.metadata.C13781a;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.ironsource.mi */
/* JADX INFO: loaded from: classes3.dex */
public class C13802mi {

    /* JADX INFO: renamed from: a */
    private final boolean f102161a;

    /* JADX INFO: renamed from: b */
    private String f102162b;

    /* JADX INFO: renamed from: c */
    private String f102163c;

    /* JADX INFO: renamed from: d */
    private boolean f102164d;

    /* JADX INFO: renamed from: e */
    private C13551hf f102165e;

    /* JADX INFO: renamed from: f */
    private Map<String, String> f102166f;

    /* JADX INFO: renamed from: g */
    private InterfaceC13294an f102167g;

    /* JADX INFO: renamed from: h */
    private String f102168h;

    /* JADX INFO: renamed from: i */
    private boolean f102169i;

    /* JADX INFO: renamed from: j */
    private boolean f102170j;

    C13802mi(String str, String str2, boolean z2, boolean z3, boolean z4, boolean z5, String str3, Map<String, String> map, InterfaceC13294an interfaceC13294an, C13551hf c13551hf) {
        this.f102162b = str;
        this.f102163c = str2;
        this.f102161a = z2;
        this.f102164d = z3;
        this.f102166f = map;
        this.f102167g = interfaceC13294an;
        this.f102165e = c13551hf;
        this.f102169i = z4;
        this.f102170j = z5;
        this.f102168h = str3;
    }

    /* JADX INFO: renamed from: a */
    public Map<String, String> m96960a() {
        HashMap map = new HashMap();
        map.put("instanceId", this.f102162b);
        map.put("instanceName", this.f102163c);
        map.put("rewarded", Boolean.toString(this.f102161a));
        map.put("inAppBidding", Boolean.toString(this.f102164d));
        map.put("isOneFlow", Boolean.toString(this.f102169i));
        map.put(C14170v8.f103979r, String.valueOf(2));
        C13551hf c13551hf = this.f102165e;
        map.put("width", c13551hf != null ? Integer.toString(c13551hf.m95162c()) : "0");
        C13551hf c13551hf2 = this.f102165e;
        map.put("height", c13551hf2 != null ? Integer.toString(c13551hf2.m95160a()) : "0");
        C13551hf c13551hf3 = this.f102165e;
        map.put("label", c13551hf3 != null ? c13551hf3.m95161b() : "");
        map.put(C14170v8.f103983v, Boolean.toString(m96970i()));
        if (this.f102170j) {
            map.put("isMultipleAdObjects", C13781a.f101796g);
        }
        String str = this.f102168h;
        if (str != null) {
            map.put("adUnitId", str);
        }
        Map<String, String> map2 = this.f102166f;
        if (map2 != null) {
            map.putAll(map2);
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public void m96961a(InterfaceC13294an interfaceC13294an) {
        this.f102167g = interfaceC13294an;
    }

    /* JADX INFO: renamed from: a */
    public void m96962a(String str) {
        this.f102168h = str;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC13294an m96963b() {
        return this.f102167g;
    }

    /* JADX INFO: renamed from: c */
    public String m96964c() {
        return this.f102168h;
    }

    /* JADX INFO: renamed from: d */
    public Map<String, String> m96965d() {
        return this.f102166f;
    }

    /* JADX INFO: renamed from: e */
    public String m96966e() {
        return this.f102162b;
    }

    /* JADX INFO: renamed from: f */
    public String m96967f() {
        return this.f102163c.replaceAll("IronSource_", "");
    }

    /* JADX INFO: renamed from: g */
    public String m96968g() {
        return this.f102163c;
    }

    /* JADX INFO: renamed from: h */
    public C13551hf m96969h() {
        return this.f102165e;
    }

    /* JADX INFO: renamed from: i */
    public boolean m96970i() {
        return m96969h() != null && m96969h().m95163d();
    }

    /* JADX INFO: renamed from: j */
    public boolean m96971j() {
        return this.f102164d;
    }

    /* JADX INFO: renamed from: k */
    public boolean m96972k() {
        return m96971j() || m96974m();
    }

    /* JADX INFO: renamed from: l */
    public boolean m96973l() {
        return this.f102170j;
    }

    /* JADX INFO: renamed from: m */
    public boolean m96974m() {
        return this.f102169i;
    }

    /* JADX INFO: renamed from: n */
    public boolean m96975n() {
        return this.f102161a;
    }
}
