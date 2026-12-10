package com.applovin.impl.mediation;

import android.app.Activity;
import com.applovin.impl.AbstractC4822p6;
import com.applovin.impl.AbstractC5166ue;
import com.applovin.impl.C4182am;
import com.applovin.impl.C4183an;
import com.applovin.impl.C4364fi;
import com.applovin.impl.C4540ka;
import com.applovin.impl.C4577la;
import com.applovin.impl.C4793oe;
import com.applovin.impl.C5137tm;
import com.applovin.impl.C5171uj;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.adapter.MaxAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.mediation.e */
/* JADX INFO: loaded from: classes.dex */
public class C4676e {

    /* JADX INFO: renamed from: a */
    private final C5018j f56594a;

    /* JADX INFO: renamed from: b */
    private final C5030n f56595b;

    /* JADX INFO: renamed from: c */
    private final AtomicBoolean f56596c = new AtomicBoolean();

    /* JADX INFO: renamed from: d */
    private final Set f56597d = new HashSet();

    /* JADX INFO: renamed from: e */
    private final Object f56598e = new Object();

    /* JADX INFO: renamed from: f */
    private final JSONArray f56599f = new JSONArray();

    /* JADX INFO: renamed from: g */
    private final LinkedHashMap f56600g = new LinkedHashMap();

    /* JADX INFO: renamed from: h */
    private final Object f56601h = new Object();

    /* JADX INFO: renamed from: i */
    private final Map f56602i = new HashMap();

    /* JADX INFO: renamed from: j */
    private final Map f56603j = new HashMap();

    /* JADX INFO: renamed from: k */
    private final Object f56604k = new Object();

    /* JADX INFO: renamed from: l */
    private List f56605l;

    public C4676e(C5018j c5018j) {
        this.f56594a = c5018j;
        this.f56595b = c5018j.m52003I();
    }

