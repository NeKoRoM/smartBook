package com.google.android.exoplayer2;

import android.os.Bundle;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.json.mediationsdk.logger.IronSourceError;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public final class DeviceInfo implements Bundleable {

    /* JADX INFO: renamed from: g */
    public static final DeviceInfo f73381g = new Builder(0).m67260e();

    /* JADX INFO: renamed from: h */
    private static final String f73382h = Util.m74051q0(0);

    /* JADX INFO: renamed from: i */
    private static final String f73383i = Util.m74051q0(1);

    /* JADX INFO: renamed from: j */
    private static final String f73384j = Util.m74051q0(2);

    /* JADX INFO: renamed from: k */
    private static final String f73385k = Util.m74051q0(3);

    /* JADX INFO: renamed from: l */
    public static final Bundleable.Creator f73386l = new Bundleable.Creator() { // from class: com.google.android.exoplayer2.b
        @Override // com.google.android.exoplayer2.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return DeviceInfo.m67255b(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    public final int f73387b;

    /* JADX INFO: renamed from: c */
    public final int f73388c;

    /* JADX INFO: renamed from: d */
    public final int f73389d;

    /* JADX INFO: renamed from: f */
    public final String f73390f;

    /* JADX INFO: loaded from: classes6.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private final int f73391a;

        /* JADX INFO: renamed from: b */
        private int f73392b;

        /* JADX INFO: renamed from: c */
        private int f73393c;

        /* JADX INFO: renamed from: d */
        private String f73394d;

        public Builder(int i3) {
            this.f73391a = i3;
        }

        /* JADX INFO: renamed from: e */
        public DeviceInfo m67260e() {
            Assertions.m73582a(this.f73392b <= this.f73393c);
            return new DeviceInfo(this);
        }

        /* JADX INFO: renamed from: f */
        public Builder m67261f(int i3) {
            this.f73393c = i3;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public Builder m67262g(int i3) {
            this.f73392b = i3;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public Builder m67263h(String str) {
            Assertions.m73582a(this.f73391a != 0 || str == null);
            this.f73394d = str;
            return this;
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface PlaybackType {
    }

    private DeviceInfo(Builder builder) {
        this.f73387b = builder.f73391a;
        this.f73388c = builder.f73392b;
        this.f73389d = builder.f73393c;
        this.f73390f = builder.f73394d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ DeviceInfo m67255b(Bundle bundle) {
        int i3 = bundle.getInt(f73382h, 0);
        int i4 = bundle.getInt(f73383i, 0);
        int i5 = bundle.getInt(f73384j, 0);
        return new Builder(i3).m67262g(i4).m67261f(i5).m67263h(bundle.getString(f73385k)).m67260e();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceInfo)) {
            return false;
        }
        DeviceInfo deviceInfo = (DeviceInfo) obj;
        return this.f73387b == deviceInfo.f73387b && this.f73388c == deviceInfo.f73388c && this.f73389d == deviceInfo.f73389d && Util.m74015c(this.f73390f, deviceInfo.f73390f);
    }

    public int hashCode() {
        int i3 = (((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f73387b) * 31) + this.f73388c) * 31) + this.f73389d) * 31;
        String str = this.f73390f;
        return i3 + (str == null ? 0 : str.hashCode());
    }

    @Override // com.google.android.exoplayer2.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        int i3 = this.f73387b;
        if (i3 != 0) {
            bundle.putInt(f73382h, i3);
        }
        int i4 = this.f73388c;
        if (i4 != 0) {
            bundle.putInt(f73383i, i4);
        }
        int i5 = this.f73389d;
        if (i5 != 0) {
            bundle.putInt(f73384j, i5);
        }
        String str = this.f73390f;
        if (str != null) {
            bundle.putString(f73385k, str);
        }
        return bundle;
    }
}
