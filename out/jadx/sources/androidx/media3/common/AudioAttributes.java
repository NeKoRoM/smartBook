package androidx.media3.common;

import android.os.Bundle;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.media3.common.util.Util;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes14.dex */
public final class AudioAttributes implements Bundleable {

    /* JADX INFO: renamed from: i */
    public static final AudioAttributes f38813i = new Builder().m31767a();

    /* JADX INFO: renamed from: j */
    private static final String f38814j = Util.m33029t0(0);

    /* JADX INFO: renamed from: k */
    private static final String f38815k = Util.m33029t0(1);

    /* JADX INFO: renamed from: l */
    private static final String f38816l = Util.m33029t0(2);

    /* JADX INFO: renamed from: m */
    private static final String f38817m = Util.m33029t0(3);

    /* JADX INFO: renamed from: n */
    private static final String f38818n = Util.m33029t0(4);

    /* JADX INFO: renamed from: o */
    public static final Bundleable.Creator f38819o = new Bundleable.Creator() { // from class: androidx.media3.common.d
        @Override // androidx.media3.common.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return AudioAttributes.m31763c(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    public final int f38820b;

    /* JADX INFO: renamed from: c */
    public final int f38821c;

    /* JADX INFO: renamed from: d */
    public final int f38822d;

    /* JADX INFO: renamed from: f */
    public final int f38823f;

    /* JADX INFO: renamed from: g */
    public final int f38824g;

    /* JADX INFO: renamed from: h */
    private AudioAttributesV21 f38825h;

    /* JADX INFO: loaded from: classes4.dex */
    @RequiresApi
    private static final class Api29 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static void m31765a(android.media.AudioAttributes.Builder builder, int i3) {
            builder.setAllowedCapturePolicy(i3);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @RequiresApi
    private static final class Api32 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static void m31766a(android.media.AudioAttributes.Builder builder, int i3) {
            builder.setSpatializationBehavior(i3);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @RequiresApi
    public static final class AudioAttributesV21 {

        /* JADX INFO: renamed from: a */
        public final android.media.AudioAttributes f38826a;

        private AudioAttributesV21(AudioAttributes audioAttributes) {
            android.media.AudioAttributes.Builder usage = new android.media.AudioAttributes.Builder().setContentType(audioAttributes.f38820b).setFlags(audioAttributes.f38821c).setUsage(audioAttributes.f38822d);
            int i3 = Util.f39943a;
            if (i3 >= 29) {
                Api29.m31765a(usage, audioAttributes.f38823f);
            }
            if (i3 >= 32) {
                Api32.m31766a(usage, audioAttributes.f38824g);
            }
            this.f38826a = usage.build();
        }
    }

    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private int f38827a = 0;

        /* JADX INFO: renamed from: b */
        private int f38828b = 0;

        /* JADX INFO: renamed from: c */
        private int f38829c = 1;

        /* JADX INFO: renamed from: d */
        private int f38830d = 1;

        /* JADX INFO: renamed from: e */
        private int f38831e = 0;

        /* JADX INFO: renamed from: a */
        public AudioAttributes m31767a() {
            return new AudioAttributes(this.f38827a, this.f38828b, this.f38829c, this.f38830d, this.f38831e);
        }

        /* JADX INFO: renamed from: b */
        public Builder m31768b(int i3) {
            this.f38830d = i3;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public Builder m31769c(int i3) {
            this.f38827a = i3;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public Builder m31770d(int i3) {
            this.f38828b = i3;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public Builder m31771e(int i3) {
            this.f38831e = i3;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public Builder m31772f(int i3) {
            this.f38829c = i3;
            return this;
        }
    }

    private AudioAttributes(int i3, int i4, int i5, int i6, int i7) {
        this.f38820b = i3;
        this.f38821c = i4;
        this.f38822d = i5;
        this.f38823f = i6;
        this.f38824g = i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ AudioAttributes m31763c(Bundle bundle) {
        Builder builder = new Builder();
        String str = f38814j;
        if (bundle.containsKey(str)) {
            builder.m31769c(bundle.getInt(str));
        }
        String str2 = f38815k;
        if (bundle.containsKey(str2)) {
            builder.m31770d(bundle.getInt(str2));
        }
        String str3 = f38816l;
        if (bundle.containsKey(str3)) {
            builder.m31772f(bundle.getInt(str3));
        }
        String str4 = f38817m;
        if (bundle.containsKey(str4)) {
            builder.m31768b(bundle.getInt(str4));
        }
        String str5 = f38818n;
        if (bundle.containsKey(str5)) {
            builder.m31771e(bundle.getInt(str5));
        }
        return builder.m31767a();
    }

    /* JADX INFO: renamed from: b */
    public AudioAttributesV21 m31764b() {
        if (this.f38825h == null) {
            this.f38825h = new AudioAttributesV21();
        }
        return this.f38825h;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AudioAttributes.class != obj.getClass()) {
            return false;
        }
        AudioAttributes audioAttributes = (AudioAttributes) obj;
        return this.f38820b == audioAttributes.f38820b && this.f38821c == audioAttributes.f38821c && this.f38822d == audioAttributes.f38822d && this.f38823f == audioAttributes.f38823f && this.f38824g == audioAttributes.f38824g;
    }

    public int hashCode() {
        return ((((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f38820b) * 31) + this.f38821c) * 31) + this.f38822d) * 31) + this.f38823f) * 31) + this.f38824g;
    }

    @Override // androidx.media3.common.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(f38814j, this.f38820b);
        bundle.putInt(f38815k, this.f38821c);
        bundle.putInt(f38816l, this.f38822d);
        bundle.putInt(f38817m, this.f38823f);
        bundle.putInt(f38818n, this.f38824g);
        return bundle;
    }
}
