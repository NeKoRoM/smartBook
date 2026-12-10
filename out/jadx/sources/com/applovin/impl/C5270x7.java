package com.applovin.impl;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: renamed from: com.applovin.impl.x7 */
/* JADX INFO: loaded from: classes14.dex */
public final class C5270x7 {

    /* JADX INFO: renamed from: a */
    private final ByteArrayOutputStream f60283a;

    /* JADX INFO: renamed from: b */
    private final DataOutputStream f60284b;

    public C5270x7() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        this.f60283a = byteArrayOutputStream;
        this.f60284b = new DataOutputStream(byteArrayOutputStream);
    }

    /* JADX INFO: renamed from: a */
    private static void m53762a(DataOutputStream dataOutputStream, String str) throws IOException {
        dataOutputStream.writeBytes(str);
        dataOutputStream.writeByte(0);
    }

    /* JADX INFO: renamed from: a */
    public byte[] m53763a(C5196v7 c5196v7) {
        this.f60283a.reset();
        try {
            m53762a(this.f60284b, c5196v7.f59812a);
            String str = c5196v7.f59813b;
            if (str == null) {
                str = "";
            }
            m53762a(this.f60284b, str);
            this.f60284b.writeLong(c5196v7.f59814c);
            this.f60284b.writeLong(c5196v7.f59815d);
            this.f60284b.write(c5196v7.f59816f);
            this.f60284b.flush();
            return this.f60283a.toByteArray();
        } catch (IOException e3) {
            throw new RuntimeException(e3);
        }
    }
}
