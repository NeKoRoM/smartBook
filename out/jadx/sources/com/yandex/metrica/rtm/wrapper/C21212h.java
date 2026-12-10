package com.yandex.metrica.rtm.wrapper;

import android.content.Context;
import com.yandex.metrica.rtm.client.ExceptionProcessor;

/* JADX INFO: renamed from: com.yandex.metrica.rtm.wrapper.h */
/* JADX INFO: loaded from: classes7.dex */
public class C21212h implements InterfaceC21209e {

    /* JADX INFO: renamed from: a */
    private final ExceptionProcessor f149492a;

    C21212h(ExceptionProcessor exceptionProcessor) {
        this.f149492a = exceptionProcessor;
    }

    public C21212h(InterfaceC21213i interfaceC21213i, Context context) {
        this(new ExceptionProcessor(context, new C21205a(interfaceC21213i)));
    }

    @Override // com.yandex.metrica.rtm.wrapper.InterfaceC21209e
    public void reportException(String str, Throwable th) {
        try {
            this.f149492a.onException(str, th);
        } catch (Throwable unused) {
        }
    }
}
