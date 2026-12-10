package com.yandex.metrica.impl.p356ob;

import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fd */
/* JADX INFO: loaded from: classes3.dex */
class C20644fd extends AbstractC20221P2<Location> {

    /* JADX INFO: renamed from: d */
    public static final long f147391d = TimeUnit.MINUTES.toMillis(2);

    /* JADX INFO: renamed from: e */
    public static final List<String> f147392e = Arrays.asList("gps", "network");

    /* JADX INFO: renamed from: c */
    @NonNull
    private a f147393c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fd$a */
    /* JADX INFO: loaded from: classes11.dex */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final long f147394a;

        public a(long j3, long j4, long j5) {
            this.f147394a = j3;
        }
    }

    @VisibleForTesting
    C20644fd(@NonNull a aVar, long j3, long j4) {
        super(j3, j4);
        this.f147393c = aVar;
    }

    public C20644fd(@Nullable C20919pi c20919pi) {
        this(new a(f147391d, 200L, 50L), c20919pi != null ? c20919pi.f148470c : C20193O.f145789e.f147940d, (c20919pi != null ? c20919pi.f148470c : C20193O.f145789e.f147940d) * 2);
    }

    /* JADX INFO: renamed from: a */
    private boolean m132112a(@Nullable Location location, @Nullable Location location2) {
        boolean zEquals;
        long j3 = this.f147393c.f147394a;
        if (location2 == null) {
            return true;
        }
        long time = location.getTime() - location2.getTime();
        boolean z2 = time > j3;
        boolean z3 = time < (-j3);
        boolean z4 = time > 0;
        if (z2) {
            return true;
        }
        if (!z3) {
            int accuracy = (int) (location.getAccuracy() - location2.getAccuracy());
            boolean z5 = accuracy > 0;
            boolean z6 = accuracy < 0;
            boolean z7 = ((long) accuracy) > 200;
            String provider = location.getProvider();
            String provider2 = location2.getProvider();
            if (provider == null) {
                zEquals = provider2 == null;
            } else {
                zEquals = provider.equals(provider2);
            }
            if (z6) {
                return true;
            }
            if (z4 && !z5) {
                return true;
            }
            if (z4 && !z7 && zEquals) {
                return true;
            }
        }
        return false;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20244Q0
    /* JADX INFO: renamed from: a */
    protected long mo130976a(@NonNull C20919pi c20919pi) {
        return c20919pi.f148470c * 2;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20244Q0
    /* JADX INFO: renamed from: a */
    protected boolean mo130978a(@NonNull Object obj) {
        Location location = (Location) obj;
        return f147392e.contains(location.getProvider()) && (this.f145922a.m130856b() || this.f145922a.m130858d() || m132112a(location, (Location) this.f145922a.m130853a()));
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20244Q0
    /* JADX INFO: renamed from: b */
    protected long mo130979b(@NonNull C20919pi c20919pi) {
        return c20919pi.f148470c;
    }
}
