package com.yandex.mobile.ads.impl;

import android.os.Bundle;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import com.json.mediationsdk.logger.IronSourceError;
import java.util.Locale;

/* JADX INFO: loaded from: classes12.dex */
public final class ac1 implements InterfaceC21614fk {

    /* JADX INFO: renamed from: e */
    public static final ac1 f149883e = new ac1(1.0f, 1.0f);

    /* JADX INFO: renamed from: b */
    public final float f149884b;

    /* JADX INFO: renamed from: c */
    public final float f149885c;

    /* JADX INFO: renamed from: d */
    private final int f149886d;

    static {
        new InterfaceC21614fk.a() { // from class: com.yandex.mobile.ads.impl.ih2
            @Override // com.yandex.mobile.ads.impl.InterfaceC21614fk.a
            public final InterfaceC21614fk fromBundle(Bundle bundle) {
                return ac1.m133903a(bundle);
            }
        };
    }

    public ac1(@FloatRange float f3, @FloatRange float f4) {
        C21988le.m138531a(f3 > 0.0f);
        C21988le.m138531a(f4 > 0.0f);
        this.f149884b = f3;
        this.f149885c = f4;
        this.f149886d = Math.round(f3 * 1000.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static ac1 m133903a(Bundle bundle) {
        return new ac1(bundle.getFloat(Integer.toString(0, 36), 1.0f), bundle.getFloat(Integer.toString(1, 36), 1.0f));
    }

    /* JADX INFO: renamed from: a */
    public final long m133905a(long j3) {
        return j3 * ((long) this.f149886d);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ac1.class != obj.getClass()) {
            return false;
        }
        ac1 ac1Var = (ac1) obj;
        return this.f149884b == ac1Var.f149884b && this.f149885c == ac1Var.f149885c;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f149885c) + ((Float.floatToRawIntBits(this.f149884b) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31);
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.f149884b), Float.valueOf(this.f149885c)};
        int i3 = u12.f159069a;
        return String.format(Locale.US, "PlaybackParameters(speed=%.2f, pitch=%.2f)", objArr);
    }
}
