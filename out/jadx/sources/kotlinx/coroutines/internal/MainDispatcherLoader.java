package kotlinx.coroutines.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\n"}, m150671d2 = {"Lkotlinx/coroutines/internal/MainDispatcherLoader;", "", "<init>", "()V", "Lkotlinx/coroutines/MainCoroutineDispatcher;", "a", "()Lkotlinx/coroutines/MainCoroutineDispatcher;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlinx/coroutines/MainCoroutineDispatcher;", "dispatcher", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MainDispatcherLoader {

    /* JADX INFO: renamed from: a */
    public static final MainDispatcherLoader f182262a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final MainCoroutineDispatcher dispatcher;

    static {
        MainDispatcherLoader mainDispatcherLoader = new MainDispatcherLoader();
        f182262a = mainDispatcherLoader;
        SystemPropsKt.m159517f("kotlinx.coroutines.fast.service.loader", true);
        dispatcher = mainDispatcherLoader.m159482a();
    }

    private MainDispatcherLoader() {
    }

    /* JADX INFO: renamed from: a */
    private final MainCoroutineDispatcher m159482a() {
        Object next;
        MainCoroutineDispatcher mainCoroutineDispatcherM159487e;
        try {
            List listO = SequencesKt.m157807O(SequencesKt.m157779c(ServiceLoader.load(MainDispatcherFactory.class, MainDispatcherFactory.class.getClassLoader()).iterator()));
            Iterator it = listO.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int iMo158667a = ((MainDispatcherFactory) next).mo158667a();
                    do {
                        Object next2 = it.next();
                        int iMo158667a2 = ((MainDispatcherFactory) next2).mo158667a();
                        if (iMo158667a < iMo158667a2) {
                            next = next2;
                            iMo158667a = iMo158667a2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            MainDispatcherFactory mainDispatcherFactory = (MainDispatcherFactory) next;
            if (mainDispatcherFactory != null && (mainCoroutineDispatcherM159487e = MainDispatchersKt.m159487e(mainDispatcherFactory, listO)) != null) {
                return mainCoroutineDispatcherM159487e;
            }
            return MainDispatchersKt.m159484b(null, null, 3, null);
        } catch (Throwable th) {
            return MainDispatchersKt.m159484b(th, null, 2, null);
        }
    }
}
