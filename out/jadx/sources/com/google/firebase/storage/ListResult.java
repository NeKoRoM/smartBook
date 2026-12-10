package com.google.firebase.storage;

import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class ListResult {

    /* JADX INFO: renamed from: a */
    private final List f92400a;

    /* JADX INFO: renamed from: b */
    private final List f92401b;

    /* JADX INFO: renamed from: c */
    private final String f92402c;

    ListResult(List list, List list2, String str) {
        this.f92400a = list;
        this.f92401b = list2;
        this.f92402c = str;
    }

    /* JADX INFO: renamed from: a */
    static ListResult m86862a(FirebaseStorage firebaseStorage, JSONObject jSONObject) throws JSONException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (jSONObject.has("prefixes")) {
            JSONArray jSONArray = jSONObject.getJSONArray("prefixes");
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                String string = jSONArray.getString(i3);
                if (string.endsWith(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH)) {
                    string = string.substring(0, string.length() - 1);
                }
                arrayList.add(firebaseStorage.m86860i(string));
            }
        }
        if (jSONObject.has("items")) {
            JSONArray jSONArray2 = jSONObject.getJSONArray("items");
            for (int i4 = 0; i4 < jSONArray2.length(); i4++) {
                arrayList2.add(firebaseStorage.m86860i(jSONArray2.getJSONObject(i4).getString("name")));
            }
        }
        return new ListResult(arrayList, arrayList2, jSONObject.optString("nextPageToken", null));
    }

    /* JADX INFO: renamed from: b */
    public List m86863b() {
        return this.f92401b;
    }

    /* JADX INFO: renamed from: c */
    public String m86864c() {
        return this.f92402c;
    }

    /* JADX INFO: renamed from: d */
    public List m86865d() {
        return this.f92400a;
    }
}
