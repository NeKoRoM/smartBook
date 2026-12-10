package com.applovin.impl;

import android.os.Bundle;
import com.applovin.exoplayer2.common.base.Objects;

/* JADX INFO: renamed from: com.applovin.impl.fh */
/* JADX INFO: loaded from: classes13.dex */
public final class C4363fh extends AbstractC4548ki {

    /* JADX INFO: renamed from: c */
    public static final InterfaceC4781o2.a f54449c = new InterfaceC4781o2.a() { // from class: com.applovin.impl.zw
        @Override // com.applovin.impl.InterfaceC4781o2.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC4781o2 mo46319a(Bundle bundle) {
            return C4363fh.m48021b(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    private final float f54450b;

    public C4363fh() {
        this.f54450b = -1.0f;
    }

    public C4363fh(float f3) {
        AbstractC4198b1.m46367a(f3 >= 0.0f && f3 <= 100.0f, "percent must be in the range of [0, 100]");
        this.f54450b = f3;
    }

    /* JADX INFO: renamed from: a */
    private static String m48020a(int i3) {
        return Integer.toString(i3, 36);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static C4363fh m48021b(Bundle bundle) {
        AbstractC4198b1.m46366a(bundle.getInt(m48020a(0), -1) == 1);
        float f3 = bundle.getFloat(m48020a(1), -1.0f);
        return f3 == -1.0f ? new C4363fh() : new C4363fh(f3);
    }

    public boolean equals(Object obj) {
        return (obj instanceof C4363fh) && this.f54450b == ((C4363fh) obj).f54450b;
    }

    public int hashCode() {
        return Objects.hashCode(Float.valueOf(this.f54450b));
    }
}
