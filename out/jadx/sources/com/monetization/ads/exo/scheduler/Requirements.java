package com.monetization.ads.exo.scheduler;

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
import androidx.annotation.Nullable;
import com.yandex.mobile.ads.impl.u12;

/* JADX INFO: loaded from: classes12.dex */
public final class Requirements implements Parcelable {
    public static final Parcelable.Creator<Requirements> CREATOR = new C17665a();

    /* JADX INFO: renamed from: b */
    private final int f127687b;

    /* JADX INFO: renamed from: com.monetization.ads.exo.scheduler.Requirements$a */
    /* JADX INFO: loaded from: classes9.dex */
    final class C17665a implements Parcelable.Creator<Requirements> {
        C17665a() {
        }

        @Override // android.os.Parcelable.Creator
        public final Requirements createFromParcel(Parcel parcel) {
            return new Requirements(parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final Requirements[] newArray(int i3) {
            return new Requirements[i3];
        }
    }

    public Requirements(int i3) {
        this.f127687b = (i3 & 2) != 0 ? i3 | 1 : i3;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX INFO: renamed from: a */
    public final int m116338a(Context context) {
        int i3;
        Intent intentRegisterReceiver;
        int intExtra;
        if (m116341e()) {
            Object systemService = context.getSystemService("connectivity");
            systemService.getClass();
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                i3 = this.f127687b & 3;
            } else {
                if (u12.f159069a >= 24) {
                    Network activeNetwork = connectivityManager.getActiveNetwork();
                    if (activeNetwork != null) {
                        try {
                            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
                            if (networkCapabilities == null || !networkCapabilities.hasCapability(16)) {
                            }
                        } catch (SecurityException unused) {
                        }
                    }
                    i3 = this.f127687b & 3;
                }
                if ((this.f127687b & 2) == 0 || !connectivityManager.isActiveNetworkMetered()) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
            }
        } else {
            i3 = 0;
        }
        if (m116339c() && ((intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"))) == null || ((intExtra = intentRegisterReceiver.getIntExtra("status", -1)) != 2 && intExtra != 5))) {
            i3 |= 8;
        }
        if (m116340d()) {
            Object systemService2 = context.getSystemService("power");
            systemService2.getClass();
            PowerManager powerManager = (PowerManager) systemService2;
            int i4 = u12.f159069a;
            if (i4 < 23 ? i4 < 20 ? powerManager.isScreenOn() : powerManager.isInteractive() : !powerManager.isDeviceIdleMode()) {
                i3 |= 4;
            }
        }
        return (!m116342f() || context.registerReceiver(null, new IntentFilter("android.intent.action.DEVICE_STORAGE_LOW")) == null) ? i3 : i3 | 16;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m116339c() {
        return (this.f127687b & 8) != 0;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m116340d() {
        return (this.f127687b & 4) != 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m116341e() {
        return (this.f127687b & 1) != 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && Requirements.class == obj.getClass() && this.f127687b == ((Requirements) obj).f127687b;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m116342f() {
        return (this.f127687b & 16) != 0;
    }

    public final int hashCode() {
        return this.f127687b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f127687b);
    }
}
