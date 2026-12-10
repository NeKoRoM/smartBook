package com.yandex.div.core.view2.errors;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.DivDataTag;
import com.yandex.div.core.dagger.DivScope;
import com.yandex.div2.DivData;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0011\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\b0\u00118\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0013¨\u0006\u0015"}, m150671d2 = {"Lcom/yandex/div/core/view2/errors/ErrorCollectors;", "", "<init>", "()V", "Lcom/yandex/div/DivDataTag;", "tag", "Lcom/yandex/div2/DivData;", "divData", "Lcom/yandex/div/core/view2/errors/ErrorCollector;", "a", "(Lcom/yandex/div/DivDataTag;Lcom/yandex/div2/DivData;)Lcom/yandex/div/core/view2/errors/ErrorCollector;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "tags", "", "c", "(Ljava/util/List;)V", "", "", "Ljava/util/Map;", "collectors", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
@SourceDebugExtension
public class ErrorCollectors {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Map collectors = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public ErrorCollector m122383a(DivDataTag tag, DivData divData) {
        ErrorCollector errorCollector;
        Intrinsics.m151744j(tag, "tag");
        synchronized (this.collectors) {
            try {
                Map map = this.collectors;
                String strM119933a = tag.m119933a();
                Intrinsics.m151743i(strM119933a, "tag.id");
                Object errorCollector2 = map.get(strM119933a);
                if (errorCollector2 == null) {
                    errorCollector2 = new ErrorCollector();
                    map.put(strM119933a, errorCollector2);
                }
                ((ErrorCollector) errorCollector2).m122377b(divData);
                errorCollector = (ErrorCollector) errorCollector2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return errorCollector;
    }

    /* JADX INFO: renamed from: b */
    public ErrorCollector m122384b(DivDataTag tag, DivData divData) {
        ErrorCollector errorCollector;
        Intrinsics.m151744j(tag, "tag");
        synchronized (this.collectors) {
            errorCollector = (ErrorCollector) this.collectors.get(tag.m119933a());
            if (errorCollector != null) {
                errorCollector.m122377b(divData);
            } else {
                errorCollector = null;
            }
        }
        return errorCollector;
    }

    /* JADX INFO: renamed from: c */
    public void m122385c(List tags) {
        Intrinsics.m151744j(tags, "tags");
        if (tags.isEmpty()) {
            this.collectors.clear();
            return;
        }
        Iterator it = tags.iterator();
        while (it.hasNext()) {
            this.collectors.remove(((DivDataTag) it.next()).m119933a());
        }
    }
}
