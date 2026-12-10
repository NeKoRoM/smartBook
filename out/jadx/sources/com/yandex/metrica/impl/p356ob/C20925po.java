package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.po */
/* JADX INFO: loaded from: classes12.dex */
public class C20925po implements InterfaceC21060uo<String> {

    /* JADX INFO: renamed from: a */
    private final String f148478a;

    public C20925po(@NonNull String str) {
        this.f148478a = str;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21060uo
    /* JADX INFO: renamed from: a */
    public C21006so mo130566a(@Nullable String str) {
        if (!TextUtils.isEmpty(str)) {
            return C21006so.m132995a(this);
        }
        return C21006so.m132996a(this, this.f148478a + " is empty.");
    }
}
