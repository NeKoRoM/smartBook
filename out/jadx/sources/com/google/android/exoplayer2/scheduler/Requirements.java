package com.google.android.exoplayer2.scheduler;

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
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public final class Requirements implements Parcelable {
    public static final Parcelable.Creator<Requirements> CREATOR = new Parcelable.Creator<Requirements>() { // from class: com.google.android.exoplayer2.scheduler.Requirements.1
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
    private final int f76865b;

    /* JADX INFO: loaded from: classes4.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface RequirementFlags {
    }

    public Requirements(int i3) {
        this.f76865b = (i3 & 2) != 0 ? i3 | 1 : i3;
    }

    /* JADX INFO: renamed from: b */
    private int m70614b(Context context) {
        if (!m70624j()) {
            return 0;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) Assertions.m73586e(context.getSystemService("connectivity"));
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected() && m70617i(connectivityManager)) {
            return (m70626o() && connectivityManager.isActiveNetworkMetered()) ? 2 : 0;
        }
        return this.f76865b & 3;
    }

    /* JADX INFO: renamed from: f */
    private boolean m70615f(Context context) {
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            return false;
        }
        int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
        return intExtra == 2 || intExtra == 5;
    }

    /* JADX INFO: renamed from: g */
    private boolean m70616g(Context context) {
        PowerManager powerManager = (PowerManager) Assertions.m73586e(context.getSystemService("power"));
        int i3 = Util.f80617a;
        if (i3 >= 23) {
            return powerManager.isDeviceIdleMode();
        }
        return i3 < 20 ? !powerManager.isScreenOn() : !powerManager.isInteractive();
    }

    /* JADX INFO: renamed from: i */
    private static boolean m70617i(ConnectivityManager connectivityManager) {
        if (Util.f80617a < 24) {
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
    private boolean m70618k(Context context) {
        return context.registerReceiver(null, new IntentFilter("android.intent.action.DEVICE_STORAGE_LOW")) == null;
    }

    /* JADX INFO: renamed from: a */
    public Requirements m70619a(int i3) {
        int i4 = this.f76865b;
        int i5 = i3 & i4;
        return i5 == i4 ? this : new Requirements(i5);
    }

    /* JADX INFO: renamed from: c */
    public int m70620c(Context context) {
        int iM70614b = m70614b(context);
        if (m70622e() && !m70615f(context)) {
            iM70614b |= 8;
        }
        if (m70623h() && !m70616g(context)) {
            iM70614b |= 4;
        }
        return (!m70625l() || m70618k(context)) ? iM70614b : iM70614b | 16;
    }

    /* JADX INFO: renamed from: d */
    public int m70621d() {
        return this.f76865b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public boolean m70622e() {
        return (this.f76865b & 8) != 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && Requirements.class == obj.getClass() && this.f76865b == ((Requirements) obj).f76865b;
    }

    /* JADX INFO: renamed from: h */
    public boolean m70623h() {
        return (this.f76865b & 4) != 0;
    }

    public int hashCode() {
        return this.f76865b;
    }

    /* JADX INFO: renamed from: j */
    public boolean m70624j() {
        return (this.f76865b & 1) != 0;
    }

    /* JADX INFO: renamed from: l */
    public boolean m70625l() {
        return (this.f76865b & 16) != 0;
    }

    /* JADX INFO: renamed from: o */
    public boolean m70626o() {
        return (this.f76865b & 2) != 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f76865b);
    }
}
