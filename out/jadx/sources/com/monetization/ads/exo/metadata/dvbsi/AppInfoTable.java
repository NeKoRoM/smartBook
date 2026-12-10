package com.monetization.ads.exo.metadata.dvbsi;

import android.os.Parcel;
import android.os.Parcelable;
import com.monetization.ads.exo.metadata.AbstractC17608b;
import com.monetization.ads.exo.metadata.Metadata;
import com.yandex.mobile.ads.impl.k80;
import com.yandex.mobile.ads.impl.ur0;

/* JADX INFO: loaded from: classes2.dex */
public final class AppInfoTable implements Metadata.Entry {
    public static final Parcelable.Creator<AppInfoTable> CREATOR = new C17609a();

    /* JADX INFO: renamed from: b */
    public final int f127493b;

    /* JADX INFO: renamed from: c */
    public final String f127494c;

    /* JADX INFO: renamed from: com.monetization.ads.exo.metadata.dvbsi.AppInfoTable$a */
    /* JADX INFO: loaded from: classes4.dex */
    final class C17609a implements Parcelable.Creator<AppInfoTable> {
        C17609a() {
        }

        @Override // android.os.Parcelable.Creator
        public final AppInfoTable createFromParcel(Parcel parcel) {
            String string = parcel.readString();
            string.getClass();
            return new AppInfoTable(parcel.readInt(), string);
        }

        @Override // android.os.Parcelable.Creator
        public final AppInfoTable[] newArray(int i3) {
            return new AppInfoTable[i3];
        }
    }

    public AppInfoTable(int i3, String str) {
        this.f127493b = i3;
        this.f127494c = str;
    }

    @Override // com.monetization.ads.exo.metadata.Metadata.Entry
    /* JADX INFO: renamed from: a */
    public /* synthetic */ k80 mo116247a() {
        return AbstractC17608b.m116258a(this);
    }

    @Override // com.monetization.ads.exo.metadata.Metadata.Entry
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo116248a(ur0.C22579a c22579a) {
        AbstractC17608b.m116259b(this, c22579a);
    }

    @Override // com.monetization.ads.exo.metadata.Metadata.Entry
    /* JADX INFO: renamed from: b */
    public /* synthetic */ byte[] mo116249b() {
        return AbstractC17608b.m116260c(this);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "Ait(controlCode=" + this.f127493b + ",url=" + this.f127494c + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f127494c);
        parcel.writeInt(this.f127493b);
    }
}
