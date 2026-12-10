package com.bytedance.sdk.component.p138wN.p140tN.YFl.YFl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes3.dex */
final class AlY {
    static final Charset YFl = Charset.forName(C16907C.ASCII_NAME);

    /* JADX INFO: renamed from: Sg */
    static final Charset f64835Sg = Charset.forName(C16907C.UTF8_NAME);

    static void YFl(File file) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            throw new IOException("not a readable directory: ".concat(String.valueOf(file)));
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                YFl(file2);
            }
            if (!file2.delete()) {
                throw new IOException("failed to delete file: ".concat(String.valueOf(file2)));
            }
        }
    }
}
