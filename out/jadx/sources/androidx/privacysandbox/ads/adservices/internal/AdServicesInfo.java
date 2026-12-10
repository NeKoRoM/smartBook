package androidx.privacysandbox.ads.adservices.internal;

import android.os.Build;
import android.os.ext.SdkExtensions;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m150671d2 = {"Landroidx/privacysandbox/ads/adservices/internal/AdServicesInfo;", "", "<init>", "()V", "", "a", "()I", "Extensions30Impl", "ads-adservices_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class AdServicesInfo {

    /* JADX INFO: renamed from: a */
    public static final AdServicesInfo f46252a = new AdServicesInfo();

    /* JADX INFO: loaded from: classes8.dex */
    @RequiresApi
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Landroidx/privacysandbox/ads/adservices/internal/AdServicesInfo$Extensions30Impl;", "", "<init>", "()V", "", "a", "()I", "ads-adservices_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private static final class Extensions30Impl {

        /* JADX INFO: renamed from: a */
        public static final Extensions30Impl f46253a = new Extensions30Impl();

        private Extensions30Impl() {
        }

        @DoNotInline
        /* JADX INFO: renamed from: a */
        public final int m39303a() {
            return SdkExtensions.getExtensionVersion(1000000);
        }
    }

    private AdServicesInfo() {
    }

    /* JADX INFO: renamed from: a */
    public final int m39302a() {
        if (Build.VERSION.SDK_INT >= 30) {
            return Extensions30Impl.f46253a.m39303a();
        }
        return 0;
    }
}
