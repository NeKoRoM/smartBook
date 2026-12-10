package org.koin.p423mp;

import com.applovin.sdk.AppLovinEventTypes;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import org.koin.core.context.GlobalContext;
import org.koin.core.context.KoinContext;
import org.koin.core.logger.Level;
import org.koin.core.logger.Logger;
import org.koin.core.logger.PrintLogger;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u0006\u001a\u00020\u00072\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n¢\u0006\u0004\b\u0006\u0010\fJ\r\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001a2\n\u0010\u001c\u001a\u00060\u0001j\u0002`\u001b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d¢\u0006\u0004\b\u001f\u0010 J%\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010#\"\u0004\b\u0000\u0010!\"\u0004\b\u0001\u0010\"¢\u0006\u0004\b$\u0010%¨\u0006&"}, m150671d2 = {"Lorg/koin/mp/KoinPlatformTools;", "", "<init>", "()V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "", "f", "(Ljava/lang/Exception;)Ljava/lang/String;", "Lkotlin/reflect/KClass;", "kClass", "(Lkotlin/reflect/KClass;)Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/String;", "Lkotlin/LazyThreadSafetyMode;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlin/LazyThreadSafetyMode;", "Lorg/koin/core/logger/Level;", AppLovinEventTypes.USER_COMPLETED_LEVEL, "Lorg/koin/core/logger/Logger;", "c", "(Lorg/koin/core/logger/Level;)Lorg/koin/core/logger/Logger;", "Lorg/koin/core/context/KoinContext;", "a", "()Lorg/koin/core/context/KoinContext;", "R", "Lorg/koin/mp/Lockable;", "lock", "Lkotlin/Function0;", "block", "h", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "K", "V", "", "g", "()Ljava/util/Map;", "koin-core"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class KoinPlatformTools {

    /* JADX INFO: renamed from: a */
    public static final KoinPlatformTools f187486a = new KoinPlatformTools();

    private KoinPlatformTools() {
    }

    /* JADX INFO: renamed from: a */
    public final KoinContext m165215a() {
        return GlobalContext.f187287a;
    }

    /* JADX INFO: renamed from: b */
    public final LazyThreadSafetyMode m165216b() {
        return LazyThreadSafetyMode.SYNCHRONIZED;
    }

    /* JADX INFO: renamed from: c */
    public final Logger m165217c(Level level) {
        Intrinsics.m151744j(level, "level");
        return new PrintLogger(level);
    }

    /* JADX INFO: renamed from: d */
    public final String m165218d() {
        String string = UUID.randomUUID().toString();
        Intrinsics.m151743i(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: e */
    public final String m165219e(KClass kClass) {
        Intrinsics.m151744j(kClass, "kClass");
        String name = JvmClassMappingKt.m151690b(kClass).getName();
        Intrinsics.m151743i(name, "getName(...)");
        return name;
    }

    /* JADX INFO: renamed from: f */
    public final String m165220f(Exception e3) {
        Intrinsics.m151744j(e3, "e");
        StringBuilder sb = new StringBuilder();
        sb.append(e3);
        sb.append("\n\t");
        StackTraceElement[] stackTrace = e3.getStackTrace();
        Intrinsics.m151743i(stackTrace, "getStackTrace(...)");
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTrace) {
            String className = stackTraceElement.getClassName();
            Intrinsics.m151743i(className, "getClassName(...)");
            if (StringsKt.m158007W(className, "sun.reflect", false, 2, null)) {
                break;
            }
            arrayList.add(stackTraceElement);
        }
        sb.append(CollectionsKt.m151091E0(arrayList, "\n\t", null, null, 0, null, null, 62, null));
        return sb.toString();
    }

    /* JADX INFO: renamed from: g */
    public final Map m165221g() {
        return new ConcurrentHashMap();
    }

    /* JADX INFO: renamed from: h */
    public final Object m165222h(Object lock, Function0 block) {
        Object objInvoke;
        Intrinsics.m151744j(lock, "lock");
        Intrinsics.m151744j(block, "block");
        synchronized (lock) {
            objInvoke = block.invoke();
        }
        return objInvoke;
    }
}
