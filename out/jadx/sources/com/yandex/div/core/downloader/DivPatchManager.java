package com.yandex.div.core.downloader;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.dagger.DivScope;
import com.yandex.div.core.state.DivStatePath;
import com.yandex.div.core.view2.BindingContext;
import com.yandex.div.core.view2.Div2Builder;
import com.yandex.div2.Div;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0011\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m150671d2 = {"Lcom/yandex/div/core/downloader/DivPatchManager;", "", "Lcom/yandex/div/core/downloader/DivPatchCache;", "divPatchCache", "Ljavax/inject/Provider;", "Lcom/yandex/div/core/view2/Div2Builder;", "divViewCreator", "<init>", "(Lcom/yandex/div/core/downloader/DivPatchCache;Ljavax/inject/Provider;)V", "Lcom/yandex/div/core/view2/BindingContext;", "context", "", "id", "", "Landroid/view/View;", "a", "(Lcom/yandex/div/core/view2/BindingContext;Ljava/lang/String;)Ljava/util/List;", "Lcom/yandex/div/core/downloader/DivPatchCache;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljavax/inject/Provider;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
@SourceDebugExtension
public class DivPatchManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivPatchCache divPatchCache;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Provider divViewCreator;

    public DivPatchManager(DivPatchCache divPatchCache, Provider divViewCreator) {
        Intrinsics.m151744j(divPatchCache, "divPatchCache");
        Intrinsics.m151744j(divViewCreator, "divViewCreator");
        this.divPatchCache = divPatchCache;
        this.divViewCreator = divViewCreator;
    }

    /* JADX INFO: renamed from: a */
    public List m120346a(BindingContext context, String id) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(id, "id");
        List listM120345b = this.divPatchCache.m120345b(context.getDivView().getDataTag(), id);
        if (listM120345b == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listM120345b.iterator();
        while (it.hasNext()) {
            arrayList.add(((Div2Builder) this.divViewCreator.get()).m120952a((Div) it.next(), context, DivStatePath.INSTANCE.m120584d(context.getDivView().getCurrentStateId())));
        }
        return arrayList;
    }
}
