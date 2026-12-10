package com.google.android.exoplayer2.audio;

import android.os.Bundle;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.util.Util;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class AudioAttributes implements Bundleable {

    /* JADX INFO: renamed from: i */
    public static final AudioAttributes f74601i = new Builder().m68670a();

    /* JADX INFO: renamed from: j */
    private static final String f74602j = Util.m74051q0(0);

    /* JADX INFO: renamed from: k */
    private static final String f74603k = Util.m74051q0(1);

    /* JADX INFO: renamed from: l */
    private static final String f74604l = Util.m74051q0(2);

    /* JADX INFO: renamed from: m */
    private static final String f74605m = Util.m74051q0(3);

    /* JADX INFO: renamed from: n */
    private static final String f74606n = Util.m74051q0(4);

    /* JADX INFO: renamed from: o */
    public static final Bundleable.Creator f74607o = new Bundleable.Creator() { // from class: com.google.android.exoplayer2.audio.a
        @Override // com.google.android.exoplayer2.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return AudioAttributes.m68666c(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    public final int f74608b;

    /* JADX INFO: renamed from: c */
    public final int f74609c;

    /* JADX INFO: renamed from: d */
    public final int f74610d;

    /* JADX INFO: renamed from: f */
    public final int f74611f;

    /* JADX INFO: renamed from: g */
    public final int f74612g;

    /* JADX INFO: renamed from: h */
    private AudioAttributesV21 f74613h;

    /* JADX INFO: loaded from: classes4.dex */
    @RequiresApi
    private static final class Api29 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static void m68668a(android.media.AudioAttributes.Builder builder, int i3) {
            builder.setAllowedCapturePolicy(i3);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @RequiresApi
    private static final class Api32 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static void m68669a(android.media.AudioAttributes.Builder builder, int i3) {
            builder.setSpatializationBehavior(i3);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @RequiresApi
    public static final class AudioAttributesV21 {

        /* JADX INFO: renamed from: a */
        public final android.media.AudioAttributes f74614a;

        private AudioAttributesV21(AudioAttributes audioAttributes) {
            android.media.AudioAttributes.Builder usage = new android.media.AudioAttributes.Builder().setContentType(audioAttributes.f74608b).setFlags(audioAttributes.f74609c).setUsage(audioAttributes.f74610d);
            int i3 = Util.f80617a;
            if (i3 >= 29) {
                Api29.m68668a(usage, audioAttributes.f74611f);
            }
            if (i3 >= 32) {
                Api32.m68669a(usage, audioAttributes.f74612g);
            }
            this.f74614a = usage.build();
        }
    }

    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private int f74615a = 0;

        /* JADX INFO: renamed from: b */
        private int f74616b = 0;

        /* JADX INFO: renamed from: c */
        private int f74617c = 1;

        /* JADX INFO: renamed from: d */
        private int f74618d = 1;

        /* JADX INFO: renamed from: e */
        private int f74619e = 0;

        /* JADX INFO: renamed from: a */
        public AudioAttributes m68670a() {
            return new AudioAttributes(this.f74615a, this.f74616b, this.f74617c, this.f74618d, this.f74619e);
        }

        /* JADX INFO: renamed from: b */
        public Builder m68671b(int i3) {
            this.f74618d = i3;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public Builder m68672c(int i3) {
            this.f74615a = i3;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public Builder m68673d(int i3) {
            this.f74616b = i3;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public Builder m68674e(int i3) {
            this.f74619e = i3;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public Builder m68675f(int i3) {
            this.f74617c = i3;
            return this;
        }
    }

    private AudioAttributes(int i3, int i4, int i5, int i6, int i7) {
        this.f74608b = i3;
        this.f74609c = i4;
        this.f74610d = i5;
        this.f74611f = i6;
        this.f74612g = i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ AudioAttributes m68666c(Bundle bundle) {
        Builder builder = new Builder();
        String str = f74602j;
        if (bundle.containsKey(str)) {
            builder.m68672c(bundle.getInt(str));
        }
        String str2 = f74603k;
        if (bundle.containsKey(str2)) {
            builder.m68673d(bundle.getInt(str2));
        }
        String str3 = f74604l;
        if (bundle.containsKey(str3)) {
            builder.m68675f(bundle.getInt(str3));
        }
        String str4 = f74605m;
        if (bundle.containsKey(str4)) {
            builder.m68671b(bundle.getInt(str4));
        }
        String str5 = f74606n;
        if (bundle.containsKey(str5)) {
            builder.m68674e(bundle.getInt(str5));
        }
        return builder.m68670a();
    }

    /* JADX INFO: renamed from: b */
    public AudioAttributesV21 m68667b() {
        if (this.f74613h == null) {
            this.f74613h = new AudioAttributesV21();
        }
        return this.f74613h;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AudioAttributes.class != obj.getClass()) {
            return false;
        }
        AudioAttributes audioAttributes = (AudioAttributes) obj;
        return this.f74608b == audioAttributes.f74608b && this.f74609c == audioAttributes.f74609c && this.f74610d == audioAttributes.f74610d && this.f74611f == audioAttributes.f74611f && this.f74612g == audioAttributes.f74612g;
    }

    public int hashCode() {
        return ((((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f74608b) * 31) + this.f74609c) * 31) + this.f74610d) * 31) + this.f74611f) * 31) + this.f74612g;
    }

    @Override // com.google.android.exoplayer2.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(f74602j, this.f74608b);
        bundle.putInt(f74603k, this.f74609c);
        bundle.putInt(f74604l, this.f74610d);
        bundle.putInt(f74605m, this.f74611f);
        bundle.putInt(f74606n, this.f74612g);
        return bundle;
    }
}
