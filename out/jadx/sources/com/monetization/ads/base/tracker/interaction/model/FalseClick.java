package com.monetization.ads.base.tracker.interaction.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes11.dex */
@Parcelize
@Metadata(m150670d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m150671d2 = {"Lcom/monetization/ads/base/tracker/interaction/model/FalseClick;", "Landroid/os/Parcelable;", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public final /* data */ class FalseClick implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<FalseClick> CREATOR = new C17559a();

    /* JADX INFO: renamed from: b, reason: from toString */
    @NotNull
    private final String url;

    /* JADX INFO: renamed from: c, reason: from toString */
    private final long interval;

    /* JADX INFO: renamed from: com.monetization.ads.base.tracker.interaction.model.FalseClick$a */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class C17559a implements Parcelable.Creator<FalseClick> {
        @Override // android.os.Parcelable.Creator
        public final FalseClick createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new FalseClick(parcel.readString(), parcel.readLong());
        }

        @Override // android.os.Parcelable.Creator
        public final FalseClick[] newArray(int i3) {
            return new FalseClick[i3];
        }
    }

    public FalseClick(@NotNull String url, long j3) {
        Intrinsics.m151744j(url, "url");
        this.url = url;
        this.interval = j3;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getInterval() {
        return this.interval;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FalseClick)) {
            return false;
        }
        FalseClick falseClick = (FalseClick) obj;
        return Intrinsics.m151739e(this.url, falseClick.url) && this.interval == falseClick.interval;
    }

    public final int hashCode() {
        return AbstractC3742q.m42684a(this.interval) + (this.url.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "FalseClick(url=" + this.url + ", interval=" + this.interval + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel out, int i3) {
        Intrinsics.m151744j(out, "out");
        out.writeString(this.url);
        out.writeLong(this.interval);
    }
}
