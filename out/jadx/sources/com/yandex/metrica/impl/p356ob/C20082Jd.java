package com.yandex.metrica.impl.p356ob;

import android.location.Location;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.gpllibrary.internal.GplLibraryWrapper;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Jd */
/* JADX INFO: loaded from: classes4.dex */
public class C20082Jd {
    @NonNull
    /* JADX INFO: renamed from: a */
    public C20358Uf.b m130614a(@NonNull C20914pd c20914pd) {
        int i3;
        C20358Uf.b bVar = new C20358Uf.b();
        Location locationM132769c = c20914pd.m132769c();
        bVar.f146425b = c20914pd.m132768b() == null ? bVar.f146425b : c20914pd.m132768b().longValue();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        bVar.f146427d = timeUnit.toSeconds(locationM132769c.getTime());
        bVar.f146435l = C20579d2.m131904a(c20914pd.f148400a);
        bVar.f146426c = timeUnit.toSeconds(c20914pd.m132771e());
        bVar.f146436m = timeUnit.toSeconds(c20914pd.m132770d());
        bVar.f146428e = locationM132769c.getLatitude();
        bVar.f146429f = locationM132769c.getLongitude();
        bVar.f146430g = Math.round(locationM132769c.getAccuracy());
        bVar.f146431h = Math.round(locationM132769c.getBearing());
        bVar.f146432i = Math.round(locationM132769c.getSpeed());
        bVar.f146433j = (int) Math.round(locationM132769c.getAltitude());
        String provider = locationM132769c.getProvider();
        if ("gps".equals(provider)) {
            i3 = 1;
        } else if ("network".equals(provider)) {
            i3 = 2;
        } else {
            i3 = GplLibraryWrapper.FUSED_PROVIDER.equals(provider) ? 3 : 0;
        }
        bVar.f146434k = i3;
        bVar.f146437n = C20579d2.m131903a(c20914pd.m132767a());
        return bVar;
    }
}
