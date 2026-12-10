package com.yandex.mobile.ads.impl;

import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class x01 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final sg0 f160709a;

    public /* synthetic */ x01() {
        this(new sg0());
    }

    public x01(@NotNull sg0 formatter) {
        Intrinsics.m151744j(formatter, "formatter");
        this.f160709a = formatter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Iterable, java.lang.Object, java.util.List] */
    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m142595a(@Nullable k11 k11Var) {
        ?? R;
        if (k11Var instanceof ht1) {
            ArrayList arrayListMo135680d = ((ht1) k11Var).mo135680d();
            R = new ArrayList();
            Iterator it = arrayListMo135680d.iterator();
            while (it.hasNext()) {
                String info = ((k11) it.next()).getInfo();
                if (info != null) {
                    R.add(info);
                }
            }
        } else {
            R = CollectionsKt.m151046r(k11Var != null ? k11Var.getInfo() : null);
        }
        ?? list = R;
        this.f160709a.getClass();
        Intrinsics.m151744j(list, "list");
        if (list.isEmpty()) {
            return null;
        }
        return CollectionsKt.m151091E0(list, StringUtils.COMMA, C14170v8.i.f104246d, C14170v8.i.f104248e, 0, null, null, 56, null);
    }
}
