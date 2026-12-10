package com.mbridge.msdk.foundation.same.report;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes9.dex */
public class BatchReportMessage implements Parcelable {
    public static final Parcelable.Creator<BatchReportMessage> CREATOR = new Parcelable.Creator<BatchReportMessage>() { // from class: com.mbridge.msdk.foundation.same.report.BatchReportMessage.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ BatchReportMessage createFromParcel(Parcel parcel) {
            return new BatchReportMessage(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ BatchReportMessage[] newArray(int i3) {
            return new BatchReportMessage[i3];
        }
    };

    /* JADX INFO: renamed from: a */
    private String f123317a;

    /* JADX INFO: renamed from: b */
    private long f123318b;

    /* JADX INFO: renamed from: c */
    private String f123319c;

    protected BatchReportMessage(Parcel parcel) {
        this.f123319c = parcel.readString();
        this.f123317a = parcel.readString();
        this.f123318b = parcel.readLong();
    }

    public BatchReportMessage(String str, String str2, long j3) {
        this.f123319c = str;
        this.f123317a = str2;
        this.f123318b = j3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getReportMessage() {
        return this.f123317a;
    }

    public long getTimestamp() {
        return this.f123318b;
    }

    public String getUuid() {
        return this.f123319c;
    }

    public void setReportMessage(String str) {
        this.f123317a = str;
    }

    public void setTimestamp(long j3) {
        this.f123318b = j3;
    }

    public void setUuid(String str) {
        this.f123319c = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f123319c);
        parcel.writeString(this.f123317a);
        parcel.writeLong(this.f123318b);
    }
}
