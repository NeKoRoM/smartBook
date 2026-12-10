package com.google.firebase.database.connection;

import com.google.android.gms.tasks.Task;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface PersistentConnection {

    /* JADX INFO: loaded from: classes2.dex */
    public interface Delegate {
        /* JADX INFO: renamed from: a */
        void mo83953a(boolean z2);

        /* JADX INFO: renamed from: b */
        void mo83954b();

        /* JADX INFO: renamed from: c */
        void mo83955c(List list, List list2, Long l2);

        /* JADX INFO: renamed from: d */
        void mo83956d();

        /* JADX INFO: renamed from: e */
        void mo83957e(List list, Object obj, boolean z2, Long l2);

        /* JADX INFO: renamed from: f */
        void mo83958f(Map map);
    }

    /* JADX INFO: renamed from: a */
    void mo83939a(List list, Map map, ListenHashProvider listenHashProvider, Long l2, RequestResultCallback requestResultCallback);

    /* JADX INFO: renamed from: c */
    void mo83940c(List list, Map map);

    /* JADX INFO: renamed from: d */
    Task mo83941d(List list, Map map);

    /* JADX INFO: renamed from: e */
    void mo83942e();

    /* JADX INFO: renamed from: g */
    void mo83943g(List list, Map map, RequestResultCallback requestResultCallback);

    /* JADX INFO: renamed from: h */
    void mo83944h(List list, Object obj, RequestResultCallback requestResultCallback);

    void initialize();

    /* JADX INFO: renamed from: j */
    void mo83945j(List list, RequestResultCallback requestResultCallback);

    /* JADX INFO: renamed from: l */
    void mo83946l(List list, Map map, RequestResultCallback requestResultCallback);

    /* JADX INFO: renamed from: n */
    void mo83947n(List list, Object obj, String str, RequestResultCallback requestResultCallback);

    /* JADX INFO: renamed from: o */
    void mo83948o(String str);

    /* JADX INFO: renamed from: p */
    void mo83949p(String str);

    /* JADX INFO: renamed from: q */
    void mo83950q(List list, Object obj, RequestResultCallback requestResultCallback);

    /* JADX INFO: renamed from: r */
    void mo83951r(String str);

    /* JADX INFO: renamed from: s */
    void mo83952s(String str);
}
