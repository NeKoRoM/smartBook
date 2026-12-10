package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashSource;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.gd */
/* JADX INFO: loaded from: classes11.dex */
public final class C24131gd implements ProtobufConverter {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C24104fd f164887a = new C24104fd();

    /* JADX INFO: renamed from: b */
    public static final Map f164888b = MapsKt.m151210o(TuplesKt.m150704a(NativeCrashSource.UNKNOWN, 0), TuplesKt.m150704a(NativeCrashSource.CRASHPAD, 3));

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23938Z5 fromModel(@NotNull C24212jd c24212jd) {
        C23938Z5 c23938z5 = new C23938Z5();
        c23938z5.f164253f = 1;
        C23914Y5 c23914y5 = new C23914Y5();
        c23914y5.f164191a = c24212jd.f165100a;
        C24017c6 c24017c6 = new C24017c6();
        Integer num = (Integer) f164888b.get(c24212jd.f165101b.f165054a);
        if (num != null) {
            c24017c6.f164465a = num.intValue();
        }
        String str = c24212jd.f165101b.f165055b;
        if (str == null) {
            str = "";
        }
        c24017c6.f164466b = str;
        c23914y5.f164192b = c24017c6;
        c23938z5.f164254g = c23914y5;
        return c23938z5;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C24212jd m145216a(@NotNull C23938Z5 c23938z5) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }
}
