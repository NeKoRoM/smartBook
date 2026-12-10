package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;
import com.p346my.target.common.models.ImageData;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.a7 */
/* JADX INFO: loaded from: classes11.dex */
public class C17701a7 {

    /* JADX INFO: renamed from: a */
    public final C17793f7 f127853a;

    /* JADX INFO: renamed from: b */
    public final C17695a1 f127854b;

    public C17701a7(C17793f7 c17793f7, C18018s c18018s, C17853j c17853j, Context context) {
        this.f127853a = c17793f7;
        this.f127854b = C17695a1.m116396a(c18018s, c17853j, context);
    }

    /* JADX INFO: renamed from: a */
    public static C17701a7 m116430a(C17793f7 c17793f7, C18018s c18018s, C17853j c17853j, Context context) {
        return new C17701a7(c17793f7, c18018s, c17853j, context);
    }

    /* JADX INFO: renamed from: a */
    public void m116431a(JSONObject jSONObject, C18138z6 c18138z6) {
        this.f127854b.m116401a(jSONObject, c18138z6);
        c18138z6.setHasNotification(jSONObject.optBoolean("hasNotification", c18138z6.isHasNotification()));
        c18138z6.setBanner(jSONObject.optBoolean("Banner", c18138z6.isBanner()));
        c18138z6.setRequireCategoryHighlight(jSONObject.optBoolean("RequireCategoryHighlight", c18138z6.isRequireCategoryHighlight()));
        c18138z6.setItemHighlight(jSONObject.optBoolean("ItemHighlight", c18138z6.isItemHighlight()));
        c18138z6.setMain(jSONObject.optBoolean("Main", c18138z6.isMain()));
        c18138z6.setRequireWifi(jSONObject.optBoolean("RequireWifi", c18138z6.isRequireWifi()));
        c18138z6.setSubItem(jSONObject.optBoolean("subitem", c18138z6.isSubItem()));
        c18138z6.setBubbleId(jSONObject.optString("bubble_id", c18138z6.getBubbleId()));
        c18138z6.setLabelType(jSONObject.optString("labelType", c18138z6.getLabelType()));
        c18138z6.setStatus(jSONObject.optString("status", c18138z6.getStatus()));
        c18138z6.setMrgsId(jSONObject.optInt("mrgs_id"));
        c18138z6.setCoins(jSONObject.optInt("coins"));
        c18138z6.setCoinsIconBgColor(AbstractC18136z4.m118397a(jSONObject, "coins_icon_bgcolor", c18138z6.getCoinsIconBgColor()));
        c18138z6.setCoinsIconTextColor(AbstractC18136z4.m118397a(jSONObject, "coins_icon_textcolor", c18138z6.getCoinsIconTextColor()));
        String strOptString = jSONObject.optString("icon_hd");
        if (!TextUtils.isEmpty(strOptString)) {
            c18138z6.setIcon(ImageData.newImageData(strOptString));
        }
        String strOptString2 = jSONObject.optString("coins_icon_hd");
        if (!TextUtils.isEmpty(strOptString2)) {
            c18138z6.setCoinsIcon(ImageData.newImageData(strOptString2));
        }
        String strOptString3 = jSONObject.optString("cross_notif_icon_hd");
        if (!TextUtils.isEmpty(strOptString3)) {
            c18138z6.setCrossNotifIcon(ImageData.newImageData(strOptString3));
        }
        String strM116773d = this.f127853a.m116773d();
        if (!TextUtils.isEmpty(strM116773d)) {
            c18138z6.setBubbleIcon(ImageData.newImageData(strM116773d));
        }
        String strM116775e = this.f127853a.m116775e();
        if (!TextUtils.isEmpty(strM116775e)) {
            c18138z6.setGotoAppIcon(ImageData.newImageData(strM116775e));
        }
        String strM116781h = this.f127853a.m116781h();
        if (!TextUtils.isEmpty(strM116781h)) {
            c18138z6.setLabelIcon(ImageData.newImageData(strM116781h));
        }
        String status = c18138z6.getStatus();
        if (status != null) {
            String strM116767a = this.f127853a.m116767a(status);
            if (!TextUtils.isEmpty(strM116767a)) {
                c18138z6.setStatusIcon(ImageData.newImageData(strM116767a));
            }
        }
        String strM116779g = this.f127853a.m116779g();
        if (!c18138z6.isItemHighlight() || TextUtils.isEmpty(strM116779g)) {
            return;
        }
        c18138z6.setItemHighlightIcon(ImageData.newImageData(strM116779g));
    }
}
