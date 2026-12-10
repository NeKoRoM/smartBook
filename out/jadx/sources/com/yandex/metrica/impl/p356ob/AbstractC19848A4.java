package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.A4 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC19848A4 implements InterfaceC19948E4 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20959r4 f144791a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C19932Dd f144792b;

    public AbstractC19848A4(@NonNull Context context, @NonNull C20959r4 c20959r4) {
        this(context, c20959r4, new C19932Dd(C20590dd.m131930a(context), C20524b3.m131844a(context), C20219P0.m130902i().m130924u()));
    }

    @VisibleForTesting
    AbstractC19848A4(@NonNull Context context, @NonNull C20959r4 c20959r4, @NonNull C19932Dd c19932Dd) {
        context.getApplicationContext();
        this.f144791a = c20959r4;
        this.f144792b = c19932Dd;
        c20959r4.m132843a(this);
        c19932Dd.m130170a(this);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC19948E4
    /* JADX INFO: renamed from: a */
    public void mo130016a() {
        this.f144791a.m132845b(this);
        this.f144792b.m130172b(this);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC19948E4
    /* JADX INFO: renamed from: a */
    public void mo130017a(@NonNull C20766k0 c20766k0, @NonNull C20421X3 c20421x3) {
        mo130019b(c20766k0, c20421x3);
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public C20959r4 m130018b() {
        return this.f144791a;
    }

    /* JADX INFO: renamed from: b */
    protected abstract void mo130019b(@NonNull C20766k0 c20766k0, @NonNull C20421X3 c20421x3);

    @NonNull
    /* JADX INFO: renamed from: c */
    public C19932Dd m130020c() {
        return this.f144792b;
    }
}
