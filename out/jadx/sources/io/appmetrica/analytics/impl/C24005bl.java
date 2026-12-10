package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.bl */
/* JADX INFO: loaded from: classes9.dex */
public final class C24005bl extends AbstractC23723Q5 {

    /* JADX INFO: renamed from: b */
    public final C23721Q3 f164440b;

    public C24005bl(@NonNull Context context, @NonNull String str) {
        this(context, str, new SafePackageManager(), C24235ka.m145367h().m145373d());
    }

    public C24005bl(@NonNull Context context, @NonNull String str, @NonNull SafePackageManager safePackageManager, @NonNull C23721Q3 c23721q3) {
        super(context, str, safePackageManager);
        this.f164440b = c23721q3;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final C24032cl m144952a() {
        return new C24032cl();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.appmetrica.analytics.impl.AbstractC23723Q5, io.appmetrica.analytics.networktasks.internal.BaseRequestConfig.ComponentLoader, io.appmetrica.analytics.networktasks.internal.BaseRequestConfig.RequestConfigLoader
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C24032cl load(@NonNull C23699P5 c23699p5) {
        C24032cl c24032cl = (C24032cl) super.load(c23699p5);
        C24139gl c24139gl = c23699p5.f163699a;
        c24032cl.f164546d = c24139gl.f164902f;
        c24032cl.f164547e = c24139gl.f164903g;
        C23978al c23978al = (C23978al) c23699p5.componentArguments;
        String str = c23978al.f164364a;
        if (str != null) {
            c24032cl.f164548f = str;
            c24032cl.f164549g = c23978al.f164365b;
        }
        Map<String, String> map = c23978al.f164366c;
        c24032cl.f164550h = map;
        c24032cl.f164551i = (C23529I3) this.f164440b.m144379a(new C23529I3(map, EnumC23701P7.f163702c));
        C23978al c23978al2 = (C23978al) c23699p5.componentArguments;
        c24032cl.f164553k = c23978al2.f164367d;
        c24032cl.f164552j = c23978al2.f164368e;
        C24139gl c24139gl2 = c23699p5.f163699a;
        c24032cl.f164554l = c24139gl2.f164912p;
        c24032cl.f164555m = c24139gl2.f164914r;
        long j3 = c24139gl2.f164918v;
        if (c24032cl.f164556n == 0) {
            c24032cl.f164556n = j3;
        }
        return c24032cl;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.BaseRequestConfig.ComponentLoader
    @NonNull
    public final BaseRequestConfig createBlankConfig() {
        return new C24032cl();
    }
}
