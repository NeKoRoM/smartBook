package com.google.android.exoplayer2.source.hls;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.metadata.AbstractC9953a;
import com.google.android.exoplayer2.metadata.Metadata;
import com.json.C14170v8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public final class HlsTrackMetadataEntry implements Metadata.Entry {
    public static final Parcelable.Creator<HlsTrackMetadataEntry> CREATOR = new Parcelable.Creator<HlsTrackMetadataEntry>() { // from class: com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public HlsTrackMetadataEntry createFromParcel(Parcel parcel) {
            return new HlsTrackMetadataEntry(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public HlsTrackMetadataEntry[] newArray(int i3) {
            return new HlsTrackMetadataEntry[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    public final String f77983b;

    /* JADX INFO: renamed from: c */
    public final String f77984c;

    /* JADX INFO: renamed from: d */
    public final List f77985d;

    /* JADX INFO: loaded from: classes3.dex */
    public static final class VariantInfo implements Parcelable {
        public static final Parcelable.Creator<VariantInfo> CREATOR = new Parcelable.Creator<VariantInfo>() { // from class: com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry.VariantInfo.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public VariantInfo createFromParcel(Parcel parcel) {
                return new VariantInfo(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public VariantInfo[] newArray(int i3) {
                return new VariantInfo[i3];
            }
        };

        /* JADX INFO: renamed from: b */
        public final int f77986b;

        /* JADX INFO: renamed from: c */
        public final int f77987c;

        /* JADX INFO: renamed from: d */
        public final String f77988d;

        /* JADX INFO: renamed from: f */
        public final String f77989f;

        /* JADX INFO: renamed from: g */
        public final String f77990g;

        /* JADX INFO: renamed from: h */
        public final String f77991h;

        public VariantInfo(int i3, int i4, String str, String str2, String str3, String str4) {
            this.f77986b = i3;
            this.f77987c = i4;
            this.f77988d = str;
            this.f77989f = str2;
            this.f77990g = str3;
            this.f77991h = str4;
        }

        VariantInfo(Parcel parcel) {
            this.f77986b = parcel.readInt();
            this.f77987c = parcel.readInt();
            this.f77988d = parcel.readString();
            this.f77989f = parcel.readString();
            this.f77990g = parcel.readString();
            this.f77991h = parcel.readString();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || VariantInfo.class != obj.getClass()) {
                return false;
            }
            VariantInfo variantInfo = (VariantInfo) obj;
            return this.f77986b == variantInfo.f77986b && this.f77987c == variantInfo.f77987c && TextUtils.equals(this.f77988d, variantInfo.f77988d) && TextUtils.equals(this.f77989f, variantInfo.f77989f) && TextUtils.equals(this.f77990g, variantInfo.f77990g) && TextUtils.equals(this.f77991h, variantInfo.f77991h);
        }

        public int hashCode() {
            int i3 = ((this.f77986b * 31) + this.f77987c) * 31;
            String str = this.f77988d;
            int iHashCode = (i3 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f77989f;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f77990g;
            int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.f77991h;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeInt(this.f77986b);
            parcel.writeInt(this.f77987c);
            parcel.writeString(this.f77988d);
            parcel.writeString(this.f77989f);
            parcel.writeString(this.f77990g);
            parcel.writeString(this.f77991h);
        }
    }

    HlsTrackMetadataEntry(Parcel parcel) {
        this.f77983b = parcel.readString();
        this.f77984c = parcel.readString();
        int i3 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i3);
        for (int i4 = 0; i4 < i3; i4++) {
            arrayList.add((VariantInfo) parcel.readParcelable(VariantInfo.class.getClassLoader()));
        }
        this.f77985d = Collections.unmodifiableList(arrayList);
    }

    public HlsTrackMetadataEntry(String str, String str2, List list) {
        this.f77983b = str;
        this.f77984c = str2;
        this.f77985d = Collections.unmodifiableList(new ArrayList(list));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || HlsTrackMetadataEntry.class != obj.getClass()) {
            return false;
        }
        HlsTrackMetadataEntry hlsTrackMetadataEntry = (HlsTrackMetadataEntry) obj;
        return TextUtils.equals(this.f77983b, hlsTrackMetadataEntry.f77983b) && TextUtils.equals(this.f77984c, hlsTrackMetadataEntry.f77984c) && this.f77985d.equals(hlsTrackMetadataEntry.f77985d);
    }

    public int hashCode() {
        String str = this.f77983b;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f77984c;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.f77985d.hashCode();
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    /* JADX INFO: renamed from: p */
    public /* synthetic */ void mo69028p(MediaMetadata.Builder builder) {
        AbstractC9953a.m70287c(this, builder);
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("HlsTrackMetadataEntry");
        if (this.f77983b != null) {
            str = " [" + this.f77983b + ", " + this.f77984c + C14170v8.i.f104248e;
        } else {
            str = "";
        }
        sb.append(str);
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
        parcel.writeString(this.f77983b);
        parcel.writeString(this.f77984c);
        int size = this.f77985d.size();
        parcel.writeInt(size);
        for (int i4 = 0; i4 < size; i4++) {
            parcel.writeParcelable((Parcelable) this.f77985d.get(i4), 0);
        }
    }
}
