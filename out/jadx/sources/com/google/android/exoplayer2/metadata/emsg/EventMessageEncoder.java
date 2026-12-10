package com.google.android.exoplayer2.metadata.emsg;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class EventMessageEncoder {

    /* JADX INFO: renamed from: a */
    private final ByteArrayOutputStream f76568a;

    /* JADX INFO: renamed from: b */
    private final DataOutputStream f76569b;

    public EventMessageEncoder() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        this.f76568a = byteArrayOutputStream;
        this.f76569b = new DataOutputStream(byteArrayOutputStream);
    }

    /* JADX INFO: renamed from: b */
    private static void m70294b(DataOutputStream dataOutputStream, String str) throws IOException {
        dataOutputStream.writeBytes(str);
        dataOutputStream.writeByte(0);
    }

    /* JADX INFO: renamed from: a */
    public byte[] m70295a(EventMessage eventMessage) {
        this.f76568a.reset();
        try {
            m70294b(this.f76569b, eventMessage.f76562b);
            String str = eventMessage.f76563c;
            if (str == null) {
                str = "";
            }
            m70294b(this.f76569b, str);
            this.f76569b.writeLong(eventMessage.f76564d);
            this.f76569b.writeLong(eventMessage.f76565f);
            this.f76569b.write(eventMessage.f76566g);
            this.f76569b.flush();
            return this.f76568a.toByteArray();
        } catch (IOException e3) {
            throw new RuntimeException(e3);
        }
    }
}
