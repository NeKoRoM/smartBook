package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.bq */
/* JADX INFO: loaded from: classes4.dex */
public class C4223bq implements InterfaceC4437hh {

    /* JADX INFO: renamed from: a */
    private final String f53468a;

    /* JADX INFO: renamed from: b */
    private final List f53469b;

    /* JADX INFO: renamed from: c */
    private final String f53470c;

    /* JADX INFO: renamed from: d */
    private final Set f53471d;

    private C4223bq(String str, List list, String str2, Set set) {
        this.f53468a = str;
        this.f53469b = list;
        this.f53470c = str2;
        this.f53471d = set;
    }

    /* JADX INFO: renamed from: a */
    public static C4223bq m46720a(C4337es c4337es, AbstractC4335eq abstractC4335eq, C5018j c5018j) {
        try {
            String str = (String) c4337es.m47704a().get("vendor");
            C4337es c4337esM47705b = c4337es.m47705b("VerificationParameters");
            String strM47709d = c4337esM47705b != null ? c4337esM47705b.m47709d() : null;
            List listM47703a = c4337es.m47703a("JavaScriptResource");
            ArrayList arrayList = new ArrayList(listM47703a.size());
            Iterator it = listM47703a.iterator();
            while (it.hasNext()) {
                C4446hq c4446hqM48600a = C4446hq.m48600a((C4337es) it.next(), c5018j);
                if (c4446hqM48600a != null) {
                    arrayList.add(c4446hqM48600a);
                }
            }
            HashMap map = new HashMap();
            AbstractC4731mq.m50172a(c4337es, map, abstractC4335eq, c5018j);
            return new C4223bq(str, arrayList, strM47709d, (Set) map.get("verificationNotExecuted"));
        } catch (Throwable th) {
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52228a("VastAdVerification", "Error occurred while initializing", th);
            }
            c5018j.m51997D().m49519a("VastAdVerification", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C4223bq m46721a(JSONObject jSONObject, C5018j c5018j) {
        if (jSONObject == null) {
            return null;
        }
        String string = JsonUtils.getString(jSONObject, "vendor_id", null);
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "javascript_resources", new JSONArray());
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            C4446hq c4446hqM48601a = C4446hq.m48601a(JsonUtils.getJSONObject(jSONArray, i3, (JSONObject) null), c5018j);
            if (c4446hqM48601a != null) {
                arrayList.add(c4446hqM48601a);
            }
        }
        String string2 = JsonUtils.getString(jSONObject, "verification_parameters", null);
        JSONArray jSONArray2 = JsonUtils.getJSONArray(jSONObject, "error_event_trackers", new JSONArray());
        HashSet hashSet = new HashSet();
        for (int i4 = 0; i4 < jSONArray2.length(); i4++) {
            C4556kq c4556kqM49331a = C4556kq.m49331a(JsonUtils.getJSONObject(jSONArray2, i4, (JSONObject) null), c5018j);
            if (c4556kqM49331a != null) {
                hashSet.add(c4556kqM49331a);
            }
        }
        return new C4223bq(string, arrayList, string2, hashSet);
    }

    @Override // com.applovin.impl.InterfaceC4437hh
    /* JADX INFO: renamed from: a */
    public JSONObject mo46259a() {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "vendor_id", this.f53468a);
        if (this.f53469b != null) {
            JSONArray jSONArray = new JSONArray();
            Iterator it = this.f53469b.iterator();
            while (it.hasNext()) {
                jSONArray.put(((C4446hq) it.next()).mo46259a());
            }
            JsonUtils.putJsonArray(jSONObject, "javascript_resources", jSONArray);
        }
        JsonUtils.putString(jSONObject, "verification_parameters", this.f53470c);
        if (this.f53471d != null) {
            JSONArray jSONArray2 = new JSONArray();
            Iterator it2 = this.f53471d.iterator();
            while (it2.hasNext()) {
                jSONArray2.put(((C4556kq) it2.next()).mo46259a());
            }
            JsonUtils.putJsonArray(jSONObject, "error_event_trackers", jSONArray2);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: b */
    public Set m46722b() {
        return this.f53471d;
    }

    /* JADX INFO: renamed from: c */
    public List m46723c() {
        return this.f53469b;
    }

    /* JADX INFO: renamed from: d */
    public String m46724d() {
        return this.f53468a;
    }

    /* JADX INFO: renamed from: e */
    public String m46725e() {
        return this.f53470c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C4223bq c4223bq = (C4223bq) obj;
        String str = this.f53468a;
        if (str == null ? c4223bq.f53468a != null : !str.equals(c4223bq.f53468a)) {
            return false;
        }
        List list = this.f53469b;
        if (list == null ? c4223bq.f53469b != null : !list.equals(c4223bq.f53469b)) {
            return false;
        }
        String str2 = this.f53470c;
        if (str2 == null ? c4223bq.f53470c != null : !str2.equals(c4223bq.f53470c)) {
            return false;
        }
        Set set = this.f53471d;
        Set set2 = c4223bq.f53471d;
        if (set != null) {
            return set.equals(set2);
        }
        return set2 == null;
    }

    public int hashCode() {
        String str = this.f53468a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        List list = this.f53469b;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        String str2 = this.f53470c;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Set set = this.f53471d;
        return iHashCode3 + (set != null ? set.hashCode() : 0);
    }

    public String toString() {
        return "VastAdVerification{vendorId='" + this.f53468a + "'javascriptResources='" + this.f53469b + "'verificationParameters='" + this.f53470c + "'errorEventTrackers='" + this.f53471d + "'}";
    }
}
