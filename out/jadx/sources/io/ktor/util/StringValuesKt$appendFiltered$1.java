package io.ktor.util;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m150671d2 = {"", "name", "", "value", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Ljava/util/List;)V"}, m150672k = 3, m150673mv = {1, 7, 1})
final class StringValuesKt$appendFiltered$1 extends Lambda implements Function2<String, List<? extends String>, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ boolean f169243g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ StringValuesBuilder f169244h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ Function2 f169245i;

    /* JADX INFO: renamed from: b */
    public final void m148162b(String name, List value) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(value, "value");
        List list = value;
        ArrayList arrayList = new ArrayList(value.size());
        Function2 function2 = this.f169245i;
        for (Object obj : list) {
            if (((Boolean) function2.invoke(name, (String) obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        if (this.f169243g || !arrayList.isEmpty()) {
            this.f169244h.mo147282d(name, arrayList);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        m148162b((String) obj, (List) obj2);
        return Unit.f175455a;
    }
}