    /* JADX INFO: renamed from: a */
    private C4793oe m49976a(C4793oe c4793oe) {
        List<C4793oe> list;
        if (((Boolean) this.f56594a.m52027a(AbstractC5166ue.f59580I7)).booleanValue()) {
            C4793oe c4793oe2 = (C4793oe) this.f56602i.get(c4793oe.m50511b());
            return c4793oe2 != null ? c4793oe2 : c4793oe;
        }
        if (!this.f56594a.m52070k0().m53594c() || (list = this.f56605l) == null) {
            return c4793oe;
        }
        for (C4793oe c4793oe3 : list) {
            if (c4793oe3.m50511b().equals(c4793oe.m50511b())) {
                return c4793oe3;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private List m49977a(JSONArray jSONArray, JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            arrayList.add(new C4793oe(Collections.EMPTY_MAP, JsonUtils.getJSONObject(jSONArray, i3, (JSONObject) null), jSONObject, this.f56594a));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m49978a(C4364fi c4364fi, MaxAdapter.InitializationStatus initializationStatus, String str) {
        if (initializationStatus == null || initializationStatus == MaxAdapter.InitializationStatus.INITIALIZING) {
            AbstractC4822p6.m50636a("Adapters should never report a null or INITIALIZING status.", new Object[0]);
            c4364fi.m48035a("Adapter reported INITIALIZING");
        } else if (initializationStatus == MaxAdapter.InitializationStatus.INITIALIZED_FAILURE) {
            c4364fi.m48035a(str);
        } else {
            c4364fi.m48040b(initializationStatus);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m49980c(C4793oe c4793oe) {
        String strM50511b = c4793oe.m50511b();
        synchronized (this.f56598e) {
            try {
                if (this.f56597d.contains(strM50511b)) {
                    return;
                }
                this.f56597d.add(strM50511b);
                this.f56594a.m51997D().m49512a(C4540ka.f55783w, C4577la.m49482a(c4793oe));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public C4364fi m49981a(C4793oe c4793oe, Activity activity) {
        C4793oe c4793oeM49976a = m49976a(c4793oe);
        if (c4793oeM49976a == null) {
            return C4364fi.m48023a("AdapterInitialization:" + c4793oe.m50515c(), MaxAdapter.InitializationStatus.DOES_NOT_APPLY);
        }
        String strM50511b = c4793oe.m50511b();
        synchronized (this.f56604k) {
            try {
                C4364fi c4364fi = (C4364fi) this.f56603j.get(strM50511b);
                if (c4364fi == null || (c4364fi.m48043d() && c4793oeM49976a.m50536q())) {
                    final C4364fi c4364fi2 = new C4364fi("AdapterInitialization:" + c4793oe.m50515c());
                    this.f56603j.put(strM50511b, c4364fi2);
                    C4680g c4680gM49993a = this.f56594a.m52006L().m49993a(c4793oeM49976a);
                    if (c4680gM49993a == null) {
                        c4364fi2.m48035a("Adapter implementation not found");
                        return c4364fi2;
                    }
                    if (C5030n.m52216a()) {
                        this.f56595b.m52231d("MediationAdapterInitializationManager", "Initializing adapter " + c4793oeM49976a);
                    }
                    m49980c(c4793oeM49976a);
                    c4680gM49993a.m50070a(MaxAdapterParametersImpl.m49746a(c4793oeM49976a), activity, new MaxAdapter.OnCompletionListener() { // from class: com.applovin.impl.mediation.t
                        @Override // com.applovin.mediation.adapter.MaxAdapter.OnCompletionListener
                        public final void onCompletion(MaxAdapter.InitializationStatus initializationStatus, String str) {
                            C4676e.m49978a(c4364fi2, initializationStatus, str);
                        }
                    });
                    C4183an.m46234a(c4793oeM49976a.m50532m(), c4364fi2, "The adapter (" + c4793oe.m50515c() + ") timed out initializing", "MediationAdapterInitializationManager", this.f56594a);
                    return c4364fi2;
                }
                return c4364fi;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public Integer m49982a(String str) {
        Integer num;
        synchronized (this.f56601h) {
            num = (Integer) this.f56600g.get(str);
        }
        return num;
    }

    /* JADX INFO: renamed from: a */
    public Set m49983a() {
        HashSet hashSet;
        synchronized (this.f56601h) {
            hashSet = new HashSet(this.f56600g.keySet());
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: a */
    public void m49984a(Activity activity) {
        if (this.f56596c.compareAndSet(false, true)) {
            String str = (String) this.f56594a.m52028a(C5171uj.f59638G);
            if (StringUtils.isValidString(str)) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    List<C4793oe> listM49977a = m49977a(JsonUtils.getJSONArray(jSONObject, this.f56594a.m52070k0().m53594c() ? "test_mode_auto_init_adapters" : "auto_init_adapters", new JSONArray()), jSONObject);
                    this.f56605l = listM49977a;
                    for (C4793oe c4793oe : listM49977a) {
                        this.f56602i.put(c4793oe.m50511b(), c4793oe);
                    }
                    long j3 = StringUtils.parseLong(this.f56594a.m52058f0().getExtraParameters().get("adapter_initialization_delay_ms"), -1L);
                    C4182am c4182am = new C4182am(listM49977a, activity, this.f56594a);
                    if (j3 > 0) {
                        this.f56594a.m52066i0().m52700a(c4182am, C5137tm.b.MEDIATION, j3);
                    } else {
                        this.f56594a.m52066i0().m52697a(c4182am);
                    }
                } catch (JSONException e3) {
                    if (C5030n.m52216a()) {
                        this.f56595b.m52228a("MediationAdapterInitializationManager", "Failed to parse auto-init adapters JSON", e3);
                    }
                    AbstractC4822p6.m50637a((Throwable) e3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    void m49985a(C4793oe c4793oe, long j3, MaxAdapter.InitializationStatus initializationStatus, String str) {
        boolean zM49989b;
        if (initializationStatus == null || initializationStatus == MaxAdapter.InitializationStatus.INITIALIZING) {
            return;
        }
        synchronized (this.f56601h) {
            try {
                zM49989b = m49989b(c4793oe);
                if (!zM49989b) {
                    this.f56600g.put(c4793oe.m50511b(), Integer.valueOf(initializationStatus.getCode()));
                    JSONObject jSONObject = new JSONObject();
                    JsonUtils.putString(jSONObject, "class", c4793oe.m50511b());
                    JsonUtils.putString(jSONObject, "init_status", String.valueOf(initializationStatus.getCode()));
                    JsonUtils.putLong(jSONObject, "init_time_ms", j3);
                    JsonUtils.putString(jSONObject, "error_message", JSONObject.quote(str));
                    this.f56599f.put(jSONObject);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zM49989b) {
            return;
        }
        this.f56594a.m52033a(c4793oe);
        this.f56594a.m52011P().processAdapterInitializationPostback(c4793oe, j3, initializationStatus, str);
        this.f56594a.m52079q().m51920a(initializationStatus, c4793oe.m50511b());
    }

    /* JADX INFO: renamed from: a */
    public void m49986a(MaxAdapter.InitializationStatus initializationStatus) {
        synchronized (this.f56601h) {
            this.f56600g.put("com.applovin.mediation.adapters.AppLovinMediationAdapter", Integer.valueOf(initializationStatus.getCode()));
        }
        this.f56594a.m52079q().m51920a(initializationStatus, "com.applovin.mediation.adapters.AppLovinMediationAdapter");
    }

    /* JADX INFO: renamed from: b */
    public JSONArray m49987b() {
        JSONArray jSONArrayShallowCopy;
        synchronized (this.f56601h) {
            jSONArrayShallowCopy = JsonUtils.shallowCopy(this.f56599f);
        }
        return jSONArrayShallowCopy;
    }

    /* JADX INFO: renamed from: b */
    public void m49988b(C4793oe c4793oe, Activity activity) {
        List list;
        if (((Boolean) this.f56594a.m52027a(AbstractC5166ue.f59582J7)).booleanValue()) {
            m49981a(c4793oe, activity);
            return;
        }
        if (((Boolean) this.f56594a.m52027a(AbstractC5166ue.f59580I7)).booleanValue()) {
            C4793oe c4793oe2 = (C4793oe) this.f56602i.get(c4793oe.m50511b());
            if (c4793oe2 != null) {
                c4793oe = c4793oe2;
            }
        } else {
            if (this.f56594a.m52070k0().m53594c() && (list = this.f56605l) != null) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        c4793oe = null;
                        break;
                    }
                    C4793oe c4793oe3 = (C4793oe) it.next();
                    if (c4793oe3.m50511b().equals(c4793oe.m50511b())) {
                        c4793oe = c4793oe3;
                        break;
                    }
                }
            }
            if (c4793oe == null) {
                return;
            }
        }
        C4680g c4680gM49993a = this.f56594a.m52006L().m49993a(c4793oe);
        if (c4680gM49993a == null) {
            C5030n.m52223h("MediationAdapterInitializationManager", "Mediation adapter could not be initialized, double check that the adapter is included in your build. Adapter spec: " + c4793oe);
            return;
        }
        if (C5030n.m52216a()) {
            this.f56595b.m52231d("MediationAdapterInitializationManager", "Initializing adapter " + c4793oe);
        }
        m49980c(c4793oe);
        c4680gM49993a.m50070a(MaxAdapterParametersImpl.m49746a(c4793oe), activity, (MaxAdapter.OnCompletionListener) null);
    }

    /* JADX INFO: renamed from: b */
    boolean m49989b(C4793oe c4793oe) {
        boolean zContainsKey;
        synchronized (this.f56601h) {
            zContainsKey = this.f56600g.containsKey(c4793oe.m50511b());
        }
        return zContainsKey;
    }

    /* JADX INFO: renamed from: c */
    public boolean m49990c() {
        return this.f56596c.get();
    }
}
