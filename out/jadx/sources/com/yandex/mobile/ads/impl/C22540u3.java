package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.u3 */
/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class C22540u3 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final List<C21450d4> f159105a;

    /* JADX INFO: renamed from: b */
    private int f159106b;

    public C22540u3(@NotNull ArrayList adGroupPlaybackItems) {
        Intrinsics.m151744j(adGroupPlaybackItems, "adGroupPlaybackItems");
        this.f159105a = adGroupPlaybackItems;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final C21450d4 m141343a(@NotNull i42<tj0> videoAdInfo) {
        Object next;
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        Iterator<T> it = this.f159105a.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.m151739e(((C21450d4) next).m135223c(), videoAdInfo)) {
                return (C21450d4) next;
            }
        }
        next = null;
        return (C21450d4) next;
    }

    /* JADX INFO: renamed from: a */
    public final void m141344a() {
        this.f159106b = this.f159105a.size();
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final i42<tj0> m141345b() {
        C21450d4 c21450d4 = (C21450d4) CollectionsKt.m151154x0(this.f159105a, this.f159106b);
        if (c21450d4 != null) {
            return c21450d4.m135223c();
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final rj0 m141346c() {
        C21450d4 c21450d4 = (C21450d4) CollectionsKt.m151154x0(this.f159105a, this.f159106b);
        if (c21450d4 != null) {
            return c21450d4.m135221a();
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final n82 m141347d() {
        C21450d4 c21450d4 = (C21450d4) CollectionsKt.m151154x0(this.f159105a, this.f159106b);
        if (c21450d4 != null) {
            return c21450d4.m135224d();
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public final C21450d4 m141348e() {
        return (C21450d4) CollectionsKt.m151154x0(this.f159105a, this.f159106b + 1);
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public final C21450d4 m141349f() {
        int i3 = this.f159106b + 1;
        this.f159106b = i3;
        return (C21450d4) CollectionsKt.m151154x0(this.f159105a, i3);
    }
}
