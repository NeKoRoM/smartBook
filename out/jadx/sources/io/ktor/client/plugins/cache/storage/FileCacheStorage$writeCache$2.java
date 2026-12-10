package io.ktor.client.plugins.cache.storage;

import io.ktor.utils.p391io.ByteChannel;
import io.ktor.utils.p391io.ByteChannelKt;
import io.ktor.utils.p391io.core.CloseableJVMKt;
import io.ktor.utils.p391io.jvm.javaio.WritingKt;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import okio.Segment;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.cache.storage.FileCacheStorage$writeCache$2", m151441f = "FileCacheStorage.kt", m151442l = {185, 94}, m151443m = "invokeSuspend")
final class FileCacheStorage$writeCache$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Long>, Object> {

    /* JADX INFO: renamed from: l */
    Object f167158l;

    /* JADX INFO: renamed from: m */
    Object f167159m;

    /* JADX INFO: renamed from: n */
    Object f167160n;

    /* JADX INFO: renamed from: o */
    Object f167161o;

    /* JADX INFO: renamed from: p */
    int f167162p;

    /* JADX INFO: renamed from: q */
    int f167163q;

    /* JADX INFO: renamed from: r */
    private /* synthetic */ Object f167164r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ FileCacheStorage f167165s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ String f167166t;

    /* JADX INFO: renamed from: u */
    final /* synthetic */ List f167167u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileCacheStorage$writeCache$2(FileCacheStorage fileCacheStorage, String str, List list, Continuation continuation) {
        super(2, continuation);
        this.f167165s = fileCacheStorage;
        this.f167166t = str;
        this.f167167u = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FileCacheStorage$writeCache$2 fileCacheStorage$writeCache$2 = new FileCacheStorage$writeCache$2(this.f167165s, this.f167166t, this.f167167u, continuation);
        fileCacheStorage$writeCache$2.f167164r = obj;
        return fileCacheStorage$writeCache$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((FileCacheStorage$writeCache$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [kotlinx.coroutines.sync.Mutex] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        ?? r10;
        CoroutineScope coroutineScope;
        FileCacheStorage fileCacheStorage;
        String str;
        List list;
        CoroutineScope coroutineScope2;
        ByteChannel byteChannelM148489c;
        BufferedOutputStream bufferedOutputStream;
        Closeable closeable;
        Throwable th;
        ?? r2;
        Object objM149171b;
        ?? r3;
        Closeable closeable2;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f167163q;
        ?? r4 = 2;
        try {
            try {
                try {
                    try {
                        if (i3 != 0) {
                            if (i3 == 1) {
                                list = (List) this.f167161o;
                                str = (String) this.f167160n;
                                fileCacheStorage = (FileCacheStorage) this.f167159m;
                                Mutex mutex = (Mutex) this.f167158l;
                                coroutineScope = (CoroutineScope) this.f167164r;
                                ResultKt.m150695b(obj);
                                r10 = mutex;
                            } else {
                                if (i3 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                closeable2 = (Closeable) this.f167158l;
                                Mutex mutex2 = (Mutex) this.f167164r;
                                try {
                                    ResultKt.m150695b(obj);
                                    closeable = closeable2;
                                    objM149171b = obj;
                                    r3 = mutex2;
                                } catch (Throwable th2) {
                                    th = th2;
                                    r4 = mutex2;
                                    try {
                                        closeable2.close();
                                        throw th;
                                    } catch (Throwable th3) {
                                        try {
                                            CloseableJVMKt.m148842a(th, th3);
                                            throw th;
                                        } catch (Throwable th4) {
                                            throw th4;
                                        }
                                    }
                                }
                            }
                            try {
                                long jLongValue = ((Number) objM149171b).longValue();
                                closeable.close();
                                Long lM151438f = Boxing.m151438f(jLongValue);
                                r3.mo159706e(null);
                                return lM151438f;
                            } catch (Throwable th5) {
                                th = th5;
                                r2 = r3;
                                closeable2 = closeable;
                                r4 = r2;
                                closeable2.close();
                                throw th;
                            }
                        }
                        ResultKt.m150695b(obj);
                        coroutineScope = (CoroutineScope) this.f167164r;
                        Mutex mutex3 = (Mutex) this.f167165s.mutexes.m148187b(this.f167166t, new Function0<Mutex>() { // from class: io.ktor.client.plugins.cache.storage.FileCacheStorage$writeCache$2$mutex$1
                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Mutex invoke() {
                                return MutexKt.m159734b(false, 1, null);
                            }
                        });
                        fileCacheStorage = this.f167165s;
                        str = this.f167166t;
                        List list2 = this.f167167u;
                        this.f167164r = coroutineScope;
                        this.f167158l = mutex3;
                        this.f167159m = fileCacheStorage;
                        this.f167160n = str;
                        this.f167161o = list2;
                        this.f167163q = 1;
                        if (mutex3.mo159705d(null, this) == objF) {
                            return objF;
                        }
                        r10 = mutex3;
                        list = list2;
                        objM149171b = WritingKt.m149171b(byteChannelM148489c, bufferedOutputStream, 0L, this, 2, null);
                        if (objM149171b == objF) {
                            return objF;
                        }
                        r3 = r10;
                        long jLongValue2 = ((Number) objM149171b).longValue();
                        closeable.close();
                        Long lM151438f2 = Boxing.m151438f(jLongValue2);
                        r3.mo159706e(null);
                        return lM151438f2;
                    } catch (Throwable th6) {
                        th = th6;
                        th = th;
                        r2 = r10;
                        closeable2 = closeable;
                        r4 = r2;
                        closeable2.close();
                        throw th;
                    }
                    BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new FileCacheStorage$writeCache$2$1$1$1(byteChannelM148489c, list, fileCacheStorage, null), 3, null);
                    this.f167164r = r10;
                    this.f167158l = bufferedOutputStream;
                    this.f167159m = null;
                    this.f167160n = null;
                    this.f167161o = null;
                    this.f167162p = 0;
                    this.f167163q = 2;
                    closeable = bufferedOutputStream;
                } catch (Throwable th7) {
                    th = th7;
                    closeable = bufferedOutputStream;
                }
                byteChannelM148489c = ByteChannelKt.m148489c(false, 1, null);
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(new File(fileCacheStorage.directory, str)), Segment.SIZE);
            } catch (Throwable th8) {
                th = th8;
                r10.mo159706e(null);
                throw th;
            }
            coroutineScope2 = coroutineScope;
        } catch (Throwable th9) {
            th = th9;
            r10 = r4;
        }
    }
}
