package androidx.collection;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\t\u001a\u00020\b\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u00012\b\u0010\u0007\u001a\u0004\u0018\u00018\u0001H\n¢\u0006\u0004\b\t\u0010\n"}, m150671d2 = {"", "K", "V", "", "<anonymous parameter 0>", "<anonymous parameter 1>", "<anonymous parameter 2>", "<anonymous parameter 3>", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V"}, m150672k = 3, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class LruCacheKt$lruCache$3 extends Lambda implements Function4 {

    /* JADX INFO: renamed from: g */
    public static final LruCacheKt$lruCache$3 f4024g = new LruCacheKt$lruCache$3();

    public LruCacheKt$lruCache$3() {
        super(4);
    }

    /* JADX INFO: renamed from: b */
    public final void m2345b(boolean z2, Object obj, Object obj2, Object obj3) {
        Intrinsics.m151744j(obj, "<anonymous parameter 1>");
        Intrinsics.m151744j(obj2, "<anonymous parameter 2>");
    }

    @Override // kotlin.jvm.functions.Function4
    /* JADX INFO: renamed from: z */
    public /* bridge */ /* synthetic */ Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
        m2345b(((Boolean) obj).booleanValue(), obj2, obj3, obj4);
        return Unit.f175455a;
    }
}
