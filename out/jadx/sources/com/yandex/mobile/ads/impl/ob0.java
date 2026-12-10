package com.yandex.mobile.ads.impl;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class ob0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final BufferedSource f156226a;

    /* JADX INFO: renamed from: b */
    private long f156227b;

    public ob0(@NotNull BufferedSource source) {
        Intrinsics.m151744j(source, "source");
        this.f156226a = source;
        this.f156227b = PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final nb0 m139399a() throws IOException {
        nb0.C22120a c22120a = new nb0.C22120a();
        while (true) {
            String line = m139400b();
            if (line.length() == 0) {
                return c22120a.m139102a();
            }
            Intrinsics.m151744j(line, "line");
            int iJ0 = StringsKt.m158033j0(line, ':', 1, false, 4, null);
            if (iJ0 != -1) {
                String strSubstring = line.substring(0, iJ0);
                Intrinsics.m151743i(strSubstring, "substring(...)");
                String strSubstring2 = line.substring(iJ0 + 1);
                Intrinsics.m151743i(strSubstring2, "substring(...)");
                c22120a.m139103a(strSubstring, strSubstring2);
            } else if (line.charAt(0) == ':') {
                String strSubstring3 = line.substring(1);
                Intrinsics.m151743i(strSubstring3, "substring(...)");
                c22120a.m139103a("", strSubstring3);
            } else {
                c22120a.m139103a("", line);
            }
        }
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final String m139400b() throws IOException {
        String utf8LineStrict = this.f156226a.readUtf8LineStrict(this.f156227b);
        this.f156227b -= (long) utf8LineStrict.length();
        return utf8LineStrict;
    }
}
