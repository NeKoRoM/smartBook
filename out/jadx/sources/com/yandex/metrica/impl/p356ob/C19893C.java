package com.yandex.metrica.impl.p356ob;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.C */
/* JADX INFO: loaded from: classes10.dex */
public class C19893C implements C21143y.b {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final List<InterfaceC20444Y1<C20955r0>> f144911a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private volatile C20955r0 f144912b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C21143y f144913c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final InterfaceExecutorC21005sn f144914d;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.C$a */
    class a implements InterfaceC20444Y1<C20955r0> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f144915a;

        a(C19893C c19893c, String str) {
            this.f144915a = str;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20444Y1
        /* JADX INFO: renamed from: b */
        public void mo130120b(@NonNull C20955r0 c20955r0) {
            c20955r0.m132838b(this.f144915a);
        }
    }

    public C19893C(@NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn) {
        this(interfaceExecutorC21005sn, C20442Y.m131616g().m131618b());
    }

    @VisibleForTesting
    C19893C(@NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull C21143y c21143y) {
        this.f144911a = new ArrayList();
        this.f144912b = null;
        this.f144914d = interfaceExecutorC21005sn;
        this.f144913c = c21143y;
    }

    /* JADX INFO: renamed from: a */
    public void m130117a() {
        this.f144913c.m133402a(this, C21143y.a.CREATED);
    }

    @Override // com.yandex.metrica.impl.p356ob.C21143y.b
    @MainThread
    /* JADX INFO: renamed from: a */
    public void mo130118a(@NonNull Activity activity, @NonNull C21143y.a aVar) {
        Intent intent;
        if (activity != null) {
            try {
                intent = activity.getIntent();
            } catch (Throwable unused) {
                intent = null;
            }
        } else {
            intent = null;
        }
        String dataString = intent != null ? intent.getDataString() : null;
        if (TextUtils.isEmpty(dataString)) {
            return;
        }
        a aVar2 = new a(this, dataString);
        synchronized (this) {
            try {
                C20955r0 c20955r0 = this.f144912b;
                if (c20955r0 == null) {
                    this.f144911a.add(aVar2);
                } else {
                    ((C20978rn) this.f144914d).execute(new RunnableC19868B(this, aVar2, c20955r0));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001c A[LOOP:0: B:9:0x0016->B:11:0x001c, LOOP_END] */
    /* JADX INFO: renamed from: a */
    public void m130119a(@NonNull C20955r0 c20955r0) {
        ArrayList arrayList;
        Iterator it;
        synchronized (this) {
            this.f144912b = c20955r0;
            synchronized (this) {
                arrayList = new ArrayList(this.f144911a);
                this.f144911a.clear();
            }
            it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC20444Y1) it.next()).mo130120b(c20955r0);
            }
        }
        it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC20444Y1) it.next()).mo130120b(c20955r0);
        }
    }
}
