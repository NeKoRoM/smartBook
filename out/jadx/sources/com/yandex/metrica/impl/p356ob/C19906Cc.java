package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.location.Location;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.json.C12918ad;
import com.json.mediationsdk.impressionData.ImpressionData;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.io.UnsupportedEncodingException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Cc */
/* JADX INFO: loaded from: classes4.dex */
public class C19906Cc {

    /* JADX INFO: renamed from: a */
    @NonNull
    private Context f144938a;

    public C19906Cc(@NonNull Context context) {
        this.f144938a = context;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public C20330Tc m130137a(long j3, @NonNull String str) {
        String strM133469a;
        try {
            strM133469a = C21166ym.m133469a(this.f144938a, str);
        } catch (UnsupportedEncodingException unused) {
            strM133469a = null;
        }
        if (strM133469a == null || TextUtils.isEmpty(strM133469a)) {
            return null;
        }
        try {
            C20330Tc c20330Tc = new C20330Tc();
            try {
                c20330Tc.m131355a(Long.valueOf(j3));
                JSONObject jSONObject = new JSONObject(strM133469a);
                c20330Tc.m131358b(jSONObject.optLong("timestamp", 0L));
                c20330Tc.m131352a(jSONObject.optLong("elapsed_realtime_seconds", 0L));
                c20330Tc.m131356a(jSONObject.optJSONArray("cell_info"));
                c20330Tc.m131359b(jSONObject.optJSONArray("wifi_info"));
                c20330Tc.m131353a(C20143M.b.a.m130742a(Integer.valueOf(jSONObject.optInt("charge_type", Integer.MIN_VALUE))));
                c20330Tc.m131354a(C20405Wc.a.m131561a(jSONObject.optString("collection_mode")));
            } catch (Throwable unused2) {
            }
            return c20330Tc;
        } catch (Throwable unused3) {
            return null;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public String m130138a(@NonNull C20330Tc c20330Tc) {
        String string;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("timestamp", c20330Tc.m131361d());
            jSONObject.put("elapsed_realtime_seconds", c20330Tc.m131360c());
            jSONObject.putOpt("wifi_info", c20330Tc.m131364g());
            jSONObject.putOpt("cell_info", c20330Tc.m131351a());
            if (c20330Tc.m131357b() != null) {
                jSONObject.put("charge_type", c20330Tc.m131357b().m130743a());
            }
            if (c20330Tc.m131362e() != null) {
                jSONObject.put("collection_mode", c20330Tc.m131362e().m131562a());
            }
            string = jSONObject.toString();
        } catch (Throwable unused) {
            string = null;
        }
        if (string == null) {
            return null;
        }
        try {
            return C21166ym.m133484b(this.f144938a, string);
        } catch (UnsupportedEncodingException unused2) {
            return null;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public String m130139a(@NonNull C20914pd c20914pd) {
        String string;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("collection_mode", c20914pd.f148400a.m131562a());
            jSONObject.put(C12918ad.f95479q, c20914pd.m132769c().getLatitude());
            jSONObject.put("lon", c20914pd.m132769c().getLongitude());
            jSONObject.putOpt("timestamp", Long.valueOf(c20914pd.m132769c().getTime()));
            jSONObject.putOpt("receive_timestamp", Long.valueOf(c20914pd.m132771e()));
            jSONObject.put("receive_elapsed_realtime_seconds", c20914pd.m132770d());
            jSONObject.putOpt(ImpressionData.IMPRESSION_DATA_KEY_PRECISION, c20914pd.m132769c().hasAccuracy() ? Float.valueOf(c20914pd.m132769c().getAccuracy()) : null);
            jSONObject.putOpt("direction", c20914pd.m132769c().hasBearing() ? Float.valueOf(c20914pd.m132769c().getBearing()) : null);
            jSONObject.putOpt("speed", c20914pd.m132769c().hasSpeed() ? Float.valueOf(c20914pd.m132769c().getSpeed()) : null);
            jSONObject.putOpt("altitude", c20914pd.m132769c().hasAltitude() ? Double.valueOf(c20914pd.m132769c().getAltitude()) : null);
            jSONObject.putOpt(IronSourceConstants.EVENTS_PROVIDER, C20196O2.m130861a(c20914pd.m132769c().getProvider(), null));
            jSONObject.put("charge_type", c20914pd.m132767a().m130743a());
            string = jSONObject.toString();
        } catch (Throwable unused) {
            string = null;
        }
        if (string == null) {
            return null;
        }
        try {
            return C21166ym.m133484b(this.f144938a, string);
        } catch (UnsupportedEncodingException unused2) {
            return null;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public C20914pd m130140b(long j3, @NonNull String str) {
        String strM133469a;
        try {
            strM133469a = C21166ym.m133469a(this.f144938a, str);
        } catch (UnsupportedEncodingException unused) {
            strM133469a = null;
        }
        if (strM133469a != null && !TextUtils.isEmpty(strM133469a)) {
            try {
                JSONObject jSONObject = new JSONObject(strM133469a);
                long jOptLong = jSONObject.optLong("receive_timestamp", 0L);
                long jOptLong2 = jSONObject.optLong("receive_elapsed_realtime_seconds", 0L);
                C20405Wc.a aVarM131561a = C20405Wc.a.m131561a(jSONObject.optString("collection_mode"));
                Location location = new Location(jSONObject.optString(IronSourceConstants.EVENTS_PROVIDER, null));
                location.setLongitude(jSONObject.optDouble("lon", 0.0d));
                location.setLatitude(jSONObject.optDouble(C12918ad.f95479q, 0.0d));
                location.setTime(jSONObject.optLong("timestamp", 0L));
                location.setAccuracy((float) jSONObject.optDouble(ImpressionData.IMPRESSION_DATA_KEY_PRECISION, 0.0d));
                location.setBearing((float) jSONObject.optDouble("direction", 0.0d));
                location.setSpeed((float) jSONObject.optDouble("speed", 0.0d));
                location.setAltitude(jSONObject.optDouble("altitude", 0.0d));
                return new C20914pd(aVarM131561a, jOptLong, jOptLong2, location, C20143M.b.a.m130742a(Integer.valueOf(jSONObject.optInt("charge_type", Integer.MIN_VALUE))), Long.valueOf(j3));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }
}
