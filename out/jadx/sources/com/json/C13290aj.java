package com.json;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.mediationsdk.logger.IronLog;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.aj */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ&\u0010\u0007\u001a\u00020\u00052\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007J'\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\b\u0010\u0002\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\n¨\u0006\r"}, m150671d2 = {"Lcom/ironsource/aj;", "", "reference", "", "errorMessage", "", "shouldThrowException", "a", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "defaultValue", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13290aj {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C13290aj f99292a = new C13290aj();

    private C13290aj() {
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final <T> T m93545a(@Nullable T reference, T defaultValue) {
        return reference == null ? defaultValue : reference;
    }

    @JvmStatic
    @JvmOverloads
    /* JADX INFO: renamed from: a */
    public static final boolean m93546a(@Nullable Object obj) {
        return m93549a(obj, null, false, 6, null);
    }

    @JvmStatic
    @JvmOverloads
    /* JADX INFO: renamed from: a */
    public static final boolean m93547a(@Nullable Object obj, @NotNull String errorMessage) {
        Intrinsics.m151744j(errorMessage, "errorMessage");
        return m93549a(obj, errorMessage, false, 4, null);
    }

    @JvmStatic
    @JvmOverloads
    /* JADX INFO: renamed from: a */
    public static final boolean m93548a(@Nullable Object reference, @NotNull String errorMessage, boolean shouldThrowException) {
        Intrinsics.m151744j(errorMessage, "errorMessage");
        if (reference != null) {
            return true;
        }
        if (shouldThrowException) {
            throw new NullPointerException(errorMessage);
        }
        if (shouldThrowException) {
            throw new NoWhenBranchMatchedException();
        }
        IronLog.API.error(errorMessage);
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m93549a(Object obj, String str, boolean z2, int i3, Object obj2) {
        if ((i3 & 2) != 0) {
            str = "reference is null";
        }
        if ((i3 & 4) != 0) {
            z2 = false;
        }
        return m93548a(obj, str, z2);
    }
}
