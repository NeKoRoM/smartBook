package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.Intent;
import android.view.Window;
import android.widget.RelativeLayout;
import java.util.LinkedHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.l1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C21964l1 {

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final a f154844b = new a(0);

    /* JADX INFO: renamed from: c */
    @Nullable
    private static volatile C21964l1 f154845c;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final LinkedHashMap f154846a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.l1$a */
    /* JADX INFO: loaded from: classes.dex */
    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(int i3) {
            this();
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21964l1 m138358a() {
            C21964l1 c21964l1 = C21964l1.f154845c;
            if (c21964l1 == null) {
                synchronized (this) {
                    c21964l1 = C21964l1.f154845c;
                    if (c21964l1 == null) {
                        c21964l1 = new C21964l1(0);
                        C21964l1.f154845c = c21964l1;
                    }
                }
            }
            return c21964l1;
        }
    }

    private C21964l1() {
        this.f154846a = new LinkedHashMap();
        m138357a("window_type_browser", new C22598v0());
    }

    public /* synthetic */ C21964l1(int i3) {
        this();
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final synchronized InterfaceC21827j1 m138356a(@NotNull Context context, @NotNull RelativeLayout rootLayout, @NotNull C22157o1 listener, @NotNull C21305b1 eventController, @NotNull Intent intent, @NotNull Window window, @Nullable C22868z0 c22868z0) {
        InterfaceC21895k1 interfaceC21895k1;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(rootLayout, "rootLayout");
        Intrinsics.m151744j(listener, "listener");
        Intrinsics.m151744j(eventController, "eventController");
        Intrinsics.m151744j(intent, "intent");
        Intrinsics.m151744j(window, "window");
        String stringExtra = intent.getStringExtra("window_type");
        if (stringExtra == null || (interfaceC21895k1 = (InterfaceC21895k1) this.f154846a.get(stringExtra)) == null) {
            return null;
        }
        return interfaceC21895k1.mo135626a(context, rootLayout, listener, eventController, intent, window, c22868z0);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m138357a(@NotNull String windowType, @NotNull InterfaceC21895k1 creator) {
        Intrinsics.m151744j(windowType, "windowType");
        Intrinsics.m151744j(creator, "creator");
        if (!this.f154846a.containsKey(windowType)) {
            this.f154846a.put(windowType, creator);
        }
    }
}
