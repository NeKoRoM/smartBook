package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.json.C12918ad;
import com.json.mediationsdk.impressionData.ImpressionData;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.af */
/* JADX INFO: loaded from: classes2.dex */
public class C20508af implements InterfaceC20592df {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20592df
    @Nullable
    /* JADX INFO: renamed from: a */
    public C20383Vf.b mo131172a(@Nullable String str) {
        String string;
        try {
            if (!TextUtils.isEmpty(str)) {
                C21166ym.a aVar = new C21166ym.a(str);
                if (aVar.m133510d("lon") && aVar.m133510d(C12918ad.f95479q)) {
                    C20383Vf.b bVar = new C20383Vf.b();
                    try {
                        bVar.f146504c = aVar.getDouble("lon");
                        bVar.f146503b = aVar.getDouble(C12918ad.f95479q);
                        bVar.f146509h = aVar.optInt("altitude");
                        bVar.f146507f = aVar.optInt("direction");
                        bVar.f146506e = aVar.optInt(ImpressionData.IMPRESSION_DATA_KEY_PRECISION);
                        bVar.f146508g = aVar.optInt("speed");
                        bVar.f146505d = TimeUnit.MILLISECONDS.toSeconds(aVar.optLong("timestamp"));
                        String string2 = "";
                        if (aVar.m133510d(IronSourceConstants.EVENTS_PROVIDER)) {
                            if (aVar.has(IronSourceConstants.EVENTS_PROVIDER)) {
                                try {
                                    string = aVar.getString(IronSourceConstants.EVENTS_PROVIDER);
                                } catch (Throwable unused) {
                                    string = "";
                                }
                            } else {
                                string = "";
                            }
                            if ("gps".equals(string)) {
                                bVar.f146510i = 1;
                            } else if ("network".equals(string)) {
                                bVar.f146510i = 2;
                            }
                        }
                        if (!aVar.m133510d("original_provider")) {
                            return bVar;
                        }
                        if (aVar.has("original_provider")) {
                            try {
                                string2 = aVar.getString("original_provider");
                            } catch (Throwable unused2) {
                            }
                        }
                        bVar.f146511j = string2;
                        return bVar;
                    } catch (Throwable unused3) {
                        return bVar;
                    }
                }
            }
        } catch (Throwable unused4) {
        }
        return null;
    }
}
