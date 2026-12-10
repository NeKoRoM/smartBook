package com.monetization.ads.exo.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.json.mediationsdk.logger.IronSourceError;
import com.monetization.ads.exo.metadata.AbstractC17608b;
import com.monetization.ads.exo.metadata.Metadata;
import com.yandex.mobile.ads.impl.C22159o3;
import com.yandex.mobile.ads.impl.k80;
import com.yandex.mobile.ads.impl.u12;
import com.yandex.mobile.ads.impl.ur0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes12.dex */
public final class MdtaMetadataEntry implements Metadata.Entry {
    public static final Parcelable.Creator<MdtaMetadataEntry> CREATOR = new C17626a();

    /* JADX INFO: renamed from: b */
    public final String f127560b;

    /* JADX INFO: renamed from: c */
    public final byte[] f127561c;

    /* JADX INFO: renamed from: d */
    public final int f127562d;

    /* JADX INFO: renamed from: e */
    public final int f127563e;

    /* JADX INFO: renamed from: com.monetization.ads.exo.metadata.mp4.MdtaMetadataEntry$a */
    /* JADX INFO: loaded from: classes7.dex */
    final class C17626a implements Parcelable.Creator<MdtaMetadataEntry> {
        C17626a() {
        }

        @Override // android.os.Parcelable.Creator
        public final MdtaMetadataEntry createFromParcel(Parcel parcel) {
            return new MdtaMetadataEntry(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final MdtaMetadataEntry[] newArray(int i3) {
            return new MdtaMetadataEntry[i3];
        }
    }

    public MdtaMetadataEntry(int i3, int i4, String str, byte[] bArr) {
        this.f127560b = str;
        this.f127561c = bArr;
        this.f127562d = i3;
        this.f127563e = i4;
    }

    private MdtaMetadataEntry(Parcel parcel) {
        this.f127560b = (String) u12.m141291a(parcel.readString());
        this.f127561c = (byte[]) u12.m141291a(parcel.createByteArray());
        this.f127562d = parcel.readInt();
        this.f127563e = parcel.readInt();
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

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MdtaMetadataEntry.class != obj.getClass()) {
            return false;
        }
        MdtaMetadataEntry mdtaMetadataEntry = (MdtaMetadataEntry) obj;
        return this.f127560b.equals(mdtaMetadataEntry.f127560b) && Arrays.equals(this.f127561c, mdtaMetadataEntry.f127561c) && this.f127562d == mdtaMetadataEntry.f127562d && this.f127563e == mdtaMetadataEntry.f127563e;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.f127561c) + C22159o3.m139341a(this.f127560b, IronSourceError.ERROR_NON_EXISTENT_INSTANCE, 31)) * 31) + this.f127562d) * 31) + this.f127563e;
    }

    public final String toString() {
        return "mdta: key=" + this.f127560b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f127560b);
        parcel.writeByteArray(this.f127561c);
        parcel.writeInt(this.f127562d);
        parcel.writeInt(this.f127563e);
    }
}
