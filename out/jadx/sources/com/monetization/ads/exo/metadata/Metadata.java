package com.monetization.ads.exo.metadata;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.yandex.mobile.ads.impl.k80;
import com.yandex.mobile.ads.impl.u12;
import com.yandex.mobile.ads.impl.ur0;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class Metadata implements Parcelable {
    public static final Parcelable.Creator<Metadata> CREATOR = new C17606a();

    /* JADX INFO: renamed from: b */
    private final Entry[] f127482b;

    /* JADX INFO: loaded from: classes7.dex */
    public interface Entry extends Parcelable {
        @Nullable
        /* JADX INFO: renamed from: a */
        k80 mo116247a();

        /* JADX INFO: renamed from: a */
        void mo116248a(ur0.C22579a c22579a);

        @Nullable
        /* JADX INFO: renamed from: b */
        byte[] mo116249b();
    }

    /* JADX INFO: renamed from: com.monetization.ads.exo.metadata.Metadata$a */
    /* JADX INFO: loaded from: classes14.dex */
    final class C17606a implements Parcelable.Creator<Metadata> {
        C17606a() {
        }

        @Override // android.os.Parcelable.Creator
        public final Metadata createFromParcel(Parcel parcel) {
            return new Metadata(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final Metadata[] newArray(int i3) {
            return new Metadata[i3];
        }
    }

    Metadata(Parcel parcel) {
        this.f127482b = new Entry[parcel.readInt()];
        int i3 = 0;
        while (true) {
            Entry[] entryArr = this.f127482b;
            if (i3 >= entryArr.length) {
                return;
            }
            entryArr[i3] = (Entry) parcel.readParcelable(Entry.class.getClassLoader());
            i3++;
        }
    }

    public Metadata(List<? extends Entry> list) {
        this.f127482b = (Entry[]) list.toArray(new Entry[0]);
    }

    public Metadata(Entry... entryArr) {
        this.f127482b = entryArr;
    }

    /* JADX INFO: renamed from: a */
    public final Entry m116243a(int i3) {
        return this.f127482b[i3];
    }

    /* JADX INFO: renamed from: a */
    public final Metadata m116244a(@Nullable Metadata metadata) {
        return metadata == null ? this : m116245a(metadata.f127482b);
    }

    /* JADX INFO: renamed from: a */
    public final Metadata m116245a(Entry... entryArr) {
        return entryArr.length == 0 ? this : new Metadata((Entry[]) u12.m141305a((Object[]) this.f127482b, (Object[]) entryArr));
    }

    /* JADX INFO: renamed from: c */
    public final int m116246c() {
        return this.f127482b.length;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Metadata.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f127482b, ((Metadata) obj).f127482b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f127482b);
    }

    public final String toString() {
        return "entries=" + Arrays.toString(this.f127482b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f127482b.length);
        for (Entry entry : this.f127482b) {
            parcel.writeParcelable(entry, 0);
        }
    }
}
