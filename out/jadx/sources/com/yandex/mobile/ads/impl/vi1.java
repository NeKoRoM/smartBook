package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class vi1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final s82 f159884a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22133nj f159885b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final xi1 f159886c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final ti1 f159887d;

    public vi1(@NotNull s82 videoViewAdapter, @NotNull bj1 replayController) {
        Intrinsics.m151744j(videoViewAdapter, "videoViewAdapter");
        Intrinsics.m151744j(replayController, "replayController");
        this.f159884a = videoViewAdapter;
        this.f159885b = new C22133nj();
        this.f159886c = new xi1(videoViewAdapter, replayController);
        this.f159887d = new ti1();
    }

    /* JADX INFO: renamed from: a */
    public final void m142010a() {
        j61 j61VarM142356b = this.f159884a.m142356b();
        if (j61VarM142356b != null) {
            wi1 wi1VarM135233b = j61VarM142356b.m137686a().m135233b();
            this.f159886c.m142791a(wi1VarM135233b);
            Bitmap bitmap = j61VarM142356b.m137688c().getBitmap();
            if (bitmap != null) {
                this.f159885b.m139158a(bitmap, new ui1(this, j61VarM142356b, wi1VarM135233b));
            }
        }
    }
}
