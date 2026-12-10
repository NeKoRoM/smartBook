package androidx.p504lifecycle;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m150671d2 = {"X", "kotlin.jvm.PlatformType", "value", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;)V"}, m150672k = 3, m150673mv = {1, 8, 0})
final class Transformations$distinctUntilChanged$1 extends Lambda implements Function1<Object, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ MediatorLiveData f38353g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Ref.BooleanRef f38354h;

    /* JADX INFO: renamed from: b */
    public final void m31465b(Object obj) {
        Object objM31377f = this.f38353g.m31377f();
        if (this.f38354h.f175962b || ((objM31377f == null && obj != null) || !(objM31377f == null || Intrinsics.m151739e(objM31377f, obj)))) {
            this.f38354h.f175962b = false;
            this.f38353g.mo31384o(obj);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m31465b(obj);
        return Unit.f175455a;
    }
}
