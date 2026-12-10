package com.applovin.impl;

import android.os.Bundle;
import com.applovin.exoplayer2.common.base.Objects;

/* JADX INFO: renamed from: com.applovin.impl.ma */
/* JADX INFO: loaded from: classes10.dex */
public final class C4614ma extends AbstractC4548ki {

    /* JADX INFO: renamed from: d */
    public static final InterfaceC4781o2.a f56279d = new InterfaceC4781o2.a() { // from class: com.applovin.impl.yz
        @Override // com.applovin.impl.InterfaceC4781o2.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC4781o2 mo46319a(Bundle bundle) {
            return C4614ma.m49682b(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    private final boolean f56280b;

    /* JADX INFO: renamed from: c */
    private final boolean f56281c;

    public C4614ma() {
        this.f56280b = false;
        this.f56281c = false;
    }

    public C4614ma(boolean z2) {
        this.f56280b = true;
        this.f56281c = z2;
    }

    /* JADX INFO: renamed from: a */
    private static String m49681a(int i3) {
        return Integer.toString(i3, 36);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static C4614ma m49682b(Bundle bundle) {
        AbstractC4198b1.m46366a(bundle.getInt(m49681a(0), -1) == 0);
        return bundle.getBoolean(m49681a(1), false) ? new C4614ma(bundle.getBoolean(m49681a(2), false)) : new C4614ma();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C4614ma)) {
            return false;
        }
        C4614ma c4614ma = (C4614ma) obj;
        return this.f56281c == c4614ma.f56281c && this.f56280b == c4614ma.f56280b;
    }

    public int hashCode() {
        return Objects.hashCode(Boolean.valueOf(this.f56280b), Boolean.valueOf(this.f56281c));
    }
}
