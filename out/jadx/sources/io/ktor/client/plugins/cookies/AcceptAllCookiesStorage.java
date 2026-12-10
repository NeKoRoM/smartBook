package io.ktor.client.plugins.cookies;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.http.Cookie;
import io.ktor.http.Url;
import io.ktor.util.date.DateJvmKt;
import io.ktor.util.date.GMTDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.atomicfu.AtomicLong;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\n\u001a\u00020\tH\u0096@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\fH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0003R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001f"}, m150671d2 = {"Lio/ktor/client/plugins/cookies/AcceptAllCookiesStorage;", "Lio/ktor/client/plugins/cookies/CookiesStorage;", "<init>", "()V", "", "timestamp", "", "a", "(J)V", "Lio/ktor/http/Url;", IronSourceConstants.REQUEST_URL, "", "Lio/ktor/http/Cookie;", "P0", "(Lio/ktor/http/Url;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cookie", "S1", "(Lio/ktor/http/Url;Lio/ktor/http/Cookie;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "container", "Lkotlinx/atomicfu/AtomicLong;", "c", "Lkotlinx/atomicfu/AtomicLong;", "oldestCookie", "Lkotlinx/coroutines/sync/Mutex;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlinx/coroutines/sync/Mutex;", "mutex", "ktor-client-core"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AcceptAllCookiesStorage implements CookiesStorage {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List container = new ArrayList();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final AtomicLong oldestCookie = AtomicFU.m158221e(0);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Mutex mutex = MutexKt.m159734b(false, 1, null);

    /* JADX INFO: renamed from: a */
    private final void m146580a(final long timestamp) {
        CollectionsKt.m151068M(this.container, new Function1<Cookie, Boolean>() { // from class: io.ktor.client.plugins.cookies.AcceptAllCookiesStorage$cleanup$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Cookie cookie) {
                Intrinsics.m151744j(cookie, "cookie");
                GMTDate expires = cookie.getExpires();
                if (expires != null) {
                    return Boolean.valueOf(expires.getTimestamp() < timestamp);
                }
                return Boolean.FALSE;
            }
        });
        Iterator it = this.container.iterator();
        long jMin = Long.MAX_VALUE;
        while (it.hasNext()) {
            GMTDate expires = ((Cookie) it.next()).getExpires();
            if (expires != null) {
                jMin = Math.min(jMin, expires.getTimestamp());
            }
        }
        this.oldestCookie.m158236d(jMin);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.client.plugins.cookies.CookiesStorage
    /* JADX INFO: renamed from: P0 */
    public Object mo146581P0(Url url, Continuation continuation) {
        AcceptAllCookiesStorage$get$1 acceptAllCookiesStorage$get$1;
        AcceptAllCookiesStorage acceptAllCookiesStorage;
        Url url2;
        Mutex mutex;
        if (continuation instanceof AcceptAllCookiesStorage$get$1) {
            acceptAllCookiesStorage$get$1 = (AcceptAllCookiesStorage$get$1) continuation;
            int i3 = acceptAllCookiesStorage$get$1.f167225q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                acceptAllCookiesStorage$get$1.f167225q = i3 - Integer.MIN_VALUE;
            } else {
                acceptAllCookiesStorage$get$1 = new AcceptAllCookiesStorage$get$1(this, continuation);
            }
        } else {
            acceptAllCookiesStorage$get$1 = new AcceptAllCookiesStorage$get$1(this, continuation);
        }
        Object obj = acceptAllCookiesStorage$get$1.f167223o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = acceptAllCookiesStorage$get$1.f167225q;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            Mutex mutex2 = this.mutex;
            acceptAllCookiesStorage$get$1.f167220l = this;
            acceptAllCookiesStorage$get$1.f167221m = url;
            acceptAllCookiesStorage$get$1.f167222n = mutex2;
            acceptAllCookiesStorage$get$1.f167225q = 1;
            if (mutex2.mo159705d(null, acceptAllCookiesStorage$get$1) == objF) {
                return objF;
            }
            acceptAllCookiesStorage = this;
            url2 = url;
            mutex = mutex2;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutex = (Mutex) acceptAllCookiesStorage$get$1.f167222n;
            url2 = (Url) acceptAllCookiesStorage$get$1.f167221m;
            acceptAllCookiesStorage = (AcceptAllCookiesStorage) acceptAllCookiesStorage$get$1.f167220l;
            ResultKt.m150695b(obj);
        }
        try {
            GMTDate gMTDateM148200c = DateJvmKt.m148200c(null, 1, null);
            if (gMTDateM148200c.getTimestamp() >= acceptAllCookiesStorage.oldestCookie.getValue()) {
                acceptAllCookiesStorage.m146580a(gMTDateM148200c.getTimestamp());
            }
            List list = acceptAllCookiesStorage.container;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (CookiesStorageKt.m146586b((Cookie) obj2, url2)) {
                    arrayList.add(obj2);
                }
            }
            return arrayList;
        } finally {
            mutex.mo159706e(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.client.plugins.cookies.CookiesStorage
    /* JADX INFO: renamed from: S1 */
    public Object mo146582S1(final Url url, final Cookie cookie, Continuation continuation) {
        AcceptAllCookiesStorage$addCookie$1 acceptAllCookiesStorage$addCookie$1;
        Mutex mutex;
        AcceptAllCookiesStorage acceptAllCookiesStorage;
        if (continuation instanceof AcceptAllCookiesStorage$addCookie$1) {
            acceptAllCookiesStorage$addCookie$1 = (AcceptAllCookiesStorage$addCookie$1) continuation;
            int i3 = acceptAllCookiesStorage$addCookie$1.f167216r;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                acceptAllCookiesStorage$addCookie$1.f167216r = i3 - Integer.MIN_VALUE;
            } else {
                acceptAllCookiesStorage$addCookie$1 = new AcceptAllCookiesStorage$addCookie$1(this, continuation);
            }
        } else {
            acceptAllCookiesStorage$addCookie$1 = new AcceptAllCookiesStorage$addCookie$1(this, continuation);
        }
        Object obj = acceptAllCookiesStorage$addCookie$1.f167214p;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = acceptAllCookiesStorage$addCookie$1.f167216r;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            mutex = this.mutex;
            acceptAllCookiesStorage$addCookie$1.f167210l = this;
            acceptAllCookiesStorage$addCookie$1.f167211m = url;
            acceptAllCookiesStorage$addCookie$1.f167212n = cookie;
            acceptAllCookiesStorage$addCookie$1.f167213o = mutex;
            acceptAllCookiesStorage$addCookie$1.f167216r = 1;
            if (mutex.mo159705d(null, acceptAllCookiesStorage$addCookie$1) == objF) {
                return objF;
            }
            acceptAllCookiesStorage = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Mutex mutex2 = (Mutex) acceptAllCookiesStorage$addCookie$1.f167213o;
            cookie = (Cookie) acceptAllCookiesStorage$addCookie$1.f167212n;
            Url url2 = (Url) acceptAllCookiesStorage$addCookie$1.f167211m;
            acceptAllCookiesStorage = (AcceptAllCookiesStorage) acceptAllCookiesStorage$addCookie$1.f167210l;
            ResultKt.m150695b(obj);
            mutex = mutex2;
            url = url2;
        }
        try {
            if (!StringsKt.m158041n0(cookie.getName())) {
                CollectionsKt.m151068M(acceptAllCookiesStorage.container, new Function1<Cookie, Boolean>() { // from class: io.ktor.client.plugins.cookies.AcceptAllCookiesStorage$addCookie$2$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(Cookie it) {
                        Intrinsics.m151744j(it, "it");
                        return Boolean.valueOf(Intrinsics.m151739e(it.getName(), cookie.getName()) && CookiesStorageKt.m146586b(it, url));
                    }
                });
                acceptAllCookiesStorage.container.add(CookiesStorageKt.m146585a(cookie, url));
                GMTDate expires = cookie.getExpires();
                if (expires != null) {
                    long timestamp = expires.getTimestamp();
                    if (acceptAllCookiesStorage.oldestCookie.getValue() > timestamp) {
                        acceptAllCookiesStorage.oldestCookie.m158236d(timestamp);
                    }
                }
            }
            Unit unit = Unit.f175455a;
            return Unit.f175455a;
        } finally {
            mutex.mo159706e(null);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
