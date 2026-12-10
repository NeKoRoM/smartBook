package com.yandex.metrica.impl.p356ob;

import android.annotation.TargetApi;
import android.telephony.SubscriptionInfo;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.metrica.DoNotInline;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xk */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150669bv = {1, 0, 3}, m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\n"}, m150671d2 = {"Lcom/yandex/metrica/impl/ob/xk;", "", "Landroid/telephony/SubscriptionInfo;", "subscriptionInfo", "", "a", "(Landroid/telephony/SubscriptionInfo;)Ljava/lang/Integer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "<init>", "()V", "mobmetricalib_publicBinaryProdRelease"}, m150672k = 1, m150673mv = {1, 1, 15})
@TargetApi(29)
@DoNotInline
public final class C21137xk {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C21137xk f149215a = new C21137xk();

    private C21137xk() {
    }

    @JvmStatic
    @Nullable
    /* JADX INFO: renamed from: a */
    public static final Integer m133391a(@NotNull SubscriptionInfo subscriptionInfo) {
        return C20711i.m132256b(subscriptionInfo.getMccString());
    }

    @JvmStatic
    @Nullable
    /* JADX INFO: renamed from: b */
    public static final Integer m133392b(@NotNull SubscriptionInfo subscriptionInfo) {
        return C20711i.m132256b(subscriptionInfo.getMncString());
    }
}
