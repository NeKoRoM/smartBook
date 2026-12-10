package com.yandex.mobile.ads.impl;

import com.monetization.ads.exo.metadata.emsg.EventMessage;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes14.dex */
public final class l20 {

    /* JADX INFO: renamed from: a */
    private final ByteArrayOutputStream f154868a;

    /* JADX INFO: renamed from: b */
    private final DataOutputStream f154869b;

    public l20() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        this.f154868a = byteArrayOutputStream;
        this.f154869b = new DataOutputStream(byteArrayOutputStream);
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m138368a(EventMessage eventMessage) {
        this.f154868a.reset();
        try {
            DataOutputStream dataOutputStream = this.f154869b;
            dataOutputStream.writeBytes(eventMessage.f127497b);
            dataOutputStream.writeByte(0);
            String str = eventMessage.f127498c;
            if (str == null) {
                str = "";
            }
            DataOutputStream dataOutputStream2 = this.f154869b;
            dataOutputStream2.writeBytes(str);
            dataOutputStream2.writeByte(0);
            this.f154869b.writeLong(eventMessage.f127499d);
            this.f154869b.writeLong(eventMessage.f127500e);
            this.f154869b.write(eventMessage.f127501f);
            this.f154869b.flush();
            return this.f154868a.toByteArray();
        } catch (IOException e3) {
            throw new RuntimeException(e3);
        }
    }
}
