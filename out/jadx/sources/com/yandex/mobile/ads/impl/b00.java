package com.yandex.mobile.ads.impl;

import android.net.Uri;
import android.view.View;
import com.json.C14170v8;
import com.yandex.div.core.DivViewFacade;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public final class b00 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22077mm f150165a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private C22136nm f150166b;

    public b00(@NotNull C22077mm mainClickConnector) {
        Intrinsics.m151744j(mainClickConnector, "mainClickConnector");
        this.f150165a = mainClickConnector;
    }

    /* JADX INFO: renamed from: a */
    public final void m134142a(@NotNull Uri uri, @NotNull DivViewFacade view) {
        Integer numN;
        Map mapK;
        Intrinsics.m151744j(uri, "uri");
        Intrinsics.m151744j(view, "view");
        String queryParameter = uri.getQueryParameter("assetName");
        if (queryParameter != null) {
            String queryParameter2 = uri.getQueryParameter(C14170v8.h.f104147L);
            if (queryParameter2 != null) {
                Intrinsics.m151741g(queryParameter2);
                numN = StringsKt.m157950n(queryParameter2);
            } else {
                numN = null;
            }
            if (numN == null) {
                C22077mm c22077mm = this.f150165a;
                View view2 = view.getView();
                Intrinsics.m151743i(view2, "getView(...)");
                c22077mm.m138909a(view2, queryParameter);
                return;
            }
            C22136nm c22136nm = this.f150166b;
            if (c22136nm == null || (mapK = c22136nm.m139192a()) == null) {
                mapK = MapsKt.m151206k();
            }
            C22077mm c22077mm2 = (C22077mm) mapK.get(numN);
            if (c22077mm2 != null) {
                View view3 = view.getView();
                Intrinsics.m151743i(view3, "getView(...)");
                c22077mm2.m138909a(view3, queryParameter);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m134143a(@Nullable C22136nm c22136nm) {
        this.f150166b = c22136nm;
    }
}
