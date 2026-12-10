package io.appmetrica.analytics.impl;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.se */
/* JADX INFO: loaded from: classes.dex */
public final class C24447se implements InterfaceC23907Xm {

    /* JADX INFO: renamed from: a */
    public final boolean f165705a;

    public C24447se(@NotNull C24499ue c24499ue) {
        boolean z2;
        List<C24473te> list = c24499ue.f165829b;
        if ((list instanceof Collection) && list.isEmpty()) {
            z2 = true;
        } else {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((C24473te) it.next()).f165770c == EnumC23701P7.f163702c) {
                    z2 = false;
                }
            }
            z2 = true;
        }
        this.f165705a = z2;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23907Xm, kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List<C24473te> invoke(@NotNull List<? extends C24473te> list, @NotNull C23516He c23516He) {
        C24473te c24473te = new C24473te(c23516He.f163348a, c23516He.f163349b, c23516He.f163352e);
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((C24473te) it.next()).f165770c == c23516He.f163352e) {
                    if (c24473te.f165770c == EnumC23701P7.f163702c && this.f165705a) {
                        return CollectionsKt.m151107U0(list, c24473te);
                    }
                    return null;
                }
            }
        }
        return CollectionsKt.m151107U0(list, c24473te);
    }
}
