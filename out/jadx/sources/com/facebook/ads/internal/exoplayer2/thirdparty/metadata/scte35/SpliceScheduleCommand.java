package com.facebook.ads.internal.exoplayer2.thirdparty.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.core.C7911Dx;
import com.facebook.ads.redexgen.core.C7913Dz;
import com.facebook.ads.redexgen.core.C8145I4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class SpliceScheduleCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceScheduleCommand> CREATOR = new C7911Dx();
    public final List<C7913Dz> A00;

    public SpliceScheduleCommand(Parcel parcel) {
        int i3 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i3);
        for (int i4 = 0; i4 < i3; i4++) {
            arrayList.add(C7913Dz.A00(parcel));
        }
        this.A00 = Collections.unmodifiableList(arrayList);
    }

    public /* synthetic */ SpliceScheduleCommand(Parcel parcel, C7911Dx c7911Dx) {
        this(parcel);
    }

    public SpliceScheduleCommand(List<C7913Dz> list) {
        this.A00 = Collections.unmodifiableList(list);
    }

    public static SpliceScheduleCommand A00(C8145I4 c8145i4) {
        int iA0E = c8145i4.A0E();
        ArrayList arrayList = new ArrayList(iA0E);
        for (int i3 = 0; i3 < iA0E; i3++) {
            arrayList.add(C7913Dz.A02(c8145i4));
        }
        return new SpliceScheduleCommand(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int size = this.A00.size();
        parcel.writeInt(size);
        for (int i4 = 0; i4 < size; i4++) {
            this.A00.get(i4).A04(parcel);
        }
    }
}
