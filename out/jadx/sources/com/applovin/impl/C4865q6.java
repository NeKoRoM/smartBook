package com.applovin.impl;

import android.os.Bundle;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: renamed from: com.applovin.impl.q6 */
/* JADX INFO: loaded from: classes10.dex */
public final class C4865q6 implements InterfaceC4781o2 {

    /* JADX INFO: renamed from: d */
    public static final C4865q6 f57505d = new C4865q6(0, 0, 0);

    /* JADX INFO: renamed from: f */
    public static final InterfaceC4781o2.a f57506f = new InterfaceC4781o2.a() { // from class: com.applovin.impl.r10
        @Override // com.applovin.impl.InterfaceC4781o2.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC4781o2 mo46319a(Bundle bundle) {
            return C4865q6.m50812a(bundle);
        }
    };

    /* JADX INFO: renamed from: a */
    public final int f57507a;

    /* JADX INFO: renamed from: b */
    public final int f57508b;

    /* JADX INFO: renamed from: c */
    public final int f57509c;

    public C4865q6(int i3, int i4, int i5) {
        this.f57507a = i3;
        this.f57508b = i4;
        this.f57509c = i5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C4865q6 m50812a(Bundle bundle) {
        return new C4865q6(bundle.getInt(m50813a(0), 0), bundle.getInt(m50813a(1), 0), bundle.getInt(m50813a(2), 0));
    }

    /* JADX INFO: renamed from: a */
    private static String m50813a(int i3) {
        return Integer.toString(i3, 36);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4865q6)) {
            return false;
        }
        C4865q6 c4865q6 = (C4865q6) obj;
        return this.f57507a == c4865q6.f57507a && this.f57508b == c4865q6.f57508b && this.f57509c == c4865q6.f57509c;
    }

    public int hashCode() {
        return ((((this.f57507a + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.f57508b) * 31) + this.f57509c;
    }
}
