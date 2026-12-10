package com.applovin.sdk;

/* JADX INFO: loaded from: classes10.dex */
public interface AppLovinCmpError {

    /* JADX INFO: loaded from: classes.dex */
    public enum Code {
        UNSPECIFIED(-1),
        INTEGRATION_ERROR(1),
        FORM_UNAVAILABLE(2),
        FORM_NOT_REQUIRED(3);


        /* JADX INFO: renamed from: a */
        private final int f61073a;

        Code(int i3) {
            this.f61073a = i3;
        }

        public int getValue() {
            return this.f61073a;
        }
    }

    int getCmpCode();

    String getCmpMessage();

    Code getCode();

    String getMessage();
}
