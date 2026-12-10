package com.yandex.mobile.ads.impl;

import android.media.AudioAttributes;
import android.os.Bundle;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.sf */
/* JADX INFO: loaded from: classes3.dex */
public final class C22443sf implements InterfaceC21614fk {

    /* JADX INFO: renamed from: h */
    public static final C22443sf f158333h = new C22443sf(0, 0, 1, 1, 0);

    /* JADX INFO: renamed from: b */
    public final int f158334b;

    /* JADX INFO: renamed from: c */
    public final int f158335c;

    /* JADX INFO: renamed from: d */
    public final int f158336d;

    /* JADX INFO: renamed from: e */
    public final int f158337e;

    /* JADX INFO: renamed from: f */
    public final int f158338f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private c f158339g;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.sf$a */
    /* JADX INFO: loaded from: classes.dex */
    @RequiresApi
    private static final class a {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static void m140711a(AudioAttributes.Builder builder, int i3) {
            builder.setAllowedCapturePolicy(i3);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.sf$b */
    /* JADX INFO: loaded from: classes.dex */
    @RequiresApi
    private static final class b {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static void m140712a(AudioAttributes.Builder builder, int i3) {
            builder.setSpatializationBehavior(i3);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.sf$c */
    /* JADX INFO: loaded from: classes10.dex */
    @RequiresApi
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final AudioAttributes f158340a;

        private c(C22443sf c22443sf) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(c22443sf.f158334b).setFlags(c22443sf.f158335c).setUsage(c22443sf.f158336d);
            int i3 = u12.f159069a;
            if (i3 >= 29) {
                a.m140711a(usage, c22443sf.f158337e);
            }
            if (i3 >= 32) {
                b.m140712a(usage, c22443sf.f158338f);
            }
            this.f158340a = usage.build();
        }
    }

    static {
        new InterfaceC21614fk.a() { // from class: com.yandex.mobile.ads.impl.us2
            @Override // com.yandex.mobile.ads.impl.InterfaceC21614fk.a
            public final InterfaceC21614fk fromBundle(Bundle bundle) {
                return C22443sf.m140708a(bundle);
            }
        };
    }

    private C22443sf(int i3, int i4, int i5, int i6, int i7) {
        this.f158334b = i3;
        this.f158335c = i4;
        this.f158336d = i5;
        this.f158337e = i6;
        this.f158338f = i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static C22443sf m140708a(Bundle bundle) {
        return new C22443sf(bundle.containsKey(Integer.toString(0, 36)) ? bundle.getInt(Integer.toString(0, 36)) : 0, bundle.containsKey(Integer.toString(1, 36)) ? bundle.getInt(Integer.toString(1, 36)) : 0, bundle.containsKey(Integer.toString(2, 36)) ? bundle.getInt(Integer.toString(2, 36)) : 1, bundle.containsKey(Integer.toString(3, 36)) ? bundle.getInt(Integer.toString(3, 36)) : 1, bundle.containsKey(Integer.toString(4, 36)) ? bundle.getInt(Integer.toString(4, 36)) : 0);
    }

    @RequiresApi
    /* JADX INFO: renamed from: a */
    public final c m140710a() {
        if (this.f158339g == null) {
            this.f158339g = new c();
        }
        return this.f158339g;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C22443sf.class != obj.getClass()) {
            return false;
        }
        C22443sf c22443sf = (C22443sf) obj;
        return this.f158334b == c22443sf.f158334b && this.f158335c == c22443sf.f158335c && this.f158336d == c22443sf.f158336d && this.f158337e == c22443sf.f158337e && this.f158338f == c22443sf.f158338f;
    }

    public final int hashCode() {
        return ((((((((this.f158334b + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.f158335c) * 31) + this.f158336d) * 31) + this.f158337e) * 31) + this.f158338f;
    }
}
