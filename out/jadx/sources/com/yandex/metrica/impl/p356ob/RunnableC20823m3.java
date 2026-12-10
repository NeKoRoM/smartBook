package com.yandex.metrica.impl.p356ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.m3 */
/* JADX INFO: loaded from: classes.dex */
class RunnableC20823m3 implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C20796l3 f148199a;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.m3$a */
    /* JADX INFO: loaded from: classes10.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C20211Oh.m130886a(RunnableC20823m3.this.f148199a.f148122a);
        }
    }

    RunnableC20823m3(C20796l3 c20796l3) {
        this.f148199a = c20796l3;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((C20978rn) this.f148199a.f148126e.m132830a()).execute(new a());
    }
}
