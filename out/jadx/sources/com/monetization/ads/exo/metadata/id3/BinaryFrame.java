package com.monetization.ads.exo.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.json.mediationsdk.logger.IronSourceError;
import com.yandex.mobile.ads.impl.C22159o3;
import com.yandex.mobile.ads.impl.u12;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class BinaryFrame extends Id3Frame {
    public static final Parcelable.Creator<BinaryFrame> CREATOR = new C17616a();

    /* JADX INFO: renamed from: c */
    public final byte[] f127526c;

    /* JADX INFO: renamed from: com.monetization.ads.exo.metadata.id3.BinaryFrame$a */
    final class C17616a implements Parcelable.Creator<BinaryFrame> {
        C17616a() {
        }

        @Override // android.os.Parcelable.Creator
        public final BinaryFrame createFromParcel(Parcel parcel) {
            return new BinaryFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final BinaryFrame[] newArray(int i3) {
            return new BinaryFrame[i3];
        }
    }

    BinaryFrame(Parcel parcel) {
        super((String) u12.m141291a(parcel.readString()));
        this.f127526c = (byte[]) u12.m141291a(parcel.createByteArray());
    }

    public BinaryFrame(String str, byte[] bArr) {
        super(str);
        this.f127526c = bArr;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || BinaryFrame.class != obj.getClass()) {
            return false;
        }
        BinaryFrame binaryFrame = (BinaryFrame) obj;
        return this.f127545b.equals(binaryFrame.f127545b) && Arrays.equals(this.f127526c, binaryFrame.f127526c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f127526c) + C22159o3.m139341a(this.f127545b, IronSourceError.ERROR_NON_EXISTENT_INSTANCE, 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f127545b);
        parcel.writeByteArray(this.f127526c);
    }
}
