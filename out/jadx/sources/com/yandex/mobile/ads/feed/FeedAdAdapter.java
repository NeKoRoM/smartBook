package com.yandex.mobile.ads.feed;

import com.monetization.ads.common.AdImpressionData;
import com.monetization.ads.core.utils.CallbackStackTraceMarker;
import com.yandex.mobile.ads.impl.InterfaceC21624fr;
import com.yandex.mobile.ads.impl.k50;
import com.yandex.mobile.ads.impl.s60;
import com.yandex.mobile.ads.impl.s62;
import com.yandex.mobile.ads.impl.td2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000f"}, m150671d2 = {"Lcom/yandex/mobile/ads/feed/FeedAdAdapter;", "Lcom/yandex/mobile/ads/impl/k50;", "Lcom/yandex/mobile/ads/feed/FeedAdEventListener;", "g", "Lcom/yandex/mobile/ads/feed/FeedAdEventListener;", "getEventListener", "()Lcom/yandex/mobile/ads/feed/FeedAdEventListener;", "setEventListener", "(Lcom/yandex/mobile/ads/feed/FeedAdEventListener;)V", "eventListener", "Lcom/yandex/mobile/ads/feed/FeedAd;", "feedAd", "<init>", "(Lcom/yandex/mobile/ads/feed/FeedAd;)V", "a", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public final class FeedAdAdapter extends k50 {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    private FeedAdEventListener eventListener;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final InterfaceC21624fr f149637h;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final s62 f149638i;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.feed.FeedAdAdapter$a */
    /* JADX INFO: loaded from: classes7.dex */
    @SourceDebugExtension
    private final class C21231a implements InterfaceC21624fr {

        /* JADX INFO: renamed from: com.yandex.mobile.ads.feed.FeedAdAdapter$a$a */
        /* JADX INFO: loaded from: classes12.dex */
        static final class a extends Lambda implements Function0<Unit> {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ FeedAdAdapter f149640b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(FeedAdAdapter feedAdAdapter) {
                super(0);
                this.f149640b = feedAdAdapter;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                FeedAdEventListener eventListener = this.f149640b.getEventListener();
                if (eventListener != null) {
                    eventListener.onAdClicked();
                }
                return Unit.f175455a;
            }
        }

        /* JADX INFO: renamed from: com.yandex.mobile.ads.feed.FeedAdAdapter$a$b */
        /* JADX INFO: loaded from: classes11.dex */
        static final class b extends Lambda implements Function0<Unit> {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ FeedAdAdapter f149641b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ td2 f149642c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(FeedAdAdapter feedAdAdapter, td2 td2Var) {
                super(0);
                this.f149641b = feedAdAdapter;
                this.f149642c = td2Var;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                FeedAdEventListener eventListener = this.f149641b.getEventListener();
                if (eventListener != null) {
                    eventListener.onImpression(this.f149642c);
                }
                return Unit.f175455a;
            }
        }

        public C21231a() {
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC21624fr
        /* JADX INFO: renamed from: a */
        public final void mo133658a(@Nullable AdImpressionData adImpressionData) {
            new CallbackStackTraceMarker(new b(FeedAdAdapter.this, adImpressionData != null ? new td2(adImpressionData) : null));
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC21624fr
        public final void closeNativeAd() {
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC21624fr
        public final void onAdClicked() {
            new CallbackStackTraceMarker(new a(FeedAdAdapter.this));
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC21624fr
        public final void onLeftApplication() {
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC21624fr
        public final void onReturnedToApplication() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FeedAdAdapter(@NotNull FeedAd feedAd) {
        Intrinsics.m151744j(feedAd, "feedAd");
        s60 s60VarM133659a = feedAd.m133659a();
        Intrinsics.m151743i(s60VarM133659a, "getFeedViewModel(...)");
        super(s60VarM133659a, null, 2, null);
        this.f149637h = new C21231a();
        this.f149638i = new s62();
    }

    @Override // com.yandex.mobile.ads.impl.k50
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    protected final InterfaceC21624fr getF149637h() {
        return this.f149637h;
    }

    @Override // com.yandex.mobile.ads.impl.k50
    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    protected final s62 getF149638i() {
        return this.f149638i;
    }

    @Nullable
    public final FeedAdEventListener getEventListener() {
        return this.eventListener;
    }

    public final void setEventListener(@Nullable FeedAdEventListener feedAdEventListener) {
        this.eventListener = feedAdEventListener;
    }
}
