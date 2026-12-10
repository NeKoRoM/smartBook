package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreapi.internal.backport.Function;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import java.io.File;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ng */
/* JADX INFO: loaded from: classes3.dex */
public final class C24319ng {

    /* JADX INFO: renamed from: a */
    public final Context f165422a;

    /* JADX INFO: renamed from: b */
    public final ICommonExecutor f165423b;

    /* JADX INFO: renamed from: c */
    public final C24359p4 f165424c;

    /* JADX INFO: renamed from: d */
    public final C23894X9 f165425d;

    public C24319ng(Context context, C24359p4 c24359p4, IHandlerExecutor iHandlerExecutor, C23894X9 c23894x9) {
        this.f165422a = context;
        this.f165423b = iHandlerExecutor;
        this.f165424c = c24359p4;
        this.f165425d = c23894x9;
    }

    /* JADX INFO: renamed from: a */
    public final void m145589a(C24537w0 c24537w0, Consumer consumer, Function function) {
        ICommonExecutor iCommonExecutor = this.f165423b;
        C23894X9 c23894x9 = this.f165425d;
        String str = c24537w0.f165888d;
        c23894x9.getClass();
        iCommonExecutor.execute(new RunnableC24187if(new File(str), new C24158hd(new C24185id(c24537w0.f165885a, c24537w0.f165886b), new C24131gd()), consumer, new C24293mg(this, c24537w0.f165890f, function)));
    }
}
