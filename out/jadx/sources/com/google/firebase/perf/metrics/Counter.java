package com.google.firebase.perf.metrics;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes8.dex */
public class Counter implements Parcelable {
    public static final Parcelable.Creator<Counter> CREATOR = new Parcelable.Creator<Counter>() { // from class: com.google.firebase.perf.metrics.Counter.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Counter createFromParcel(Parcel parcel) {
            return new Counter(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Counter[] newArray(int i3) {
            return new Counter[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    private final String f91512b;

    /* JADX INFO: renamed from: c */
    private final AtomicLong f91513c;

    private Counter(Parcel parcel) {
        this.f91512b = parcel.readString();
        this.f91513c = new AtomicLong(parcel.readLong());
    }

    public Counter(String str) {
        this.f91512b = str;
        this.f91513c = new AtomicLong(0L);
    }

    /* JADX INFO: renamed from: c */
    long m85812c() {
        return this.f91513c.get();
    }

    /* JADX INFO: renamed from: d */
    public void m85813d(long j3) {
        this.f91513c.addAndGet(j3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    void m85814e(long j3) {
        this.f91513c.set(j3);
    }

    String getName() {
        return this.f91512b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f91512b);
        parcel.writeLong(this.f91513c.get());
    }
}
