package com.google.android.exoplayer2.container;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.metadata.AbstractC9953a;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.common.primitives.Longs;

/* JADX INFO: loaded from: classes9.dex */
public final class CreationTime implements Metadata.Entry {
    public static final Parcelable.Creator<CreationTime> CREATOR = new Parcelable.Creator<CreationTime>() { // from class: com.google.android.exoplayer2.container.CreationTime.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public CreationTime createFromParcel(Parcel parcel) {
            return new CreationTime(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public CreationTime[] newArray(int i3) {
            return new CreationTime[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    public final long f74986b;

    public CreationTime(long j3) {
        this.f74986b = j3;
    }

    private CreationTime(Parcel parcel) {
        this.f74986b = parcel.readLong();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CreationTime) && this.f74986b == ((CreationTime) obj).f74986b;
    }

    public int hashCode() {
        return Longs.m81732e(this.f74986b);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    /* JADX INFO: renamed from: p */
    public /* synthetic */ void mo69028p(MediaMetadata.Builder builder) {
        AbstractC9953a.m70287c(this, builder);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Creation time: ");
        long j3 = this.f74986b;
        sb.append(j3 == -2082844800000L ? "unset" : Long.valueOf(j3));
        return sb.toString();
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    /* JADX INFO: renamed from: u */
    public /* synthetic */ byte[] mo69029u() {
        return AbstractC9953a.m70285a(this);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    /* JADX INFO: renamed from: v */
    public /* synthetic */ Format mo69030v() {
        return AbstractC9953a.m70286b(this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeLong(this.f74986b);
    }
}
