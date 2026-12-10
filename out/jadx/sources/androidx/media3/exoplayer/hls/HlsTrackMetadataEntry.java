package androidx.media3.exoplayer.hls;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.media3.common.AbstractC2541x;
import androidx.media3.common.Format;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.UnstableApi;
import com.json.C14170v8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public final class HlsTrackMetadataEntry implements Metadata.Entry {
    public static final Parcelable.Creator<HlsTrackMetadataEntry> CREATOR = new Parcelable.Creator<HlsTrackMetadataEntry>() { // from class: androidx.media3.exoplayer.hls.HlsTrackMetadataEntry.1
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
    public final String f41885b;

    /* JADX INFO: renamed from: c */
    public final String f41886c;

    /* JADX INFO: renamed from: d */
    public final List f41887d;

    /* JADX INFO: loaded from: classes13.dex */
    public static final class VariantInfo implements Parcelable {
        public static final Parcelable.Creator<VariantInfo> CREATOR = new Parcelable.Creator<VariantInfo>() { // from class: androidx.media3.exoplayer.hls.HlsTrackMetadataEntry.VariantInfo.1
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
        public final int f41888b;

        /* JADX INFO: renamed from: c */
        public final int f41889c;

        /* JADX INFO: renamed from: d */
        public final String f41890d;

        /* JADX INFO: renamed from: f */
        public final String f41891f;

        /* JADX INFO: renamed from: g */
        public final String f41892g;

        /* JADX INFO: renamed from: h */
        public final String f41893h;

        public VariantInfo(int i3, int i4, String str, String str2, String str3, String str4) {
            this.f41888b = i3;
            this.f41889c = i4;
            this.f41890d = str;
            this.f41891f = str2;
            this.f41892g = str3;
            this.f41893h = str4;
        }

        VariantInfo(Parcel parcel) {
            this.f41888b = parcel.readInt();
            this.f41889c = parcel.readInt();
            this.f41890d = parcel.readString();
            this.f41891f = parcel.readString();
            this.f41892g = parcel.readString();
            this.f41893h = parcel.readString();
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
            return this.f41888b == variantInfo.f41888b && this.f41889c == variantInfo.f41889c && TextUtils.equals(this.f41890d, variantInfo.f41890d) && TextUtils.equals(this.f41891f, variantInfo.f41891f) && TextUtils.equals(this.f41892g, variantInfo.f41892g) && TextUtils.equals(this.f41893h, variantInfo.f41893h);
        }

        public int hashCode() {
            int i3 = ((this.f41888b * 31) + this.f41889c) * 31;
            String str = this.f41890d;
            int iHashCode = (i3 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f41891f;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f41892g;
            int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.f41893h;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeInt(this.f41888b);
            parcel.writeInt(this.f41889c);
            parcel.writeString(this.f41890d);
            parcel.writeString(this.f41891f);
            parcel.writeString(this.f41892g);
            parcel.writeString(this.f41893h);
        }
    }

    HlsTrackMetadataEntry(Parcel parcel) {
        this.f41885b = parcel.readString();
        this.f41886c = parcel.readString();
        int i3 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i3);
        for (int i4 = 0; i4 < i3; i4++) {
            arrayList.add((VariantInfo) parcel.readParcelable(VariantInfo.class.getClassLoader()));
        }
        this.f41887d = Collections.unmodifiableList(arrayList);
    }

    public HlsTrackMetadataEntry(String str, String str2, List list) {
        this.f41885b = str;
        this.f41886c = str2;
        this.f41887d = Collections.unmodifiableList(new ArrayList(list));
    }

    @Override // androidx.media3.common.Metadata.Entry
    /* JADX INFO: renamed from: K1 */
    public /* synthetic */ void mo32110K1(MediaMetadata.Builder builder) {
        AbstractC2541x.m33062c(this, builder);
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
        return TextUtils.equals(this.f41885b, hlsTrackMetadataEntry.f41885b) && TextUtils.equals(this.f41886c, hlsTrackMetadataEntry.f41886c) && this.f41887d.equals(hlsTrackMetadataEntry.f41887d);
    }

    public int hashCode() {
        String str = this.f41885b;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f41886c;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.f41887d.hashCode();
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("HlsTrackMetadataEntry");
        if (this.f41885b != null) {
            str = " [" + this.f41885b + ", " + this.f41886c + C14170v8.i.f104248e;
        } else {
            str = "";
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // androidx.media3.common.Metadata.Entry
    /* JADX INFO: renamed from: u */
    public /* synthetic */ byte[] mo32111u() {
        return AbstractC2541x.m33060a(this);
    }

    @Override // androidx.media3.common.Metadata.Entry
    /* JADX INFO: renamed from: v */
    public /* synthetic */ Format mo32112v() {
        return AbstractC2541x.m33061b(this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f41885b);
        parcel.writeString(this.f41886c);
        int size = this.f41887d.size();
        parcel.writeInt(size);
        for (int i4 = 0; i4 < size; i4++) {
            parcel.writeParcelable((Parcelable) this.f41887d.get(i4), 0);
        }
    }
}
