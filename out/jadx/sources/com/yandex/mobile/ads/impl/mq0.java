package com.yandex.mobile.ads.impl;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
@SourceDebugExtension
public final class mq0 implements InterfaceC22886ze<ms0> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ye0 f155618a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ls0 f155619b;

    public mq0(@NotNull ye0 imageAssetValueValidator, @NotNull ls0 mediaValidator) {
        Intrinsics.m151744j(imageAssetValueValidator, "imageAssetValueValidator");
        Intrinsics.m151744j(mediaValidator, "mediaValidator");
        this.f155618a = imageAssetValueValidator;
        this.f155619b = mediaValidator;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004d  */
    @Override // com.yandex.mobile.ads.impl.InterfaceC22886ze
    /* JADX INFO: renamed from: a */
    public final boolean mo138937a(ms0 ms0Var) {
        boolean z2;
        boolean z3;
        ms0 value = ms0Var;
        Intrinsics.m151744j(value, "value");
        List<mf0> listM138961a = value.m138961a();
        fq0 media = value.m138962b();
        if (listM138961a == null) {
            z2 = false;
        } else {
            if (!listM138961a.isEmpty()) {
                Iterator<T> it = listM138961a.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (!this.f155618a.mo138937a((mf0) it.next())) {
                            z2 = false;
                        }
                    }
                }
            }
            z2 = true;
        }
        if (media != null) {
            this.f155619b.getClass();
            Intrinsics.m151744j(media, "media");
            if (media.m136272a() > 0.0f) {
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            z3 = false;
        }
        if (listM138961a != null && media != null) {
            return z3 && z2;
        }
        if (listM138961a != null) {
            return z2;
        }
        if (media != null) {
            return z3;
        }
        return false;
    }
}
