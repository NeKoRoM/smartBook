package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.C19817i;
import com.yandex.metrica.C21199l;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xg */
/* JADX INFO: loaded from: classes11.dex */
public class C21133xg {
    /* JADX INFO: renamed from: a */
    private int m133380a(@Nullable Integer num, @NonNull String str) {
        if (num.intValue() < 100) {
            AbstractC21193zm.m133546b(str).m133569c("Value passed as maxReportsInDatabaseCount is invalid. Should be greater than or equal to %d, but was: %d. Default value (%d) will be used", 100, num, 100);
            return 100;
        }
        if (num.intValue() <= 10000) {
            return num.intValue();
        }
        AbstractC21193zm.m133546b(str).m133569c("Value passed as maxReportsInDatabaseCount is invalid. Should be less than or equal to %d, but was: %d. Default value (%d) will be used", 10000, num, 10000);
        return 10000;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C19817i m133381a(@NonNull C19817i c19817i) {
        return C20345U2.m131418a(c19817i.maxReportsInDatabaseCount) ? C19817i.m129984a(c19817i).m129987a(m133380a(c19817i.maxReportsInDatabaseCount, c19817i.apiKey)).m129988b() : c19817i;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C21199l m133382a(@NonNull C21199l c21199l) {
        if (!C20345U2.m131418a(c21199l.maxReportsInDatabaseCount)) {
            return c21199l;
        }
        C21199l.b bVarM133614h = C21199l.m133586a(c21199l).m133614h(new ArrayList());
        if (C20345U2.m131418a((Object) c21199l.f149432a)) {
            bVarM133614h.m133620n(c21199l.f149432a);
        }
        if (C20345U2.m131418a((Object) c21199l.f149433b) && C20345U2.m131418a(c21199l.f149440i)) {
            bVarM133614h.m133615i(c21199l.f149433b, c21199l.f149440i);
        }
        if (C20345U2.m131418a(c21199l.f149436e)) {
            bVarM133614h.m133608b(c21199l.f149436e.intValue());
        }
        if (C20345U2.m131418a(c21199l.f149437f)) {
            bVarM133614h.m133619m(c21199l.f149437f.intValue());
        }
        if (C20345U2.m131418a(c21199l.f149438g)) {
            bVarM133614h.m133623r(c21199l.f149438g.intValue());
        }
        if (C20345U2.m131418a((Object) c21199l.f149434c)) {
            bVarM133614h.f149449f = c21199l.f149434c;
        }
        if (C20345U2.m131418a((Object) c21199l.f149439h)) {
            for (Map.Entry entry : c21199l.f149439h.entrySet()) {
                bVarM133614h.m133613g((String) entry.getKey(), (String) entry.getValue());
            }
        }
        if (C20345U2.m131418a(c21199l.f149441j)) {
            bVarM133614h.m133604D(c21199l.f149441j.booleanValue());
        }
        if (C20345U2.m131418a((Object) c21199l.f149435d)) {
            bVarM133614h.m133614h(c21199l.f149435d);
        }
        if (C20345U2.m131418a(c21199l.f149442k)) {
            bVarM133614h.m133622p(c21199l.f149442k.booleanValue());
        }
        return bVarM133614h.m133626v(m133380a(c21199l.maxReportsInDatabaseCount, c21199l.apiKey)).m133617k();
    }
}
