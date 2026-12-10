package org.jsoup.helper;

import java.net.Authenticator;
import java.net.PasswordAuthentication;

/* JADX INFO: loaded from: classes7.dex */
class AuthenticationHandler extends Authenticator {

    /* JADX INFO: renamed from: c */
    static AuthShim f186496c;

    /* JADX INFO: renamed from: a */
    RequestAuthenticator f186497a;

    /* JADX INFO: renamed from: b */
    int f186498b = 0;

    interface AuthShim {
        /* JADX INFO: renamed from: a */
        AuthenticationHandler mo164090a(AuthenticationHandler authenticationHandler);
    }

    /* JADX INFO: loaded from: classes9.dex */
    static class GlobalHandler implements AuthShim {

        /* JADX INFO: renamed from: a */
        static ThreadLocal f186499a = new ThreadLocal();

        static {
            Authenticator.setDefault(new AuthenticationHandler());
        }

        GlobalHandler() {
        }

        @Override // org.jsoup.helper.AuthenticationHandler.AuthShim
        /* JADX INFO: renamed from: a */
        public AuthenticationHandler mo164090a(AuthenticationHandler authenticationHandler) {
            return (AuthenticationHandler) f186499a.get();
        }
    }

    static {
        try {
            f186496c = (AuthShim) Class.forName("org.jsoup.helper.RequestAuthHandler").getConstructor(null).newInstance(null);
        } catch (ClassNotFoundException unused) {
            f186496c = new GlobalHandler();
        } catch (Exception e3) {
            throw new IllegalStateException(e3);
        }
    }

    AuthenticationHandler() {
    }

    @Override // java.net.Authenticator
    public final PasswordAuthentication getPasswordAuthentication() {
        AuthenticationHandler authenticationHandlerMo164090a = f186496c.mo164090a(this);
        if (authenticationHandlerMo164090a == null) {
            return null;
        }
        int i3 = authenticationHandlerMo164090a.f186498b + 1;
        authenticationHandlerMo164090a.f186498b = i3;
        if (i3 > 5 || authenticationHandlerMo164090a.f186497a == null) {
            return null;
        }
        return authenticationHandlerMo164090a.f186497a.m164092a(new RequestAuthenticator.Context(getRequestingURL(), getRequestorType(), getRequestingPrompt()));
    }
}
