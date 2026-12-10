package com.yandex.mobile.ads.impl;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.monetization.ads.video.parser.offset.VastTimeOffset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class qf1 implements h52 {

    /* JADX INFO: renamed from: a */
    private final Context f157284a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final List<pf1> f157285b;

    public qf1(@NotNull Context context, @NotNull i42<?> videoAdInfo) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        this.f157284a = context.getApplicationContext();
        this.f157285b = m140045a(videoAdInfo);
    }

    /* JADX INFO: renamed from: a */
    private static List m140045a(i42 i42Var) {
        C21625fs c21625fsM137220b = i42Var.m137220b();
        long jM136444d = c21625fsM137220b.m136444d();
        List<ez1> listM136449i = c21625fsM137220b.m136449i();
        ArrayList<ez1> arrayList = new ArrayList();
        for (Object obj : listM136449i) {
            if (Intrinsics.m151739e(NotificationCompat.CATEGORY_PROGRESS, ((ez1) obj).m136033a())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (ez1 ez1Var : arrayList) {
            VastTimeOffset vastTimeOffsetM136034b = ez1Var.m136034b();
            pf1 pf1Var = null;
            if (vastTimeOffsetM136034b != null) {
                Long lValueOf = VastTimeOffset.EnumC17689b.f127823b == vastTimeOffsetM136034b.getF127821b() ? Long.valueOf((long) vastTimeOffsetM136034b.getF127822c()) : VastTimeOffset.EnumC17689b.f127824c == vastTimeOffsetM136034b.getF127821b() ? Long.valueOf((long) ((vastTimeOffsetM136034b.getF127822c() / 100) * jM136444d)) : null;
                if (lValueOf != null) {
                    pf1Var = new pf1(ez1Var.m136035c(), lValueOf.longValue());
                }
            }
            if (pf1Var != null) {
                arrayList2.add(pf1Var);
            }
        }
        return CollectionsKt.m151143r1(arrayList2);
    }

    @Override // com.yandex.mobile.ads.impl.h52
    /* JADX INFO: renamed from: a */
    public final void mo134281a(long j3, long j4) {
        Iterator<pf1> it = this.f157285b.iterator();
        while (it.hasNext()) {
            pf1 next = it.next();
            if (next.m139788a() <= j4) {
                b72.C21314a c21314a = b72.f150225c;
                Context context = this.f157284a;
                Intrinsics.m151743i(context, "context");
                c21314a.m134237a(context).m134236a(next.m139789b());
                it.remove();
            }
        }
    }
}
