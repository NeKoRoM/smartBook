package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sj */
/* JADX INFO: loaded from: classes5.dex */
public class C21001sj {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C19879Ba f148741a;

    C21001sj() {
        this(new C19879Ba());
    }

    @VisibleForTesting
    C21001sj(@NonNull C19879Ba c19879Ba) {
        this.f148741a = c19879Ba;
    }

    /* JADX INFO: renamed from: a */
    void m132992a(@NonNull C21082vj c21082vj, @NonNull C21166ym.a aVar) {
        C20782kg.o oVar = new C20782kg.o();
        JSONObject jSONObjectOptJSONObject = aVar.optJSONObject("sdk_list");
        if (jSONObjectOptJSONObject != null) {
            Long lM133496d = C21166ym.m133496d(jSONObjectOptJSONObject, "min_collecting_interval_seconds");
            TimeUnit timeUnit = TimeUnit.SECONDS;
            oVar.f148030b = C21166ym.m133463a(lM133496d, timeUnit, oVar.f148030b);
            oVar.f148031c = C21166ym.m133463a(C21166ym.m133496d(jSONObjectOptJSONObject, "min_first_collecting_delay_seconds"), timeUnit, oVar.f148031c);
            oVar.f148032d = C21166ym.m133463a(C21166ym.m133496d(jSONObjectOptJSONObject, "min_collecting_delay_after_launch_seconds"), timeUnit, oVar.f148032d);
            oVar.f148033e = C21166ym.m133463a(C21166ym.m133496d(jSONObjectOptJSONObject, "min_request_retry_interval_seconds"), timeUnit, oVar.f148033e);
        }
        c21082vj.m133228a(this.f148741a.mo130023a(oVar));
    }
}
