package com.applovin.impl;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.json.C13517gi;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.oq */
/* JADX INFO: loaded from: classes4.dex */
public class C4805oq implements InterfaceC4437hh {

    /* JADX INFO: renamed from: a */
    private Uri f57297a;

    /* JADX INFO: renamed from: b */
    private Uri f57298b;

    /* JADX INFO: renamed from: c */
    private a f57299c;

    /* JADX INFO: renamed from: d */
    private String f57300d;

    /* JADX INFO: renamed from: f */
    private int f57301f;

    /* JADX INFO: renamed from: g */
    private int f57302g;

    /* JADX INFO: renamed from: h */
    private long f57303h;

    /* JADX INFO: renamed from: com.applovin.impl.oq$a */
    /* JADX INFO: loaded from: classes.dex */
    public enum a {
        Progressive,
        Streaming
    }

    private C4805oq() {
    }

    /* JADX INFO: renamed from: a */
    private static long m50607a(C4337es c4337es) {
        Map mapM47704a = c4337es.m47704a();
        long j3 = StringUtils.parseLong((String) mapM47704a.get("bitrate"), 0L);
        return j3 != 0 ? j3 : (StringUtils.parseLong((String) mapM47704a.get("minBitrate"), 0L) + StringUtils.parseLong((String) mapM47704a.get("maxBitrate"), 0L)) / 2;
    }

    /* JADX INFO: renamed from: a */
    private static a m50608a(String str) {
        if (StringUtils.isValidString(str)) {
            if ("progressive".equalsIgnoreCase(str)) {
                return a.Progressive;
            }
            if ("streaming".equalsIgnoreCase(str)) {
                return a.Streaming;
            }
        }
        return a.Progressive;
    }

    /* JADX INFO: renamed from: a */
    public static C4805oq m50609a(C4337es c4337es, C5018j c5018j) {
        if (c4337es == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (c5018j == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        try {
            String strM47709d = c4337es.m47709d();
            if (!URLUtil.isValidUrl(strM47709d)) {
                c5018j.m52003I();
                if (!C5030n.m52216a()) {
                    return null;
                }
                c5018j.m52003I().m52230b("VastVideoFile", "Unable to create video file. Could not find URL.");
                return null;
            }
            Uri uri = Uri.parse(strM47709d);
            C4805oq c4805oq = new C4805oq();
            c4805oq.f57297a = uri;
            c4805oq.f57298b = uri;
            c4805oq.f57303h = m50607a(c4337es);
            c4805oq.f57299c = m50608a((String) c4337es.m47704a().get(C13517gi.f100375h));
            c4805oq.f57302g = StringUtils.parseInt((String) c4337es.m47704a().get("height"));
            c4805oq.f57301f = StringUtils.parseInt((String) c4337es.m47704a().get("width"));
            c4805oq.f57300d = ((String) c4337es.m47704a().get("type")).toLowerCase(Locale.ENGLISH);
            return c4805oq;
        } catch (Throwable th) {
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52228a("VastVideoFile", "Error occurred while initializing", th);
            }
            c5018j.m51997D().m49519a("VastVideoFile", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C4805oq m50610a(JSONObject jSONObject, C5018j c5018j) {
        if (jSONObject == null) {
            return null;
        }
        String string = JsonUtils.getString(jSONObject, "source_video_uri", null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        Uri uri = Uri.parse(string);
        if (TextUtils.isEmpty(JsonUtils.getString(jSONObject, "video_uri", null))) {
            return null;
        }
        Uri uri2 = Uri.parse(string);
        String string2 = JsonUtils.getString(jSONObject, "file_type", null);
        if (TextUtils.isEmpty(string2)) {
            return null;
        }
        a aVarValueOf = a.valueOf(JsonUtils.getString(jSONObject, "delivery_type", a.Progressive.toString()));
        int i3 = JsonUtils.getInt(jSONObject, "width", 0);
        int i4 = JsonUtils.getInt(jSONObject, "height", 0);
        int i5 = JsonUtils.getInt(jSONObject, "bitrate", 0);
        C4805oq c4805oq = new C4805oq();
        c4805oq.f57297a = uri;
        c4805oq.f57298b = uri2;
        c4805oq.f57299c = aVarValueOf;
        c4805oq.f57300d = string2;
        c4805oq.f57301f = i3;
        c4805oq.f57302g = i4;
        c4805oq.f57303h = i5;
        return c4805oq;
    }

    @Override // com.applovin.impl.InterfaceC4437hh
    /* JADX INFO: renamed from: a */
    public JSONObject mo46259a() {
        JSONObject jSONObject = new JSONObject();
        Uri uri = this.f57297a;
        if (uri != null) {
            JsonUtils.putString(jSONObject, "source_video_uri", uri.toString());
        }
        Uri uri2 = this.f57298b;
        if (uri2 != null) {
            JsonUtils.putString(jSONObject, "video_uri", uri2.toString());
        }
        a aVar = this.f57299c;
        JsonUtils.putString(jSONObject, "delivery_type", aVar == null ? null : aVar.toString());
        JsonUtils.putString(jSONObject, "file_type", this.f57300d);
        JsonUtils.putInt(jSONObject, "width", this.f57301f);
        JsonUtils.putInt(jSONObject, "height", this.f57302g);
        JsonUtils.putLong(jSONObject, "bitrate", this.f57303h);
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public void m50611a(Uri uri) {
        this.f57298b = uri;
    }

    /* JADX INFO: renamed from: b */
    public long m50612b() {
        return this.f57303h;
    }

    /* JADX INFO: renamed from: c */
    public String m50613c() {
        return this.f57300d;
    }

    /* JADX INFO: renamed from: d */
    public Uri m50614d() {
        return this.f57297a;
    }

    /* JADX INFO: renamed from: e */
    public Uri m50615e() {
        return this.f57298b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4805oq)) {
            return false;
        }
        C4805oq c4805oq = (C4805oq) obj;
        if (this.f57301f != c4805oq.f57301f || this.f57302g != c4805oq.f57302g || this.f57303h != c4805oq.f57303h) {
            return false;
        }
        Uri uri = this.f57297a;
        if (uri == null ? c4805oq.f57297a != null : !uri.equals(c4805oq.f57297a)) {
            return false;
        }
        Uri uri2 = this.f57298b;
        if (uri2 == null ? c4805oq.f57298b != null : !uri2.equals(c4805oq.f57298b)) {
            return false;
        }
        if (this.f57299c != c4805oq.f57299c) {
            return false;
        }
        String str = this.f57300d;
        String str2 = c4805oq.f57300d;
        if (str != null) {
            return str.equals(str2);
        }
        return str2 == null;
    }

    public int hashCode() {
        Uri uri = this.f57297a;
        int iHashCode = (uri != null ? uri.hashCode() : 0) * 31;
        Uri uri2 = this.f57298b;
        int iHashCode2 = (iHashCode + (uri2 != null ? uri2.hashCode() : 0)) * 31;
        a aVar = this.f57299c;
        int iHashCode3 = (iHashCode2 + (aVar != null ? aVar.hashCode() : 0)) * 31;
        String str = this.f57300d;
        return ((((((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31) + this.f57301f) * 31) + this.f57302g) * 31) + Long.valueOf(this.f57303h).hashCode();
    }

    public String toString() {
        return "VastVideoFile{sourceVideoUri=" + this.f57297a + ", videoUri=" + this.f57298b + ", deliveryType=" + this.f57299c + ", fileType='" + this.f57300d + "', width=" + this.f57301f + ", height=" + this.f57302g + ", bitrate=" + this.f57303h + '}';
    }
}
