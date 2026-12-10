package com.kursx.smartbook.shared.dto;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.json.C13467f5;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
@Parcelize
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0007\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0004j\b\u0012\u0004\u0012\u00020\u0002`\u0006\u0012\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u0006\u0012\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0005¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u001b\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u001c\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0005¢\u0006\u0004\b\u001d\u0010\u001aJ\u001d\u0010!\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0002¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0002¢\u0006\u0004\b#\u0010$R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010$\"\u0004\b'\u0010(R*\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b*\u0010+R*\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0004j\b\u0012\u0004\u0012\u00020\u0002`\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010)\u001a\u0004\b,\u0010+R6\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010)\u001a\u0004\b-\u0010+\"\u0004\b.\u0010/R6\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010)\u001a\u0004\b0\u0010+\"\u0004\b1\u0010/R$\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b7\u00102\u001a\u0004\b8\u00104\"\u0004\b9\u00106¨\u0006:"}, m150671d2 = {"Lcom/kursx/smartbook/shared/dto/DictionaryOrderAndFiltersDto;", "Landroid/os/Parcelable;", "", C13467f5.f100133t, "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "disabledLanguages", "disabledPartsOfSpeech", "disabledBooks", "disabledChapters", "dateFrom", "filter", "<init>", "(ILjava/util/HashSet;Ljava/util/HashSet;Ljava/util/HashSet;Ljava/util/HashSet;Ljava/lang/String;Ljava/lang/String;)V", "", "c", "()V", "book", "", "isChecked", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;Z)V", "chapter", "e", CampaignEx.JSON_KEY_AD_Q, "(Ljava/lang/String;)Z", "l", "o", "r", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "I", "getOrder", "z", "(I)V", "Ljava/util/HashSet;", "i", "()Ljava/util/HashSet;", "j", "g", "setDisabledBooks", "(Ljava/util/HashSet;)V", "h", "setDisabledChapters", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "t", "(Ljava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, CampaignEx.JSON_KEY_AD_K, "y", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class DictionaryOrderAndFiltersDto implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DictionaryOrderAndFiltersDto> CREATOR = new Creator();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Expose
    @Nullable
    private String filter;

    @SerializedName("dateFrom")
    @Nullable
    private String dateFrom;

    @SerializedName("disabledBooks")
    @Nullable
    private HashSet<String> disabledBooks;

    @SerializedName("disabledChapters")
    @Nullable
    private HashSet<String> disabledChapters;

    @SerializedName("disabledLanguages")
    @NotNull
    private final HashSet<String> disabledLanguages;

    @SerializedName("disabledPartsOfSpeech")
    @NotNull
    private final HashSet<Integer> disabledPartsOfSpeech;

    @SerializedName(C13467f5.f100133t)
    private int order;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Creator implements Parcelable.Creator<DictionaryOrderAndFiltersDto> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DictionaryOrderAndFiltersDto createFromParcel(Parcel parcel) {
            HashSet hashSet;
            Intrinsics.m151744j(parcel, "parcel");
            int i3 = parcel.readInt();
            int i4 = parcel.readInt();
            HashSet hashSet2 = new HashSet(i4);
            for (int i5 = 0; i5 != i4; i5++) {
                hashSet2.add(parcel.readString());
            }
            int i6 = parcel.readInt();
            HashSet hashSet3 = new HashSet(i6);
            for (int i7 = 0; i7 != i6; i7++) {
                hashSet3.add(Integer.valueOf(parcel.readInt()));
            }
            HashSet hashSet4 = null;
            if (parcel.readInt() == 0) {
                hashSet = null;
            } else {
                int i8 = parcel.readInt();
                hashSet = new HashSet(i8);
                for (int i9 = 0; i9 != i8; i9++) {
                    hashSet.add(parcel.readString());
                }
            }
            if (parcel.readInt() != 0) {
                int i10 = parcel.readInt();
                hashSet4 = new HashSet(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    hashSet4.add(parcel.readString());
                }
            }
            return new DictionaryOrderAndFiltersDto(i3, hashSet2, hashSet3, hashSet, hashSet4, parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DictionaryOrderAndFiltersDto[] newArray(int i3) {
            return new DictionaryOrderAndFiltersDto[i3];
        }
    }

    public DictionaryOrderAndFiltersDto(int i3, HashSet disabledLanguages, HashSet disabledPartsOfSpeech, HashSet hashSet, HashSet hashSet2, String str, String str2) {
        Intrinsics.m151744j(disabledLanguages, "disabledLanguages");
        Intrinsics.m151744j(disabledPartsOfSpeech, "disabledPartsOfSpeech");
        this.order = i3;
        this.disabledLanguages = disabledLanguages;
        this.disabledPartsOfSpeech = disabledPartsOfSpeech;
        this.disabledBooks = hashSet;
        this.disabledChapters = hashSet2;
        this.dateFrom = str;
        this.filter = str2;
    }

    public /* synthetic */ DictionaryOrderAndFiltersDto(int i3, HashSet hashSet, HashSet hashSet2, HashSet hashSet3, HashSet hashSet4, String str, String str2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i3, hashSet, hashSet2, (i4 & 8) != 0 ? null : hashSet3, (i4 & 16) != 0 ? null : hashSet4, (i4 & 32) != 0 ? null : str, (i4 & 64) != 0 ? null : str2);
    }

    /* JADX INFO: renamed from: c */
    public final void m108625c() {
        this.order = 0;
        this.disabledLanguages.clear();
        this.disabledPartsOfSpeech.clear();
        HashSet<String> hashSet = this.disabledBooks;
        if (hashSet != null) {
            hashSet.clear();
        }
        HashSet<String> hashSet2 = this.disabledChapters;
        if (hashSet2 != null) {
            hashSet2.clear();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m108626d(String book, boolean isChecked) {
        Intrinsics.m151744j(book, "book");
        if (isChecked) {
            HashSet<String> hashSet = this.disabledBooks;
            if (hashSet != null) {
                hashSet.remove(book);
                return;
            }
            return;
        }
        if (this.disabledBooks == null) {
            this.disabledBooks = new HashSet<>();
        }
        HashSet<String> hashSet2 = this.disabledBooks;
        if (hashSet2 != null) {
            hashSet2.add(book);
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public final void m108627e(String chapter, boolean isChecked) {
        Intrinsics.m151744j(chapter, "chapter");
        if (isChecked) {
            HashSet<String> hashSet = this.disabledChapters;
            if (hashSet != null) {
                hashSet.remove(chapter);
                return;
            }
            return;
        }
        if (this.disabledChapters == null) {
            this.disabledChapters = new HashSet<>();
        }
        HashSet<String> hashSet2 = this.disabledChapters;
        if (hashSet2 != null) {
            hashSet2.add(chapter);
        }
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getDateFrom() {
        return this.dateFrom;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final HashSet getDisabledBooks() {
        return this.disabledBooks;
    }

    public final int getOrder() {
        return this.order;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final HashSet getDisabledChapters() {
        return this.disabledChapters;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final HashSet getDisabledLanguages() {
        return this.disabledLanguages;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final HashSet getDisabledPartsOfSpeech() {
        return this.disabledPartsOfSpeech;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getFilter() {
        return this.filter;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m108634l(String book) {
        Intrinsics.m151744j(book, "book");
        HashSet<String> hashSet = this.disabledBooks;
        if (hashSet != null) {
            return hashSet.contains(book);
        }
        return false;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m108635o(String book) {
        Intrinsics.m151744j(book, "book");
        return !m108634l(book);
    }

    /* JADX INFO: renamed from: q */
    public final boolean m108636q(String chapter) {
        Intrinsics.m151744j(chapter, "chapter");
        HashSet<String> hashSet = this.disabledChapters;
        if (hashSet != null) {
            return hashSet.contains(chapter);
        }
        return false;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m108637r(String chapter) {
        Intrinsics.m151744j(chapter, "chapter");
        return !m108636q(chapter);
    }

    /* JADX INFO: renamed from: t */
    public final void m108638t(String str) {
        this.dateFrom = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.m151744j(dest, "dest");
        dest.writeInt(this.order);
        HashSet<String> hashSet = this.disabledLanguages;
        dest.writeInt(hashSet.size());
        Iterator<String> it = hashSet.iterator();
        while (it.hasNext()) {
            dest.writeString(it.next());
        }
        HashSet<Integer> hashSet2 = this.disabledPartsOfSpeech;
        dest.writeInt(hashSet2.size());
        Iterator<Integer> it2 = hashSet2.iterator();
        while (it2.hasNext()) {
            dest.writeInt(it2.next().intValue());
        }
        HashSet<String> hashSet3 = this.disabledBooks;
        if (hashSet3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(hashSet3.size());
            Iterator<String> it3 = hashSet3.iterator();
            while (it3.hasNext()) {
                dest.writeString(it3.next());
            }
        }
        HashSet<String> hashSet4 = this.disabledChapters;
        if (hashSet4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(hashSet4.size());
            Iterator<String> it4 = hashSet4.iterator();
            while (it4.hasNext()) {
                dest.writeString(it4.next());
            }
        }
        dest.writeString(this.dateFrom);
        dest.writeString(this.filter);
    }

    /* JADX INFO: renamed from: y */
    public final void m108639y(String str) {
        this.filter = str;
    }

    /* JADX INFO: renamed from: z */
    public final void m108640z(int i3) {
        this.order = i3;
    }
}
