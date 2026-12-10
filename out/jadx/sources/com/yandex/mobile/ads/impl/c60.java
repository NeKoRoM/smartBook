package com.yandex.mobile.ads.impl;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class c60 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final b60 f150824a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final j50 f150825b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.c60$a */
    /* JADX INFO: loaded from: classes2.dex */
    private static final class C21391a implements e60 {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final Continuation<f60> f150826a;

        public C21391a(@NotNull SafeContinuation continuation) {
            Intrinsics.m151744j(continuation, "continuation");
            this.f150826a = continuation;
        }

        @Override // com.yandex.mobile.ads.impl.e60
        /* JADX INFO: renamed from: a */
        public final void mo134724a(@NotNull C22224p3 adRequestError) {
            Intrinsics.m151744j(adRequestError, "adRequestError");
            Continuation<f60> continuation = this.f150826a;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m150685b(new f60.C21587a(adRequestError)));
        }

        @Override // com.yandex.mobile.ads.impl.e60
        /* JADX INFO: renamed from: a */
        public final void mo134725a(@NotNull qn0 loadedFeedItem) {
            Intrinsics.m151744j(loadedFeedItem, "loadedFeedItem");
            Continuation<f60> continuation = this.f150826a;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m150685b(new f60.C21588b(loadedFeedItem)));
        }
    }

    public c60(@NotNull b60 feedItemLoadControllerCreator, @NotNull j50 feedAdRequestDataProvider) {
        Intrinsics.m151744j(feedItemLoadControllerCreator, "feedItemLoadControllerCreator");
        Intrinsics.m151744j(feedAdRequestDataProvider, "feedAdRequestDataProvider");
        this.f150824a = feedItemLoadControllerCreator;
        this.f150825b = feedAdRequestDataProvider;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Object m134723a(@NotNull C22422s6 adRequestData, @NotNull List<s50> feedItemList, @NotNull Continuation<? super f60> continuation) {
        List<fz0> listM140599e;
        C21976l7<String> c21976l7M140619a;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.m151429c(continuation));
        C21391a c21391a = new C21391a(safeContinuation);
        s50 s50Var = (s50) CollectionsKt.m151095I0(feedItemList);
        p60 p60VarM138437z = (s50Var == null || (c21976l7M140619a = s50Var.m140619a()) == null) ? null : c21976l7M140619a.m138437z();
        this.f150825b.getClass();
        Intrinsics.m151744j(adRequestData, "adRequestData");
        Intrinsics.m151744j(feedItemList, "feedItemList");
        int size = feedItemList.size() + 1;
        Iterator<T> it = feedItemList.iterator();
        int size2 = 0;
        while (it.hasNext()) {
            s11 s11VarMo135210a = ((s50) it.next()).m140621c().mo135210a();
            size2 += (s11VarMo135210a == null || (listM140599e = s11VarMo135210a.m140599e()) == null) ? 0 : listM140599e.size();
        }
        Map mapD = MapsKt.m151193d();
        Map<String, String> mapM140630h = adRequestData.m140630h();
        if (mapM140630h == null) {
            mapM140630h = MapsKt.m151206k();
        }
        mapD.putAll(mapM140630h);
        mapD.put("feed-page", String.valueOf(size));
        mapD.put("feed-ads-count", String.valueOf(size2));
        this.f150824a.m134225a(c21391a, C22422s6.m140622a(adRequestData, MapsKt.m151192c(mapD), null, 4031), p60VarM138437z).m133846w();
        Object objM151425a = safeContinuation.m151425a();
        if (objM151425a == IntrinsicsKt.m151432f()) {
            DebugProbesKt.m151451c(continuation);
        }
        return objM151425a;
    }
}
