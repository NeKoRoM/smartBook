package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ej */
/* JADX INFO: loaded from: classes10.dex */
public class C20623ej {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20559ca f147329a;

    public C20623ej() {
        this(new C20559ca());
    }

    @VisibleForTesting
    C20623ej(@NonNull C20559ca c20559ca) {
        this.f147329a = c20559ca;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C20919pi m132038a(@NonNull JSONObject jSONObject) {
        C20782kg.c cVar = new C20782kg.c();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("cache_control");
        if (jSONObjectOptJSONObject != null) {
            Long lM133496d = C21166ym.m133496d(jSONObjectOptJSONObject, "cells_around_ttl");
            TimeUnit timeUnit = TimeUnit.SECONDS;
            cVar.f147938b = C21166ym.m133463a(lM133496d, timeUnit, cVar.f147938b);
            cVar.f147939c = C21166ym.m133463a(C21166ym.m133496d(jSONObjectOptJSONObject, "wifi_networks_ttl"), timeUnit, cVar.f147939c);
            cVar.f147940d = C21166ym.m133463a(C21166ym.m133496d(jSONObjectOptJSONObject, "last_known_location_ttl"), timeUnit, cVar.f147940d);
            cVar.f147941e = C21166ym.m133463a(C21166ym.m133496d(jSONObjectOptJSONObject, "net_interfaces_ttl"), timeUnit, cVar.f147941e);
        }
        return this.f147329a.mo130023a(cVar);
    }
}
