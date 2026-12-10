package com.kursx.smartbook.parallator;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Parcelize
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010R'\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lcom/kursx/smartbook/parallator/ParallatorModel;", "Landroid/os/Parcelable;", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/parallator/ChapterItem;", "Lkotlin/collections/ArrayList;", "items", "<init>", "(Ljava/util/ArrayList;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/ArrayList;", "c", "()Ljava/util/ArrayList;", "parallator_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ParallatorModel implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ParallatorModel> CREATOR = new Creator();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ArrayList items;

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Creator implements Parcelable.Creator<ParallatorModel> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ParallatorModel createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            int i3 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList.add(ChapterItem.CREATOR.createFromParcel(parcel));
            }
            return new ParallatorModel(arrayList);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ParallatorModel[] newArray(int i3) {
            return new ParallatorModel[i3];
        }
    }

    public ParallatorModel(ArrayList items) {
        Intrinsics.m151744j(items, "items");
        this.items = items;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final ArrayList getItems() {
        return this.items;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.m151744j(dest, "dest");
        ArrayList arrayList = this.items;
        dest.writeInt(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((ChapterItem) it.next()).writeToParcel(dest, flags);
        }
    }
}
