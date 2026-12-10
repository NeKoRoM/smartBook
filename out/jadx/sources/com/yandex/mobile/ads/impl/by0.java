package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class by0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final sm1 f150674a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ro0 f150675b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.by0$a */
    /* JADX INFO: loaded from: classes3.dex */
    public interface InterfaceC21376a {
        /* JADX INFO: renamed from: a */
        void mo134643a();
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.by0$b */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class C21377b implements vx0.InterfaceC22662a {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final cy0 f150676a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final InterfaceC21376a f150677b;

        /* JADX INFO: renamed from: c */
        @NotNull
        private final fq0 f150678c;

        public C21377b(@NotNull cy0 mraidWebViewPool, @NotNull InterfaceC21376a listener, @NotNull fq0 media) {
            Intrinsics.m151744j(mraidWebViewPool, "mraidWebViewPool");
            Intrinsics.m151744j(listener, "listener");
            Intrinsics.m151744j(media, "media");
            this.f150676a = mraidWebViewPool;
            this.f150677b = listener;
            this.f150678c = media;
        }

        @Override // com.yandex.mobile.ads.impl.vx0.InterfaceC22662a
        /* JADX INFO: renamed from: a */
        public final void mo134644a() {
            this.f150676a.m135119b(this.f150678c);
            this.f150677b.mo134643a();
        }

        @Override // com.yandex.mobile.ads.impl.vx0.InterfaceC22662a
        /* JADX INFO: renamed from: b */
        public final void mo134645b() {
            this.f150677b.mo134643a();
        }
    }

    public /* synthetic */ by0() {
        this(new sm1());
    }

    public by0(@NotNull sm1 safeMraidWebViewFactory) {
        Intrinsics.m151744j(safeMraidWebViewFactory, "safeMraidWebViewFactory");
        this.f150674a = safeMraidWebViewFactory;
        this.f150675b = new ro0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m134640a(Context context, fq0 media, InterfaceC21376a listener, by0 this$0) {
        vx0 vx0Var;
        Intrinsics.m151744j(context, "$context");
        Intrinsics.m151744j(media, "$media");
        Intrinsics.m151744j(listener, "$listener");
        Intrinsics.m151744j(this$0, "this$0");
        cy0 cy0VarM135121a = cy0.f151180c.m135121a(context);
        String strM136273b = media.m136273b();
        if (cy0VarM135121a.m135120b() || cy0VarM135121a.m135118a(media) || strM136273b == null) {
            listener.mo134643a();
            return;
        }
        this$0.f150674a.getClass();
        Intrinsics.m151744j(context, "context");
        try {
            vx0Var = new vx0(context);
        } catch (Throwable unused) {
            vx0Var = null;
        }
        if (vx0Var == null) {
            listener.mo134643a();
            return;
        }
        vx0Var.setPreloadListener(new C21377b(cy0VarM135121a, listener, media));
        cy0VarM135121a.m135117a(vx0Var, media);
        vx0Var.m142263c(strM136273b);
    }

    /* JADX INFO: renamed from: a */
    public final void m134642a(@NotNull final Context context, @NotNull final fq0 media, @NotNull final InterfaceC21376a listener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(media, "media");
        Intrinsics.m151744j(listener, "listener");
        this.f150675b.m140430a(new Runnable() { // from class: com.yandex.mobile.ads.impl.ui2
            @Override // java.lang.Runnable
            public final void run() {
                by0.m134640a(context, media, listener, this);
            }
        });
    }
}
