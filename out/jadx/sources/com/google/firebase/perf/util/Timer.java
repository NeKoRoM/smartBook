package com.google.firebase.perf.util;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class Timer implements Parcelable {
    public static final Parcelable.Creator<Timer> CREATOR = new Parcelable.Creator<Timer>() { // from class: com.google.firebase.perf.util.Timer.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Timer createFromParcel(Parcel parcel) {
            return new Timer(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Timer[] newArray(int i3) {
            return new Timer[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    private long f91719b;

    /* JADX INFO: renamed from: c */
    private long f91720c;

    public Timer() {
        this(m86085j(), m86083c());
    }

    Timer(long j3, long j4) {
        this.f91719b = j3;
        this.f91720c = j4;
    }

    private Timer(Parcel parcel) {
        this(parcel.readLong(), parcel.readLong());
    }

    /* JADX INFO: renamed from: c */
    private static long m86083c() {
        return TimeUnit.NANOSECONDS.toMicros(SystemClock.elapsedRealtimeNanos());
    }

    /* JADX INFO: renamed from: h */
    public static Timer m86084h(long j3) {
        long micros = TimeUnit.MILLISECONDS.toMicros(j3);
        return new Timer(m86085j() + (micros - m86083c()), micros);
    }

    /* JADX INFO: renamed from: j */
    private static long m86085j() {
        return TimeUnit.MILLISECONDS.toMicros(System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: d */
    public long m86086d() {
        return this.f91719b + m86087e();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public long m86087e() {
        return m86088f(new Timer());
    }

    /* JADX INFO: renamed from: f */
    public long m86088f(Timer timer) {
        return timer.f91720c - this.f91720c;
    }

    /* JADX INFO: renamed from: g */
    public long m86089g() {
        return this.f91719b;
    }

    /* JADX INFO: renamed from: i */
    public void m86090i() {
        this.f91719b = m86085j();
        this.f91720c = m86083c();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeLong(this.f91719b);
        parcel.writeLong(this.f91720c);
    }
}
