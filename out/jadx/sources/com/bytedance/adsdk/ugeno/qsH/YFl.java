package com.bytedance.adsdk.ugeno.qsH;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class YFl implements Parcelable {

    /* JADX INFO: renamed from: Sg */
    private final Parcelable f63680Sg;
    public static final YFl YFl = new YFl() { // from class: com.bytedance.adsdk.ugeno.qsH.YFl.1
    };
    public static final Parcelable.Creator<YFl> CREATOR = new Parcelable.ClassLoaderCreator<YFl>() { // from class: com.bytedance.adsdk.ugeno.qsH.YFl.2
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
        public YFl createFromParcel(Parcel parcel) {
            return createFromParcel(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
        public YFl createFromParcel(Parcel parcel, ClassLoader classLoader) {
            if (parcel.readParcelable(classLoader) == null) {
                return YFl.YFl;
            }
            throw new IllegalStateException("superState must be null");
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
        public YFl[] newArray(int i3) {
            return new YFl[i3];
        }
    };

    private YFl() {
        this.f63680Sg = null;
    }

    protected YFl(Parcel parcel, ClassLoader classLoader) {
        Parcelable parcelable = parcel.readParcelable(classLoader);
        this.f63680Sg = parcelable == null ? YFl : parcelable;
    }

    protected YFl(Parcelable parcelable) {
        if (parcelable == null) {
            throw new IllegalArgumentException("superState must not be null");
        }
        this.f63680Sg = parcelable == YFl ? null : parcelable;
    }

    public final Parcelable YFl() {
        return this.f63680Sg;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeParcelable(this.f63680Sg, i3);
    }
}
