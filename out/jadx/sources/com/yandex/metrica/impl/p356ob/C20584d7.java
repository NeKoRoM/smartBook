package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.d7 */
/* JADX INFO: loaded from: classes12.dex */
public class C20584d7 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C21070v7 f147175a;

    public C20584d7() {
        this(new C21070v7());
    }

    @VisibleForTesting
    C20584d7(@NonNull C21070v7 c21070v7) {
        this.f147175a = c21070v7;
    }

    /* JADX INFO: renamed from: a */
    public C20876o2.f m131923a(@NonNull C20908p7 c20908p7, @NonNull C20768k2 c20768k2) {
        String strM132668b;
        C20854n7 c20854n7 = c20908p7.f148385a;
        String str = "";
        if (c20854n7 != null && (strM132668b = c20854n7.m132668b()) != null) {
            str = strM132668b;
        }
        byte[] bArrM133154a = this.f147175a.m133154a(c20908p7);
        C20066Im c20066ImM133546b = AbstractC21193zm.m133546b(c20768k2.m131342b().m129857c());
        List<Integer> list = C20069J0.f145440i;
        C20292S c20292s = new C20292S(bArrM133154a, str, EnumC20767k1.EVENT_TYPE_EXCEPTION_UNHANDLED_PROTOBUF.m132437b(), c20066ImM133546b);
        c20292s.m132419c(c20768k2.m132442d());
        return new C20876o2.f(c20292s, c20768k2).m132710a(c20292s.m131279s()).m132711a(true);
    }
}
