package com.google.firebase.storage.network.connection;

import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public class HttpURLConnectionFactoryImpl implements HttpURLConnectionFactory {
    @Override // com.google.firebase.storage.network.connection.HttpURLConnectionFactory
    /* JADX INFO: renamed from: a */
    public HttpURLConnection mo87052a(URL url) {
        return (HttpURLConnection) url.openConnection();
    }
}
