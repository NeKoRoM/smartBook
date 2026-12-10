package com.monetization.ads.exo.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes7.dex */
public final class SpliceNullCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceNullCommand> CREATOR = new C17638a();

    /* JADX INFO: renamed from: com.monetization.ads.exo.metadata.scte35.SpliceNullCommand$a */
    /* JADX INFO: loaded from: classes8.dex */
    final class C17638a implements Parcelable.Creator<SpliceNullCommand> {
        C17638a() {
        }

        @Override // android.os.Parcelable.Creator
        public final SpliceNullCommand createFromParcel(Parcel parcel) {
            return new SpliceNullCommand();
        }

        @Override // android.os.Parcelable.Creator
        public final SpliceNullCommand[] newArray(int i3) {
            return new SpliceNullCommand[i3];
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
    }
}
