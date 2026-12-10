package com.applovin.impl;

import android.os.Bundle;

/* JADX INFO: renamed from: com.applovin.impl.ki */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC4548ki implements InterfaceC4781o2 {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC4781o2.a f55884a = new InterfaceC4781o2.a() { // from class: com.applovin.impl.az
        @Override // com.applovin.impl.InterfaceC4781o2.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC4781o2 mo46319a(Bundle bundle) {
            return AbstractC4548ki.m49313a(bundle);
        }
    };

    AbstractC4548ki() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static AbstractC4548ki m49313a(Bundle bundle) {
        int i3 = bundle.getInt(m49314a(0), -1);
        if (i3 == 0) {
            return (AbstractC4548ki) C4614ma.f56279d.mo46319a(bundle);
        }
        if (i3 == 1) {
            return (AbstractC4548ki) C4363fh.f54449c.mo46319a(bundle);
        }
        if (i3 == 2) {
            return (AbstractC4548ki) C4254cl.f53701d.mo46319a(bundle);
        }
        if (i3 == 3) {
            return (AbstractC4548ki) C4257co.f53711d.mo46319a(bundle);
        }
        throw new IllegalArgumentException("Encountered unknown rating type: " + i3);
    }

    /* JADX INFO: renamed from: a */
    private static String m49314a(int i3) {
        return Integer.toString(i3, 36);
    }
}
