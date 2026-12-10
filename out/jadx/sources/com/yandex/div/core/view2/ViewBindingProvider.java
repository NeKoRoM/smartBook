package com.yandex.div.core.view2;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.DivDataTag;
import com.yandex.div.core.dagger.DivViewScope;
import com.yandex.div2.DivData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@DivViewScope
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0011\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R&\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u000b0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0013¨\u0006\u0015"}, m150671d2 = {"Lcom/yandex/div/core/view2/ViewBindingProvider;", "", "<init>", "()V", "Lcom/yandex/div/DivDataTag;", "tag", "Lcom/yandex/div2/DivData;", "data", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/DivDataTag;Lcom/yandex/div2/DivData;)V", "Lkotlin/Function1;", "Lcom/yandex/div/core/view2/Binding;", "observer", "a", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/yandex/div/core/view2/Binding;", "current", "", "Ljava/util/List;", "observers", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class ViewBindingProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Binding current;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List observers;

    public ViewBindingProvider() {
        DivDataTag INVALID = DivDataTag.f131593b;
        Intrinsics.m151743i(INVALID, "INVALID");
        this.current = new Binding(INVALID, null);
        this.observers = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public final void m121207a(Function1 observer) {
        Intrinsics.m151744j(observer, "observer");
        observer.invoke(this.current);
        this.observers.add(observer);
    }

    /* JADX INFO: renamed from: b */
    public final void m121208b(DivDataTag tag, DivData data) {
        Intrinsics.m151744j(tag, "tag");
        if (Intrinsics.m151739e(tag, this.current.getTag()) && this.current.getData() == data) {
            return;
        }
        this.current = new Binding(tag, data);
        Iterator it = this.observers.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(this.current);
        }
    }
}
