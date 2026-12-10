package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.N6 */
/* JADX INFO: loaded from: classes7.dex */
public class C20175N6 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Context f145721a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20125L6 f145722b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20150M6 f145723c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final b f145724d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C20050I6 f145725e;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.N6$a */
    /* JADX INFO: loaded from: classes14.dex */
    class a implements C20125L6.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC20200O6 f145726a;

        a(InterfaceC20200O6 interfaceC20200O6) {
            this.f145726a = interfaceC20200O6;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.N6$b */
    public static class b {
    }

    @VisibleForTesting
    C20175N6(@NonNull Context context, @NonNull C20125L6 c20125l6, @NonNull C20150M6 c20150m6, @NonNull b bVar, @NonNull C20050I6 c20050i6) {
        this.f145721a = context;
        this.f145722b = c20125l6;
        this.f145723c = c20150m6;
        this.f145724d = bVar;
        this.f145725e = c20050i6;
    }

    public C20175N6(@NonNull Context context, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull InterfaceC20025H6 interfaceC20025H6) {
        this(context, interfaceExecutorC21005sn, interfaceC20025H6, new C20150M6(context));
    }

    private C20175N6(@NonNull Context context, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull InterfaceC20025H6 interfaceC20025H6, @NonNull C20150M6 c20150m6) {
        this(context, new C20125L6(interfaceExecutorC21005sn, interfaceC20025H6), c20150m6, new b(), new C20050I6());
    }

    /* JADX INFO: renamed from: a */
    private void m130813a(@NonNull C20262Qi c20262Qi) {
        if (c20262Qi.m131048W() != null) {
            boolean z2 = c20262Qi.m131048W().f145072b;
            Long lM130456a = this.f145725e.m130456a(c20262Qi.m131048W().f145073c);
            if (!c20262Qi.m131054f().f148674i || lM130456a == null || lM130456a.longValue() <= 0) {
                this.f145722b.m130682a();
            } else {
                this.f145722b.m130684a(lM130456a.longValue(), z2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m130814a() {
        b bVar = this.f145724d;
        Context context = this.f145721a;
        bVar.getClass();
        m130813a(new C20262Qi.b(context).m131124a());
    }

    /* JADX INFO: renamed from: a */
    public void m130815a(@Nullable InterfaceC20200O6 interfaceC20200O6) {
        b bVar = this.f145724d;
        Context context = this.f145721a;
        bVar.getClass();
        C20262Qi c20262QiM131124a = new C20262Qi.b(context).m131124a();
        if (c20262QiM131124a.m131048W() != null) {
            long j3 = c20262QiM131124a.m131048W().f145071a;
            if (j3 > 0) {
                this.f145723c.m130778a(this.f145721a.getPackageName());
                this.f145722b.m130683a(j3, new a(interfaceC20200O6));
            } else if (interfaceC20200O6 != null) {
                interfaceC20200O6.mo129977a();
            }
        } else if (interfaceC20200O6 != null) {
            interfaceC20200O6.mo129977a();
        }
        m130813a(c20262QiM131124a);
    }
}
