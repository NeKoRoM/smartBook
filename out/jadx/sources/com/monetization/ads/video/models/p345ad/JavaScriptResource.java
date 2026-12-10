package com.monetization.ads.video.models.p345ad;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.animation.AbstractC0536a;
import com.yandex.mobile.ads.impl.C22159o3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Parcelize
@Metadata(m150670d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m150671d2 = {"Lcom/monetization/ads/video/models/ad/JavaScriptResource;", "Landroid/os/Parcelable;", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public final /* data */ class JavaScriptResource implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<JavaScriptResource> CREATOR = new C17687a();

    /* JADX INFO: renamed from: b, reason: from toString */
    @NotNull
    private final String apiFramework;

    /* JADX INFO: renamed from: c, reason: from toString */
    @NotNull
    private final String url;

    /* JADX INFO: renamed from: d, reason: from toString */
    private final boolean browserOptional;

    /* JADX INFO: renamed from: com.monetization.ads.video.models.ad.JavaScriptResource$a */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class C17687a implements Parcelable.Creator<JavaScriptResource> {
        @Override // android.os.Parcelable.Creator
        public final JavaScriptResource createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new JavaScriptResource(parcel.readString(), parcel.readString(), parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        public final JavaScriptResource[] newArray(int i3) {
            return new JavaScriptResource[i3];
        }
    }

    public JavaScriptResource(@NotNull String apiFramework, @NotNull String url, boolean z2) {
        Intrinsics.m151744j(apiFramework, "apiFramework");
        Intrinsics.m151744j(url, "url");
        this.apiFramework = apiFramework;
        this.url = url;
        this.browserOptional = z2;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getApiFramework() {
        return this.apiFramework;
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
        if (!(obj instanceof JavaScriptResource)) {
            return false;
        }
        JavaScriptResource javaScriptResource = (JavaScriptResource) obj;
        return Intrinsics.m151739e(this.apiFramework, javaScriptResource.apiFramework) && Intrinsics.m151739e(this.url, javaScriptResource.url) && this.browserOptional == javaScriptResource.browserOptional;
    }

    public final int hashCode() {
        return AbstractC0536a.m3176a(this.browserOptional) + C22159o3.m139341a(this.url, this.apiFramework.hashCode() * 31, 31);
    }

    @NotNull
    public final String toString() {
        return "JavaScriptResource(apiFramework=" + this.apiFramework + ", url=" + this.url + ", browserOptional=" + this.browserOptional + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel out, int i3) {
        Intrinsics.m151744j(out, "out");
        out.writeString(this.apiFramework);
        out.writeString(this.url);
        out.writeInt(this.browserOptional ? 1 : 0);
    }
}
