package com.yandex.metrica.identifiers;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.yandex.metrica.identifiers.impl.C19826h;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public class AdsIdentifiersProvider {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f144748a = 0;
    private static final C19826h retriever = new C19826h(null, 1);

    public static Bundle requestIdentifiers(@NonNull Context context, @NonNull Bundle bundle) {
        return retriever.m130000a(context, bundle.getString("com.yandex.metrica.identifiers.extra.PROVIDER"));
    }
}
