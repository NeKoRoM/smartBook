package com.applovin.impl;

import android.os.Bundle;
import androidx.arch.core.util.Function;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.oe */
/* JADX INFO: loaded from: classes4.dex */
public class C4793oe {

    /* JADX INFO: renamed from: a */
    protected final C5018j f57189a;

    /* JADX INFO: renamed from: b */
    private final JSONObject f57190b;

    /* JADX INFO: renamed from: d */
    protected final JSONObject f57192d;

    /* JADX INFO: renamed from: g */
    private final Map f57194g;

    /* JADX INFO: renamed from: h */
    private final C5136tl f57195h;

    /* JADX INFO: renamed from: i */
    protected final C5136tl f57196i;

    /* JADX INFO: renamed from: j */
    private String f57197j;

    /* JADX INFO: renamed from: k */
    private String f57198k;

    /* JADX INFO: renamed from: c */
    private final Object f57191c = new Object();

    /* JADX INFO: renamed from: f */
    protected final Object f57193f = new Object();

    public C4793oe(Map map, JSONObject jSONObject, JSONObject jSONObject2, C5018j c5018j) {
        if (c5018j == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        if (jSONObject2 == null) {
            throw new IllegalArgumentException("No full response specified");
        }
        if (jSONObject == null) {
            throw new IllegalArgumentException("No ad object specified");
        }
        this.f57189a = c5018j;
        if (((Boolean) c5018j.m52027a(C5097sj.f58973i6)).booleanValue()) {
            this.f57195h = new C5136tl(jSONObject2);
            this.f57196i = new C5136tl(jSONObject);
            this.f57190b = null;
            this.f57192d = null;
        } else {
            this.f57190b = jSONObject2;
            this.f57192d = jSONObject;
            this.f57195h = null;
            this.f57196i = null;
        }
        this.f57194g = map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Bundle m50494a(C5136tl c5136tl) {
        return JsonUtils.toBundle(c5136tl.m52675a("server_parameters", (JSONObject) null));
    }

    /* JADX INFO: renamed from: j */
    private int m50496j() {
        return m50498a("mute_state", m50508b("mute_state", ((Integer) this.f57189a.m52027a(AbstractC5166ue.f59620q7)).intValue()));
    }

    /* JADX INFO: renamed from: a */
    protected double m50497a(String str, float f3) {
        double d3;
        C5136tl c5136tl = this.f57196i;
        if (c5136tl != null) {
            return c5136tl.m52665a(str, f3);
        }
        synchronized (this.f57193f) {
            d3 = JsonUtils.getDouble(this.f57192d, str, f3);
        }
        return d3;
    }

    /* JADX INFO: renamed from: a */
    protected int m50498a(String str, int i3) {
        int i4;
        C5136tl c5136tl = this.f57196i;
        if (c5136tl != null) {
            return c5136tl.m52667a(str, i3);
        }
        synchronized (this.f57193f) {
            i4 = JsonUtils.getInt(this.f57192d, str, i3);
        }
        return i4;
    }

    /* JADX INFO: renamed from: a */
    protected long m50499a(String str, long j3) {
        long j4;
        C5136tl c5136tl = this.f57196i;
        if (c5136tl != null) {
            return c5136tl.m52668a(str, j3);
        }
        synchronized (this.f57193f) {
            j4 = JsonUtils.getLong(this.f57192d, str, j3);
        }
        return j4;
    }

    /* JADX INFO: renamed from: a */
    protected Boolean m50500a(String str, Boolean bool) {
        Boolean bool2;
        C5136tl c5136tl = this.f57196i;
        if (c5136tl != null) {
            return c5136tl.m52669a(str, bool);
        }
        synchronized (this.f57193f) {
            bool2 = JsonUtils.getBoolean(this.f57192d, str, bool);
        }
        return bool2;
    }

    /* JADX INFO: renamed from: a */
    public String m50501a(String str) {
        String strM50502a = m50502a(str, "");
        return StringUtils.isValidString(strM50502a) ? strM50502a : m50512b(str, "");
    }

    /* JADX INFO: renamed from: a */
    protected String m50502a(String str, String str2) {
        String string;
        C5136tl c5136tl = this.f57196i;
        if (c5136tl != null) {
            return c5136tl.m52671a(str, str2);
        }
        synchronized (this.f57193f) {
            string = JsonUtils.getString(this.f57192d, str, str2);
        }
        return string;
    }

    /* JADX INFO: renamed from: a */
    protected JSONArray m50503a(String str, JSONArray jSONArray) {
        JSONArray jSONArray2;
        C5136tl c5136tl = this.f57196i;
        if (c5136tl != null) {
            return c5136tl.m52673a(str, jSONArray);
        }
        synchronized (this.f57193f) {
            jSONArray2 = JsonUtils.getJSONArray(this.f57192d, str, jSONArray);
        }
        return jSONArray2;
    }

    /* JADX INFO: renamed from: a */
    protected JSONObject m50504a() {
        JSONObject jSONObject;
        C5136tl c5136tl = this.f57196i;
        if (c5136tl != null) {
            return c5136tl.m52674a();
        }
        synchronized (this.f57193f) {
            jSONObject = this.f57192d;
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    protected JSONObject m50505a(String str, JSONObject jSONObject) {
        JSONObject jSONObject2;
        C5136tl c5136tl = this.f57196i;
        if (c5136tl != null) {
            return c5136tl.m52675a(str, jSONObject);
        }
        synchronized (this.f57193f) {
            jSONObject2 = JsonUtils.getJSONObject(this.f57192d, str, jSONObject);
        }
        return jSONObject2;
    }

    /* JADX INFO: renamed from: a */
    protected void m50506a(String str, Object obj) {
        C5136tl c5136tl = this.f57196i;
        if (c5136tl != null) {
            c5136tl.m52677a(str, obj);
            return;
        }
        synchronized (this.f57193f) {
            JsonUtils.putObject(this.f57192d, str, obj);
        }
    }

    /* JADX INFO: renamed from: b */
    protected float m50507b(String str, float f3) {
        float f4;
        C5136tl c5136tl = this.f57196i;
        if (c5136tl != null) {
            return c5136tl.m52666a(str, f3);
        }
        synchronized (this.f57193f) {
            f4 = JsonUtils.getFloat(this.f57192d, str, f3);
        }
        return f4;
    }

    /* JADX INFO: renamed from: b */
    protected int m50508b(String str, int i3) {
        int i4;
        C5136tl c5136tl = this.f57195h;
        if (c5136tl != null) {
            return c5136tl.m52667a(str, i3);
        }
        synchronized (this.f57191c) {
            i4 = JsonUtils.getInt(this.f57190b, str, i3);
        }
        return i4;
    }

    /* JADX INFO: renamed from: b */
    protected long m50509b(String str, long j3) {
        long j4;
        C5136tl c5136tl = this.f57195h;
        if (c5136tl != null) {
            return c5136tl.m52668a(str, j3);
        }
        synchronized (this.f57191c) {
            j4 = JsonUtils.getLong(this.f57190b, str, j3);
        }
        return j4;
    }

    /* JADX INFO: renamed from: b */
    protected Boolean m50510b(String str, Boolean bool) {
        Boolean bool2;
        C5136tl c5136tl = this.f57195h;
        if (c5136tl != null) {
            return c5136tl.m52669a(str, bool);
        }
        synchronized (this.f57191c) {
            bool2 = JsonUtils.getBoolean(this.f57190b, str, bool);
        }
        return bool2;
    }

    /* JADX INFO: renamed from: b */
    public String m50511b() {
        return m50502a("class", (String) null);
    }

    /* JADX INFO: renamed from: b */
    protected String m50512b(String str, String str2) {
        String string;
        C5136tl c5136tl = this.f57195h;
        if (c5136tl != null) {
            return c5136tl.m52671a(str, str2);
        }
        synchronized (this.f57191c) {
            string = JsonUtils.getString(this.f57190b, str, str2);
        }
        return string;
    }

    /* JADX INFO: renamed from: b */
    public List m50513b(String str) {
        if (str == null) {
            throw new IllegalArgumentException("No key specified");
        }
        C5136tl c5136tl = this.f57195h;
        List listM52681b = c5136tl != null ? c5136tl.m52681b(str, Collections.emptyList()) : JsonUtils.optList(m50514b(str, new JSONArray()), Collections.emptyList());
        C5136tl c5136tl2 = this.f57196i;
        List listM52681b2 = c5136tl2 != null ? c5136tl2.m52681b(str, Collections.emptyList()) : JsonUtils.optList(m50503a(str, new JSONArray()), Collections.emptyList());
        ArrayList arrayList = new ArrayList(listM52681b.size() + listM52681b2.size());
        arrayList.addAll(listM52681b);
        arrayList.addAll(listM52681b2);
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    protected JSONArray m50514b(String str, JSONArray jSONArray) {
        JSONArray jSONArray2;
        C5136tl c5136tl = this.f57195h;
        if (c5136tl != null) {
            return c5136tl.m52673a(str, jSONArray);
        }
        synchronized (this.f57191c) {
            jSONArray2 = JsonUtils.getJSONArray(this.f57190b, str, jSONArray);
        }
        return jSONArray2;
    }

    /* JADX INFO: renamed from: c */
    public String m50515c() {
        return m50502a("name", (String) null);
    }

    /* JADX INFO: renamed from: c */
    protected void m50516c(String str, int i3) {
        C5136tl c5136tl = this.f57196i;
        if (c5136tl != null) {
            c5136tl.m52682b(str, i3);
            return;
        }
        synchronized (this.f57193f) {
            JsonUtils.putInt(this.f57192d, str, i3);
        }
    }

    /* JADX INFO: renamed from: c */
    protected void m50517c(String str, long j3) {
        C5136tl c5136tl = this.f57196i;
        if (c5136tl != null) {
            c5136tl.m52683b(str, j3);
            return;
        }
        synchronized (this.f57193f) {
            JsonUtils.putLong(this.f57192d, str, j3);
        }
    }

    /* JADX INFO: renamed from: c */
    protected void m50518c(String str, String str2) {
        C5136tl c5136tl = this.f57196i;
        if (c5136tl != null) {
            c5136tl.m52684b(str, str2);
            return;
        }
        synchronized (this.f57193f) {
            JsonUtils.putString(this.f57192d, str, str2);
        }
    }

    /* JADX INFO: renamed from: c */
    protected boolean m50519c(String str) {
        boolean zHas;
        C5136tl c5136tl = this.f57196i;
        if (c5136tl != null) {
            return c5136tl.m52679a(str);
        }
        synchronized (this.f57193f) {
            zHas = this.f57192d.has(str);
        }
        return zHas;
    }

    /* JADX INFO: renamed from: d */
    public String m50520d() {
        if (m50519c("consent_string")) {
            return m50502a("consent_string", (String) null);
        }
        return m50521d("consent_string") ? m50512b("consent_string", (String) null) : this.f57189a.m52068j0().m50902k();
    }

    /* JADX INFO: renamed from: d */
    protected boolean m50521d(String str) {
        boolean zHas;
        C5136tl c5136tl = this.f57195h;
        if (c5136tl != null) {
            return c5136tl.m52679a(str);
        }
        synchronized (this.f57191c) {
            zHas = this.f57190b.has(str);
        }
        return zHas;
    }

    /* JADX INFO: renamed from: e */
    protected Object m50522e(String str) {
        Object objOpt;
        C5136tl c5136tl = this.f57196i;
        if (c5136tl != null) {
            return c5136tl.m52680b(str);
        }
        synchronized (this.f57193f) {
            objOpt = this.f57192d.opt(str);
        }
        return objOpt;
    }

    /* JADX INFO: renamed from: e */
    public String m50523e() {
        return this.f57198k;
    }

    /* JADX INFO: renamed from: f */
    public Bundle m50524f() {
        return BundleUtils.getBundle("custom_parameters", new Bundle(), m50531l());
    }

    /* JADX INFO: renamed from: f */
    public void m50525f(String str) {
        this.f57198k = str;
    }

    /* JADX INFO: renamed from: g */
    public JSONObject m50526g() {
        JSONObject jSONObject;
        C5136tl c5136tl = this.f57195h;
        if (c5136tl != null) {
            return c5136tl.m52674a();
        }
        synchronized (this.f57191c) {
            jSONObject = this.f57190b;
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: g */
    public void m50527g(String str) {
        this.f57197j = str;
    }

    public String getAdUnitId() {
        return m50512b("ad_unit_id", "");
    }

    public String getPlacement() {
        return this.f57197j;
    }

    /* JADX INFO: renamed from: h */
    public long m50528h() {
        return m50499a("init_completion_delay_ms", -1L);
    }

    /* JADX INFO: renamed from: i */
    public Map m50529i() {
        return this.f57194g;
    }

    /* JADX INFO: renamed from: k */
    public String m50530k() {
        return m50515c().split("_")[0];
    }

    /* JADX INFO: renamed from: l */
    public Bundle m50531l() {
        Bundle bundle;
        if (m50522e("server_parameters") instanceof JSONObject) {
            C5136tl c5136tl = this.f57196i;
            bundle = c5136tl != null ? (Bundle) c5136tl.m52670a(new Function() { // from class: com.applovin.impl.t00
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    return C4793oe.m50494a((C5136tl) obj);
                }
            }) : JsonUtils.toBundle(m50505a("server_parameters", (JSONObject) null));
        } else {
            bundle = new Bundle();
        }
        int iM50496j = m50496j();
        if (iM50496j != -1) {
            if (iM50496j == 2) {
                bundle.putBoolean("is_muted", this.f57189a.m52058f0().isMuted());
            } else {
                bundle.putBoolean("is_muted", iM50496j == 0);
            }
        }
        if (!bundle.containsKey("amount")) {
            bundle.putLong("amount", m50509b("amount", 0L));
        }
        if (!bundle.containsKey("currency")) {
            bundle.putString("currency", m50512b("currency", ""));
        }
        return bundle;
    }

    /* JADX INFO: renamed from: m */
    public long m50532m() {
        return m50499a("adapter_timeout_ms", ((Long) this.f57189a.m52027a(AbstractC5166ue.f59589N6)).longValue());
    }

    /* JADX INFO: renamed from: n */
    public Boolean m50533n() {
        String str = this.f57189a.m52058f0().getExtraParameters().get("huc");
        if (StringUtils.isValidString(str)) {
            return Boolean.valueOf(str);
        }
        return m50519c("huc") ? m50500a("huc", Boolean.FALSE) : m50510b("huc", (Boolean) null);
    }

    /* JADX INFO: renamed from: o */
    public Boolean m50534o() {
        String str = this.f57189a.m52058f0().getExtraParameters().get("dns");
        if (StringUtils.isValidString(str)) {
            return Boolean.valueOf(str);
        }
        return m50519c("dns") ? m50500a("dns", Boolean.FALSE) : m50510b("dns", (Boolean) null);
    }

    /* JADX INFO: renamed from: p */
    public boolean m50535p() {
        return m50500a("is_testing", Boolean.FALSE).booleanValue();
    }

    /* JADX INFO: renamed from: q */
    public boolean m50536q() {
        return m50500a("reinitialize_if_init_fails", Boolean.FALSE).booleanValue();
    }

    /* JADX INFO: renamed from: r */
    public boolean m50537r() {
        return m50500a("run_on_ui_thread", Boolean.TRUE).booleanValue();
    }

    /* JADX INFO: renamed from: s */
    public boolean m50538s() {
        return m50500a("eagerly_initialize", Boolean.TRUE).booleanValue();
    }

    public String toString() {
        return "MediationAdapterSpec{adapterClass='" + m50511b() + "', adapterName='" + m50515c() + "', isTesting=" + m50535p() + '}';
    }
}
