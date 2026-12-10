package kotlin.reflect.full;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KClass;
import kotlin.reflect.jvm.internal.KClassImpl;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Ljava/lang/reflect/Type;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/reflect/Type;"}, m150672k = 3, m150673mv = {1, 8, 0})
final class KClasses$defaultType$1 extends Lambda implements Function0<Type> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ KClass f176123g;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Type invoke() {
        return ((KClassImpl) this.f176123g).getJClass();
    }
}
