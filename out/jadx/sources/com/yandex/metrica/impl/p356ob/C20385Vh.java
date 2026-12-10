package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.security.KeyStore;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Vh */
/* JADX INFO: loaded from: classes8.dex */
class C20385Vh implements InterfaceC20649fi {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final File f146578a;

    C20385Vh(@NonNull File file) {
        this.f146578a = file;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20649fi
    @NonNull
    /* JADX INFO: renamed from: a */
    public ServerSocket mo131196a(int i3) throws IOException, InterfaceC20649fi.a {
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            KeyManagerFactory keyManagerFactory = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
            KeyStore keyStore = KeyStore.getInstance("PKCS12");
            keyStore.load(new FileInputStream(this.f146578a), "`0l}%01ny{jl~;|&".toCharArray());
            keyManagerFactory.init(keyStore, "`0l}%01ny{jl~;|&".toCharArray());
            sSLContext.init(keyManagerFactory.getKeyManagers(), null, null);
            return sSLContext.getServerSocketFactory().createServerSocket(i3);
        } catch (Exception e3) {
            throw new InterfaceC20649fi.a("https_open_error", e3);
        }
    }
}
