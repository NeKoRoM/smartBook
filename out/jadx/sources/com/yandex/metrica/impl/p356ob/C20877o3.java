package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.os.Handler;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o3 */
/* JADX INFO: loaded from: classes4.dex */
class C20877o3 {
    C20877o3() {
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    C19935Dg m132716a(@NonNull C20849n2 c20849n2, @NonNull C19978F9 c19978f9, @NonNull Handler handler) {
        return new C19935Dg(c20849n2, c19978f9, handler);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    C20062Ii m132717a(@NonNull Context context, @NonNull C20849n2 c20849n2, @NonNull C19978F9 c19978f9, @NonNull Handler handler) {
        return new C20062Ii(context, c20849n2, c19978f9, handler);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    C20346U3 m132718a(@NonNull Context context, @NonNull ResultReceiverC20847n0 resultReceiverC20847n0) {
        return new C20346U3(context, resultReceiverC20847n0);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    C20795l2 m132719a(@NonNull Context context, @NonNull C20346U3 c20346u3, @NonNull C20849n2 c20849n2, @NonNull Handler handler, @NonNull C20062Ii c20062Ii) {
        return new C20795l2(context, c20346u3, c20849n2, handler, c20062Ii);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    ResultReceiverC20847n0 m132720a(@NonNull Handler handler, @NonNull C20850n3 c20850n3) {
        return new ResultReceiverC20847n0(handler, c20850n3);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    C20849n2 m132721a(@NonNull C20346U3 c20346u3, @NonNull Context context, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn) {
        return new C20849n2(c20346u3, context, new C21118x1(context, interfaceExecutorC21005sn), new C21124x7(), new C20584d7());
    }
}
