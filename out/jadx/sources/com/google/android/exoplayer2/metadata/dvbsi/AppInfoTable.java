package com.google.android.exoplayer2.metadata.dvbsi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.metadata.AbstractC9953a;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Assertions;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class AppInfoTable implements Metadata.Entry {
    public static final Parcelable.Creator<AppInfoTable> CREATOR = new Parcelable.Creator<AppInfoTable>() { // from class: com.google.android.exoplayer2.metadata.dvbsi.AppInfoTable.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AppInfoTable createFromParcel(Parcel parcel) {
            return new AppInfoTable(parcel.readInt(), (String) Assertions.m73586e(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public AppInfoTable[] newArray(int i3) {
            return new AppInfoTable[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    public final int f76558b;

    /* JADX INFO: renamed from: c */
    public final String f76559c;

    public AppInfoTable(int i3, String str) {
        this.f76558b = i3;
        this.f76559c = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    /* JADX INFO: renamed from: p */
    public /* synthetic */ void mo69028p(MediaMetadata.Builder builder) {
        AbstractC9953a.m70287c(this, builder);
    }

    public String toString() {
        return "Ait(controlCode=" + this.f76558b + ",url=" + this.f76559c + ")";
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
        parcel.writeString(this.f76559c);
        parcel.writeInt(this.f76558b);
    }
}
