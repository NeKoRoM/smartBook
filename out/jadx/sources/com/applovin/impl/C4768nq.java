package com.applovin.impl;

import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.nq */
/* JADX INFO: loaded from: classes4.dex */
public class C4768nq implements InterfaceC4437hh {

    /* JADX INFO: renamed from: a */
    private List f57019a;

    /* JADX INFO: renamed from: b */
    private List f57020b;

    /* JADX INFO: renamed from: c */
    private int f57021c;

    /* JADX INFO: renamed from: d */
    private Uri f57022d;

    /* JADX INFO: renamed from: f */
    private final Set f57023f;

    /* JADX INFO: renamed from: g */
    private C4409gq f57024g;

    /* JADX INFO: renamed from: h */
    private final Map f57025h;

    private C4768nq() {
        this.f57019a = Collections.emptyList();
        this.f57020b = Collections.emptyList();
        this.f57023f = new HashSet();
        this.f57025h = new HashMap();
    }

    private C4768nq(AbstractC4335eq abstractC4335eq) {
        this.f57019a = Collections.emptyList();
        this.f57020b = Collections.emptyList();
        this.f57023f = new HashSet();
        this.f57025h = new HashMap();
        this.f57020b = abstractC4335eq.m47692f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m50318a(C4805oq c4805oq, C4805oq c4805oq2) {
        return Long.compare(c4805oq.m50612b(), c4805oq2.m50612b());
    }

    /* JADX INFO: renamed from: a */
    private static int m50319a(String str, C5018j c5018j) {
        try {
            List<String> listExplode = CollectionUtils.explode(str, StringUtils.PROCESS_POSTFIX_DELIMITER);
            if (listExplode.size() == 3) {
                return (int) (TimeUnit.HOURS.toSeconds(com.applovin.impl.sdk.utils.StringUtils.parseInt(listExplode.get(0))) + TimeUnit.MINUTES.toSeconds(com.applovin.impl.sdk.utils.StringUtils.parseInt(listExplode.get(1))) + ((long) com.applovin.impl.sdk.utils.StringUtils.parseInt(listExplode.get(2))));
            }
        } catch (Throwable unused) {
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52230b("VastVideoCreative", "Unable to parse duration from \"" + str + "\"");
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static C4768nq m50320a(C4337es c4337es, C4768nq c4768nq, AbstractC4335eq abstractC4335eq, C5018j c5018j) {
        C4337es c4337esM47707c;
        C4409gq c4409gqM48346a;
        List listM47703a;
        C4337es c4337esM47707c2;
        List listM50322a;
        C4337es c4337esM47707c3;
        int iM50319a;
        if (c4337es == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (abstractC4335eq == null) {
            throw new IllegalArgumentException("No context specified.");
        }
        if (c5018j == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        if (c4768nq == null) {
            try {
                c4768nq = new C4768nq(abstractC4335eq);
            } catch (Throwable th) {
                c5018j.m52003I();
                if (C5030n.m52216a()) {
                    c5018j.m52003I().m52228a("VastVideoCreative", "Error occurred while initializing", th);
                }
                c5018j.m51997D().m49519a("VastVideoCreative", th);
                return null;
            }
        }
        if (c4768nq.f57021c == 0 && (c4337esM47707c3 = c4337es.m47707c("Duration")) != null && (iM50319a = m50319a(c4337esM47707c3.m47709d(), c5018j)) > 0) {
            c4768nq.f57021c = iM50319a;
        }
        C4337es c4337esM47707c4 = c4337es.m47707c("MediaFiles");
        if (c4337esM47707c4 != null && (listM50322a = m50322a(c4337esM47707c4, c5018j)) != null && listM50322a.size() > 0) {
            List list = c4768nq.f57019a;
            if (list != null) {
                listM50322a.addAll(list);
            }
            c4768nq.f57019a = listM50322a;
        }
        C4337es c4337esM47707c5 = c4337es.m47707c("VideoClicks");
        if (c4337esM47707c5 != null) {
            if (c4768nq.f57022d == null && (c4337esM47707c2 = c4337esM47707c5.m47707c("ClickThrough")) != null) {
                String strM47709d = c4337esM47707c2.m47709d();
                if (com.applovin.impl.sdk.utils.StringUtils.isValidString(strM47709d)) {
                    c4768nq.f57022d = Uri.parse(strM47709d);
                }
            }
            AbstractC4731mq.m50173a(c4337esM47707c5.m47703a("ClickTracking"), c4768nq.f57023f, abstractC4335eq, c5018j);
        }
        C4337es c4337esM47707c6 = c4337es.m47707c("Icons");
        if (c4337esM47707c6 != null && (c4409gqM48346a = C4409gq.m48346a((c4337esM47707c = c4337esM47707c6.m47707c("Icon")), c5018j)) != null) {
            C4337es c4337esM47707c7 = c4337esM47707c.m47707c("IconClicks");
            if (c4337esM47707c7 != null && (listM47703a = c4337esM47707c7.m47703a("IconClickTracking")) != null) {
                AbstractC4731mq.m50173a(listM47703a, c4409gqM48346a.f54792a, abstractC4335eq, c5018j);
            }
            List listM47703a2 = c4337esM47707c.m47703a("IconViewTracking");
            if (listM47703a2 != null) {
                AbstractC4731mq.m50173a(listM47703a2, c4409gqM48346a.f54793b, abstractC4335eq, c5018j);
            }
            c4768nq.f57024g = c4409gqM48346a;
        }
        AbstractC4731mq.m50172a(c4337es, c4768nq.f57025h, abstractC4335eq, c5018j);
        return c4768nq;
    }

    /* JADX INFO: renamed from: a */
    public static C4768nq m50321a(JSONObject jSONObject, C5018j c5018j) {
        if (jSONObject == null) {
            return null;
        }
        C4768nq c4768nq = new C4768nq();
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "video_files", new JSONArray());
        c4768nq.f57019a = new ArrayList();
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            C4805oq c4805oqM50610a = C4805oq.m50610a(JsonUtils.getJSONObject(jSONArray, i3, (JSONObject) null), c5018j);
            if (c4805oqM50610a != null) {
                c4768nq.f57019a.add(c4805oqM50610a);
            }
        }
        c4768nq.f57020b = JsonUtils.getStringList(jSONObject, "preferred_video_file_types", Collections.emptyList());
        c4768nq.f57021c = JsonUtils.getInt(jSONObject, "duration_seconds", 0);
        String string = JsonUtils.getString(jSONObject, "destination_uri", null);
        c4768nq.f57022d = com.applovin.impl.sdk.utils.StringUtils.isValidString(string) ? Uri.parse(string) : null;
        JSONArray jSONArray2 = JsonUtils.getJSONArray(jSONObject, "click_trackers", new JSONArray());
        for (int i4 = 0; i4 < jSONArray2.length(); i4++) {
            C4556kq c4556kqM49331a = C4556kq.m49331a(JsonUtils.getJSONObject(jSONArray2, i4, (JSONObject) null), c5018j);
            if (c4556kqM49331a != null) {
                c4768nq.f57023f.add(c4556kqM49331a);
            }
        }
        c4768nq.f57024g = C4409gq.m48347a(JsonUtils.getJSONObject(jSONObject, "industry_icon", (JSONObject) null), c5018j);
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "event_trackers", new JSONObject());
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            HashSet hashSet = new HashSet();
            String next = itKeys.next();
            JSONArray jSONArray3 = JsonUtils.getJSONArray(jSONObject2, next, new JSONArray());
            for (int i5 = 0; i5 < jSONArray3.length(); i5++) {
                C4556kq c4556kqM49331a2 = C4556kq.m49331a(JsonUtils.getJSONObject(jSONArray3, i5, (JSONObject) null), c5018j);
                if (c4556kqM49331a2 != null) {
                    hashSet.add(c4556kqM49331a2);
                }
            }
            c4768nq.f57025h.put(next, hashSet);
        }
        return c4768nq;
    }

    /* JADX INFO: renamed from: a */
    private static List m50322a(C4337es c4337es, C5018j c5018j) {
        List listM47703a = c4337es.m47703a("MediaFile");
        ArrayList arrayList = new ArrayList(listM47703a.size());
        List<String> listExplode = CollectionUtils.explode((String) c5018j.m52027a(C5097sj.f58784I4));
        List<String> listExplode2 = CollectionUtils.explode((String) c5018j.m52027a(C5097sj.f58777H4));
        Iterator it = listM47703a.iterator();
        while (it.hasNext()) {
            C4805oq c4805oqM50609a = C4805oq.m50609a((C4337es) it.next(), c5018j);
            if (c4805oqM50609a != null) {
                try {
                    String strM50613c = c4805oqM50609a.m50613c();
                    if (!com.applovin.impl.sdk.utils.StringUtils.isValidString(strM50613c) || listExplode.contains(strM50613c)) {
                        if (((Boolean) c5018j.m52027a(C5097sj.f58791J4)).booleanValue()) {
                            String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(c4805oqM50609a.m50615e().toString());
                            if (com.applovin.impl.sdk.utils.StringUtils.isValidString(fileExtensionFromUrl) && !listExplode2.contains(fileExtensionFromUrl)) {
                                arrayList.add(c4805oqM50609a);
                            }
                        }
                        c5018j.m52003I();
                        if (C5030n.m52216a()) {
                            c5018j.m52003I().m52234k("VastVideoCreative", "Video file not supported: " + c4805oqM50609a);
                        }
                    } else {
                        arrayList.add(c4805oqM50609a);
                    }
                } catch (Throwable th) {
                    c5018j.m52003I();
                    if (C5030n.m52216a()) {
                        c5018j.m52003I().m52228a("VastVideoCreative", "Failed to validate video file: " + c4805oqM50609a, th);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public C4805oq m50324a(long j3) {
        List list = this.f57019a;
        C4805oq c4805oq = null;
        if (list == null || list.size() == 0) {
            return null;
        }
        List<C4805oq> arrayList = new ArrayList(3);
        for (String str : this.f57020b) {
            for (C4805oq c4805oq2 : this.f57019a) {
                String strM50613c = c4805oq2.m50613c();
                if (com.applovin.impl.sdk.utils.StringUtils.isValidString(strM50613c) && str.equalsIgnoreCase(strM50613c)) {
                    arrayList.add(c4805oq2);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            arrayList = this.f57019a;
        }
        Collections.sort(arrayList, new Comparator() { // from class: com.applovin.impl.i00
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C4768nq.m50318a((C4805oq) obj, (C4805oq) obj2);
            }
        });
        for (C4805oq c4805oq3 : arrayList) {
            if (c4805oq3.m50612b() > j3) {
                break;
            }
            c4805oq = c4805oq3;
        }
        return c4805oq != null ? c4805oq : (C4805oq) arrayList.get(0);
    }

    @Override // com.applovin.impl.InterfaceC4437hh
    /* JADX INFO: renamed from: a */
    public JSONObject mo46259a() {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        List list = this.f57019a;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(((C4805oq) it.next()).mo46259a());
            }
        }
        JsonUtils.putJsonArray(jSONObject, "video_files", jSONArray);
        JsonUtils.putJsonArray(jSONObject, "preferred_video_file_types", new JSONArray((Collection) this.f57020b));
        JsonUtils.putInt(jSONObject, "duration_seconds", this.f57021c);
        Uri uri = this.f57022d;
        JsonUtils.putString(jSONObject, "destination_uri", uri == null ? null : uri.toString());
        JSONArray jSONArray2 = new JSONArray();
        Iterator it2 = this.f57023f.iterator();
        while (it2.hasNext()) {
            jSONArray2.put(((C4556kq) it2.next()).mo46259a());
        }
        JsonUtils.putJsonArray(jSONObject, "click_trackers", jSONArray2);
        C4409gq c4409gq = this.f57024g;
        if (c4409gq != null) {
            JsonUtils.putJSONObject(jSONObject, "industry_icon", c4409gq.mo46259a());
        }
        JSONObject jSONObject2 = new JSONObject();
        for (String str : this.f57025h.keySet()) {
            Set set = (Set) this.f57025h.get(str);
            if (set != null) {
                JSONArray jSONArray3 = new JSONArray();
                Iterator it3 = set.iterator();
                while (it3.hasNext()) {
                    jSONArray3.put(((C4556kq) it3.next()).mo46259a());
                }
                JsonUtils.putJsonArray(jSONObject2, str, jSONArray3);
            }
        }
        JsonUtils.putJSONObject(jSONObject, "event_trackers", jSONObject2);
        return jSONObject;
    }

    /* JADX INFO: renamed from: b */
    public Set m50325b() {
        return this.f57023f;
    }

    /* JADX INFO: renamed from: c */
    public Uri m50326c() {
        return this.f57022d;
    }

    /* JADX INFO: renamed from: d */
    public int m50327d() {
        return this.f57021c;
    }

    /* JADX INFO: renamed from: e */
    public Map m50328e() {
        return this.f57025h;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4768nq)) {
            return false;
        }
        C4768nq c4768nq = (C4768nq) obj;
        if (this.f57021c != c4768nq.f57021c) {
            return false;
        }
        List list = this.f57019a;
        if (list == null ? c4768nq.f57019a != null : !list.equals(c4768nq.f57019a)) {
            return false;
        }
        Uri uri = this.f57022d;
        if (uri == null ? c4768nq.f57022d != null : !uri.equals(c4768nq.f57022d)) {
            return false;
        }
        Set set = this.f57023f;
        if (set == null ? c4768nq.f57023f != null : !set.equals(c4768nq.f57023f)) {
            return false;
        }
        Map map = this.f57025h;
        Map map2 = c4768nq.f57025h;
        if (map != null) {
            return map.equals(map2);
        }
        return map2 == null;
    }

    /* JADX INFO: renamed from: f */
    public C4409gq m50329f() {
        return this.f57024g;
    }

    /* JADX INFO: renamed from: g */
    public List m50330g() {
        return this.f57019a;
    }

    public int hashCode() {
        List list = this.f57019a;
        int iHashCode = (((list != null ? list.hashCode() : 0) * 31) + this.f57021c) * 31;
        Uri uri = this.f57022d;
        int iHashCode2 = (iHashCode + (uri != null ? uri.hashCode() : 0)) * 31;
        Set set = this.f57023f;
        int iHashCode3 = (iHashCode2 + (set != null ? set.hashCode() : 0)) * 31;
        Map map = this.f57025h;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "VastVideoCreative{videoFiles=" + this.f57019a + ", durationSeconds=" + this.f57021c + ", destinationUri=" + this.f57022d + ", clickTrackers=" + this.f57023f + ", eventTrackers=" + this.f57025h + ", industryIcon=" + this.f57024g + '}';
    }
}
