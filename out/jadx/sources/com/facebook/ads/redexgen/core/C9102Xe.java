package com.facebook.ads.redexgen.core;

import android.net.Uri;
import com.facebook.ads.internal.exoplayer2.thirdparty.offline.DownloadAction;
import java.io.DataInputStream;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xe */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9102Xe extends DownloadAction.Deserializer {
    public C9102Xe(String str, int i3) {
        super(str, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.internal.exoplayer2.thirdparty.offline.DownloadAction.Deserializer
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final C9101Xd A01(int i3, DataInputStream dataInputStream) throws IOException {
        Uri uri = Uri.parse(dataInputStream.readUTF());
        boolean z2 = dataInputStream.readBoolean();
        byte[] bArr = new byte[dataInputStream.readInt()];
        dataInputStream.readFully(bArr);
        return new C9101Xd(uri, z2, bArr, dataInputStream.readBoolean() ? dataInputStream.readUTF() : null);
    }
}
