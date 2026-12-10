package com.yandex.mobile.ads.feed;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\u0016B\u001b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0017"}, m150671d2 = {"Lcom/yandex/mobile/ads/feed/FeedAdAppearance;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Ljava/lang/Integer;", "getCardWidth", "()Ljava/lang/Integer;", "cardWidth", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Double;", "getCardCornerRadius", "()Ljava/lang/Double;", "cardCornerRadius", "<init>", "(Ljava/lang/Integer;Ljava/lang/Double;)V", "Builder", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public final class FeedAdAppearance {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private final Integer cardWidth;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private final Double cardCornerRadius;

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\r"}, m150671d2 = {"Lcom/yandex/mobile/ads/feed/FeedAdAppearance$Builder;", "", "Lcom/yandex/mobile/ads/feed/FeedAdAppearance;", "build", "()Lcom/yandex/mobile/ads/feed/FeedAdAppearance;", "", "radius", "setCardCornerRadius", "(Ljava/lang/Double;)Lcom/yandex/mobile/ads/feed/FeedAdAppearance$Builder;", "", "cardWidth", "<init>", "(I)V", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private final int f149645a;

        /* JADX INFO: renamed from: b */
        @Nullable
        private Double f149646b;

        public Builder(int i3) {
            this.f149645a = i3;
        }

        @NotNull
        public final FeedAdAppearance build() {
            return new FeedAdAppearance(Integer.valueOf(this.f149645a), this.f149646b);
        }

        @NotNull
        public final Builder setCardCornerRadius(@Nullable Double radius) {
            this.f149646b = radius;
            return this;
        }
    }

    public FeedAdAppearance(@Nullable Integer num, @Nullable Double d3) {
        this.cardWidth = num;
        this.cardCornerRadius = d3;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !Intrinsics.m151739e(FeedAdAppearance.class, other.getClass())) {
            return false;
        }
        FeedAdAppearance feedAdAppearance = (FeedAdAppearance) other;
        if (Intrinsics.m151739e(this.cardWidth, feedAdAppearance.cardWidth)) {
            return Intrinsics.m151736b(this.cardCornerRadius, feedAdAppearance.cardCornerRadius);
        }
        return false;
    }

    @Nullable
    public final Double getCardCornerRadius() {
        return this.cardCornerRadius;
    }

    @Nullable
    public final Integer getCardWidth() {
        return this.cardWidth;
    }

    public int hashCode() {
        Integer num = this.cardWidth;
        int iHashCode = (num != null ? num.hashCode() : 0) * 31;
        Double d3 = this.cardCornerRadius;
        return iHashCode + (d3 != null ? d3.hashCode() : 0);
    }
}
