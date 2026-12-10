package com.monetization.ads.exo.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.json.mediationsdk.logger.IronSourceError;
import com.monetization.ads.exo.metadata.AbstractC17608b;
import com.monetization.ads.exo.metadata.Metadata;
import com.yandex.mobile.ads.impl.k80;
import com.yandex.mobile.ads.impl.ur0;

/* JADX INFO: loaded from: classes10.dex */
public final class SmtaMetadataEntry implements Metadata.Entry {
    public static final Parcelable.Creator<SmtaMetadataEntry> CREATOR = new C17630a();

    /* JADX INFO: renamed from: b */
    public final float f127573b;

    /* JADX INFO: renamed from: c */
    public final int f127574c;

    /* JADX INFO: renamed from: com.monetization.ads.exo.metadata.mp4.SmtaMetadataEntry$a */
    /* JADX INFO: loaded from: classes7.dex */
    final class C17630a implements Parcelable.Creator<SmtaMetadataEntry> {
        C17630a() {
        }

        @Override // android.os.Parcelable.Creator
        public final SmtaMetadataEntry createFromParcel(Parcel parcel) {
            return new SmtaMetadataEntry(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final SmtaMetadataEntry[] newArray(int i3) {
            return new SmtaMetadataEntry[i3];
        }
    }

    public SmtaMetadataEntry(int i3, float f3) {
        this.f127573b = f3;
        this.f127574c = i3;
    }

    private SmtaMetadataEntry(Parcel parcel) {
        this.f127573b = parcel.readFloat();
        this.f127574c = parcel.readInt();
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
        if (obj == null || SmtaMetadataEntry.class != obj.getClass()) {
            return false;
        }
        SmtaMetadataEntry smtaMetadataEntry = (SmtaMetadataEntry) obj;
        return this.f127573b == smtaMetadataEntry.f127573b && this.f127574c == smtaMetadataEntry.f127574c;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.f127573b).hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.f127574c;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.f127573b + ", svcTemporalLayerCount=" + this.f127574c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeFloat(this.f127573b);
        parcel.writeInt(this.f127574c);
    }
}
