package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.IIdentifierCallback;
import com.yandex.metrica.IParamsCallback;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.qi */
/* JADX INFO: loaded from: classes.dex */
public class C20946qi implements InterfaceC21162yi {

    /* JADX INFO: renamed from: b */
    private static final IIdentifierCallback f148513b = new a();

    /* JADX INFO: renamed from: a */
    @NonNull
    private final AtomicReference<IIdentifierCallback> f148514a;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.qi$a */
    class a implements IIdentifierCallback {
        a() {
        }

        @Override // com.yandex.metrica.IIdentifierCallback
        public void onReceive(Map<String, String> map) {
        }

        @Override // com.yandex.metrica.IIdentifierCallback
        public void onRequestError(IIdentifierCallback.Reason reason) {
        }
    }

    public C20946qi(@NonNull IIdentifierCallback iIdentifierCallback) {
        this.f148514a = new AtomicReference<>(iIdentifierCallback);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21162yi
    /* JADX INFO: renamed from: a */
    public void mo132823a(@NonNull IParamsCallback.Reason reason, Map<String, C20659g1> map) {
        IIdentifierCallback.Reason reason2;
        IIdentifierCallback andSet = this.f148514a.getAndSet(f148513b);
        int iOrdinal = reason.ordinal();
        if (iOrdinal != 1) {
            reason2 = iOrdinal != 2 ? IIdentifierCallback.Reason.UNKNOWN : IIdentifierCallback.Reason.INVALID_RESPONSE;
        } else {
            reason2 = IIdentifierCallback.Reason.NETWORK;
        }
        andSet.onRequestError(reason2);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21162yi
    public void onReceive(Map<String, C20659g1> map) {
        IIdentifierCallback andSet = this.f148514a.getAndSet(f148513b);
        HashMap map2 = new HashMap();
        for (Map.Entry<String, C20659g1> entry : map.entrySet()) {
            map2.put(entry.getKey(), entry.getValue().f147420a);
        }
        andSet.onReceive(map2);
    }
}
