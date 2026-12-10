package com.mbridge.msdk.tracker.network;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.network.w */
/* JADX INFO: loaded from: classes11.dex */
public final class C17181w<T> {

    /* JADX INFO: renamed from: a */
    public final T f125704a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC17146b.a f125705b;

    /* JADX INFO: renamed from: c */
    public final AbstractC17144ad f125706c;

    /* JADX INFO: renamed from: d */
    public boolean f125707d;

    /* JADX INFO: renamed from: com.mbridge.msdk.tracker.network.w$a */
    /* JADX INFO: loaded from: classes5.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo113925a(AbstractC17144ad abstractC17144ad);
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.tracker.network.w$b */
    /* JADX INFO: loaded from: classes3.dex */
    public interface b<T> {
        /* JADX INFO: renamed from: a */
        void mo114652a(T t2);
    }

    private C17181w(AbstractC17144ad abstractC17144ad) {
        this.f125707d = false;
        this.f125704a = null;
        this.f125705b = null;
        this.f125706c = abstractC17144ad;
    }

    private C17181w(T t2, InterfaceC17146b.a aVar) {
        this.f125707d = false;
        this.f125704a = t2;
        this.f125705b = aVar;
        this.f125706c = null;
    }

    /* JADX INFO: renamed from: a */
    public static <T> C17181w<T> m114806a(AbstractC17144ad abstractC17144ad) {
        return new C17181w<>(abstractC17144ad);
    }

    /* JADX INFO: renamed from: a */
    public static <T> C17181w<T> m114807a(T t2, InterfaceC17146b.a aVar) {
        return new C17181w<>(t2, aVar);
    }
}
