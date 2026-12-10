package androidx.media3.extractor.metadata.emsg;

import androidx.media3.common.util.UnstableApi;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes14.dex */
@UnstableApi
public final class EventMessageEncoder {

    /* JADX INFO: renamed from: a */
    private final ByteArrayOutputStream f44288a;

    /* JADX INFO: renamed from: b */
    private final DataOutputStream f44289b;

    public EventMessageEncoder() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        this.f44288a = byteArrayOutputStream;
        this.f44289b = new DataOutputStream(byteArrayOutputStream);
    }

    /* JADX INFO: renamed from: b */
    private static void m37474b(DataOutputStream dataOutputStream, String str) throws IOException {
        dataOutputStream.writeBytes(str);
        dataOutputStream.writeByte(0);
    }

    /* JADX INFO: renamed from: a */
    public byte[] m37475a(EventMessage eventMessage) {
        this.f44288a.reset();
        try {
            m37474b(this.f44289b, eventMessage.f44282b);
            String str = eventMessage.f44283c;
            if (str == null) {
                str = "";
            }
            m37474b(this.f44289b, str);
            this.f44289b.writeLong(eventMessage.f44284d);
            this.f44289b.writeLong(eventMessage.f44285f);
            this.f44289b.write(eventMessage.f44286g);
            this.f44289b.flush();
            return this.f44288a.toByteArray();
        } catch (IOException e3) {
            throw new RuntimeException(e3);
        }
    }
}
