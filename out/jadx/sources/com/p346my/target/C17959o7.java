package com.p346my.target;

import android.content.Context;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.o7 */
/* JADX INFO: loaded from: classes14.dex */
public class C17959o7 {

    /* JADX INFO: renamed from: a */
    public final C17793f7 f128760a;

    /* JADX INFO: renamed from: b */
    public final C17853j f128761b;

    public C17959o7(C17793f7 c17793f7, C17853j c17853j) {
        this.f128760a = c17793f7;
        this.f128761b = c17853j;
    }

    /* JADX INFO: renamed from: a */
    public static C17959o7 m117552a(C17793f7 c17793f7, C17853j c17853j) {
        return new C17959o7(c17793f7, c17853j);
    }

    /* JADX INFO: renamed from: a */
    public final String m117553a(C18138z6 c18138z6) {
        String id = c18138z6.getId();
        try {
            JSONObject jSONObjectM116784j = this.f128760a.m116784j();
            if (jSONObjectM116784j == null) {
                AbstractC17864ja.m117087a("NotificationHandler: Unable to change cached notification for banner " + id + " - no raw data in section");
                return null;
            }
            JSONObject jSONObject = jSONObjectM116784j.getJSONObject(this.f128760a.m116783i());
            if (jSONObject == null) {
                AbstractC17864ja.m117087a("NotificationHandler: Unable to change cached notification for banner " + id + " - no section object in raw data");
                return null;
            }
            JSONArray jSONArray = jSONObject.getJSONArray("banners");
            if (jSONArray == null) {
                AbstractC17864ja.m117087a("NotificationHandler: Uunable to change cached notification for banner " + id + " - no banners array in section object");
                return null;
            }
            int length = jSONArray.length();
            for (int i3 = 0; i3 < length; i3++) {
                JSONObject jSONObject2 = (JSONObject) jSONArray.get(i3);
                String string = jSONObject2.getString("bannerID");
                if (string != null && string.equals(id)) {
                    jSONObject2.put("hasNotification", c18138z6.isHasNotification());
                    AbstractC17864ja.m117087a("NotificationHandler: Notification changed in raw data for banner " + id);
                    return jSONObjectM116784j.toString();
                }
            }
            return null;
        } catch (Throwable th) {
            AbstractC17864ja.m117087a("NotificationHandler: Error updating cached notification for section " + this.f128760a.m116783i() + " and banner " + id + " - " + th);
        }
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m117554a(C18138z6 c18138z6, Context context) {
        String strM117553a = m117553a(c18138z6);
        if (strM117553a == null) {
            return;
        }
        C17906m1 c17906m1M117291b = C17906m1.m117291b(context);
        if (c17906m1M117291b != null) {
            c17906m1M117291b.m117295a(this.f128761b.getSlotId(), strM117553a, true);
            return;
        }
        AbstractC17864ja.m117087a("NotificationHandler: Unable to open disk cache and save text data for slotId - " + this.f128761b.getSlotId());
    }

    /* JADX INFO: renamed from: a */
    public void m117555a(final C18138z6 c18138z6, boolean z2, Context context) {
        if (c18138z6.isHasNotification() != z2) {
            c18138z6.setHasNotification(z2);
            final Context applicationContext = context.getApplicationContext();
            AbstractC17733c0.m116550b(new Runnable() { // from class: com.my.target.be
                @Override // java.lang.Runnable
                public final void run() {
                    this.f127909b.m117554a(c18138z6, applicationContext);
                }
            });
        }
    }
}
