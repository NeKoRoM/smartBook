package com.applovin.impl;

import android.os.Bundle;
import com.applovin.exoplayer2.common.base.Objects;

/* JADX INFO: renamed from: com.applovin.impl.co */
/* JADX INFO: loaded from: classes6.dex */
public final class C4257co extends AbstractC4548ki {

    /* JADX INFO: renamed from: d */
    public static final InterfaceC4781o2.a f53711d = new InterfaceC4781o2.a() { // from class: com.applovin.impl.qu
        @Override // com.applovin.impl.InterfaceC4781o2.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC4781o2 mo46319a(Bundle bundle) {
            return C4257co.m46980b(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    private final boolean f53712b;

    /* JADX INFO: renamed from: c */
    private final boolean f53713c;

    public C4257co() {
        this.f53712b = false;
        this.f53713c = false;
    }

    public C4257co(boolean z2) {
        this.f53712b = true;
        this.f53713c = z2;
    }

    /* JADX INFO: renamed from: a */
    private static String m46979a(int i3) {
        return Integer.toString(i3, 36);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static C4257co m46980b(Bundle bundle) {
        AbstractC4198b1.m46366a(bundle.getInt(m46979a(0), -1) == 3);
        return bundle.getBoolean(m46979a(1), false) ? new C4257co(bundle.getBoolean(m46979a(2), false)) : new C4257co();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C4257co)) {
            return false;
        }
        C4257co c4257co = (C4257co) obj;
        return this.f53713c == c4257co.f53713c && this.f53712b == c4257co.f53712b;
    }

    public int hashCode() {
        return Objects.hashCode(Boolean.valueOf(this.f53712b), Boolean.valueOf(this.f53713c));
    }
}
