package com.fingerprintjs.android.fingerprint.device_id_providers;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0010\u0012\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "([B)Ljava/lang/String;", "fingerprint_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class MediaDrmIdProviderKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final String m65873b(byte[] bArr) {
        return ArraysKt.m150944L0(bArr, "", null, null, 0, null, new Function1<Byte, CharSequence>() { // from class: com.fingerprintjs.android.fingerprint.device_id_providers.MediaDrmIdProviderKt$toHexString$1
            /* JADX INFO: renamed from: b */
            public final CharSequence m65874b(byte b3) {
                String str = String.format("%02x", Byte.valueOf(b3));
                Intrinsics.m151743i(str, "format(\"%02x\", it)");
                return str;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m65874b(((Number) obj).byteValue());
            }
        }, 30, null);
    }
}
