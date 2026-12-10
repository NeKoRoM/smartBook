package com.yandex.mobile.ads.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.i4 */
/* JADX INFO: loaded from: classes5.dex */
public final class C21769i4 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21969l4 f153455a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21838j4 f153456b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C21769i4() {
        this(C21969l4.a.m138378a(), new C21838j4());
        int i3 = C21969l4.f154875e;
    }

    @JvmOverloads
    public C21769i4(@NotNull C21969l4 adIdStorage, @NotNull C21838j4 adIdHeaderSizeProvider) {
        Intrinsics.m151744j(adIdStorage, "adIdStorage");
        Intrinsics.m151744j(adIdHeaderSizeProvider, "adIdHeaderSizeProvider");
        this.f153455a = adIdStorage;
        this.f153456b = adIdHeaderSizeProvider;
    }

    /* JADX INFO: renamed from: a */
    private final String m137215a(Context context, List<String> list) {
        this.f153456b.getClass();
        Intrinsics.m151744j(context, "context");
        int i3 = wp1.f160607l;
        un1 un1VarM142488a = wp1.C22708a.m142505a().m142488a(context);
        return CollectionsKt.m151091E0(list.subList(list.size() - RangesKt.m151907h((un1VarM142488a == null || un1VarM142488a.m141530e() == 0) ? 5 : un1VarM142488a.m141530e(), list.size()), list.size()), StringUtils.COMMA, null, null, 0, null, null, 62, null);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m137216a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        return m137215a(context, this.f153455a.m138376c());
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final String m137217b(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        return m137215a(context, this.f153455a.m138377d());
    }
}
