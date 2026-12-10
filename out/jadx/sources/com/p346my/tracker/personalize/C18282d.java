package com.p346my.tracker.personalize;

import android.text.TextUtils;
import com.applovin.impl.AbstractC5187uz;
import com.applovin.sdk.AppLovinEventParameters;
import com.p346my.tracker.obfuscated.C18276z0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.tracker.personalize.d */
/* JADX INFO: loaded from: classes14.dex */
final class C18282d extends AbstractC18280b<List<PersonalizePlacement>> {
    C18282d() {
    }

    /* JADX INFO: renamed from: a */
    static <T> C18281c<T> m119138a(String... strArr) {
        StringBuilder sb = new StringBuilder();
        for (String str : strArr) {
            sb.append(str);
        }
        String string = sb.toString();
        C18276z0.m119114a("PersonalizePlacementsParser: " + string);
        return new C18281c<>(null, string);
    }

    /* JADX INFO: renamed from: a */
    static String m119139a(JSONObject jSONObject, String... strArr) {
        for (String str : strArr) {
            if (!jSONObject.has(str)) {
                String str2 = "No value for key: " + str;
                C18276z0.m119114a("PersonalizePlacementsParser: " + str2);
                return str2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    static C18281c<PersonalizeItem> m119140b(JSONObject jSONObject) {
        String strM119139a = m119139a(jSONObject, AppLovinEventParameters.PRODUCT_IDENTIFIER, "payload", "value", "discount_value", "price", "discount_price");
        if (strM119139a != null) {
            return new C18281c<>(null, strM119139a);
        }
        String strOptString = jSONObject.optString(AppLovinEventParameters.PRODUCT_IDENTIFIER);
        if (TextUtils.isEmpty(strOptString)) {
            return m119138a("Invalid value for key: ", AppLovinEventParameters.PRODUCT_IDENTIFIER);
        }
        String strOptString2 = jSONObject.optString("payload");
        if (TextUtils.isEmpty(strOptString2)) {
            return m119138a("Invalid value for key: ", "payload");
        }
        return new C18281c<>(new PersonalizeItem(strOptString, strOptString2, jSONObject.optDouble("price"), jSONObject.optDouble("discount_price"), jSONObject.optInt("value"), jSONObject.optInt("discount_value")), null);
    }

    /* JADX INFO: renamed from: c */
    static C18281c<PersonalizeOffer> m119141c(JSONObject jSONObject) {
        String str;
        StringBuilder sb;
        String strM119139a = m119139a(jSONObject, "offer_id", "subitems");
        if (strM119139a != null) {
            return new C18281c<>(null, strM119139a);
        }
        int iOptInt = jSONObject.optInt("offer_id");
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("subitems");
        if (jSONArrayOptJSONArray == null) {
            return m119138a("No value for key: ", "subitems");
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
            C18281c<PersonalizeItem> c18281cM119140b = m119140b(jSONArrayOptJSONArray.optJSONObject(i3));
            String strM119136a = c18281cM119140b.m119136a();
            if (TextUtils.isEmpty(strM119136a)) {
                PersonalizeItem personalizeItemM119137b = c18281cM119140b.m119137b();
                if (personalizeItemM119137b == null) {
                    str = "Can't parse item " + i3 + " without errors";
                    arrayList2.add(str);
                    sb = new StringBuilder();
                } else {
                    arrayList.add(personalizeItemM119137b);
                }
            } else {
                str = "Can't parse item " + i3 + " with errors: " + strM119136a;
                arrayList2.add(str);
                sb = new StringBuilder();
            }
            sb.append("PersonalizePlacementsParser: ");
            sb.append(str);
            C18276z0.m119114a(sb.toString());
        }
        return arrayList2.size() > 0 ? new C18281c<>(null, AbstractC5187uz.m53070a(", ", arrayList2)) : new C18281c<>(new PersonalizeOffer(iOptInt, arrayList), null);
    }

    /* JADX INFO: renamed from: d */
    static C18281c<PersonalizePlacement> m119142d(JSONObject jSONObject) {
        String strM119139a = m119139a(jSONObject, "placement_id", "test_id", "group_id", "offer");
        if (strM119139a != null) {
            return new C18281c<>(null, strM119139a);
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("offer");
        if (jSONObjectOptJSONObject == null) {
            return m119138a("Invalid value for key: ", "offer");
        }
        C18281c<PersonalizeOffer> c18281cM119141c = m119141c(jSONObjectOptJSONObject);
        String strM119136a = c18281cM119141c.m119136a();
        if (strM119136a != null) {
            C18276z0.m119114a("PersonalizePlacementsParser: Can't parse offer's object with error: " + strM119136a);
            return new C18281c<>(null, strM119136a);
        }
        PersonalizeOffer personalizeOfferM119137b = c18281cM119141c.m119137b();
        if (personalizeOfferM119137b == null) {
            return m119138a("Can't parse offer's object without error from parser", null);
        }
        String strOptString = jSONObject.optString("placement_id");
        return TextUtils.isEmpty(strOptString) ? m119138a("Invalid value for key: ", "placement_id") : new C18281c<>(new PersonalizePlacement(strOptString, jSONObject.optInt("group_id"), jSONObject.optInt("test_id"), personalizeOfferM119137b), null);
    }

    @Override // com.p346my.tracker.personalize.AbstractC18280b
    /* JADX INFO: renamed from: a */
    C18281c<List<PersonalizePlacement>> mo119135a(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("errors");
        ArrayList arrayList = new ArrayList();
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                arrayList.add(next + ": " + jSONObjectOptJSONObject.optString(next));
            }
            return new C18281c<>(null, AbstractC5187uz.m53070a(", ", arrayList));
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
        if (jSONArrayOptJSONArray == null) {
            return m119138a("No value for key: ", "data");
        }
        if (jSONArrayOptJSONArray.length() == 0) {
            return m119138a("No placements in the list");
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
            C18281c<PersonalizePlacement> c18281cM119142d = m119142d(jSONArrayOptJSONArray.optJSONObject(i3));
            String strM119136a = c18281cM119142d.m119136a();
            if (strM119136a != null) {
                C18276z0.m119114a("PersonalizePlacementsParser: Placement parsing error: " + strM119136a);
            } else {
                PersonalizePlacement personalizePlacementM119137b = c18281cM119142d.m119137b();
                if (personalizePlacementM119137b != null) {
                    arrayList2.add(personalizePlacementM119137b);
                }
            }
        }
        return arrayList2.isEmpty() ? m119138a("No placements in the list") : new C18281c<>(arrayList2, null);
    }
}
