package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.applovin.impl.vk */
/* JADX INFO: loaded from: classes4.dex */
public final class C5209vk extends AbstractC5098sk {
    public static final Parcelable.Creator<C5209vk> CREATOR = new a();

    /* JADX INFO: renamed from: com.applovin.impl.vk$a */
    /* JADX INFO: loaded from: classes11.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5209vk createFromParcel(Parcel parcel) {
            return new C5209vk();
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5209vk[] newArray(int i3) {
            return new C5209vk[i3];
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
    }
}
