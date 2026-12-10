package org.koin.ext;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.koin.p423mp.KoinPlatformTools;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0004\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000¢\u0006\u0004\b\u0004\u0010\u0003\"$\u0010\u0007\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0000\u0012\u0004\u0012\u00020\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0006¨\u0006\b"}, m150671d2 = {"Lkotlin/reflect/KClass;", "", "a", "(Lkotlin/reflect/KClass;)Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "Ljava/util/Map;", "classNames", "koin-core"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class KClassExtKt {

    /* JADX INFO: renamed from: a */
    private static final Map f187474a = KoinPlatformTools.f187486a.m165221g();

    /* JADX INFO: renamed from: a */
    public static final String m165208a(KClass kClass) {
        Intrinsics.m151744j(kClass, "<this>");
        String str = (String) f187474a.get(kClass);
        return str == null ? m165209b(kClass) : str;
    }

    /* JADX INFO: renamed from: b */
    public static final String m165209b(KClass kClass) {
        Intrinsics.m151744j(kClass, "<this>");
        String strM165219e = KoinPlatformTools.f187486a.m165219e(kClass);
        f187474a.put(kClass, strM165219e);
        return strM165219e;
    }
}
