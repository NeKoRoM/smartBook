package androidx.media3.common;

import android.os.Bundle;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.json.mediationsdk.logger.IronSourceError;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes6.dex */
public final class DeviceInfo implements Bundleable {

    /* JADX INFO: renamed from: g */
    public static final DeviceInfo f38865g = new Builder(0).m31810e();

    /* JADX INFO: renamed from: h */
    private static final String f38866h = Util.m33029t0(0);

    /* JADX INFO: renamed from: i */
    private static final String f38867i = Util.m33029t0(1);

    /* JADX INFO: renamed from: j */
    private static final String f38868j = Util.m33029t0(2);

    /* JADX INFO: renamed from: k */
    private static final String f38869k = Util.m33029t0(3);

    /* JADX INFO: renamed from: l */
    public static final Bundleable.Creator f38870l = new Bundleable.Creator() { // from class: androidx.media3.common.j
        @Override // androidx.media3.common.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return DeviceInfo.m31805b(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    public final int f38871b;

    /* JADX INFO: renamed from: c */
    public final int f38872c;

    /* JADX INFO: renamed from: d */
    public final int f38873d;

    /* JADX INFO: renamed from: f */
    public final String f38874f;

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private final int f38875a;

        /* JADX INFO: renamed from: b */
        private int f38876b;

        /* JADX INFO: renamed from: c */
        private int f38877c;

        /* JADX INFO: renamed from: d */
        private String f38878d;

        public Builder(int i3) {
            this.f38875a = i3;
        }

        /* JADX INFO: renamed from: e */
        public DeviceInfo m31810e() {
            Assertions.m32640a(this.f38876b <= this.f38877c);
            return new DeviceInfo(this);
        }

        /* JADX INFO: renamed from: f */
        public Builder m31811f(int i3) {
            this.f38877c = i3;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public Builder m31812g(int i3) {
            this.f38876b = i3;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public Builder m31813h(String str) {
            Assertions.m32640a(this.f38875a != 0 || str == null);
            this.f38878d = str;
            return this;
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface PlaybackType {
    }

    private DeviceInfo(Builder builder) {
        this.f38871b = builder.f38875a;
        this.f38872c = builder.f38876b;
        this.f38873d = builder.f38877c;
        this.f38874f = builder.f38878d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ DeviceInfo m31805b(Bundle bundle) {
        int i3 = bundle.getInt(f38866h, 0);
        int i4 = bundle.getInt(f38867i, 0);
        int i5 = bundle.getInt(f38868j, 0);
        return new Builder(i3).m31812g(i4).m31811f(i5).m31813h(bundle.getString(f38869k)).m31810e();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceInfo)) {
            return false;
        }
        DeviceInfo deviceInfo = (DeviceInfo) obj;
        return this.f38871b == deviceInfo.f38871b && this.f38872c == deviceInfo.f38872c && this.f38873d == deviceInfo.f38873d && Util.m32981c(this.f38874f, deviceInfo.f38874f);
    }

    public int hashCode() {
        int i3 = (((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f38871b) * 31) + this.f38872c) * 31) + this.f38873d) * 31;
        String str = this.f38874f;
        return i3 + (str == null ? 0 : str.hashCode());
    }

    @Override // androidx.media3.common.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        int i3 = this.f38871b;
        if (i3 != 0) {
            bundle.putInt(f38866h, i3);
        }
        int i4 = this.f38872c;
        if (i4 != 0) {
            bundle.putInt(f38867i, i4);
        }
        int i5 = this.f38873d;
        if (i5 != 0) {
            bundle.putInt(f38868j, i5);
        }
        String str = this.f38874f;
        if (str != null) {
            bundle.putString(f38869k, str);
        }
        return bundle;
    }
}
