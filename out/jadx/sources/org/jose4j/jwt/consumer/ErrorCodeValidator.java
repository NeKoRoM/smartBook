package org.jose4j.jwt.consumer;

import com.json.C14170v8;

/* JADX INFO: loaded from: classes14.dex */
public interface ErrorCodeValidator {

    /* JADX INFO: loaded from: classes3.dex */
    public static class Error {

        /* JADX INFO: renamed from: a */
        private int f186445a;

        /* JADX INFO: renamed from: b */
        private String f186446b;

        public Error(int i3, String str) {
            this.f186445a = i3;
            this.f186446b = str;
        }

        public String toString() {
            return C14170v8.i.f104246d + this.f186445a + "] " + this.f186446b;
        }
    }
}
