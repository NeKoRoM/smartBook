package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.to */
/* JADX INFO: loaded from: classes10.dex */
public class C21033to implements InterfaceC21060uo<List<C21006so>> {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21060uo
    /* JADX INFO: renamed from: a */
    public C21006so mo130566a(@Nullable List<C21006so> list) {
        LinkedList linkedList = new LinkedList();
        boolean z2 = true;
        for (C21006so c21006so : list) {
            if (!c21006so.m132998b()) {
                linkedList.add(c21006so.m132997a());
                z2 = false;
            }
        }
        return z2 ? C21006so.m132995a(this) : C21006so.m132996a(this, TextUtils.join(", ", linkedList));
    }
}
