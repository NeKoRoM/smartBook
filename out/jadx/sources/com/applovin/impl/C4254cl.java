package com.applovin.impl;

import android.os.Bundle;
import com.applovin.exoplayer2.common.base.Objects;

/* JADX INFO: renamed from: com.applovin.impl.cl */
/* JADX INFO: loaded from: classes12.dex */
public final class C4254cl extends AbstractC4548ki {

    /* JADX INFO: renamed from: d */
    public static final InterfaceC4781o2.a f53701d = new InterfaceC4781o2.a() { // from class: com.applovin.impl.pu
        @Override // com.applovin.impl.InterfaceC4781o2.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC4781o2 mo46319a(Bundle bundle) {
            return C4254cl.m46968b(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    private final int f53702b;

    /* JADX INFO: renamed from: c */
    private final float f53703c;

    public C4254cl(int i3) {
        AbstractC4198b1.m46367a(i3 > 0, "maxStars must be a positive integer");
        this.f53702b = i3;
        this.f53703c = -1.0f;
    }

    public C4254cl(int i3, float f3) {
        boolean z2 = false;
        AbstractC4198b1.m46367a(i3 > 0, "maxStars must be a positive integer");
        if (f3 >= 0.0f && f3 <= i3) {
            z2 = true;
        }
        AbstractC4198b1.m46367a(z2, "starRating is out of range [0, maxStars]");
        this.f53702b = i3;
        this.f53703c = f3;
    }

    /* JADX INFO: renamed from: a */
    private static String m46967a(int i3) {
        return Integer.toString(i3, 36);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static C4254cl m46968b(Bundle bundle) {
        AbstractC4198b1.m46366a(bundle.getInt(m46967a(0), -1) == 2);
        int i3 = bundle.getInt(m46967a(1), 5);
        float f3 = bundle.getFloat(m46967a(2), -1.0f);
        return f3 == -1.0f ? new C4254cl(i3) : new C4254cl(i3, f3);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C4254cl)) {
            return false;
        }
        C4254cl c4254cl = (C4254cl) obj;
        return this.f53702b == c4254cl.f53702b && this.f53703c == c4254cl.f53703c;
    }

    public int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.f53702b), Float.valueOf(this.f53703c));
    }
}
