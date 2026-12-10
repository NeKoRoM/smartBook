package com.monetization.ads.exo.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.json.mediationsdk.logger.IronSourceError;
import com.yandex.mobile.ads.impl.C22159o3;
import com.yandex.mobile.ads.impl.u12;

/* JADX INFO: loaded from: classes3.dex */
public final class UrlLinkFrame extends Id3Frame {
    public static final Parcelable.Creator<UrlLinkFrame> CREATOR = new C17625a();

    /* JADX INFO: renamed from: c */
    @Nullable
    public final String f127558c;

    /* JADX INFO: renamed from: d */
    public final String f127559d;

    /* JADX INFO: renamed from: com.monetization.ads.exo.metadata.id3.UrlLinkFrame$a */
    final class C17625a implements Parcelable.Creator<UrlLinkFrame> {
        C17625a() {
        }

        @Override // android.os.Parcelable.Creator
        public final UrlLinkFrame createFromParcel(Parcel parcel) {
            return new UrlLinkFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final UrlLinkFrame[] newArray(int i3) {
            return new UrlLinkFrame[i3];
        }
    }

    UrlLinkFrame(Parcel parcel) {
        super((String) u12.m141291a(parcel.readString()));
        this.f127558c = parcel.readString();
        this.f127559d = (String) u12.m141291a(parcel.readString());
    }

    public UrlLinkFrame(String str, @Nullable String str2, String str3) {
        super(str);
        this.f127558c = str2;
        this.f127559d = str3;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || UrlLinkFrame.class != obj.getClass()) {
            return false;
        }
        UrlLinkFrame urlLinkFrame = (UrlLinkFrame) obj;
        return this.f127545b.equals(urlLinkFrame.f127545b) && u12.m141302a(this.f127558c, urlLinkFrame.f127558c) && u12.m141302a(this.f127559d, urlLinkFrame.f127559d);
    }

    public final int hashCode() {
        int iM139341a = C22159o3.m139341a(this.f127545b, IronSourceError.ERROR_NON_EXISTENT_INSTANCE, 31);
        String str = this.f127558c;
        int iHashCode = (iM139341a + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f127559d;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.monetization.ads.exo.metadata.id3.Id3Frame
    public final String toString() {
        return this.f127545b + ": url=" + this.f127559d;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f127545b);
        parcel.writeString(this.f127558c);
        parcel.writeString(this.f127559d);
    }
}
