package com.yandex.mobile.ads.impl;

import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class tf0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final b70 f158760a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21600ff f158761b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final cu1 f158762c;

    public /* synthetic */ tf0() {
        this(new b70(), new C21600ff(), new cu1());
    }

    @JvmOverloads
    public tf0(@NotNull b70 feedbackImageProvider, @NotNull C21600ff assetsImagesProvider, @NotNull cu1 socialActionImageProvider) {
        Intrinsics.m151744j(feedbackImageProvider, "feedbackImageProvider");
        Intrinsics.m151744j(assetsImagesProvider, "assetsImagesProvider");
        Intrinsics.m151744j(socialActionImageProvider, "socialActionImageProvider");
        this.f158760a = feedbackImageProvider;
        this.f158761b = assetsImagesProvider;
        this.f158762c = socialActionImageProvider;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Set<mf0> m141073a(@NotNull List<? extends C22061me<?>> assets, @Nullable fn0 fn0Var) {
        Object next;
        List listN;
        InterfaceC22723x interfaceC22723x;
        List<mf0> listN2;
        d00 d00VarM141256c;
        List<InterfaceC22723x> listM136246a;
        Object next2;
        Intrinsics.m151744j(assets, "assets");
        this.f158761b.getClass();
        Set<mf0> setS1 = CollectionsKt.m151145s1(C21600ff.m136148a(assets));
        Iterator<T> it = assets.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.m151739e(((C22061me) next).m138845b(), "feedback"));
        C22061me c22061me = (C22061me) next;
        this.f158760a.getClass();
        if (c22061me == null || !(c22061me.m138847d() instanceof e70)) {
            listN = CollectionsKt.m151042n();
        } else {
            List listR = CollectionsKt.m151046r(((e70) c22061me.m138847d()).m135713a());
            fn0 fn0VarM138844a = c22061me.m138844a();
            if (fn0VarM138844a == null || (listM136246a = fn0VarM138844a.m136246a()) == null) {
                interfaceC22723x = null;
            } else {
                Iterator<T> it2 = listM136246a.iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                } while (!Intrinsics.m151739e(((InterfaceC22723x) next2).mo134098a(), "divkit_adtune"));
                interfaceC22723x = (InterfaceC22723x) next2;
            }
            C22531tz c22531tz = interfaceC22723x instanceof C22531tz ? (C22531tz) interfaceC22723x : null;
            if (c22531tz == null || (d00VarM141256c = c22531tz.m141256c()) == null || (listN2 = d00VarM141256c.m135176d()) == null) {
                listN2 = CollectionsKt.m151042n();
            }
            listN = CollectionsKt.m151106T0(listR, listN2);
        }
        setS1.addAll(listN);
        this.f158762c.getClass();
        setS1.addAll(cu1.m135075a(assets, fn0Var));
        return setS1;
    }
}
