package com.google.firebase.database.tubesock;

/* JADX INFO: loaded from: classes3.dex */
public class WebSocketMessage {

    /* JADX INFO: renamed from: a */
    private byte[] f90897a;

    /* JADX INFO: renamed from: b */
    private String f90898b;

    /* JADX INFO: renamed from: c */
    private byte f90899c = 1;

    public WebSocketMessage(String str) {
        this.f90898b = str;
    }

    public WebSocketMessage(byte[] bArr) {
        this.f90897a = bArr;
    }

    /* JADX INFO: renamed from: a */
    public String m84917a() {
        return this.f90898b;
    }
}
