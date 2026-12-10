package com.yandex.mobile.ads.feed;

import android.content.Context;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.mobile.ads.impl.C21301az;
import com.yandex.mobile.ads.impl.C21645g3;
import com.yandex.mobile.ads.impl.C22422s6;
import com.yandex.mobile.ads.impl.EnumC21747hq;
import com.yandex.mobile.ads.impl.b60;
import com.yandex.mobile.ads.impl.c60;
import com.yandex.mobile.ads.impl.d60;
import com.yandex.mobile.ads.impl.g60;
import com.yandex.mobile.ads.impl.h50;
import com.yandex.mobile.ads.impl.i50;
import com.yandex.mobile.ads.impl.i60;
import com.yandex.mobile.ads.impl.j50;
import com.yandex.mobile.ads.impl.jv0;
import com.yandex.mobile.ads.impl.p50;
import com.yandex.mobile.ads.impl.q50;
import com.yandex.mobile.ads.impl.s60;
import com.yandex.mobile.ads.impl.y50;
import com.yandex.mobile.ads.impl.ze2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001\u000eJ\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004R.\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u000f"}, m150671d2 = {"Lcom/yandex/mobile/ads/feed/FeedAd;", "Lcom/yandex/mobile/ads/feed/a;", "", "preloadAd", "()V", "Lcom/yandex/mobile/ads/feed/FeedAdLoadListener;", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/mobile/ads/feed/FeedAdLoadListener;", "getLoadListener", "()Lcom/yandex/mobile/ads/feed/FeedAdLoadListener;", "setLoadListener", "(Lcom/yandex/mobile/ads/feed/FeedAdLoadListener;)V", "loadListener", "Builder", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public final class FeedAd extends AbstractC21232a {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final s60 f149630a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private FeedAdLoadListener loadListener;

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\r"}, m150671d2 = {"Lcom/yandex/mobile/ads/feed/FeedAd$Builder;", "", "Lcom/yandex/mobile/ads/feed/FeedAd;", "build", "()Lcom/yandex/mobile/ads/feed/FeedAd;", "Landroid/content/Context;", "context", "Lcom/yandex/mobile/ads/feed/FeedAdRequestConfiguration;", "requestConfiguration", "Lcom/yandex/mobile/ads/feed/FeedAdAppearance;", "appearance", "<init>", "(Landroid/content/Context;Lcom/yandex/mobile/ads/feed/FeedAdRequestConfiguration;Lcom/yandex/mobile/ads/feed/FeedAdAppearance;)V", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final Context f149632a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final FeedAdRequestConfiguration f149633b;

        /* JADX INFO: renamed from: c */
        @NotNull
        private final FeedAdAppearance f149634c;

        /* JADX INFO: renamed from: d */
        @NotNull
        private final i50 f149635d;

        public Builder(@NotNull Context context, @NotNull FeedAdRequestConfiguration requestConfiguration, @NotNull FeedAdAppearance appearance) {
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(requestConfiguration, "requestConfiguration");
            Intrinsics.m151744j(appearance, "appearance");
            this.f149632a = context;
            this.f149633b = requestConfiguration;
            this.f149634c = appearance;
            this.f149635d = new i50();
        }

        @NotNull
        public final FeedAd build() {
            C22422s6 c22422s6M137230a = this.f149635d.m137230a(this.f149633b, this.f149634c);
            ze2 ze2Var = new ze2(this.f149632a);
            Context applicationContext = this.f149632a.getApplicationContext();
            Intrinsics.m151741g(applicationContext);
            p50 p50Var = new p50(applicationContext, ze2Var.mo138625b());
            q50 q50Var = new q50(p50Var, ze2Var.mo138625b(), new C21301az());
            C21645g3 c21645g3 = new C21645g3(EnumC21747hq.f153298k, ze2Var);
            MutableSharedFlow mutableSharedFlowM159283b = SharedFlowKt.m159283b(1, 0, null, 6, null);
            b60 b60Var = new b60(applicationContext, ze2Var, c21645g3);
            c60 c60Var = new c60(b60Var, new j50());
            g60 g60Var = new g60(q50Var);
            jv0 jv0Var = new jv0();
            d60 d60Var = new d60(jv0Var);
            i60 i60Var = new i60(c22422s6M137230a, c60Var, g60Var, d60Var);
            return new FeedAd(new s60(applicationContext, ze2Var, c22422s6M137230a, p50Var, q50Var, c21645g3, mutableSharedFlowM159283b, b60Var, c60Var, g60Var, jv0Var, d60Var, i60Var, new y50(mutableSharedFlowM159283b, i60Var), CoroutineScopeKt.m158407a(Dispatchers.m158455c().plus(SupervisorKt.m158647b(null, 1, null)))), null);
        }
    }

    private FeedAd(s60 s60Var) {
        this.f149630a = s60Var;
    }

    public /* synthetic */ FeedAd(s60 s60Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(s60Var);
    }

    @Override // com.yandex.mobile.ads.feed.AbstractC21232a
    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    protected final s60 getF149630a() {
        return this.f149630a;
    }

    @Nullable
    public final FeedAdLoadListener getLoadListener() {
        return this.loadListener;
    }

    public final void preloadAd() {
    }

    public final void setLoadListener(@Nullable FeedAdLoadListener feedAdLoadListener) {
        this.f149630a.m140650a(new h50(feedAdLoadListener));
        this.loadListener = feedAdLoadListener;
    }
}
