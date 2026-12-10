package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.json.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: renamed from: com.applovin.impl.h2 */
/* JADX INFO: loaded from: classes6.dex */
public final class C4422h2 extends AbstractC5273xa {
    public static final Parcelable.Creator<C4422h2> CREATOR = new a();

    /* JADX INFO: renamed from: b */
    public final byte[] f54837b;

    /* JADX INFO: renamed from: com.applovin.impl.h2$a */
    /* JADX INFO: loaded from: classes13.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4422h2 createFromParcel(Parcel parcel) {
            return new C4422h2(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4422h2[] newArray(int i3) {
            return new C4422h2[i3];
        }
    }

    C4422h2(Parcel parcel) {
        super((String) AbstractC5288xp.m53932a((Object) parcel.readString()));
        this.f54837b = (byte[]) AbstractC5288xp.m53932a((Object) parcel.createByteArray());
    }

    public C4422h2(String str, byte[] bArr) {
        super(str);
        this.f54837b = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4422h2.class != obj.getClass()) {
            return false;
        }
        C4422h2 c4422h2 = (C4422h2) obj;
        return this.f60293a.equals(c4422h2.f60293a) && Arrays.equals(this.f54837b, c4422h2.f54837b);
    }

    public int hashCode() {
        return ((this.f60293a.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + Arrays.hashCode(this.f54837b);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f60293a);
        parcel.writeByteArray(this.f54837b);
    }
}
