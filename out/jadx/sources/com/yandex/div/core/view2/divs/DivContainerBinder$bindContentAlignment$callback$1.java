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
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u0012\b\u0000\u0010\u0003*\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m150671d2 = {"Landroid/view/ViewGroup;", "Lcom/yandex/div/core/view2/divs/widgets/DivHolderView;", "Lcom/yandex/div2/DivContainer;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "<anonymous parameter 0>", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;)V"}, m150672k = 3, m150673mv = {1, 5, 1})
@SourceDebugExtension
public final class DivContainerBinder$bindContentAlignment$callback$1 extends Lambda implements Function1<Object, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function2 f133004g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ DivContainer f133005h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ ExpressionResolver f133006i;

    /* JADX INFO: renamed from: b */
    public final void m121604b(Object obj) {
        Intrinsics.m151744j(obj, "<anonymous parameter 0>");
        this.f133004g.invoke(this.f133005h.contentAlignmentHorizontal.mo124184c(this.f133006i), this.f133005h.contentAlignmentVertical.mo124184c(this.f133006i));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m121604b(obj);
        return Unit.f175455a;
    }
}
