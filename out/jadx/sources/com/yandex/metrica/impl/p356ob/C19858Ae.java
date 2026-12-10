package com.yandex.metrica.impl.p356ob;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ae */
/* JADX INFO: loaded from: classes4.dex */
public final class C19858Ae implements InterfaceC20320T2<C19883Be.a, C20133Le> {

    /* JADX INFO: renamed from: a */
    private final boolean f144815a;

    public C19858Ae(@NotNull C19883Be c19883Be) {
        boolean z2;
        List<C19883Be.a> list = c19883Be.f144889b;
        Intrinsics.m151743i(list, "stateFromDisk.candidates");
        if ((list instanceof Collection) && list.isEmpty()) {
            z2 = true;
        } else {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((C19883Be.a) it.next()).f144892c == EnumC19944E0.APP) {
                    z2 = false;
                }
            }
            z2 = true;
        }
        this.f144815a = z2;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20320T2, kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public List<C19883Be.a> invoke(@NotNull List<? extends C19883Be.a> list, @NotNull C20133Le c20133Le) {
        C19883Be.a aVar = new C19883Be.a(c20133Le.f145596a, c20133Le.f145597b, c20133Le.f145600e);
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((C19883Be.a) it.next()).f144892c == c20133Le.f145600e) {
                    if (aVar.f144892c == EnumC19944E0.APP && this.f144815a) {
                        return CollectionsKt.m151107U0(list, aVar);
                    }
                    return null;
                }
            }
        }
        return CollectionsKt.m151107U0(list, aVar);
    }
}
