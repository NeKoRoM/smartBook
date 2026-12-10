package com.applovin.impl;

import android.os.Bundle;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: renamed from: com.applovin.impl.ph */
/* JADX INFO: loaded from: classes3.dex */
public final class C4833ph implements InterfaceC4781o2 {

    /* JADX INFO: renamed from: d */
    public static final C4833ph f57374d = new C4833ph(1.0f);

    /* JADX INFO: renamed from: f */
    public static final InterfaceC4781o2.a f57375f = new InterfaceC4781o2.a() { // from class: com.applovin.impl.c10
        @Override // com.applovin.impl.InterfaceC4781o2.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC4781o2 mo46319a(Bundle bundle) {
            return C4833ph.m50694a(bundle);
        }
    };

    /* JADX INFO: renamed from: a */
    public final float f57376a;

    /* JADX INFO: renamed from: b */
    public final float f57377b;

    /* JADX INFO: renamed from: c */
    private final int f57378c;

    public C4833ph(float f3) {
        this(f3, 1.0f);
    }

    public C4833ph(float f3, float f4) {
        AbstractC4198b1.m46366a(f3 > 0.0f);
        AbstractC4198b1.m46366a(f4 > 0.0f);
        this.f57376a = f3;
        this.f57377b = f4;
        this.f57378c = Math.round(f3 * 1000.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C4833ph m50694a(Bundle bundle) {
        return new C4833ph(bundle.getFloat(m50695a(0), 1.0f), bundle.getFloat(m50695a(1), 1.0f));
    }

    /* JADX INFO: renamed from: a */
    private static String m50695a(int i3) {
        return Integer.toString(i3, 36);
    }

    /* JADX INFO: renamed from: a */
    public long m50697a(long j3) {
        return j3 * ((long) this.f57378c);
    }

    /* JADX INFO: renamed from: a */
    public C4833ph m50698a(float f3) {
        return new C4833ph(f3, this.f57377b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4833ph.class != obj.getClass()) {
            return false;
        }
        C4833ph c4833ph = (C4833ph) obj;
        return this.f57376a == c4833ph.f57376a && this.f57377b == c4833ph.f57377b;
    }

    public int hashCode() {
        return ((Float.floatToRawIntBits(this.f57376a) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + Float.floatToRawIntBits(this.f57377b);
    }

    public String toString() {
        return AbstractC5288xp.m53934a("PlaybackParameters(speed=%.2f, pitch=%.2f)", Float.valueOf(this.f57376a), Float.valueOf(this.f57377b));
    }
}
