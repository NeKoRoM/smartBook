package com.yandex.metrica.impl.p356ob;

import android.net.Uri;
import android.util.Base64;
import androidx.annotation.NonNull;
import com.json.C13293am;
import java.net.Socket;
import java.util.HashMap;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Qh */
/* JADX INFO: loaded from: classes8.dex */
class C20261Qh extends AbstractC20511ai {

    /* JADX INFO: renamed from: f */
    @NonNull
    private final String f145978f;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Qh$a */
    class a extends HashMap<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ byte[] f145979a;

        a(C20261Qh c20261Qh, byte[] bArr) {
            this.f145979a = bArr;
            put("Content-Type", "text/plain; charset=utf-8");
            put("Access-Control-Allow-Origin", "*");
            put("Access-Control-Allow-Methods", C13293am.f99294a);
            put("Content-Length", String.valueOf(bArr.length));
        }
    }

    C20261Qh(@NonNull Socket socket, @NonNull Uri uri, @NonNull InterfaceC20676gi interfaceC20676gi, @NonNull C19962Ei c19962Ei, @NonNull String str, @NonNull C20703hi c20703hi) {
        super(socket, uri, interfaceC20676gi, c19962Ei, c20703hi);
        this.f145978f = str;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20511ai
    /* JADX INFO: renamed from: a */
    public void mo131024a() {
        try {
            byte[] bArrEncode = Base64.encode(new C20681gn().m132199a(this.f145978f.getBytes()), 0);
            m131790a("HTTP/1.1 200 OK", new a(this, bArrEncode), bArrEncode);
        } catch (Throwable unused) {
        }
    }
}
