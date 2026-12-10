package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class t62 {

    /* JADX INFO: renamed from: a */
    private final Context f158677a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final m82 f158678b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final r82 f158679c;

    public t62(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        this.f158677a = context.getApplicationContext();
        this.f158678b = new m82();
        this.f158679c = new r82();
    }

    /* JADX INFO: renamed from: a */
    public final void m141022a(@NotNull List<String> rawUrls, @Nullable Map<String, String> macros) {
        Intrinsics.m151744j(rawUrls, "rawUrls");
        ArrayList trackingUrls = new ArrayList(CollectionsKt.m151055y(rawUrls, 10));
        for (String url : rawUrls) {
            boolean z2 = macros != null;
            if (z2) {
                this.f158678b.getClass();
                Intrinsics.m151744j(url, "url");
                Intrinsics.m151744j(macros, "macros");
                String strJ = url;
                for (Map.Entry<String, String> entry : macros.entrySet()) {
                    strJ = StringsKt.m157963J(strJ, entry.getKey(), entry.getValue(), false, 4, null);
                }
                url = strJ;
            } else if (z2) {
                throw new NoWhenBranchMatchedException();
            }
            trackingUrls.add(url);
        }
        this.f158679c.getClass();
        Intrinsics.m151744j(trackingUrls, "trackingUrls");
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : trackingUrls) {
            if (!Intrinsics.m151739e((String) obj, AndroidWebViewClient.BLANK_PAGE)) {
                arrayList.add(obj);
            }
        }
        for (String str : arrayList) {
            b72.C21314a c21314a = b72.f150225c;
            Context applicationContext = this.f158677a;
            Intrinsics.m151743i(applicationContext, "applicationContext");
            c21314a.m134237a(applicationContext).m134236a(str);
        }
    }
}
