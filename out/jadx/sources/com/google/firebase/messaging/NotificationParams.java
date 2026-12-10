package com.google.firebase.messaging;

import android.content.res.Resources;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import java.util.Arrays;
import java.util.MissingFormatArgumentException;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class NotificationParams {

    /* JADX INFO: renamed from: a */
    private final Bundle f91205a;

    public NotificationParams(Bundle bundle) {
        if (bundle == null) {
            throw new NullPointerException("data");
        }
        this.f91205a = new Bundle(bundle);
    }

    /* JADX INFO: renamed from: d */
    private static int m85409d(String str) {
        int color = Color.parseColor(str);
        if (color != -16777216) {
            return color;
        }
        throw new IllegalArgumentException("Transparent color is invalid");
    }

    /* JADX INFO: renamed from: s */
    private static boolean m85410s(String str) {
        return str.startsWith("google.c.a.") || str.equals("from");
    }

    /* JADX INFO: renamed from: t */
    public static boolean m85411t(Bundle bundle) {
        return "1".equals(bundle.getString("gcm.n.e")) || "1".equals(bundle.getString(m85413v("gcm.n.e")));
    }

    /* JADX INFO: renamed from: u */
    private static boolean m85412u(String str) {
        return str.startsWith("google.c.") || str.startsWith("gcm.n.") || str.startsWith("gcm.notification.");
    }

    /* JADX INFO: renamed from: v */
    private static String m85413v(String str) {
        return !str.startsWith("gcm.n.") ? str : str.replace("gcm.n.", "gcm.notification.");
    }

    /* JADX INFO: renamed from: w */
    private String m85414w(String str) {
        if (!this.f91205a.containsKey(str) && str.startsWith("gcm.n.")) {
            String strM85413v = m85413v(str);
            if (this.f91205a.containsKey(strM85413v)) {
                return strM85413v;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: z */
    private static String m85415z(String str) {
        return str.startsWith("gcm.n.") ? str.substring(6) : str;
    }

    /* JADX INFO: renamed from: a */
    public boolean m85416a(String str) {
        String strM85430p = m85430p(str);
        return "1".equals(strM85430p) || Boolean.parseBoolean(strM85430p);
    }

    /* JADX INFO: renamed from: b */
    public Integer m85417b(String str) {
        String strM85430p = m85430p(str);
        if (TextUtils.isEmpty(strM85430p)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(strM85430p));
        } catch (NumberFormatException unused) {
            Log.w("NotificationParams", "Couldn't parse value of " + m85415z(str) + "(" + strM85430p + ") into an int");
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public JSONArray m85418c(String str) {
        String strM85430p = m85430p(str);
        if (TextUtils.isEmpty(strM85430p)) {
            return null;
        }
        try {
            return new JSONArray(strM85430p);
        } catch (JSONException unused) {
            Log.w("NotificationParams", "Malformed JSON for key " + m85415z(str) + ": " + strM85430p + ", falling back to default");
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    int[] m85419e() {
        JSONArray jSONArrayM85418c = m85418c("gcm.n.light_settings");
        if (jSONArrayM85418c == null) {
            return null;
        }
        int[] iArr = new int[3];
        try {
            if (jSONArrayM85418c.length() != 3) {
                throw new JSONException("lightSettings don't have all three fields");
            }
            iArr[0] = m85409d(jSONArrayM85418c.optString(0));
            iArr[1] = jSONArrayM85418c.optInt(1);
            iArr[2] = jSONArrayM85418c.optInt(2);
            return iArr;
        } catch (IllegalArgumentException e3) {
            Log.w("NotificationParams", "LightSettings is invalid: " + jSONArrayM85418c + ". " + e3.getMessage() + ". Skipping setting LightSettings");
            return null;
        } catch (JSONException unused) {
            Log.w("NotificationParams", "LightSettings is invalid: " + jSONArrayM85418c + ". Skipping setting LightSettings");
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public Uri m85420f() {
        String strM85430p = m85430p("gcm.n.link_android");
        if (TextUtils.isEmpty(strM85430p)) {
            strM85430p = m85430p("gcm.n.link");
        }
        if (TextUtils.isEmpty(strM85430p)) {
            return null;
        }
        return Uri.parse(strM85430p);
    }

    /* JADX INFO: renamed from: g */
    public Object[] m85421g(String str) {
        JSONArray jSONArrayM85418c = m85418c(str + "_loc_args");
        if (jSONArrayM85418c == null) {
            return null;
        }
        int length = jSONArrayM85418c.length();
        String[] strArr = new String[length];
        for (int i3 = 0; i3 < length; i3++) {
            strArr[i3] = jSONArrayM85418c.optString(i3);
        }
        return strArr;
    }

    /* JADX INFO: renamed from: h */
    public String m85422h(String str) {
        return m85430p(str + "_loc_key");
    }

    /* JADX INFO: renamed from: i */
    public String m85423i(Resources resources, String str, String str2) {
        String strM85422h = m85422h(str2);
        if (TextUtils.isEmpty(strM85422h)) {
            return null;
        }
        int identifier = resources.getIdentifier(strM85422h, "string", str);
        if (identifier == 0) {
            Log.w("NotificationParams", m85415z(str2 + "_loc_key") + " resource not found: " + str2 + " Default value will be used.");
            return null;
        }
        Object[] objArrM85421g = m85421g(str2);
        if (objArrM85421g == null) {
            return resources.getString(identifier);
        }
        try {
            return resources.getString(identifier, objArrM85421g);
        } catch (MissingFormatArgumentException e3) {
            Log.w("NotificationParams", "Missing format argument for " + m85415z(str2) + ": " + Arrays.toString(objArrM85421g) + " Default value will be used.", e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    public Long m85424j(String str) {
        String strM85430p = m85430p(str);
        if (TextUtils.isEmpty(strM85430p)) {
            return null;
        }
        try {
            return Long.valueOf(Long.parseLong(strM85430p));
        } catch (NumberFormatException unused) {
            Log.w("NotificationParams", "Couldn't parse value of " + m85415z(str) + "(" + strM85430p + ") into a long");
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public String m85425k() {
        return m85430p("gcm.n.android_channel_id");
    }

    /* JADX INFO: renamed from: l */
    Integer m85426l() {
        Integer numM85417b = m85417b("gcm.n.notification_count");
        if (numM85417b == null) {
            return null;
        }
        if (numM85417b.intValue() >= 0) {
            return numM85417b;
        }
        Log.w("FirebaseMessaging", "notificationCount is invalid: " + numM85417b + ". Skipping setting notificationCount.");
        return null;
    }

    /* JADX INFO: renamed from: m */
    Integer m85427m() {
        Integer numM85417b = m85417b("gcm.n.notification_priority");
        if (numM85417b == null) {
            return null;
        }
        if (numM85417b.intValue() >= -2 && numM85417b.intValue() <= 2) {
            return numM85417b;
        }
        Log.w("FirebaseMessaging", "notificationPriority is invalid " + numM85417b + ". Skipping setting notificationPriority.");
        return null;
    }

    /* JADX INFO: renamed from: n */
    public String m85428n(Resources resources, String str, String str2) {
        String strM85430p = m85430p(str2);
        return !TextUtils.isEmpty(strM85430p) ? strM85430p : m85423i(resources, str, str2);
    }

    /* JADX INFO: renamed from: o */
    public String m85429o() {
        String strM85430p = m85430p("gcm.n.sound2");
        return TextUtils.isEmpty(strM85430p) ? m85430p("gcm.n.sound") : strM85430p;
    }

    /* JADX INFO: renamed from: p */
    public String m85430p(String str) {
        return this.f91205a.getString(m85414w(str));
    }

    /* JADX INFO: renamed from: q */
    public long[] m85431q() {
        JSONArray jSONArrayM85418c = m85418c("gcm.n.vibrate_timings");
        if (jSONArrayM85418c == null) {
            return null;
        }
        try {
            if (jSONArrayM85418c.length() <= 1) {
                throw new JSONException("vibrateTimings have invalid length");
            }
            int length = jSONArrayM85418c.length();
            long[] jArr = new long[length];
            for (int i3 = 0; i3 < length; i3++) {
                jArr[i3] = jSONArrayM85418c.optLong(i3);
            }
            return jArr;
        } catch (NumberFormatException | JSONException unused) {
            Log.w("NotificationParams", "User defined vibrateTimings is invalid: " + jSONArrayM85418c + ". Skipping setting vibrateTimings.");
            return null;
        }
    }

    /* JADX INFO: renamed from: r */
    Integer m85432r() {
        Integer numM85417b = m85417b("gcm.n.visibility");
        if (numM85417b == null) {
            return null;
        }
        if (numM85417b.intValue() >= -1 && numM85417b.intValue() <= 1) {
            return numM85417b;
        }
        Log.w("NotificationParams", "visibility is invalid: " + numM85417b + ". Skipping setting visibility.");
        return null;
    }

    /* JADX INFO: renamed from: x */
    public Bundle m85433x() {
        Bundle bundle = new Bundle(this.f91205a);
        for (String str : this.f91205a.keySet()) {
            if (!m85410s(str)) {
                bundle.remove(str);
            }
        }
        return bundle;
    }

    /* JADX INFO: renamed from: y */
    public Bundle m85434y() {
        Bundle bundle = new Bundle(this.f91205a);
        for (String str : this.f91205a.keySet()) {
            if (m85412u(str)) {
                bundle.remove(str);
            }
        }
        return bundle;
    }
}
