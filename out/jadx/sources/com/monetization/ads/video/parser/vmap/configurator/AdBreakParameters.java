package com.monetization.ads.video.parser.vmap.configurator;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Parcelize
@Metadata(m150670d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m150671d2 = {"Lcom/monetization/ads/video/parser/vmap/configurator/AdBreakParameters;", "Landroid/os/Parcelable;", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public final class AdBreakParameters implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<AdBreakParameters> CREATOR = new C17691a();

    /* JADX INFO: renamed from: b */
    @Nullable
    private final String f127831b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final String f127832c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final String f127833d;

    /* JADX INFO: renamed from: com.monetization.ads.video.parser.vmap.configurator.AdBreakParameters$a */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class C17691a implements Parcelable.Creator<AdBreakParameters> {
        @Override // android.os.Parcelable.Creator
        public final AdBreakParameters createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new AdBreakParameters(parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final AdBreakParameters[] newArray(int i3) {
            return new AdBreakParameters[i3];
        }
    }

    public AdBreakParameters(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.f127831b = str;
        this.f127832c = str2;
        this.f127833d = str3;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getF127832c() {
        return this.f127832c;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getF127831b() {
        return this.f127831b;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getF127833d() {
        return this.f127833d;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel out, int i3) {
        Intrinsics.m151744j(out, "out");
        out.writeString(this.f127831b);
        out.writeString(this.f127832c);
        out.writeString(this.f127833d);
    }
}
