package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: loaded from: classes9.dex */
public final class e71 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final kh1 f151849a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final lh1 f151850b;

    public /* synthetic */ e71() {
        this(new kh1(), lh1.f155127b.m138586a());
    }

    public e71(@NotNull kh1 readyResponseDecoder, @NotNull lh1 readyResponseStorage) {
        Intrinsics.m151744j(readyResponseDecoder, "readyResponseDecoder");
        Intrinsics.m151744j(readyResponseStorage, "readyResponseStorage");
        this.f151849a = readyResponseDecoder;
        this.f151850b = readyResponseStorage;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final d71 m135714a(@NotNull kj1<?> request) {
        Intrinsics.m151744j(request, "request");
        String strM138584a = this.f151850b.m138584a(request);
        if (strM138584a != null) {
            try {
                jh1 jh1VarM138219a = this.f151849a.m138219a(strM138584a);
                byte[] bytes = jh1VarM138219a.m137782a().getBytes(Charsets.UTF_8);
                Intrinsics.m151743i(bytes, "getBytes(...)");
                return new d71(200, bytes, jh1VarM138219a.m137783b(), false);
            } catch (JSONException unused) {
            }
        }
        return null;
    }
}
