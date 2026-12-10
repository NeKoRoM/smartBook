package com.yandex.metrica.impl.p356ob;

import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gd */
/* JADX INFO: loaded from: classes3.dex */
class C20671gd {

    /* JADX INFO: renamed from: a */
    @Nullable
    private C20355Uc f147466a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private AbstractC20577d0 f147467b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private Location f147468c = null;

    /* JADX INFO: renamed from: d */
    private long f147469d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private C20270R2 f147470e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private C19857Ad f147471f;

    /* JADX INFO: renamed from: g */
    @NonNull
    private C21156yc f147472g;

    C20671gd(@Nullable C20355Uc c20355Uc, @NonNull AbstractC20577d0 abstractC20577d0, @Nullable Location location, long j3, @NonNull C20270R2 c20270r2, @NonNull C19857Ad c19857Ad, @NonNull C21156yc c21156yc) {
        this.f147466a = c20355Uc;
        this.f147467b = abstractC20577d0;
        this.f147469d = j3;
        this.f147470e = c20270r2;
        this.f147471f = c19857Ad;
        this.f147472g = c21156yc;
    }

    /* JADX INFO: renamed from: b */
    private boolean m132176b(@Nullable Location location) {
        C20355Uc c20355Uc;
        if (location == null || (c20355Uc = this.f147466a) == null) {
            return false;
        }
        if (this.f147468c != null) {
            boolean zM131143a = this.f147470e.m131143a(this.f147469d, c20355Uc.f146397a, "isSavedLocationOutdated");
            boolean z2 = location.distanceTo(this.f147468c) > this.f147466a.f146398b;
            boolean z3 = this.f147468c == null || location.getTime() - this.f147468c.getTime() >= 0;
            if ((!zM131143a && !z2) || !z3) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m132177a(@Nullable Location location) {
        if (m132176b(location)) {
            this.f147468c = location;
            this.f147469d = System.currentTimeMillis();
            this.f147467b.m131902a(location);
            this.f147471f.mo130033a();
            this.f147472g.m133431a();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m132178a(@Nullable C20355Uc c20355Uc) {
        this.f147466a = c20355Uc;
    }
}
