package com.fingerprintjs.android.fingerprint.info_providers;

import android.os.Build;
import com.fingerprintjs.android.fingerprint.tools.ExceptionSafeExecutorKt;
import com.fingerprintjs.android.fingerprint.tools.parsers.CpuInfoParserKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p400io.FilesKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0007J\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/info_providers/CpuInfoProviderImpl;", "Lcom/fingerprintjs/android/fingerprint/info_providers/CpuInfoProvider;", "<init>", "()V", "", "", "g", "()Ljava/util/Map;", "Lcom/fingerprintjs/android/fingerprint/info_providers/CpuInfo;", "h", "()Lcom/fingerprintjs/android/fingerprint/info_providers/CpuInfo;", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "", "c", "()I", "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CpuInfoProviderImpl implements CpuInfoProvider {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public final Map m66230g() {
        HashMap map = new HashMap();
        Scanner scanner = new Scanner(new File("/proc/cpuinfo"));
        while (scanner.hasNextLine()) {
            String strNextLine = scanner.nextLine();
            Intrinsics.m151743i(strNextLine, "s.nextLine()");
            List listO0 = StringsKt.m157995O0(strNextLine, new String[]{": "}, false, 0, 6, null);
            if (listO0.size() > 1) {
                String str = (String) listO0.get(0);
                int length = str.length() - 1;
                int i3 = 0;
                boolean z2 = false;
                while (i3 <= length) {
                    boolean z3 = Intrinsics.m151746l(str.charAt(!z2 ? i3 : length), 32) <= 0;
                    if (z2) {
                        if (!z3) {
                            break;
                        }
                        length--;
                    } else if (z3) {
                        i3++;
                    } else {
                        z2 = true;
                    }
                }
                String string = str.subSequence(i3, length + 1).toString();
                String str2 = (String) listO0.get(1);
                int length2 = str2.length() - 1;
                int i4 = 0;
                boolean z4 = false;
                while (i4 <= length2) {
                    boolean z5 = Intrinsics.m151746l(str2.charAt(!z4 ? i4 : length2), 32) <= 0;
                    if (z4) {
                        if (!z5) {
                            break;
                        }
                        length2--;
                    } else if (z5) {
                        i4++;
                    } else {
                        z4 = true;
                    }
                }
                map.put(string, str2.subSequence(i4, length2 + 1).toString());
            }
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public final CpuInfo m66231h() {
        return CpuInfoParserKt.m66483a(FilesKt.m151503i(new File("/proc/cpuinfo"), null, 1, null));
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.CpuInfoProvider
    /* JADX INFO: renamed from: a */
    public Map mo66224a() {
        return (Map) ExceptionSafeExecutorKt.m66378a(new Function0<Map<String, ? extends String>>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.CpuInfoProviderImpl$cpuInfo$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Map invoke() {
                return this.f72166g.m66230g();
            }
        }, MapsKt.m151206k());
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.CpuInfoProvider
    /* JADX INFO: renamed from: b */
    public String mo66225b() {
        return (String) ExceptionSafeExecutorKt.m66378a(new Function0<String>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.CpuInfoProviderImpl$abiType$1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                String str = Build.SUPPORTED_ABIS[0];
                Intrinsics.m151743i(str, "Build.SUPPORTED_ABIS[0]");
                return str;
            }
        }, "");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.CpuInfoProvider
    /* JADX INFO: renamed from: c */
    public int mo66226c() {
        return ((Number) ExceptionSafeExecutorKt.m66378a(new Function0<Integer>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.CpuInfoProviderImpl$coresCount$1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Integer invoke() {
                return Integer.valueOf(Runtime.getRuntime().availableProcessors());
            }
        }, 0)).intValue();
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.CpuInfoProvider
    /* JADX INFO: renamed from: d */
    public CpuInfo mo66227d() {
        return (CpuInfo) ExceptionSafeExecutorKt.m66378a(new Function0<CpuInfo>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.CpuInfoProviderImpl$cpuInfoV2$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CpuInfo invoke() {
                return this.f72167g.m66231h();
            }
        }, CpuInfo.INSTANCE.m66223a());
    }
}
