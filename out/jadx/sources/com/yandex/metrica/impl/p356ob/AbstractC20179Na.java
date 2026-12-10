package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Na */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractC20179Na<T> implements InterfaceC20154Ma<T> {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20154Ma
    /* JADX INFO: renamed from: a */
    public C20253Q9 mo130781a(@NonNull Context context) {
        return mo130785a(context, mo130786c(context));
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    protected abstract C20253Q9 mo130785a(@NonNull Context context, @NonNull InterfaceC21152y8 interfaceC21152y8);

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20154Ma
    /* JADX INFO: renamed from: b */
    public C20253Q9 mo130782b(@NonNull Context context) {
        return mo130785a(context, mo130787d(context));
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    protected abstract InterfaceC21152y8 mo130786c(@NonNull Context context);

    @NonNull
    /* JADX INFO: renamed from: d */
    protected abstract InterfaceC21152y8 mo130787d(@NonNull Context context);
}
