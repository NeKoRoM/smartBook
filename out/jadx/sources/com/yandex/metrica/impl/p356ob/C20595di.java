package com.yandex.metrica.impl.p356ob;

import android.net.Uri;
import androidx.annotation.NonNull;
import java.net.Socket;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.di */
/* JADX INFO: loaded from: classes4.dex */
public class C20595di extends AbstractC20511ai {
    C20595di(@NonNull Socket socket, @NonNull Uri uri, @NonNull InterfaceC20676gi interfaceC20676gi, @NonNull C19962Ei c19962Ei, @NonNull C20703hi c20703hi) {
        super(socket, uri, interfaceC20676gi, c19962Ei, c20703hi);
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20511ai
    /* JADX INFO: renamed from: a */
    void mo131024a() throws Throwable {
        Set<String> queryParameterNames = this.f147024d.getQueryParameterNames();
        HashMap map = new HashMap();
        for (String str : queryParameterNames) {
            map.put(str, this.f147024d.getQueryParameter(str));
        }
        map.remove("t");
        m131790a("HTTP/1.1 200 OK", new HashMap(), new byte[0]);
        ((RunnableC20757ji) this.f147022b).m132371a(map, this.f147021a.getLocalPort(), this.f147025e);
    }
}
