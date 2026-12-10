package com.applovin.impl;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.StringUtils;
import com.json.mediationsdk.metadata.C13781a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.qn */
/* JADX INFO: loaded from: classes14.dex */
public class SharedPreferencesOnSharedPreferenceChangeListenerC4882qn implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: a */
    private final C5018j f57581a;

    /* JADX INFO: renamed from: b */
    private final SharedPreferences f57582b;

    /* JADX INFO: renamed from: c */
    private Integer f57583c;

    /* JADX INFO: renamed from: d */
    private Integer f57584d;

    /* JADX INFO: renamed from: e */
    private Integer f57585e;

    /* JADX INFO: renamed from: f */
    private String f57586f;

    /* JADX INFO: renamed from: g */
    private String f57587g;

    /* JADX INFO: renamed from: h */
    private String f57588h;

    /* JADX INFO: renamed from: i */
    private String f57589i;

    /* JADX INFO: renamed from: j */
    private String f57590j;

    /* JADX INFO: renamed from: k */
    private final List f57591k;

    public SharedPreferencesOnSharedPreferenceChangeListenerC4882qn(C5018j c5018j) {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(C5018j.m51984m());
        this.f57582b = defaultSharedPreferences;
        this.f57591k = new ArrayList();
        this.f57581a = c5018j;
        defaultSharedPreferences.registerOnSharedPreferenceChangeListener(this);
        this.f57583c = m50882a(C5171uj.f59661p.m53005a());
        this.f57584d = m50882a(C5171uj.f59662q.m53005a());
        this.f57585e = m50888h();
        this.f57586f = (String) C5208vj.m53196a(C5171uj.f59664s, (Object) null, defaultSharedPreferences, false);
        this.f57587g = (String) C5208vj.m53196a(C5171uj.f59665t, (Object) null, defaultSharedPreferences, false);
        this.f57588h = (String) C5208vj.m53196a(C5171uj.f59666u, (Object) null, defaultSharedPreferences, false);
        this.f57589i = (String) C5208vj.m53196a(C5171uj.f59668w, (Object) null, defaultSharedPreferences, false);
        this.f57590j = (String) C5208vj.m53196a(C5171uj.f59670y, (Object) null, defaultSharedPreferences, false);
        m50886c(this.f57587g);
    }

    /* JADX INFO: renamed from: a */
    private Integer m50882a(String str) {
        if (this.f57582b.contains(str)) {
            Integer num = (Integer) C5208vj.m53198a(str, null, Integer.class, this.f57582b, false);
            if (num != null) {
                return num;
            }
            Long l2 = (Long) C5208vj.m53198a(str, null, Long.class, this.f57582b, false);
            if (l2 != null && l2.longValue() >= -2147483648L && l2.longValue() <= 2147483647L) {
                return Integer.valueOf(l2.intValue());
            }
            String str2 = (String) C5208vj.m53198a(str, null, String.class, this.f57582b, false);
            if (str2 != null) {
                if (StringUtils.isNumeric(str2)) {
                    return Integer.valueOf(Integer.parseInt(str2));
                }
                this.f57581a.m52003I();
                if (C5030n.m52216a()) {
                    this.f57581a.m52003I().m52230b("TcfManager", "String value (" + str2 + ") for " + str + " is not numeric - storing value as null");
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private String m50883a(String str, Object obj) {
        StringBuilder sb = new StringBuilder();
        sb.append("\n");
        sb.append(str);
        sb.append(" - ");
        sb.append(obj != null ? obj.toString() : "No value set");
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    private void m50884a() {
        this.f57583c = null;
        this.f57585e = null;
        this.f57586f = null;
        this.f57587g = null;
        this.f57588h = null;
        Iterator it = this.f57591k.iterator();
        while (it.hasNext()) {
            ((C4919rn) it.next()).m51303a(null);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m50885b(String str) {
        for (C4919rn c4919rn : this.f57591k) {
            if (c4919rn.m51308f() == C4919rn.a.ATP_NETWORK && c4919rn.m51306d() != null) {
                c4919rn.m51303a(AbstractC5138tn.m52712a(c4919rn.m51306d().intValue(), str));
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m50886c(String str) {
        this.f57581a.m52003I();
        if (C5030n.m52216a()) {
            this.f57581a.m52003I().m52227a("TcfManager", "Attempting to update consent from Additional Consent string: " + str);
        }
        Boolean boolM52712a = AbstractC5138tn.m52712a(1301, str);
        if (boolM52712a == null) {
            this.f57581a.m52003I();
            if (C5030n.m52216a()) {
                this.f57581a.m52003I().m52227a("TcfManager", "AC string is not valid or AppLovin was not listed on the CMP flow - no consent update");
                return;
            }
            return;
        }
        if (boolM52712a.booleanValue()) {
            this.f57581a.m52003I();
            if (C5030n.m52216a()) {
                this.f57581a.m52003I().m52227a("TcfManager", "Found AppLovin ID in the list of consented ATP IDs - setting user consent to true");
            }
            AbstractC4123a4.m45765b(true, C5018j.m51984m());
        } else {
            this.f57581a.m52003I();
            if (C5030n.m52216a()) {
                this.f57581a.m52003I().m52227a("TcfManager", "Could not find AppLovin ID in the list of consented ATP IDs - setting user consent to false");
            }
            AbstractC4123a4.m45765b(false, C5018j.m51984m());
        }
        this.f57581a.m52007L0();
    }

    /* JADX INFO: renamed from: d */
    private void m50887d(String str) {
        if (str == null) {
            Iterator it = this.f57591k.iterator();
            while (it.hasNext()) {
                ((C4919rn) it.next()).m51303a(null);
            }
        } else {
            for (C4919rn c4919rn : this.f57591k) {
                if (c4919rn.m51308f() == C4919rn.a.TCF_VENDOR && c4919rn.m51306d() != null) {
                    c4919rn.m51303a(Boolean.valueOf(AbstractC5138tn.m52714a(str, c4919rn.m51306d().intValue() - 1)));
                }
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private Integer m50888h() {
        String strM53005a = C5171uj.f59663r.m53005a();
        if (this.f57582b.contains(strM53005a)) {
            Integer num = (Integer) C5208vj.m53198a(strM53005a, null, Integer.class, this.f57582b, false);
            if (num != null) {
                if (num.intValue() == 1 || num.intValue() == 0) {
                    return num;
                }
                this.f57581a.m52003I();
                if (C5030n.m52216a()) {
                    this.f57581a.m52003I().m52230b("TcfManager", "Integer value (" + num + ") for " + strM53005a + " is invalid - setting GDPR Applies to null");
                }
                return null;
            }
            Long l2 = (Long) C5208vj.m53198a(strM53005a, null, Long.class, this.f57582b, false);
            if (l2 != null) {
                if (l2.longValue() == 1 || l2.longValue() == 0) {
                    return Integer.valueOf(l2.intValue());
                }
                this.f57581a.m52003I();
                if (C5030n.m52216a()) {
                    this.f57581a.m52003I().m52230b("TcfManager", "Long value (" + l2 + ") for " + strM53005a + " is invalid - setting GDPR Applies to null");
                }
                return null;
            }
            Boolean bool = (Boolean) C5208vj.m53198a(strM53005a, null, Boolean.class, this.f57582b, false);
            if (bool != null) {
                return Integer.valueOf(bool.booleanValue() ? 1 : 0);
            }
            String str = (String) C5208vj.m53198a(strM53005a, null, String.class, this.f57582b, false);
            if (str != null) {
                if ("1".equals(str) || C13781a.f101796g.equals(str)) {
                    return 1;
                }
                if ("0".equals(str) || "false".equals(str)) {
                    return 0;
                }
                this.f57581a.m52003I();
                if (C5030n.m52216a()) {
                    this.f57581a.m52003I().m52230b("TcfManager", "String value (" + str + ") for " + strM53005a + " is invalid - setting GDPR Applies to null");
                }
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public Boolean m50889a(int i3) {
        return AbstractC5138tn.m52712a(i3, this.f57587g);
    }

    /* JADX INFO: renamed from: a */
    public void m50890a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.f57591k.add(((C4507je) it.next()).m49044t());
        }
        m50887d(this.f57588h);
        m50885b(this.f57587g);
    }

    /* JADX INFO: renamed from: b */
    public Boolean m50891b(int i3) {
        String str = this.f57589i;
        if (str == null) {
            return null;
        }
        return Boolean.valueOf(AbstractC5138tn.m52714a(str, i3 - 1));
    }

    /* JADX INFO: renamed from: b */
    public boolean m50892b() {
        return AbstractC5138tn.m52713a(this.f57587g);
    }

    /* JADX INFO: renamed from: c */
    public Boolean m50893c(int i3) {
        String str = this.f57590j;
        if (str == null) {
            return null;
        }
        return Boolean.valueOf(AbstractC5138tn.m52714a(str, i3 - 1));
    }

    /* JADX INFO: renamed from: c */
    public String m50894c() {
        return this.f57587g;
    }

    /* JADX INFO: renamed from: d */
    public Boolean m50895d(int i3) {
        String str = this.f57588h;
        if (str == null) {
            return null;
        }
        return Boolean.valueOf(AbstractC5138tn.m52714a(str, i3 - 1));
    }

    /* JADX INFO: renamed from: d */
    public String m50896d() {
        return AbstractC4802on.m50586a(this.f57583c);
    }

    /* JADX INFO: renamed from: e */
    public Integer m50897e() {
        return this.f57583c;
    }

    /* JADX INFO: renamed from: f */
    public Integer m50898f() {
        return this.f57584d;
    }

    /* JADX INFO: renamed from: g */
    public Integer m50899g() {
        return this.f57585e;
    }

    /* JADX INFO: renamed from: i */
    public List m50900i() {
        return this.f57591k;
    }

    /* JADX INFO: renamed from: j */
    public String m50901j() {
        return m50883a("CMP Name", m50896d()) + m50883a("CMP SDK ID", this.f57583c) + m50883a("CMP SDK Version", this.f57584d) + m50883a(C5171uj.f59663r.m53005a(), this.f57585e) + m50883a(C5171uj.f59664s.m53005a(), this.f57586f) + m50883a(C5171uj.f59665t.m53005a(), this.f57587g);
    }

    /* JADX INFO: renamed from: k */
    public String m50902k() {
        return this.f57586f;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (str == null) {
            this.f57581a.m52003I();
            if (C5030n.m52216a()) {
                this.f57581a.m52003I().m52227a("TcfManager", "SharedPreferences are cleared - setting all stored TC data to null");
            }
            m50884a();
            return;
        }
        if (str.equals(C5171uj.f59661p.m53005a())) {
            this.f57583c = m50882a(str);
            this.f57581a.m52003I();
            if (C5030n.m52216a()) {
                this.f57581a.m52003I().m52227a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + this.f57583c);
            }
            this.f57581a.m52007L0();
            return;
        }
        if (str.equals(C5171uj.f59662q.m53005a())) {
            this.f57584d = m50882a(str);
            this.f57581a.m52003I();
            if (C5030n.m52216a()) {
                this.f57581a.m52003I().m52227a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + this.f57584d);
                return;
            }
            return;
        }
        if (str.equals(C5171uj.f59663r.m53005a())) {
            this.f57585e = m50888h();
            this.f57581a.m52003I();
            if (C5030n.m52216a()) {
                this.f57581a.m52003I().m52227a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + this.f57585e);
                return;
            }
            return;
        }
        if (str.equals(C5171uj.f59664s.m53005a())) {
            this.f57586f = (String) C5208vj.m53197a(str, (Object) null, String.class, sharedPreferences);
            this.f57581a.m52003I();
            if (C5030n.m52216a()) {
                this.f57581a.m52003I().m52227a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + this.f57586f);
            }
            this.f57581a.m52007L0();
            return;
        }
        if (str.equals(C5171uj.f59665t.m53005a())) {
            this.f57587g = (String) C5208vj.m53197a(str, (Object) null, String.class, sharedPreferences);
            this.f57581a.m52003I();
            if (C5030n.m52216a()) {
                this.f57581a.m52003I().m52227a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + this.f57587g);
            }
            m50886c(this.f57587g);
            m50885b(this.f57587g);
            return;
        }
        if (str.equals(C5171uj.f59666u.m53005a())) {
            this.f57588h = (String) C5208vj.m53197a(str, (Object) null, String.class, sharedPreferences);
            this.f57581a.m52003I();
            if (C5030n.m52216a()) {
                this.f57581a.m52003I().m52227a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + this.f57588h);
            }
            m50887d(this.f57588h);
            return;
        }
        if (str.equals(C5171uj.f59667v.m53005a())) {
            String str2 = (String) C5208vj.m53197a(str, (Object) null, String.class, sharedPreferences);
            this.f57581a.m52003I();
            if (C5030n.m52216a()) {
                this.f57581a.m52003I().m52227a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + str2);
                return;
            }
            return;
        }
        if (str.equals(C5171uj.f59668w.m53005a())) {
            this.f57589i = (String) C5208vj.m53197a(str, (Object) null, String.class, sharedPreferences);
            this.f57581a.m52003I();
            if (C5030n.m52216a()) {
                this.f57581a.m52003I().m52227a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + this.f57589i);
                return;
            }
            return;
        }
        if (str.equals(C5171uj.f59669x.m53005a())) {
            String str3 = (String) C5208vj.m53197a(str, (Object) null, String.class, sharedPreferences);
            this.f57581a.m52003I();
            if (C5030n.m52216a()) {
                this.f57581a.m52003I().m52227a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + str3);
                return;
            }
            return;
        }
        if (str.equals(C5171uj.f59670y.m53005a())) {
            this.f57590j = (String) C5208vj.m53197a(str, (Object) null, String.class, sharedPreferences);
            this.f57581a.m52003I();
            if (C5030n.m52216a()) {
                this.f57581a.m52003I().m52227a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + this.f57590j);
                return;
            }
            return;
        }
        if (str.contains("IABTCF_PublisherRestrictions")) {
            String str4 = (String) C5208vj.m53197a(str, (Object) null, String.class, sharedPreferences);
            this.f57581a.m52003I();
            if (C5030n.m52216a()) {
                this.f57581a.m52003I().m52227a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + str4);
            }
        }
    }
}
