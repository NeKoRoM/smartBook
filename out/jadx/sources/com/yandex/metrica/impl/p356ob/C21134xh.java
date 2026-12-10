package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.EnumC19811e;
import com.yandex.metrica.rtm.wrapper.C21211g;
import com.yandex.metrica.rtm.wrapper.C21212h;
import com.yandex.metrica.rtm.wrapper.C21216l;
import com.yandex.metrica.rtm.wrapper.InterfaceC21208d;
import com.yandex.metrica.rtm.wrapper.InterfaceC21209e;
import com.yandex.metrica.rtm.wrapper.InterfaceC21210f;
import com.yandex.metrica.rtm.wrapper.InterfaceC21213i;
import com.yandex.metrica.rtm.wrapper.InterfaceC21214j;
import com.yandex.metrica.rtm.wrapper.InterfaceC21215k;
import java.io.File;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xh */
/* JADX INFO: loaded from: classes.dex */
public class C21134xh {

    /* JADX INFO: renamed from: a */
    private final C20119L0 f149208a;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xh$a */
    /* JADX INFO: loaded from: classes9.dex */
    class a implements InterfaceC21213i {
        a() {
        }

        @Nullable
        public File getCrashesDirectory(@NonNull Context context) {
            return C21134xh.this.f149208a.m130675a(context, "appmetrica_rtm_crashes");
        }

        @Nullable
        public File getCrashesTriggerDirectory(@NonNull Context context) {
            return C21134xh.this.f149208a.m130675a(context, "appmetrica_rtm_crashes_triggers");
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xh$b */
    /* JADX INFO: loaded from: classes2.dex */
    class b implements InterfaceC21214j {
        b(C21134xh c21134xh) {
        }

        @Nullable
        public String getDeviceType(@NonNull Context context) {
            EnumC19811e enumC19811eM133305a = C20219P0.m130902i().m130919p().m133409a().m133305a();
            if (enumC19811eM133305a == null) {
                return null;
            }
            return enumC19811eM133305a.m129979b();
        }

        @Nullable
        public String getVersion(@NonNull Context context) {
            return C20345U2.m131404a(context, context.getPackageName());
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xh$c */
    /* JADX INFO: loaded from: classes5.dex */
    class c implements InterfaceC21213i {
        c() {
        }

        @Nullable
        public File getCrashesDirectory(@NonNull Context context) {
            return C21134xh.this.f149208a.m130675a(context, "appmetrica_rtm_crashes");
        }

        @Nullable
        public File getCrashesTriggerDirectory(@NonNull Context context) {
            return C21134xh.this.f149208a.m130675a(context, "appmetrica_rtm_crashes_triggers");
        }
    }

    public C21134xh() {
        this(new C20119L0());
    }

    @VisibleForTesting
    C21134xh(@NonNull C20119L0 c20119l0) {
        this.f149208a = c20119l0;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public InterfaceC21208d m133384a(@NonNull InterfaceC21215k interfaceC21215k, @NonNull String str, boolean z2) {
        C21211g c21211g;
        if (C19871B2.m130085a("com.yandex.metrica.rtm.client.ExceptionProcessor")) {
            try {
                c21211g = new C21211g(interfaceC21215k, str, z2);
            } catch (Throwable unused) {
                c21211g = null;
            }
        } else {
            c21211g = null;
        }
        return c21211g == null ? new C20999sh() : c21211g;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public InterfaceC21209e m133385a(@NonNull Context context) {
        C21212h c21212h;
        if (C19871B2.m130085a("com.yandex.metrica.rtm.client.ExceptionProcessor")) {
            try {
                c21212h = new C21212h(new c(), context);
            } catch (Throwable unused) {
                c21212h = null;
            }
        } else {
            c21212h = null;
        }
        return c21212h == null ? new C21026th() : c21212h;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public InterfaceC21210f m133386b(@NonNull Context context) {
        C21216l c21216l;
        if (C19871B2.m130085a("com.yandex.metrica.rtm.client.ExceptionProcessor")) {
            try {
                c21216l = new C21216l(new a(), context, C20219P0.m130902i().m130922s().m133555g(), new b(this));
            } catch (Throwable unused) {
                c21216l = null;
            }
        } else {
            c21216l = null;
        }
        return c21216l == null ? new C21053uh() : c21216l;
    }
}
