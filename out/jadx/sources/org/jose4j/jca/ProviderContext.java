package org.jose4j.jca;

import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;

/* JADX INFO: loaded from: classes8.dex */
public class ProviderContext {

    /* JADX INFO: renamed from: a */
    private SecureRandom f186286a;

    /* JADX INFO: renamed from: b */
    private Context f186287b = new Context();

    /* JADX INFO: renamed from: c */
    private Context f186288c = new Context();

    /* JADX INFO: loaded from: classes11.dex */
    public class Context {

        /* JADX INFO: renamed from: a */
        private String f186289a;

        /* JADX INFO: renamed from: b */
        private String f186290b;

        /* JADX INFO: renamed from: c */
        private String f186291c;

        /* JADX INFO: renamed from: d */
        private SignatureAlgorithmOverride f186292d;

        /* JADX INFO: renamed from: e */
        private String f186293e;

        public Context() {
        }

        /* JADX INFO: renamed from: e */
        private String m163836e(String str) {
            return str == null ? this.f186289a : str;
        }

        /* JADX INFO: renamed from: a */
        public String m163837a() {
            return m163836e(this.f186290b);
        }

        /* JADX INFO: renamed from: b */
        public String m163838b() {
            return m163836e(this.f186293e);
        }

        /* JADX INFO: renamed from: c */
        public SignatureAlgorithmOverride m163839c() {
            return this.f186292d;
        }

        /* JADX INFO: renamed from: d */
        public String m163840d() {
            return m163836e(this.f186291c);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static class SignatureAlgorithmOverride {

        /* JADX INFO: renamed from: a */
        private String f186295a;

        /* JADX INFO: renamed from: b */
        private AlgorithmParameterSpec f186296b;

        /* JADX INFO: renamed from: a */
        public String m163841a() {
            return this.f186295a;
        }

        /* JADX INFO: renamed from: b */
        public AlgorithmParameterSpec m163842b() {
            return this.f186296b;
        }
    }

    /* JADX INFO: renamed from: a */
    public Context m163833a() {
        return this.f186288c;
    }

    /* JADX INFO: renamed from: b */
    public SecureRandom m163834b() {
        return this.f186286a;
    }

    /* JADX INFO: renamed from: c */
    public Context m163835c() {
        return this.f186287b;
    }
}
