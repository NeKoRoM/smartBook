package com.yandex.mobile.ads.impl;

import android.net.Uri;
import com.json.C14170v8;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes14.dex */
@SourceDebugExtension
public final class l00 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21976l7<?> f154841a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final hj1 f154842b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final em0 f154843c;

    public /* synthetic */ l00(C21645g3 c21645g3, C21976l7 c21976l7) {
        this(c21645g3, c21976l7, c21645g3.m136573q().mo138625b(), new em0());
    }

    public l00(@NotNull C21645g3 adConfiguration, @NotNull C21976l7<?> adResponse, @NotNull hj1 reporter, @NotNull em0 jsonConvertor) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(jsonConvertor, "jsonConvertor");
        this.f154841a = adResponse;
        this.f154842b = reporter;
        this.f154843c = jsonConvertor;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    /* JADX INFO: renamed from: a */
    public final void m138351a(@NotNull Uri uri, @Nullable JSONObject jSONObject) {
        Map map;
        Intrinsics.m151744j(uri, "uri");
        String queryParameter = uri.getQueryParameter(C14170v8.h.f104181j0);
        if (queryParameter != null) {
            if (queryParameter.length() == 0) {
                queryParameter = null;
            }
            if (queryParameter != null) {
                if (jSONObject != null) {
                    this.f154843c.getClass();
                    map = MapsKt.m151205F(em0.m135874a(jSONObject));
                    if (map == null) {
                        map = new HashMap();
                    }
                } else {
                    map = new HashMap();
                }
                this.f154842b.mo137040a(new dj1(queryParameter, (Map<String, Object>) map, this.f154841a.m138412a()));
            }
        }
    }
}
