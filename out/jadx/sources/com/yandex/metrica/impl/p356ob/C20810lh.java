package com.yandex.metrica.impl.p356ob;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.lh */
/* JADX INFO: loaded from: classes9.dex */
public class C20810lh implements InterfaceC20864nh<C20670gc> {
    /* JADX INFO: renamed from: a */
    private void m132607a(@NonNull Uri.Builder builder, @NonNull String str, @NonNull String str2, @Nullable C20505ac c20505ac) {
        String str3 = "";
        if (c20505ac == null) {
            builder.appendQueryParameter(str, "");
            builder.appendQueryParameter(str2, "");
            return;
        }
        builder.appendQueryParameter(str, C20196O2.m130863b(c20505ac.f146999b));
        Boolean bool = c20505ac.f147000c;
        if (bool != null) {
            str3 = bool.booleanValue() ? "1" : "0";
        }
        builder.appendQueryParameter(str2, str3);
    }

    /* JADX INFO: renamed from: a */
    public void m132608a(@NonNull Uri.Builder builder, @NonNull C20670gc c20670gc) {
        m132607a(builder, CommonUrlParts.ADV_ID, CommonUrlParts.LIMIT_AD_TRACKING, c20670gc.m132173a().f147087a);
        m132607a(builder, CommonUrlParts.HUAWEI_OAID, CommonUrlParts.HUAWEI_OAID_LIMIT_TRACKING, c20670gc.m132174b().f147087a);
        m132607a(builder, CommonUrlParts.YANDEX_ADV_ID, CommonUrlParts.YANDEX_ADV_ID_LIMIT_TRACKING, c20670gc.m132175c().f147087a);
    }
}
