package com.bykv.p040vk.openvk.preload.geckox.buffer.p069a;

import com.bykv.p040vk.openvk.preload.geckox.buffer.InterfaceC5601a;
import com.bykv.p040vk.openvk.preload.geckox.logger.GeckoLogger;
import java.io.File;
import java.io.IOException;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.buffer.a.a */
/* JADX INFO: loaded from: classes.dex */
public final class C5602a {
    /* JADX INFO: renamed from: a */
    public static InterfaceC5601a m56036a(File file, long j3) throws IOException {
        InterfaceC5601a interfaceC5601aM56037b = m56037b(file, j3);
        GeckoLogger.m56087d("gecko-debug-tag", "buffer type:" + interfaceC5601aM56037b.getClass());
        return interfaceC5601aM56037b;
    }

    /* JADX INFO: renamed from: b */
    private static InterfaceC5601a m56037b(File file, long j3) throws IOException {
        if (j3 <= 0) {
            try {
                return new C5603b(file);
            } catch (Exception e3) {
                throw new IOException("create FileBuffer failed! file:" + file.getAbsolutePath() + " caused by:" + e3.getMessage(), e3);
            }
        }
        try {
            return new C5604c(j3, file);
        } catch (Exception e4) {
            throw new RuntimeException("create random access file failed! file:" + file.getAbsolutePath() + " caused by:" + e4.getMessage(), e4);
        }
    }
}
