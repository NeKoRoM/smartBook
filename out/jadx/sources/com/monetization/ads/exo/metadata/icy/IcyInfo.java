package com.monetization.ads.exo.metadata.icy;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.monetization.ads.exo.metadata.AbstractC17608b;
import com.monetization.ads.exo.metadata.Metadata;
import com.yandex.mobile.ads.impl.C21988le;
import com.yandex.mobile.ads.impl.k80;
import com.yandex.mobile.ads.impl.ur0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class IcyInfo implements Metadata.Entry {
    public static final Parcelable.Creator<IcyInfo> CREATOR = new C17614a();

    /* JADX INFO: renamed from: b */
    public final byte[] f127519b;

    /* JADX INFO: renamed from: c */
    @Nullable
    public final String f127520c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final String f127521d;

    /* JADX INFO: renamed from: com.monetization.ads.exo.metadata.icy.IcyInfo$a */
    final class C17614a implements Parcelable.Creator<IcyInfo> {
        C17614a() {
        }

        @Override // android.os.Parcelable.Creator
        public final IcyInfo createFromParcel(Parcel parcel) {
            return new IcyInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final IcyInfo[] newArray(int i3) {
            return new IcyInfo[i3];
        }
    }

    IcyInfo(Parcel parcel) {
        this.f127519b = (byte[]) C21988le.m138527a(parcel.createByteArray());
        this.f127520c = parcel.readString();
        this.f127521d = parcel.readString();
    }

    public IcyInfo(byte[] bArr, @Nullable String str, @Nullable String str2) {
        this.f127519b = bArr;
        this.f127520c = str;
        this.f127521d = str2;
    }

    @Override // com.monetization.ads.exo.metadata.Metadata.Entry
    /* JADX INFO: renamed from: a */
    public /* synthetic */ k80 mo116247a() {
        return AbstractC17608b.m116258a(this);
    }

    @Override // com.monetization.ads.exo.metadata.Metadata.Entry
    /* JADX INFO: renamed from: a */
    public final void mo116248a(ur0.C22579a c22579a) {
        String str = this.f127520c;
        if (str != null) {
            c22579a.m141752i(str);
        }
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

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || IcyInfo.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f127519b, ((IcyInfo) obj).f127519b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f127519b);
    }

    public final String toString() {
        return "ICY: title=\"" + this.f127520c + "\", url=\"" + this.f127521d + "\", rawMetadata.length=\"" + this.f127519b.length + "\"";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeByteArray(this.f127519b);
        parcel.writeString(this.f127520c);
        parcel.writeString(this.f127521d);
    }
}
