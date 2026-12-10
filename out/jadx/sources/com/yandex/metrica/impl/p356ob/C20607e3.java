package com.yandex.metrica.impl.p356ob;

import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e3 */
/* JADX INFO: loaded from: classes6.dex */
public final class C20607e3 extends Location {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final String f147250a;

    private C20607e3(@NonNull Location location, @Nullable String str) {
        super(location);
        this.f147250a = str;
    }

    /* JADX INFO: renamed from: a */
    public static C20607e3 m131995a(@NonNull Location location) {
        Location location2 = new Location(location);
        String provider = location2.getProvider();
        location2.setProvider("");
        return new C20607e3(location2, provider);
    }

    /* JADX INFO: renamed from: b */
    public static C20607e3 m131996b(@NonNull Location location) {
        return new C20607e3(new Location(location), "");
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public String m131997a() {
        return this.f147250a;
    }
}
