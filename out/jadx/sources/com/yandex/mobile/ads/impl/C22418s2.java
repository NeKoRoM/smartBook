package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.s2 */
/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class C22418s2 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final gi0 f158179a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final cd1 f158180b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private C22349r2 f158181c;

    public /* synthetic */ C22418s2(gi0 gi0Var) {
        this(gi0Var, new cd1());
    }

    @JvmOverloads
    public C22418s2(@NotNull gi0 instreamAdPlaylistHolder, @NotNull cd1 playlistAdBreaksProvider) {
        Intrinsics.m151744j(instreamAdPlaylistHolder, "instreamAdPlaylistHolder");
        Intrinsics.m151744j(playlistAdBreaksProvider, "playlistAdBreaksProvider");
        this.f158179a = instreamAdPlaylistHolder;
        this.f158180b = playlistAdBreaksProvider;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22349r2 m140604a() {
        C22349r2 c22349r2 = this.f158181c;
        if (c22349r2 != null) {
            return c22349r2;
        }
        ei0 playlist = this.f158179a.m136711a();
        this.f158180b.getClass();
        Intrinsics.m151744j(playlist, "playlist");
        List listC = CollectionsKt.m151031c();
        C22577uq c22577uqM135795c = playlist.m135795c();
        if (c22577uqM135795c != null) {
            listC.add(c22577uqM135795c);
        }
        List<dd1> listM135793a = playlist.m135793a();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listM135793a, 10));
        Iterator<T> it = listM135793a.iterator();
        while (it.hasNext()) {
            arrayList.add(((dd1) it.next()).m135432a());
        }
        listC.addAll(arrayList);
        C22577uq c22577uqM135794b = playlist.m135794b();
        if (c22577uqM135794b != null) {
            listC.add(c22577uqM135794b);
        }
        C22349r2 c22349r3 = new C22349r2(CollectionsKt.m151029a(listC));
        this.f158181c = c22349r3;
        return c22349r3;
    }
}
