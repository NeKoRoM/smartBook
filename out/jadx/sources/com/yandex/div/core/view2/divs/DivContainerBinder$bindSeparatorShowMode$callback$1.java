package com.yandex.div.core.view2.divs;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivContainer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u0012\b\u0000\u0010\u0003*\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m150671d2 = {"Landroid/view/ViewGroup;", "Lcom/yandex/div/core/view2/divs/widgets/DivHolderView;", "Lcom/yandex/div2/DivContainer;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "it", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;)V"}, m150672k = 3, m150673mv = {1, 5, 1})
@SourceDebugExtension
public final class DivContainerBinder$bindSeparatorShowMode$callback$1 extends Lambda implements Function1<Object, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function2 f133070g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ DivContainer.Separator f133071h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ ExpressionResolver f133072i;

    /* JADX INFO: renamed from: b */
    public final void m121621b(Object it) {
        Intrinsics.m151744j(it, "it");
        this.f133070g.invoke(this.f133071h, this.f133072i);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m121621b(obj);
        return Unit.f175455a;
    }
}
