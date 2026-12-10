package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.h6 */
/* JADX INFO: loaded from: classes14.dex */
public class C20691h6 {

    /* JADX INFO: renamed from: a */
    private boolean f147521a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private Set<Integer> f147522b;

    /* JADX INFO: renamed from: c */
    private int f147523c;

    /* JADX INFO: renamed from: d */
    private int f147524d;

    public C20691h6() {
        this(false, 0, 0, new HashSet());
    }

    public C20691h6(boolean z2, int i3, int i4, @NonNull Set<Integer> set) {
        this.f147521a = z2;
        this.f147522b = set;
        this.f147523c = i3;
        this.f147524d = i4;
    }

    /* JADX INFO: renamed from: a */
    public void m132214a() {
        this.f147522b = new HashSet();
        this.f147524d = 0;
    }

    /* JADX INFO: renamed from: a */
    public void m132215a(int i3) {
        this.f147522b.add(Integer.valueOf(i3));
        this.f147524d++;
    }

    /* JADX INFO: renamed from: a */
    public void m132216a(boolean z2) {
        this.f147521a = z2;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public Set<Integer> m132217b() {
        return this.f147522b;
    }

    /* JADX INFO: renamed from: b */
    public void m132218b(int i3) {
        this.f147523c = i3;
        this.f147524d = 0;
    }

    /* JADX INFO: renamed from: c */
    public int m132219c() {
        return this.f147524d;
    }

    /* JADX INFO: renamed from: d */
    public int m132220d() {
        return this.f147523c;
    }

    /* JADX INFO: renamed from: e */
    public boolean m132221e() {
        return this.f147521a;
    }
}
