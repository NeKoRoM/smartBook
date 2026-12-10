package org.jsoup.helper;

import java.net.Authenticator;
import java.net.PasswordAuthentication;
import java.net.URL;

/* JADX INFO: loaded from: classes6.dex */
@FunctionalInterface
public interface RequestAuthenticator {

    /* JADX INFO: loaded from: classes5.dex */
    public static class Context {

        /* JADX INFO: renamed from: a */
        private final URL f186510a;

        /* JADX INFO: renamed from: b */
        private final Authenticator.RequestorType f186511b;

        /* JADX INFO: renamed from: c */
        private final String f186512c;

        Context(URL url, Authenticator.RequestorType requestorType, String str) {
            this.f186510a = url;
            this.f186511b = requestorType;
            this.f186512c = str;
        }
    }

    /* JADX INFO: renamed from: a */
    PasswordAuthentication m164092a(Context context);
}
