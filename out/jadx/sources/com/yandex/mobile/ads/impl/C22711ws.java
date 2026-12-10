package com.yandex.mobile.ads.impl;

import android.os.Handler;
import java.util.HashMap;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ws */
/* JADX INFO: loaded from: classes6.dex */
public final class C22711ws implements cx1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC22337qr f160626a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22296q7 f160627b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Handler f160628c;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ws$a */
    /* JADX INFO: loaded from: classes13.dex */
    private final class a implements InterfaceC22394rr {
        public a() {
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22394rr
        public final void onLeftApplication() {
            C22711ws.this.f160627b.mo134130a(19, null);
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22394rr
        public final void onReturnedToApplication() {
            C22711ws.this.f160627b.mo134130a(20, null);
        }
    }

    @JvmOverloads
    public C22711ws(@NotNull InterfaceC22337qr customClickHandler, @NotNull C22296q7 resultReceiver, @NotNull Handler handler) {
        Intrinsics.m151744j(customClickHandler, "customClickHandler");
        Intrinsics.m151744j(resultReceiver, "resultReceiver");
        Intrinsics.m151744j(handler, "handler");
        this.f160626a = customClickHandler;
        this.f160627b = resultReceiver;
        this.f160628c = handler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m142551a(C22711ws this$0, String targetUrl) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(targetUrl, "$targetUrl");
        this$0.f160626a.mo140137a(targetUrl, this$0.new a());
    }

    @Override // com.yandex.mobile.ads.impl.cx1
    /* JADX INFO: renamed from: a */
    public final void mo135114a(@NotNull ij1 reporter, @NotNull final String targetUrl) {
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(targetUrl, "targetUrl");
        HashMap map = new HashMap();
        map.put("click_type", "custom");
        dj1.EnumC21483b enumC21483b = dj1.EnumC21483b.f151553c;
        reporter.mo137495a(map);
        this.f160628c.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.ow2
            @Override // java.lang.Runnable
            public final void run() {
                C22711ws.m142551a(this.f156508b, targetUrl);
            }
        });
    }
}
