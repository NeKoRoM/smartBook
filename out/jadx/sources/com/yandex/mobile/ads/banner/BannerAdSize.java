package com.yandex.mobile.ads.banner;

import android.content.Context;
import com.yandex.mobile.ads.impl.C22141nq;
import com.yandex.mobile.ads.impl.af1;
import com.yandex.mobile.ads.impl.ms1;
import com.yandex.mobile.ads.impl.sv1;
import com.yandex.mobile.ads.impl.t70;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0011\b\u0000\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\u0006J\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0010R\u0011\u0010\u0015\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0010¨\u0006\u001b"}, m150671d2 = {"Lcom/yandex/mobile/ads/banner/BannerAdSize;", "Lcom/yandex/mobile/ads/impl/af1;", "Landroid/content/Context;", "context", "", "getHeightInPixels", "(Landroid/content/Context;)I", "getWidthInPixels", "getHeight", "getWidth", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "height", "width", "Lcom/yandex/mobile/ads/impl/ms1;", "sizeInfo", "<init>", "(Lcom/yandex/mobile/ads/impl/ms1;)V", "a", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public final class BannerAdSize extends af1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ms1 f149552b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.banner.BannerAdSize$a, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0007J \u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0007J\u0018\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\r"}, m150671d2 = {"Lcom/yandex/mobile/ads/banner/BannerAdSize$a;", "", "()V", "fixedSize", "Lcom/yandex/mobile/ads/banner/BannerAdSize;", "context", "Landroid/content/Context;", "width", "", "height", "inlineSize", "maxHeight", "stickySize", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final BannerAdSize fixedSize(@NotNull Context context, int width, int height) {
            Intrinsics.m151744j(context, "context");
            return new BannerAdSize(new t70(width, height, ms1.EnumC22089a.f155691c));
        }

        @JvmStatic
        @NotNull
        public final BannerAdSize inlineSize(@NotNull Context context, int width, int maxHeight) {
            Intrinsics.m151744j(context, "context");
            return new BannerAdSize(new t70(width, maxHeight, ms1.EnumC22089a.f155692d));
        }

        @JvmStatic
        @NotNull
        public final BannerAdSize stickySize(@NotNull Context context, int width) {
            Intrinsics.m151744j(context, "context");
            C22141nq coreBannerAdSize = sv1.m140883a(context, width);
            Intrinsics.m151744j(coreBannerAdSize, "coreBannerAdSize");
            return new BannerAdSize(coreBannerAdSize.m135467a());
        }
    }

    public BannerAdSize(@NotNull ms1 sizeInfo) {
        Intrinsics.m151744j(sizeInfo, "sizeInfo");
        this.f149552b = sizeInfo;
    }

    @JvmStatic
    @NotNull
    public static final BannerAdSize fixedSize(@NotNull Context context, int i3, int i4) {
        return INSTANCE.fixedSize(context, i3, i4);
    }

    @JvmStatic
    @NotNull
    public static final BannerAdSize inlineSize(@NotNull Context context, int i3, int i4) {
        return INSTANCE.inlineSize(context, i3, i4);
    }

    @JvmStatic
    @NotNull
    public static final BannerAdSize stickySize(@NotNull Context context, int i3) {
        return INSTANCE.stickySize(context, i3);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    protected final ms1 getF149552b() {
        return this.f149552b;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !Intrinsics.m151739e(BannerAdSize.class, other.getClass())) {
            return false;
        }
        return Intrinsics.m151739e(this.f149552b, ((BannerAdSize) other).f149552b);
    }

    public final int getHeight() {
        return this.f149552b.getHeight();
    }

    public final int getHeight(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        return this.f149552b.mo138964a(context);
    }

    public final int getHeightInPixels(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        return this.f149552b.mo138966b(context);
    }

    public final int getWidth() {
        return this.f149552b.getWidth();
    }

    public final int getWidth(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        return this.f149552b.mo138967c(context);
    }

    public final int getWidthInPixels(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        return this.f149552b.mo138968d(context);
    }

    public int hashCode() {
        return this.f149552b.hashCode();
    }

    @NotNull
    public String toString() {
        return this.f149552b.toString();
    }
}
