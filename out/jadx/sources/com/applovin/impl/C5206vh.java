package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.PrivFrame;
import java.util.Arrays;

/* JADX INFO: renamed from: com.applovin.impl.vh */
/* JADX INFO: loaded from: classes13.dex */
public final class C5206vh extends AbstractC5273xa {
    public static final Parcelable.Creator<C5206vh> CREATOR = new a();

    /* JADX INFO: renamed from: b */
    public final String f59842b;

    /* JADX INFO: renamed from: c */
    public final byte[] f59843c;

    /* JADX INFO: renamed from: com.applovin.impl.vh$a */
    /* JADX INFO: loaded from: classes8.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5206vh createFromParcel(Parcel parcel) {
            return new C5206vh(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5206vh[] newArray(int i3) {
            return new C5206vh[i3];
        }
    }

    C5206vh(Parcel parcel) {
        super(PrivFrame.f124985ID);
        this.f59842b = (String) AbstractC5288xp.m53932a((Object) parcel.readString());
        this.f59843c = (byte[]) AbstractC5288xp.m53932a((Object) parcel.createByteArray());
    }

    public C5206vh(String str, byte[] bArr) {
        super(PrivFrame.f124985ID);
        this.f59842b = str;
        this.f59843c = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C5206vh.class != obj.getClass()) {
            return false;
        }
        C5206vh c5206vh = (C5206vh) obj;
        return AbstractC5288xp.m53949a((Object) this.f59842b, (Object) c5206vh.f59842b) && Arrays.equals(this.f59843c, c5206vh.f59843c);
    }

    public int hashCode() {
        String str = this.f59842b;
        return (((str != null ? str.hashCode() : 0) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + Arrays.hashCode(this.f59843c);
    }

    @Override // com.applovin.impl.AbstractC5273xa
    public String toString() {
        return this.f60293a + ": owner=" + this.f59842b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f59842b);
        parcel.writeByteArray(this.f59843c);
    }
}
