package androidx.media3.exoplayer.scheduler;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes12.dex */
@UnstableApi
public final class Requirements implements Parcelable {
    public static final Parcelable.Creator<Requirements> CREATOR = new Parcelable.Creator<Requirements>() { // from class: androidx.media3.exoplayer.scheduler.Requirements.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Requirements createFromParcel(Parcel parcel) {
            return new Requirements(parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Requirements[] newArray(int i3) {
            return new Requirements[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    private final int f42462b;

    /* JADX INFO: loaded from: classes14.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface RequirementFlags {
    }

    public Requirements(int i3) {
        this.f42462b = (i3 & 2) != 0 ? i3 | 1 : i3;
    }

    /* JADX INFO: renamed from: b */
    private int m35817b(Context context) {
        if (!m35827j()) {
            return 0;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) Assertions.m32644e(context.getSystemService("connectivity"));
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected() && m35820i(connectivityManager)) {
            return (m35829o() && connectivityManager.isActiveNetworkMetered()) ? 2 : 0;
        }
        return this.f42462b & 3;
    }

    /* JADX INFO: renamed from: f */
    private boolean m35818f(Context context) {
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            return false;
        }
        int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
        return intExtra == 2 || intExtra == 5;
    }

    /* JADX INFO: renamed from: g */
    private boolean m35819g(Context context) {
        PowerManager powerManager = (PowerManager) Assertions.m32644e(context.getSystemService("power"));
        int i3 = Util.f39943a;
        if (i3 >= 23) {
            return powerManager.isDeviceIdleMode();
        }
        return i3 < 20 ? !powerManager.isScreenOn() : !powerManager.isInteractive();
    }

    /* JADX INFO: renamed from: i */
    private static boolean m35820i(ConnectivityManager connectivityManager) {
        if (Util.f39943a < 24) {
            return true;
        }
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null) {
            return false;
        }
        try {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
            return networkCapabilities != null && networkCapabilities.hasCapability(16);
        } catch (SecurityException unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: k */
    private boolean m35821k(Context context) {
        return context.registerReceiver(null, new IntentFilter("android.intent.action.DEVICE_STORAGE_LOW")) == null;
    }

    /* JADX INFO: renamed from: a */
    public Requirements m35822a(int i3) {
        int i4 = this.f42462b;
        int i5 = i3 & i4;
        return i5 == i4 ? this : new Requirements(i5);
    }

    /* JADX INFO: renamed from: c */
    public int m35823c(Context context) {
        int iM35817b = m35817b(context);
        if (m35825e() && !m35818f(context)) {
            iM35817b |= 8;
        }
        if (m35826h() && !m35819g(context)) {
            iM35817b |= 4;
        }
        return (!m35828l() || m35821k(context)) ? iM35817b : iM35817b | 16;
    }

    /* JADX INFO: renamed from: d */
    public int m35824d() {
        return this.f42462b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public boolean m35825e() {
        return (this.f42462b & 8) != 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && Requirements.class == obj.getClass() && this.f42462b == ((Requirements) obj).f42462b;
    }

    /* JADX INFO: renamed from: h */
    public boolean m35826h() {
        return (this.f42462b & 4) != 0;
    }

    public int hashCode() {
        return this.f42462b;
    }

    /* JADX INFO: renamed from: j */
    public boolean m35827j() {
        return (this.f42462b & 1) != 0;
    }

    /* JADX INFO: renamed from: l */
    public boolean m35828l() {
        return (this.f42462b & 16) != 0;
    }

    /* JADX INFO: renamed from: o */
    public boolean m35829o() {
        return (this.f42462b & 2) != 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f42462b);
    }
}
