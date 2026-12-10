package com.yandex.metrica.impl.p356ob;

import android.content.ContentValues;
import android.content.Context;
import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.json.C12918ad;
import com.json.mediationsdk.impressionData.ImpressionData;
import com.json.mediationsdk.utils.IronSourceConstants;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.Collection;
import java.util.EnumMap;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.q0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C20928q0 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Context f148479a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20143M f148480b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C19943E f148481c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20590dd f148482d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C20552c3 f148483e;

    /* JADX INFO: renamed from: f */
    private ContentValues f148484f;

    /* JADX INFO: renamed from: g */
    private C20756jh f148485g;

    public C20928q0(Context context) {
        this(context, C20219P0.m130902i().m130908d(), C20219P0.m130902i().m130907c(), C20590dd.m131930a(context), C20524b3.m131844a(context));
    }

    @VisibleForTesting
    C20928q0(@NonNull Context context, @NonNull C20143M c20143m, @NonNull C19943E c19943e, @NonNull C20590dd c20590dd, @NonNull C20524b3 c20524b3) {
        this.f148479a = context;
        this.f148480b = c20143m;
        this.f148481c = c19943e;
        this.f148482d = c20590dd;
        this.f148483e = c20524b3.m131848a();
    }

    /* JADX INFO: renamed from: a */
    private void m132785a(@NonNull JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectPutOpt = jSONObject.putOpt("dId", this.f148485g.m131963g()).putOpt("uId", this.f148485g.m131980x()).putOpt("appVer", this.f148485g.m131962f()).putOpt("appBuild", this.f148485g.m131954b());
        this.f148485g.getClass();
        JSONObject jSONObjectPutOpt2 = jSONObjectPutOpt.putOpt("analyticsSdkVersionName", "5.0.0");
        this.f148485g.getClass();
        JSONObject jSONObjectPutOpt3 = jSONObjectPutOpt2.putOpt("kitBuildNumber", "45001354").putOpt("kitBuildType", this.f148485g.m131967k()).putOpt("osVer", this.f148485g.m131972p()).putOpt("osApiLev", Integer.valueOf(this.f148485g.m131971o())).putOpt(C12918ad.f95477p, this.f148485g.m131968l()).putOpt("root", this.f148485g.m131965i()).putOpt("app_debuggable", this.f148485g.m132183A()).putOpt(CommonUrlParts.APP_FRAMEWORK, this.f148485g.m131956c()).putOpt("attribution_id", Integer.valueOf(this.f148485g.m132316D()));
        this.f148485g.getClass();
        jSONObjectPutOpt3.putOpt("commit_hash", "f6c3700f69aeb2f115563bfb01aee99b5faed63c");
    }

    /* JADX INFO: renamed from: a */
    private void m132786a(@NonNull JSONObject jSONObject, @NonNull C20607e3 c20607e3) throws JSONException {
        jSONObject.put(C12918ad.f95479q, c20607e3.getLatitude());
        jSONObject.put("lon", c20607e3.getLongitude());
        jSONObject.putOpt("timestamp", Long.valueOf(c20607e3.getTime()));
        jSONObject.putOpt(ImpressionData.IMPRESSION_DATA_KEY_PRECISION, c20607e3.hasAccuracy() ? Float.valueOf(c20607e3.getAccuracy()) : null);
        jSONObject.putOpt("direction", c20607e3.hasBearing() ? Float.valueOf(c20607e3.getBearing()) : null);
        jSONObject.putOpt("speed", c20607e3.hasSpeed() ? Float.valueOf(c20607e3.getSpeed()) : null);
        jSONObject.putOpt("altitude", c20607e3.hasAltitude() ? Double.valueOf(c20607e3.getAltitude()) : null);
        jSONObject.putOpt(IronSourceConstants.EVENTS_PROVIDER, C20196O2.m130861a(c20607e3.getProvider(), null));
        jSONObject.putOpt("original_provider", c20607e3.m131997a());
    }

    /* JADX INFO: renamed from: a */
    public C20928q0 m132787a(ContentValues contentValues) {
        this.f148484f = contentValues;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C20928q0 m132788a(@NonNull C20756jh c20756jh) {
        this.f148485g = c20756jh;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public void m132789a() {
        JSONObject jSONObject = new JSONObject();
        try {
            m132785a(jSONObject);
        } catch (Throwable unused) {
            jSONObject = new JSONObject();
        }
        this.f148484f.put("report_request_parameters", jSONObject.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public void m132790a(@NonNull C20762jn c20762jn, @NonNull C19843A.a aVar, @NonNull InterfaceC20655fo<C20386Vi.b, Object> interfaceC20655fo) {
        Location locationM132321I;
        C20607e3 c20607e3M131996b;
        C20766k0 c20766k0 = c20762jn.f147776a;
        this.f148484f.put("name", c20766k0.f147785a);
        this.f148484f.put("value", c20766k0.f147786b);
        this.f148484f.put("type", Integer.valueOf(c20766k0.f147789e));
        this.f148484f.put("custom_type", Integer.valueOf(c20766k0.f147790f));
        this.f148484f.put("error_environment", c20766k0.m132425h());
        this.f148484f.put("user_info", c20766k0.m132432o());
        this.f148484f.put("truncated", Integer.valueOf(c20766k0.f147792h));
        this.f148484f.put("connection_type", Integer.valueOf(C20523b2.m131842b(this.f148479a)));
        this.f148484f.put("profile_id", c20766k0.m132429l());
        this.f148484f.put("encrypting_mode", Integer.valueOf(c20762jn.f147777b.m132625a()));
        this.f148484f.put("first_occurrence_status", Integer.valueOf(c20766k0.m132426i().f145718a));
        EnumC20044I0 enumC20044I0M132430m = c20766k0.m132430m();
        if (enumC20044I0M132430m != null) {
            this.f148484f.put("source", Integer.valueOf(enumC20044I0M132430m.f145345a));
        }
        Boolean boolM132420c = c20766k0.m132420c();
        if (boolM132420c != null) {
            this.f148484f.put("attribution_id_changed", boolM132420c);
        }
        this.f148484f.put("open_id", c20766k0.m132427j());
        this.f148484f.put("app_environment", aVar.f144783a);
        this.f148484f.put("app_environment_revision", Long.valueOf(aVar.f144784b));
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("enabled", this.f148485g.m132330R());
            if (this.f148485g.m132330R()) {
                locationM132321I = this.f148485g.m132321I();
                if (locationM132321I == null) {
                    locationM132321I = this.f148482d.m131934a();
                    c20607e3M131996b = null;
                } else {
                    c20607e3M131996b = C20607e3.m131995a(locationM132321I);
                }
            } else {
                locationM132321I = null;
                c20607e3M131996b = null;
            }
            if (c20607e3M131996b == null && locationM132321I != null) {
                c20607e3M131996b = C20607e3.m131996b(locationM132321I);
            }
            if (c20607e3M131996b != null) {
                m132786a(jSONObject, c20607e3M131996b);
            }
            this.f148484f.put("location_info", jSONObject.toString());
        } catch (Throwable unused) {
        }
        EnumMap enumMap = new EnumMap(C20386Vi.b.class);
        C21164yk c21164ykM130926w = C20219P0.m130902i().m130926w();
        LinkedList linkedList = new LinkedList();
        c21164ykM130926w.mo131258a(new C20901p0(this, linkedList));
        C20386Vi.b bVar = C20386Vi.b.WIFI;
        enumMap.put(bVar, this.f148483e.mo130931a());
        C20386Vi.b bVar2 = C20386Vi.b.CELL;
        enumMap.put(bVar2, linkedList.isEmpty() ? null : (Collection) linkedList.getFirst());
        C20763jo<Map<C20386Vi.b, Object>> c20763jo = interfaceC20655fo.get(enumMap);
        this.f148484f.put("has_omitted_data", Integer.valueOf(c20763jo.f147778a == C20763jo.a.NOT_CHANGED ? 1 : 0));
        C20763jo.a aVar2 = c20763jo.f147778a;
        D d3 = c20763jo.f147779b;
        Collection collection = d3 == 0 ? null : (Collection) ((Map) d3).get(bVar2);
        c21164ykM130926w.mo131256a(new C20874o0(this));
        C20763jo.a aVar3 = C20763jo.a.NEW;
        if ((aVar2 == aVar3 || aVar2 == C20763jo.a.REFRESH) && collection != null) {
            this.f148484f.put("cell_info", C21166ym.m133474a((Collection<C20387Vj>) collection).toString());
        }
        C20763jo.a aVar4 = c20763jo.f147778a;
        D d4 = c20763jo.f147779b;
        Collection collection2 = d4 != 0 ? (Collection) ((Map) d4).get(bVar) : null;
        if ((aVar4 == C20763jo.a.REFRESH || aVar4 == aVar3) && collection2 != null) {
            this.f148484f.put("wifi_network_info", C20470Z2.m131699a(collection2).toString());
        }
        this.f148484f.put("battery_charge_type", Integer.valueOf(this.f148480b.m130741b().m130743a()));
        this.f148484f.put("collection_mode", C20405Wc.a.m131560a(this.f148481c.m130198c()).m131562a());
    }
}
